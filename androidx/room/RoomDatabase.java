package androidx.room;

import X.AbstractC1787540wVZ;
import X.C1787590wVe;
import X.C1787610wVg;
import X.InterfaceC1787570wVc;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.room.RoomDatabase;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteCompat$Api16Impl;
import androidx.sqlite.db.SupportSQLiteCompat$Api21Impl;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes30.dex */
public abstract class RoomDatabase {
    public boolean mAllowMainThreadQueries;
    public C1787610wVg mAutoCloser;
    public List<Callback> mCallbacks;
    public volatile SupportSQLiteDatabase mDatabase;
    public SupportSQLiteOpenHelper mOpenHelper;
    public Executor mQueryExecutor;
    public Executor mTransactionExecutor;
    public boolean mWriteAheadLoggingEnabled;
    public final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
    public final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal<>();
    public final Map<String, Object> mBackingFieldMap = Collections.synchronizedMap(new HashMap());
    public final InvalidationTracker mInvalidationTracker = createInvalidationTracker();
    public final Map<Class<?>, Object> mTypeConverters = new HashMap();
    public Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> mAutoMigrationSpecs = new HashMap();

    public static abstract class Callback {
        public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        public void onDestructiveMigration(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }

    public interface QueryCallback {
        void LIZ(String str, List<Object> list);
    }

    public abstract void clearAllTables();

    public abstract InvalidationTracker createInvalidationTracker();

    public abstract SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration);

    public Map<String, Object> getBackingFieldMap() {
        return this.mBackingFieldMap;
    }

