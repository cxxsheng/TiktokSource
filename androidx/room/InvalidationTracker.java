package androidx.room;

import X.C1787610wVg;
import X.C1788570wXE;
import X.C1788580wXF;
import X.C1788640wXL;
import X.C1788750wXW;
import X.C1788780wXZ;
import X.C1899780zQb;
import X.InterfaceC1788660wXN;
import Y.ARunnableS371S0100000_35;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.RemoteException;
import androidx.lifecycle.LiveData;
import androidx.room.InvalidationTracker;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* loaded from: classes30.dex */
public class InvalidationTracker {
    public static final String[] TRIGGERS = {"UPDATE", "DELETE", "INSERT"};
    public C1787610wVg mAutoCloser;
    public volatile SupportSQLiteStatement mCleanupStatement;
    public final RoomDatabase mDatabase;
    public volatile boolean mInitialized;
    public final C1788780wXZ mInvalidationLiveDataContainer;
    public C1788580wXF mMultiInstanceInvalidationClient;
    public final C1788640wXL mObservedTableTracker;
    public final C1899780zQb<Observer, C1788570wXE> mObserverMap;
    public AtomicBoolean mPendingRefresh;
    public Runnable mRefreshRunnable;
    public final Object mSyncTriggersLock;
    public final HashMap<String, Integer> mTableIdLookup;
    public final String[] mTableNames;
    public Map<String, Set<String>> mViewTables;

    public void onAutoCloseCallback() {
        synchronized (this) {
            this.mInitialized = false;
            this.mObservedTableTracker.LIZLLL();
        }
    }

    public void refreshVersionsSync() {
        C1787610wVg c1787610wVg = this.mAutoCloser;
        if (c1787610wVg != null) {
            c1787610wVg.LIZLLL();
        }
        syncTriggers();
        this.mRefreshRunnable.run();
    }

    public boolean ensureInitialization() {
        if (!this.mDatabase.isOpen()) {
            return false;
        }
        if (!this.mInitialized) {
            this.mDatabase.getOpenHelper().getWritableDatabase();
        }
        if (!this.mInitialized) {
            return false;
        }
        return true;
    }

    public void refreshVersionsAsync() {
        if (this.mPendingRefresh.compareAndSet(false, true)) {
            C1787610wVg c1787610wVg = this.mAutoCloser;
            if (c1787610wVg != null) {
                c1787610wVg.LIZLLL();
            }
            this.mDatabase.getQueryExecutor().execute(this.mRefreshRunnable);
        }
    }

    public void syncTriggers() {
        if (!this.mDatabase.isOpen()) {
            return;
        }
        syncTriggers(this.mDatabase.getOpenHelper().getWritableDatabase());
    }

    public void stopMultiInstanceInvalidation() {
        C1788580wXF c1788580wXF = this.mMultiInstanceInvalidationClient;
        if (c1788580wXF != null) {
            if (c1788580wXF.LJIIIIZZ.compareAndSet(false, true)) {
                c1788580wXF.LIZLLL.removeObserver(c1788580wXF.LJ);
                try {
                    InterfaceC1788660wXN interfaceC1788660wXN = c1788580wXF.LJFF;
                    if (interfaceC1788660wXN != null) {
                        interfaceC1788660wXN.LJJIJIIJIL(c1788580wXF.LJII, c1788580wXF.LIZJ);
                    }
                } catch (RemoteException unused) {
                }
                c1788580wXF.LIZ.unbindService(c1788580wXF.LJIIIZ);
            }
            this.mMultiInstanceInvalidationClient = null;
        }
    }

    public static abstract class Observer {
        public final String[] mTables;

        public boolean isRemote() {
            return false;
        }

        public abstract void onInvalidated(Set<String> set);

        public Observer(String[] strArr) {
            this.mTables = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        public Observer(String str, String... strArr) {
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
            this.mTables = strArr2;
            strArr2[strArr.length] = str;
        }
    }

    public static void beginTransactionInternal(SupportSQLiteDatabase supportSQLiteDatabase) {
        if (supportSQLiteDatabase.isWriteAheadLoggingEnabled()) {
            supportSQLiteDatabase.beginTransactionNonExclusive();
        } else {
            supportSQLiteDatabase.beginTransaction();
        }
    }

