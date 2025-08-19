package X;

import Y.ACallableS134S0200000_41;
import android.content.Context;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.ImSDKCrashFixSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.storage.base.DBHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.compat.DatabaseErrorHandler;
import com.tencent.wcdb.compat.SQLiteCipherSpec;
import com.tencent.wcdb.compat.SQLiteDatabase;
import com.tencent.wcdb.compat.SQLiteOpenHelper;
import com.tencent.wcdb.core.Database;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14sV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20444814sV extends SQLiteOpenHelper implements InterfaceC20447914t0 {
    public static final C20444614sT LJFF = new DatabaseErrorHandler() { // from class: X.14sT
        public int a;
        public volatile AtomicBoolean b = new AtomicBoolean(false);

        public final synchronized double LIZ(SQLiteDatabase sQLiteDatabase) {
            if (sQLiteDatabase != null) {
                Database innerDB = sQLiteDatabase.getInnerDB();
                if (innerDB != null) {
                    double dRetrieve = innerDB.retrieve(new Database.ProgressMonitor() { // from class: X.14Sq
                        @Override // com.tencent.wcdb.core.Database.ProgressMonitor
                        public final boolean onProgressUpdate(double d, double d2) {
                            IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("WCDB2-Contact-LocalDatabaseErrorWCDB2Handlerrepair progress=");
                            sb.append(d);
                            sb.append(", increment=");
                            sb.append(d2);
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                            return true;
                        }
                    });
                    IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("WCDB2-Contact-LocalDatabaseErrorWCDB2HandleronCorruption tryRepair result:");
                    sb.append(100.0d * dRetrieve);
                    sb.append("% percent of data is recovered");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return dRetrieve;
                }
            }
            return 0.0d;
        }

        @Override // com.tencent.wcdb.compat.DatabaseErrorHandler
        public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
            int i;
            String repairErrorMsg;
            double dLIZ;
            int iOrdinal;
            int iValue;
            boolean z;
            IMLog2.LIZJ(IMModuleTag.DBRepair, "WCDB2-Contact-LocalDatabaseErrorWCDB2HandleronCorruption start repair");
            if (!this.b.get() && (i = this.a) < 3) {
                this.a = i + 1;
                this.b.set(true);
                try {
                    dLIZ = LIZ(sQLiteDatabase);
                    repairErrorMsg = "";
                } catch (WCDBException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.db.wc.LocalDatabaseErrorWCDB2Handler", "rep1", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                    iOrdinal = e.level.ordinal();
                    iValue = e.code.value();
                    repairErrorMsg = e.toStringForLog();
                    dLIZ = -1.0d;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.db.wc.LocalDatabaseErrorWCDB2Handler", "rep1", "java/lang/Throwable", ProfileManager.VERSION);
                    repairErrorMsg = Log.getStackTraceString(th);
                    dLIZ = -2.0d;
                }
                iOrdinal = -1;
                iValue = -2;
                if (dLIZ > 0.0d) {
                    z = true;
                } else {
                    z = false;
                }
                int i2 = this.a;
                Intrinsics.checkNotNullParameter(repairErrorMsg, "repairErrorMsg");
                C1866710yZG.LJI("im_wcdb2_repair_result", new JSONObject().put("repair_result", z).put("repair_scene", "contact").put("recovery_percent", dLIZ).put("recovery_err", repairErrorMsg).put("repair_count", i2).put("repair_error_level", iOrdinal).put("repair_error_code", iValue));
                if (!z && sQLiteDatabase != null) {
                    if (sQLiteDatabase.isOpen()) {
                        sQLiteDatabase.close();
                    }
                    try {
                        sQLiteDatabase.getInnerDB().removeFiles();
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.sto1.db.wc.LocalDatabaseErrorWCDB2Handler", "deldatfi", "java/lang/Throwable", ProfileManager.VERSION);
                        File file = new File(sQLiteDatabase.getPath());
                        if (file.exists() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                        }
                    }
                    C1754270vdu.LJFF().LJJIJIIJIL();
                }
                IMLog2.LJIIJ(IMModuleTag.DBRepair, "onCorruption tryRepair result,isRepairSuccess=" + z + ",recoveredPercent=" + dLIZ + ",repairCount=" + this.a + ",repairErr=" + repairErrorMsg, null);
                this.b.set(false);
            }
        }
    };
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;
    public final C20444914sW LJ;

    public final C20446014sh LIZIZ() {
        return (C20446014sh) this.LIZLLL.getValue();
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void close() {
        C20446014sh c20446014shLIZIZ = LIZIZ();
        SQLiteDatabase sQLiteDatabase = c20446014shLIZIZ.LIZ;
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen() && sQLiteDatabase.inTransaction()) {
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.db.wc.SQLiteDatabaseWCDB2Impl", "closeDBSafely", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.WCDB2, "closeDBSafely-endTransaction", e);
            }
            try {
                Database innerDB = sQLiteDatabase.getInnerDB();
                if (innerDB != null) {
                    innerDB.traceException(null);
                }
                Database innerDB2 = sQLiteDatabase.getInnerDB();
                if (innerDB2 != null) {
                    innerDB2.tracePerformance(null);
                }
                Database innerDB3 = sQLiteDatabase.getInnerDB();
                if (innerDB3 != null) {
                    innerDB3.traceSQL(null);
                }
                Database innerDB4 = sQLiteDatabase.getInnerDB();
                if (innerDB4 != null) {
                    innerDB4.setNotificationWhenCorrupted(null);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.sto1.db.wc.SQLiteDatabaseWCDB2Impl", "closeDBSafely", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.WCDB2, "closeDBSafely-clearTrace", e2);
            }
            if (!ImSDKCrashFixSettings.INSTANCE.enable()) {
                c20446014shLIZIZ.LIZ = null;
            }
        }
    }

    public final C20446014sh LIZ() {
        String message;
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            C20446014sh c20446014shLIZIZ = LIZIZ();
            c20446014shLIZIZ.LIZ = writableDatabase;
            c20446014shLIZIZ.LIZIZ = getDatabaseName();
            return c20446014shLIZIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.db.wc.LocalWcdb2OpenHelper", "giwridat", "java/lang/Exception", ProfileManager.VERSION);
            try {
                if (e.getMessage() == null) {
                    message = "";
                } else {
                    message = e.getMessage();
                }
                String stackTraceString = Log.getStackTraceString(e);
                if (stackTraceString.length() > 2000) {
                    stackTraceString = stackTraceString.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                }
                HashMap map = new HashMap();
                int i = C1754050vdY.LJ().LIZIZ.getInt("key_wcdb_database_error_times", 0) + 1;
                C1754050vdY.LJ().LIZIZ.storeInt("key_wcdb_database_error_times", i);
                map.put("fail_c", "" + i);
                map.put("error_msg", message);
                map.put("error_stack", stackTraceString);
                DBHelper dBHelper = DBHelper.LIZ;
                map.put("encrypted", String.valueOf(DBHelper.LJFF));
                C1866710yZG.LJFF("im_wcdb_error_times", map);
                IMLog.e(e);
                return null;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.com8.com341", "lwcdbertim1", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e2);
                return null;
            }
        }
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        super.onConfigure(db);
        IMLog2.LJIIJ(IMModuleTag.WCDB2, "onConfigure-contact", null);
        db.getInnerDB().setTag(6L);
        db.getInnerDB().enableAutoBackup(true);
        db.getInnerDB().traceException(this.LJ);
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws JSONException {
        long jCurrentTimeMillis;
        int iLongForQuery;
        IMModuleTag iMModuleTag = IMModuleTag.WCDB2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, isEncrypted:");
        sb.append(this.LIZIZ);
        sb.append(", oldDbName:");
        sb.append(this.LIZJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LIZIZ().LIZ = sQLiteDatabase;
        LIZIZ().LIZIZ = getDatabaseName();
        if (this.LIZIZ && !TextUtils.isEmpty(this.LIZJ)) {
            DBHelper dBHelper = DBHelper.LIZ;
            Context context = (Context) DBHelper.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(context, "<get-mContext>(...)");
            File databasePath = context.getDatabasePath(this.LIZJ);
            if (databasePath.exists() && this.LIZ) {
                Intrinsics.checkNotNull(databasePath);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("migrate start with encrypted:");
                sb2.append(this.LIZIZ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                long length = databasePath.length();
                if (sQLiteDatabase != null) {
                    try {
                        C1754050vdY.LJ().LJJZ(false);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        sQLiteDatabase.endTransaction();
                        String str = String.format("ATTACH DATABASE %s AS old KEY '';", Arrays.copyOf(new Object[]{DatabaseUtils.sqlEscapeString(databasePath.getPath())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        sQLiteDatabase.execSQL(str);
                        sQLiteDatabase.beginTransaction();
                        com.tencent.wcdb.compat.DatabaseUtils.stringForQuery(sQLiteDatabase, "SELECT sqlcipher_export('main', 'old');", null);
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                        iLongForQuery = (int) com.tencent.wcdb.compat.DatabaseUtils.longForQuery(sQLiteDatabase, "PRAGMA old.user_version;", null);
                        sQLiteDatabase.execSQL("DETACH DATABASE old;");
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    } catch (Throwable th) {
                        th = th;
                        jCurrentTimeMillis = 0;
                    }
                    try {
                        boolean z = this.LIZIZ;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("cost_time", Long.valueOf(jCurrentTimeMillis));
                        linkedHashMap.put("db_size", Long.valueOf(length));
                        C454390Hl4.LIZ("migrate", "0", linkedHashMap, "", z);
                        C1754050vdY.LJ().LJJZ(true);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("migrate finish:, costTime:");
                        sb3.append(jCurrentTimeMillis);
                        sb3.append(", dbSize:");
                        sb3.append(length);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                        sQLiteDatabase.beginTransaction();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("migrate end, oldVersion:");
                        sb4.append(iLongForQuery);
                        sb4.append(", newVersion:");
                        sb4.append(55);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                        if (iLongForQuery <= 55) {
                            if (iLongForQuery < 55) {
                                dBHelper.LJIIL(LIZIZ(), iLongForQuery, 55);
                            }
                        } else {
                            DBHelper.LJIIJJI(LIZIZ(), iLongForQuery, 55);
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.db.wc.LocalWcdb2OpenHelper", "mig1", "java/lang/Throwable", ProfileManager.VERSION);
                        boolean z2 = this.LIZIZ;
                        String message = th.getMessage();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("cost_time", Long.valueOf(jCurrentTimeMillis));
                        linkedHashMap2.put("db_size", Long.valueOf(length));
                        C454390Hl4.LIZ("migrate", ProfileManager.VERSION, linkedHashMap2, message, z2);
                        IMModuleTag iMModuleTag2 = IMModuleTag.WCDB2;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("migrate failed encrypted:");
                        sb5.append(this.LIZIZ);
                        IMLog2.LIZLLL(iMModuleTag2, StringBuilderCache.release(sb5), th);
                        return;
                    }
                }
                return;
            }
            DBHelper.LJIIJ(LIZIZ());
            return;
        }
        DBHelper dBHelper2 = DBHelper.LIZ;
        DBHelper.LJIIJ(LIZIZ());
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.14sW] */
    public C20444814sV(Context context, String dbName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        super(context, dbName, null, sQLiteCipherSpec, 55, LJFF);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(422));
        this.LJ = new Database.ExceptionTracer() { // from class: X.14sW
            @Override // com.tencent.wcdb.core.Database.ExceptionTracer
            public final void onTrace(WCDBException e) {
                Intrinsics.checkNotNullParameter(e, "e");
                String stringForLog = e.toStringForLog();
                Intrinsics.checkNotNullExpressionValue(stringForLog, "toStringForLog(...)");
                if (!TextUtils.isEmpty(stringForLog) && StringsKt__StringsKt.contains$default((CharSequence) stringForLog, (CharSequence) "UNIQUE constraint failed", false, 2, (Object) null)) {
                    return;
                }
                ImTask.callInBackground("monitorWCDB2Exception", new ACallableS134S0200000_41(e, this.LIZ, 0));
            }
        };
        IMLog2.LJIIJ(IMModuleTag.WCDB2, "constructor, not encrypted", null);
        this.LIZJ = dbName;
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        IMLog2.LJIIJ(IMModuleTag.WCDB2, "onDowngrade start.", null);
        DBHelper dBHelper = DBHelper.LIZ;
        C20446014sh c20446014shLIZIZ = LIZIZ();
        c20446014shLIZIZ.LIZ = sQLiteDatabase;
        c20446014shLIZIZ.LIZIZ = getDatabaseName();
        DBHelper.LJIIJJI(c20446014shLIZIZ, i, i2);
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws JSONException {
        IMLog2.LJIIJ(IMModuleTag.WCDB2, "onUpgrade start.", null);
        DBHelper dBHelper = DBHelper.LIZ;
        C20446014sh c20446014shLIZIZ = LIZIZ();
        c20446014shLIZIZ.LIZ = sQLiteDatabase;
        c20446014shLIZIZ.LIZIZ = getDatabaseName();
        dBHelper.LJIIL(c20446014shLIZIZ, i, i2);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.14sW] */
    public C20444814sV(Context context, String dbName, String password) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        Intrinsics.checkNotNullParameter(password, "password");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypted_");
        sb.append(dbName);
        String strRelease = StringBuilderCache.release(sb);
        byte[] bytes = password.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        super(context, strRelease, bytes, sQLiteCipherSpec, 55, LJFF);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(422));
        this.LJ = new Database.ExceptionTracer() { // from class: X.14sW
            @Override // com.tencent.wcdb.core.Database.ExceptionTracer
            public final void onTrace(WCDBException e) {
                Intrinsics.checkNotNullParameter(e, "e");
                String stringForLog = e.toStringForLog();
                Intrinsics.checkNotNullExpressionValue(stringForLog, "toStringForLog(...)");
                if (!TextUtils.isEmpty(stringForLog) && StringsKt__StringsKt.contains$default((CharSequence) stringForLog, (CharSequence) "UNIQUE constraint failed", false, 2, (Object) null)) {
                    return;
                }
                ImTask.callInBackground("monitorWCDB2Exception", new ACallableS134S0200000_41(e, this.LIZ, 0));
            }
        };
        IMLog2.LJIIJ(IMModuleTag.WCDB2, "constructor, encrypted", null);
        this.LIZ = false;
        this.LIZJ = dbName;
        this.LIZIZ = true;
    }
}