    public InvalidationTracker getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    public SupportSQLiteOpenHelper getOpenHelper() {
        return this.mOpenHelper;
    }

    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    public ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.mSuspendingTransactionId;
    }

    public Executor getTransactionExecutor() {
        return this.mTransactionExecutor;
    }

    public static class Builder<T extends RoomDatabase> {
        public boolean mAllowDestructiveMigrationOnDowngrade;
        public boolean mAllowMainThreadQueries;
        public TimeUnit mAutoCloseTimeUnit;
        public List<AutoMigrationSpec> mAutoMigrationSpecs;
        public ArrayList<Callback> mCallbacks;
        public final Context mContext;
        public String mCopyFromAssetPath;
        public File mCopyFromFile;
        public Callable<InputStream> mCopyFromInputStream;
        public final Class<T> mDatabaseClass;
        public SupportSQLiteOpenHelper.Factory mFactory;
        public Set<Integer> mMigrationStartAndEndVersions;
        public Set<Integer> mMigrationsNotRequiredFrom;
        public Intent mMultiInstanceInvalidationIntent;
        public final String mName;
        public AbstractC1787540wVZ mPrepackagedDatabaseCallback;
        public QueryCallback mQueryCallback;
        public Executor mQueryCallbackExecutor;
        public Executor mQueryExecutor;
        public Executor mTransactionExecutor;
        public List<Object> mTypeConverters;
        public long mAutoCloseTimeout = -1;
        public JournalMode mJournalMode = JournalMode.AUTOMATIC;
        public boolean mRequireMigration = true;
        public final C1787590wVe mMigrationContainer = new C1787590wVe();

        public Builder<T> allowMainThreadQueries() {
            this.mAllowMainThreadQueries = true;
            return this;
        }

        public Builder<T> fallbackToDestructiveMigration() {
            this.mRequireMigration = false;
            this.mAllowDestructiveMigrationOnDowngrade = true;
            return this;
        }

        public Builder<T> fallbackToDestructiveMigrationOnDowngrade() {
            this.mRequireMigration = true;
            this.mAllowDestructiveMigrationOnDowngrade = true;
            return this;
        }

        public Builder<T> enableMultiInstanceInvalidation() {
            Intent intent;
            if (this.mName != null) {
                intent = new Intent(this.mContext, (Class<?>) MultiInstanceInvalidationService.class);
            } else {
                intent = null;
            }
            this.mMultiInstanceInvalidationIntent = intent;
            return this;
        }

        public T build() {
            int i;
            int i2;
            SupportSQLiteOpenHelper.Factory factory;
            if (this.mContext != null) {
                if (this.mDatabaseClass != null) {
                    Executor executor = this.mQueryExecutor;
                    if (executor == null) {
                        if (this.mTransactionExecutor == null) {
                            Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
                            this.mTransactionExecutor = iOThreadExecutor;
                            this.mQueryExecutor = iOThreadExecutor;
                        } else {
                            Executor executor2 = this.mTransactionExecutor;
                            if (executor2 != null) {
                                this.mQueryExecutor = executor2;
                            }
                        }
                    } else if (this.mTransactionExecutor == null) {
                        this.mTransactionExecutor = executor;
                    }
                    Set<Integer> set = this.mMigrationStartAndEndVersions;
                    if (set != null && this.mMigrationsNotRequiredFrom != null) {
                        for (Integer num : set) {
                            if (this.mMigrationsNotRequiredFrom.contains(num)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ");
                                sb.append(num);
                                throw new IllegalArgumentException(StringBuilderCache.release(sb));
                            }
                        }
                    }
                    final SupportSQLiteOpenHelper.Factory factory2 = this.mFactory;
                    if (factory2 == null) {
                        factory2 = new SupportSQLiteOpenHelper.Factory() { // from class: X.0wTU
                            @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
                            public final SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration configuration) {
                                final Context context = configuration.context;
                                final String str = configuration.name;
                                final SupportSQLiteOpenHelper.Callback callback = configuration.callback;
                                final boolean z = configuration.useNoBackupDirectory;
                                return new SupportSQLiteOpenHelper(context, str, callback, z) { // from class: X.1Ij5
                                    public final Context a;
                                    public final String b;
                                    public final SupportSQLiteOpenHelper.Callback c;
                                    public final boolean d;
                                    public final Object e = new Object();
                                    public C2395371Ij6 f;
                                    public boolean g;

                                    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
                                    public final String getDatabaseName() {
                                        return this.b;
                                    }

                                    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
                                    public final void close() {
                                        LIZ().close();
                                    }

                                    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
                                    public final SupportSQLiteDatabase getReadableDatabase() {
                                        return LIZ().LIZ();
                                    }

                                    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
                                    public final SupportSQLiteDatabase getWritableDatabase() {
                                        return LIZ().LIZJ();
                                    }

                                    public final C2395371Ij6 LIZ() {
                                        C2395371Ij6 c2395371Ij6;
                                        synchronized (this.e) {
                                            if (this.f == null) {
                                                C20451914te[] c20451914teArr = new C20451914te[1];
                                                if (this.b != null && this.d) {
                                                    this.f = new C2395371Ij6(this.a, new File(SupportSQLiteCompat$Api21Impl.getNoBackupFilesDir(this.a), this.b).getAbsolutePath(), c20451914teArr, this.c);
                                                } else {
                                                    this.f = new C2395371Ij6(this.a, this.b, c20451914teArr, this.c);
                                                }
                                                SupportSQLiteCompat$Api16Impl.setWriteAheadLoggingEnabled(this.f, this.g);
                                            }
                                            c2395371Ij6 = this.f;
                                        }
                                        return c2395371Ij6;
                                    }

                                    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
                                    public final void setWriteAheadLoggingEnabled(boolean z2) {
                                        synchronized (this.e) {
                                            C2395371Ij6 c2395371Ij6 = this.f;
                                            if (c2395371Ij6 != null) {
                                                SupportSQLiteCompat$Api16Impl.setWriteAheadLoggingEnabled(c2395371Ij6, z2);
                                            }
                                            this.g = z2;
                                        }
                                    }

                                    {
                                        this.a = context;
                                        this.b = str;
                                        this.c = callback;
                                        this.d = z;
                                    }
                                };
                            }
                        };
                    }
                    long j = this.mAutoCloseTimeout;
                    if (j > 0) {
                        if (this.mName != null) {
                            final C1787610wVg c1787610wVg = new C1787610wVg(j, this.mAutoCloseTimeUnit, this.mTransactionExecutor);
                            factory2 = new SupportSQLiteOpenHelper.Factory(factory2, c1787610wVg) { // from class: X.0wVX
                                public final SupportSQLiteOpenHelper.Factory LIZ;
                                public final C1787610wVg LIZIZ;

                                @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
                                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                                public final C1787580wVd create(SupportSQLiteOpenHelper.Configuration configuration) {
                                    return new C1787580wVd(this.LIZ.create(configuration), this.LIZIZ);
                                }

                                {
                                    this.LIZ = factory2;
                                    this.LIZIZ = c1787610wVg;
                                }
                            };
                        } else {
                            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                        }
                    }
                    final String str = this.mCopyFromAssetPath;
                    if (str != null || this.mCopyFromFile != null || this.mCopyFromInputStream != null) {
                        if (this.mName != null) {
                            int i3 = 0;
                            if (str == null) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            final File file = this.mCopyFromFile;
                            if (file == null) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            int i4 = i + i2;
                            final Callable<InputStream> callable = this.mCopyFromInputStream;
                            if (callable != null) {
                                i3 = 1;
                            }
                            if (i4 + i3 == 1) {
                                factory2 = new SupportSQLiteOpenHelper.Factory(str, file, callable, factory2) { // from class: X.0wVW
                                    public final String LIZ;
                                    public final File LIZIZ;
                                    public final Callable<InputStream> LIZJ;
                                    public final SupportSQLiteOpenHelper.Factory LIZLLL;

                                    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
                                    public final SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration configuration) {
                                        return new C1787550wVa(configuration.context, this.LIZ, this.LIZIZ, this.LIZJ, configuration.callback.version, this.LIZLLL.create(configuration));
                                    }

                                    {
                                        this.LIZ = str;
                                        this.LIZIZ = file;
                                        this.LIZJ = callable;
                                        this.LIZLLL = factory2;
                                    }
                                };
                            } else {
                                throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                            }
                        } else {
                            throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                        }
                    }
                    final QueryCallback queryCallback = this.mQueryCallback;
                    if (queryCallback != null) {
                        final Executor executor3 = this.mQueryCallbackExecutor;
                        factory = new SupportSQLiteOpenHelper.Factory(factory2, queryCallback, executor3) { // from class: X.0wVY
                            public final SupportSQLiteOpenHelper.Factory LIZ;
                            public final RoomDatabase.QueryCallback LIZIZ;
                            public final Executor LIZJ;

                            @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
                            public final SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration configuration) {
                                return new C1787560wVb(this.LIZ.create(configuration), this.LIZIZ, this.LIZJ);
                            }

                            {
                                this.LIZ = factory2;
                                this.LIZIZ = queryCallback;
                                this.LIZJ = executor3;
                            }
                        };
                    } else {
                        factory = factory2;
                    }
                    Context context = this.mContext;
                    DatabaseConfiguration databaseConfiguration = new DatabaseConfiguration(context, this.mName, factory, this.mMigrationContainer, this.mCallbacks, this.mAllowMainThreadQueries, this.mJournalMode.resolve(context), this.mQueryExecutor, this.mTransactionExecutor, this.mMultiInstanceInvalidationIntent, this.mRequireMigration, this.mAllowDestructiveMigrationOnDowngrade, this.mMigrationsNotRequiredFrom, this.mCopyFromAssetPath, this.mCopyFromFile, this.mCopyFromInputStream, (AbstractC1787540wVZ) null, this.mTypeConverters, this.mAutoMigrationSpecs);
                    T t2 = (T) Room.getGeneratedImplementation(this.mDatabaseClass, "_Impl");
                    t2.init(databaseConfiguration);
                    return t2;
                }
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            throw new IllegalArgumentException("Cannot provide null context for the database.");
        }

        public Builder<T> createFromAsset(String str) {
            this.mCopyFromAssetPath = str;
            return this;
        }

        public Builder<T> createFromFile(File file) {
            this.mCopyFromFile = file;
            return this;
        }

        public Builder<T> openHelperFactory(SupportSQLiteOpenHelper.Factory factory) {
            this.mFactory = factory;
            return this;
        }

        public Builder<T> setJournalMode(JournalMode journalMode) {
            this.mJournalMode = journalMode;
            return this;
        }

        public Builder<T> setQueryExecutor(Executor executor) {
            this.mQueryExecutor = executor;
            return this;
        }

        public Builder<T> setTransactionExecutor(Executor executor) {
            this.mTransactionExecutor = executor;
            return this;
        }

        public Builder<T> createFromInputStream(Callable<InputStream> callable) {
            this.mCopyFromInputStream = callable;
            return this;
        }

        public Builder<T> setMultiInstanceInvalidationServiceIntent(Intent intent) {
            if (this.mName == null) {
                intent = null;
            }
            this.mMultiInstanceInvalidationIntent = intent;
            return this;
        }

        public Builder<T> addAutoMigrationSpec(AutoMigrationSpec autoMigrationSpec) {
            if (this.mAutoMigrationSpecs == null) {
                this.mAutoMigrationSpecs = new ArrayList();
            }
            this.mAutoMigrationSpecs.add(autoMigrationSpec);
            return this;
        }

        public Builder<T> addCallback(Callback callback) {
            if (this.mCallbacks == null) {
                this.mCallbacks = new ArrayList<>();
            }
            this.mCallbacks.add(callback);
            return this;
        }

        public Builder<T> addTypeConverter(Object obj) {
            if (this.mTypeConverters == null) {
                this.mTypeConverters = new ArrayList();
            }
            this.mTypeConverters.add(obj);
            return this;
        }

        public Builder<T> fallbackToDestructiveMigrationFrom(int... iArr) {
            if (this.mMigrationsNotRequiredFrom == null) {
                this.mMigrationsNotRequiredFrom = new HashSet(iArr.length);
            }
            for (int i : iArr) {
                this.mMigrationsNotRequiredFrom.add(Integer.valueOf(i));
            }
            return this;
        }

        public Builder<T> addMigrations(Migration... migrationArr) {
            if (this.mMigrationStartAndEndVersions == null) {
                this.mMigrationStartAndEndVersions = new HashSet();
            }
            for (Migration migration : migrationArr) {
                this.mMigrationStartAndEndVersions.add(Integer.valueOf(migration.LIZ));
                this.mMigrationStartAndEndVersions.add(Integer.valueOf(migration.LIZIZ));
            }
            this.mMigrationContainer.LIZ(migrationArr);
            return this;
        }

        public Builder<T> createFromInputStream(Callable<InputStream> callable, AbstractC1787540wVZ abstractC1787540wVZ) {
            this.mCopyFromInputStream = callable;
            return this;
        }

        public Builder<T> createFromAsset(String str, AbstractC1787540wVZ abstractC1787540wVZ) {
            this.mCopyFromAssetPath = str;
            return this;
        }

        public Builder<T> createFromFile(File file, AbstractC1787540wVZ abstractC1787540wVZ) {
            this.mCopyFromFile = file;
            return this;
        }

        public Builder<T> setQueryCallback(QueryCallback queryCallback, Executor executor) {
            this.mQueryCallback = queryCallback;
            this.mQueryCallbackExecutor = executor;
            return this;
        }

        public Builder<T> setAutoCloseTimeout(long j, TimeUnit timeUnit) {
            if (j >= 0) {
                this.mAutoCloseTimeout = j;
                this.mAutoCloseTimeUnit = timeUnit;
                return this;
            }
            throw new IllegalArgumentException("autoCloseTimeout must be >= 0");
        }

        public Builder(Context context, Class<T> cls, String str) {
            this.mContext = context;
            this.mDatabaseClass = cls;
            this.mName = str;
        }
    }

    public Lock getCloseLock() {
        return this.mCloseLock.readLock();
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return Collections.emptySet();
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return Collections.emptyMap();
    }

    public boolean inTransaction() {
        return this.mOpenHelper.getWritableDatabase().inTransaction();
    }

    public void setTransactionSuccessful() {
        this.mOpenHelper.getWritableDatabase().setTransactionSuccessful();
    }

    private void internalBeginTransaction() {
        assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = this.mOpenHelper.getWritableDatabase();
        this.mInvalidationTracker.syncTriggers(writableDatabase);
        if (writableDatabase.isWriteAheadLoggingEnabled()) {
            writableDatabase.beginTransactionNonExclusive();
        } else {
            writableDatabase.beginTransaction();
        }
    }

    private void internalEndTransaction() {
        this.mOpenHelper.getWritableDatabase().endTransaction();
        if (!inTransaction()) {
            this.mInvalidationTracker.refreshVersionsAsync();
        }
    }

    public static boolean isMainThread() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public void assertNotMainThread() {
        if (this.mAllowMainThreadQueries || !isMainThread()) {
        } else {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.mSuspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void beginTransaction() {
        assertNotMainThread();
        C1787610wVg c1787610wVg = this.mAutoCloser;
        if (c1787610wVg == null) {
            internalBeginTransaction();
            return;
        }
        c1787610wVg.getClass();
        try {
            lambda$beginTransaction$0(c1787610wVg.LIZLLL());
        } finally {
            c1787610wVg.LIZ();
        }
    }

    public void endTransaction() {
        C1787610wVg c1787610wVg = this.mAutoCloser;
        if (c1787610wVg == null) {
            internalEndTransaction();
            return;
        }
        c1787610wVg.getClass();
        try {
            lambda$endTransaction$1(c1787610wVg.LIZLLL());
        } finally {
            c1787610wVg.LIZ();
        }
    }

    public boolean isOpen() {
        if (this.mAutoCloser != null) {
            return !r0.LJIIIZ;
        }
        SupportSQLiteDatabase supportSQLiteDatabase = this.mDatabase;
        if (supportSQLiteDatabase != null && supportSQLiteDatabase.isOpen()) {
            return true;
        }
        return false;
    }

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.mCloseLock.writeLock();
            writeLock.lock();
            try {
                this.mInvalidationTracker.stopMultiInstanceInvalidation();
                this.mOpenHelper.close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$beginTransaction$0(SupportSQLiteDatabase supportSQLiteDatabase) {
        internalBeginTransaction();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$endTransaction$1(SupportSQLiteDatabase supportSQLiteDatabase) {
        internalEndTransaction();
        return null;
    }

    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Collections.emptyList();
    }

    public <T> T getTypeConverter(Class<T> cls) {
        return (T) this.mTypeConverters.get(cls);
    }

    public void internalInitInvalidationTracker(SupportSQLiteDatabase supportSQLiteDatabase) {
        this.mInvalidationTracker.internalInit(supportSQLiteDatabase);
    }

    public Cursor query(SupportSQLiteQuery supportSQLiteQuery) {
        return query(supportSQLiteQuery, (CancellationSignal) null);
    }

    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        public JournalMode resolve(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && !activityManager.isLowRamDevice()) {
                return WRITE_AHEAD_LOGGING;
            }
            return TRUNCATE;
        }
    }

    public SupportSQLiteStatement compileStatement(String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return this.mOpenHelper.getWritableDatabase().compileStatement(str);
    }

    public void runInTransaction(Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public <V> V runInTransaction(Callable<V> callable) {
        beginTransaction();
        try {
            try {
                try {
                    V vCall = callable.call();
                    setTransactionSuccessful();
                    return vCall;
                } catch (Exception e) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            }
        } finally {
            endTransaction();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x015e, code lost:
    
        r5.set(r2);
        r9.mTypeConverters.put(r3, r10.typeConverters.get(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        r4.set(r2);
        r9.mAutoMigrationSpecs.put(r3, r10.autoMigrationSpecs.get(r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init(androidx.room.DatabaseConfiguration r10) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.init(androidx.room.DatabaseConfiguration):void");
    }

    public Cursor query(String str, Object[] objArr) {
        return this.mOpenHelper.getWritableDatabase().query(new SimpleSQLiteQuery(str, objArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T unwrapOpenHelper(Class<T> cls, SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        if (cls.isInstance(supportSQLiteOpenHelper)) {
            return supportSQLiteOpenHelper;
        }
        if (supportSQLiteOpenHelper instanceof InterfaceC1787570wVc) {
            return (T) unwrapOpenHelper(cls, ((InterfaceC1787570wVc) supportSQLiteOpenHelper).getDelegate());
        }
        return null;
    }

    public Cursor query(SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return this.mOpenHelper.getWritableDatabase().query(supportSQLiteQuery, cancellationSignal);
        }
        return this.mOpenHelper.getWritableDatabase().query(supportSQLiteQuery);
    }
}