    public void addWeakObserver(final Observer observer) {
        addObserver(new Observer(this, observer) { // from class: X.0wXJ
            public final InvalidationTracker LIZ;
            public final WeakReference<InvalidationTracker.Observer> LIZIZ;

            @Override // androidx.room.InvalidationTracker.Observer
            public final void onInvalidated(Set<String> set) {
                InvalidationTracker.Observer observer2 = this.LIZIZ.get();
                if (observer2 == null) {
                    this.LIZ.removeObserver(this);
                } else {
                    observer2.onInvalidated(set);
                }
            }

            {
                super(observer.mTables);
                this.LIZ = this;
                this.LIZIZ = new WeakReference<>(observer);
            }
        });
    }

    public void setAutoCloser(C1787610wVg c1787610wVg) {
        this.mAutoCloser = c1787610wVg;
        c1787610wVg.LIZJ = new ARunnableS371S0100000_35(this, 5);
    }

    public void removeObserver(Observer observer) {
        C1788570wXE c1788570wXELIZLLL;
        synchronized (this.mObserverMap) {
            c1788570wXELIZLLL = this.mObserverMap.LIZLLL(observer);
        }
        if (c1788570wXELIZLLL != null && this.mObservedTableTracker.LIZJ(c1788570wXELIZLLL.LIZ)) {
            syncTriggers();
        }
    }

    private String[] resolveViews(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.mViewTables.containsKey(lowerCase)) {
                hashSet.addAll(this.mViewTables.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private String[] validateAndResolveTableNames(String[] strArr) {
        String[] strArrResolveViews = resolveViews(strArr);
        for (String str : strArrResolveViews) {
            if (!this.mTableIdLookup.containsKey(str.toLowerCase(Locale.US))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("There is no table with name ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        return strArrResolveViews;
    }

    public void internalInit(SupportSQLiteDatabase supportSQLiteDatabase) {
        synchronized (this) {
            if (this.mInitialized) {
                return;
            }
            supportSQLiteDatabase.execSQL("PRAGMA temp_store = MEMORY;");
            supportSQLiteDatabase.execSQL("PRAGMA recursive_triggers='ON';");
            supportSQLiteDatabase.execSQL("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            syncTriggers(supportSQLiteDatabase);
            this.mCleanupStatement = supportSQLiteDatabase.compileStatement("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
            this.mInitialized = true;
        }
    }

    public void notifyObserversByTableNames(String... strArr) {
        synchronized (this.mObserverMap) {
            Iterator<Map.Entry<Observer, C1788570wXE>> it = this.mObserverMap.iterator();
            while (it.hasNext()) {
                Map.Entry<Observer, C1788570wXE> next = it.next();
                if (!next.getKey().isRemote()) {
                    next.getValue().LIZ(strArr);
                }
            }
        }
    }

    public void addObserver(Observer observer) {
        C1788570wXE c1788570wXELIZ;
        String[] strArrResolveViews = resolveViews(observer.mTables);
        int[] iArr = new int[strArrResolveViews.length];
        int length = strArrResolveViews.length;
        for (int i = 0; i < length; i++) {
            Integer num = this.mTableIdLookup.get(strArrResolveViews[i].toLowerCase(Locale.US));
            if (num != null) {
                iArr[i] = num.intValue();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("There is no table with name ");
                sb.append(strArrResolveViews[i]);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        C1788570wXE c1788570wXE = new C1788570wXE(observer, iArr, strArrResolveViews);
        synchronized (this.mObserverMap) {
            c1788570wXELIZ = this.mObserverMap.LIZ(observer, c1788570wXE);
        }
        if (c1788570wXELIZ == null && this.mObservedTableTracker.LIZIZ(iArr)) {
            syncTriggers();
        }
    }

    public void syncTriggers(SupportSQLiteDatabase supportSQLiteDatabase) {
        if (supportSQLiteDatabase.inTransaction()) {
            return;
        }
        try {
            Lock closeLock = this.mDatabase.getCloseLock();
            closeLock.lock();
            try {
                synchronized (this.mSyncTriggersLock) {
                    int[] iArrLIZ = this.mObservedTableTracker.LIZ();
                    if (iArrLIZ == null) {
                        return;
                    }
                    int length = iArrLIZ.length;
                    beginTransactionInternal(supportSQLiteDatabase);
                    for (int i = 0; i < length; i++) {
                        try {
                            int i2 = iArrLIZ[i];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    stopTrackingTable(supportSQLiteDatabase, i);
                                }
                            } else {
                                startTrackingTable(supportSQLiteDatabase, i);
                            }
                        } finally {
                            supportSQLiteDatabase.endTransaction();
                        }
                    }
                    supportSQLiteDatabase.setTransactionSuccessful();
                }
            } finally {
                closeLock.unlock();
            }
        } catch (SQLiteException | IllegalStateException unused) {
        }
    }

    public <T> LiveData<T> createLiveData(String[] strArr, Callable<T> callable) {
        return createLiveData(strArr, false, callable);
    }

    public InvalidationTracker(RoomDatabase roomDatabase, String... strArr) {
        this(roomDatabase, new HashMap(), Collections.emptyMap(), strArr);
    }

    private void stopTrackingTable(SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        String str = this.mTableNames[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : TRIGGERS) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            appendTriggerName(sb, str, str2);
            supportSQLiteDatabase.execSQL(sb.toString());
        }
    }

    private void startTrackingTable(SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("INSERT OR IGNORE INTO room_table_modification_log VALUES(");
        sb.append(i);
        sb.append(", 0)");
        supportSQLiteDatabase.execSQL(StringBuilderCache.release(sb));
        String str = this.mTableNames[i];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : TRIGGERS) {
            sb2.setLength(0);
            sb2.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            appendTriggerName(sb2, str, str2);
            sb2.append(" AFTER ");
            sb2.append(str2);
            sb2.append(" ON `");
            sb2.append(str);
            sb2.append("` BEGIN UPDATE ");
            sb2.append("room_table_modification_log");
            sb2.append(" SET ");
            sb2.append("invalidated");
            sb2.append(" = 1");
            sb2.append(" WHERE ");
            sb2.append("table_id");
            sb2.append(" = ");
            sb2.append(i);
            sb2.append(" AND ");
            sb2.append("invalidated");
            sb2.append(" = 0");
            sb2.append("; END");
            supportSQLiteDatabase.execSQL(sb2.toString());
        }
    }

    public static void appendTriggerName(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    public <T> LiveData<T> createLiveData(String[] strArr, boolean z, Callable<T> callable) {
        C1788780wXZ c1788780wXZ = this.mInvalidationLiveDataContainer;
        String[] strArrValidateAndResolveTableNames = validateAndResolveTableNames(strArr);
        c1788780wXZ.getClass();
        return new C1788750wXW(c1788780wXZ.LIZIZ, c1788780wXZ, z, callable, strArrValidateAndResolveTableNames);
    }

    public void startMultiInstanceInvalidation(Context context, String str, Intent intent) {
        this.mMultiInstanceInvalidationClient = new C1788580wXF(context, str, intent, this, this.mDatabase.getQueryExecutor());
    }

    public InvalidationTracker(RoomDatabase roomDatabase, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.mPendingRefresh = new AtomicBoolean(false);
        this.mInitialized = false;
        this.mObserverMap = new C1899780zQb<>();
        this.mSyncTriggersLock = new Object();
        this.mRefreshRunnable = new Runnable() { // from class: X.0wXD
            public CallbackRunnable _d_p;

            public final Set<Integer> LIZ() {
                HashSet hashSet = new HashSet();
                Cursor cursorQuery = this.a.mDatabase.query(new SimpleSQLiteQuery("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
                while (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_OutOfMemoryErrorHeapGCLancet_moveToNext(cursorQuery)) {
                    try {
                        hashSet.add(Integer.valueOf(cursorQuery.getInt(0)));
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                }
                cursorQuery.close();
                if (!hashSet.isEmpty()) {
                    this.a.mCleanupStatement.executeUpdateDelete();
                }
                return hashSet;
            }

            /* JADX WARN: Removed duplicated region for block: B:42:0x0095 A[PHI: r0 r6
              0x0095: PHI (r0v22 X.0wVg) = (r0v5 X.0wVg), (r0v38 X.0wVg) binds: [B:38:0x0089, B:41:0x0093] A[DONT_GENERATE, DONT_INLINE]
              0x0095: PHI (r6v3 java.util.Set<java.lang.Integer>) = (r6v0 java.util.Set<java.lang.Integer>), (r6v5 java.util.Set<java.lang.Integer>) binds: [B:38:0x0089, B:41:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 248
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1788560wXD.run():void");
            }
        };
        this.mDatabase = roomDatabase;
        this.mObservedTableTracker = new C1788640wXL(strArr.length);
        this.mTableIdLookup = new HashMap<>();
        this.mViewTables = map2;
        this.mInvalidationLiveDataContainer = new C1788780wXZ(roomDatabase);
        int length = strArr.length;
        this.mTableNames = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.mTableIdLookup.put(lowerCase, Integer.valueOf(i));
            String str2 = map.get(strArr[i]);
            if (str2 != null) {
                this.mTableNames[i] = str2.toLowerCase(locale);
            } else {
                this.mTableNames[i] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = value.toLowerCase(locale2);
            if (this.mTableIdLookup.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(locale2);
                HashMap<String, Integer> map3 = this.mTableIdLookup;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }
}
