package X;

import Y.AObjectS519S0100000_41;
import Y.ARunnableS164S0000000_41;
import android.content.ContentValues;
import android.database.SQLException;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ImDbSchemaCheckAndRepairConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCommonMonitorSampleRate;
import com.ss.android.ugc.aweme.im.sdk.storage.base.DBHelper;
import com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.tencent.wcdb.base.WCDBException;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20446214sj {
    public static final long LIZIZ = TimeUnit.DAYS.toMillis(1);
    public static final C1749230vVm LIZJ = new AbstractC1744410vO0<C20446214sj>() { // from class: X.0vVm
        @Override // X.AbstractC1744410vO0
        public final C20446214sj LIZ() {
            return new C20446214sj();
        }
    };
    public Disposable LIZ;

    public static C20446214sj LIZLLL() {
        return LIZJ.LIZIZ();
    }

    public final synchronized InterfaceC20446414sl LJ() {
        try {
            InterfaceC20447914t0 interfaceC20447914t0LJFF = DBHelper.LJFF();
            if (interfaceC20447914t0LJFF == null) {
                return null;
            }
            return ((C20444814sV) interfaceC20447914t0LJFF).LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "gdat", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            CrashlyticsWrapper.logException(th);
            return null;
        }
    }

    public final InterfaceC20446414sl LJIIIZ() {
        InterfaceC20446414sl interfaceC20446414slLJ = LJ();
        if (interfaceC20446414slLJ == null) {
            return interfaceC20446414slLJ;
        }
        C20446014sh c20446014sh = (C20446014sh) interfaceC20446414slLJ;
        if (!Boolean.TRUE.equals(c20446014sh.inTransaction())) {
            try {
                c20446014sh.LIZIZ();
                return interfaceC20446414slLJ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "sttra4", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return interfaceC20446414slLJ;
    }

    public C20446214sj() {
        if (System.currentTimeMillis() - IMKevaConfig.get().getLastMonitorDbInfoTimestamp() > LIZIZ) {
            ImTask.postTaskAfterBootFinish("monitorDbInfoIfNeed", new Function0() { // from class: X.14sR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ImTask.postWorkHandlerDelay(new ARunnableS164S0000000_41(5), TimeUnit.SECONDS.toMillis(60L));
                    return null;
                }
            });
        }
        if (System.currentTimeMillis() - IMKevaConfig.get().getLastCheckAndFixDbSchemaTimestamp() > ((C20446314sk) ImDbSchemaCheckAndRepairConfigSetting.LIZIZ.getValue()).LIZIZ()) {
            ImTask.postTaskAfterBootFinish("checkAndFixDbSchemaIfNeed", new AObjectS519S0100000_41(this, 5));
        }
    }

    public static void LIZIZ(InterfaceC20446414sl interfaceC20446414sl) {
        if (interfaceC20446414sl != null && interfaceC20446414sl.isOpen() && interfaceC20446414sl.inTransaction().booleanValue()) {
            try {
                interfaceC20446414sl.setTransactionSuccessful();
                interfaceC20446414sl.endTransaction();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "endtra4", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
    }

    public final void LIZJ(String str) {
        long jNanoTime = System.nanoTime();
        try {
            InterfaceC20446414sl interfaceC20446414slLJ = LJ();
            if (interfaceC20446414slLJ == null) {
                LJII(jNanoTime, "wcdb_exec_sql", 0, null, "db_null", null);
            } else {
                ((C20446014sh) interfaceC20446414slLJ).execSQL(str);
                LJII(jNanoTime, "wcdb_exec_sql", 1, null, null, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "exe1sql", "java/lang/Exception", ProfileManager.VERSION);
            LJII(jNanoTime, "wcdb_exec_sql", 0, e, "db_error", null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            CrashlyticsWrapper.logException(e);
            HashMap map = new HashMap();
            map.put("error", e.toString());
            map.put("error_stack", Log.getStackTraceString(e));
            C568800MCl.LJIIIZ("db_exec_failed", null, "im_event", map);
        }
    }

    public final InterfaceC1729870v0Y LJFF(String str) {
        long jNanoTime = System.nanoTime();
        try {
            InterfaceC20446414sl interfaceC20446414slLJ = LJ();
            if (interfaceC20446414slLJ == null) {
                LJII(jNanoTime, "wcdb_query", 0, null, "db_null", null);
                return null;
            }
            CursorImpl cursorImplLIZ = ((C20446014sh) interfaceC20446414slLJ).LIZ(str);
            LJII(jNanoTime, "wcdb_query", 1, null, null, null);
            return cursorImplLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "raq", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            LJII(jNanoTime, "wcdb_query", 0, e, "db_error", null);
            return null;
        }
    }

    public final long LJI(String str, ContentValues contentValues) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        long jNanoTime = System.nanoTime();
        try {
            InterfaceC20446414sl interfaceC20446414slLJ = LJ();
            if (interfaceC20446414slLJ == null) {
                LJII(jNanoTime, "wcdb_replace", 0, null, "db_null", null);
                return -1L;
            }
            try {
                try {
                    Long lLJ = ((C20446014sh) interfaceC20446414slLJ).LJ(str, contentValues);
                    if (lLJ != null) {
                        long jLongValue = lLJ.longValue();
                        if (jLongValue < 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("|");
                            sb.append(contentValues.toString());
                            LJII(jNanoTime, "wcdb_replace", 0, null, "sql_error", StringBuilderCache.release(sb));
                            return jLongValue;
                        }
                        LJII(jNanoTime, "wcdb_replace", 1, null, null, null);
                        return jLongValue;
                    }
                } catch (SQLException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "repinn", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                    IMLog2.LIZLLL(IMModuleTag.BIZ_DB, "Error replacing ", e);
                    return -1L;
                } catch (WCDBException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "repinn", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                    IMLog2.LIZLLL(IMModuleTag.BIZ_DB, "Error replacing ", e);
                    return -1L;
                }
            } catch (SQLException e3) {
                e = e3;
            } catch (WCDBException e4) {
                e = e4;
            }
            return -1L;
        } catch (Exception e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "rep", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e5);
            LJII(jNanoTime, "wcdb_replace", 0, e5, "db_error", null);
            return -1L;
        }
    }

    public final boolean LIZ(String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        long jNanoTime = System.nanoTime();
        try {
            InterfaceC20446414sl interfaceC20446414slLJ = LJ();
            if (interfaceC20446414slLJ == null) {
                LJII(jNanoTime, "wcdb_delete", 0, null, "db_null", null);
                return false;
            }
            Integer numLIZJ = ((C20446014sh) interfaceC20446414slLJ).LIZJ(str, str2, strArr);
            if (numLIZJ == null) {
                return false;
            }
            int iIntValue = numLIZJ.intValue();
            LJII(jNanoTime, "wcdb_delete", 1, null, null, null);
            if (iIntValue <= 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "del", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            LJII(jNanoTime, "wcdb_delete", 0, e, "db_error", null);
            return false;
        }
    }

    public final int LJIIJ(ContentValues contentValues, String str, String str2, String str3, String[] strArr) throws JSONException {
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        if (str3 != null && !strLIZ.equals(str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update ");
            sb.append(str);
            sb.append(" but uid not same uidNow=");
            sb.append(strLIZ);
            sb.append(" uidFrom=");
            sb.append(str3);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return -1;
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        long jNanoTime = System.nanoTime();
        try {
            InterfaceC20446414sl interfaceC20446414slLJ = LJ();
            if (interfaceC20446414slLJ == null) {
                LJII(jNanoTime, "wcdb_update", 0, null, "db_null", null);
                return -1;
            }
            Integer numLJFF = ((C20446014sh) interfaceC20446414slLJ).LJFF(str, contentValues, str2, strArr);
            if (numLJFF == null) {
                return -1;
            }
            int iIntValue = numLJFF.intValue();
            if (iIntValue < 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("|");
                sb2.append(contentValues.toString());
                LJII(jNanoTime, "wcdb_update", 0, null, "sql_error", StringBuilderCache.release(sb2));
                return iIntValue;
            }
            LJII(jNanoTime, "wcdb_update", 1, null, null, null);
            return iIntValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "u", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            LJII(jNanoTime, "wcdb_update", 0, e, "db_error", null);
            return -1;
        }
    }

    public static void LJII(long j, String str, int i, Throwable th, String str2, String str3) throws JSONException {
        if (i == 1) {
            if (ImCommonMonitorSampleRate.LIZ(0.01f, "im_dbop_cost_time_report")) {
                LJIIIIZZ(j, str, 1, null, null, null);
                return;
            }
            return;
        }
        LJIIIIZZ(j, str, 0, th, str2, str3);
        if (TextUtils.equals(str2, "sql_error")) {
            return;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        Keva keva = c1754050vdYLJ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("_");
        sb.append("con_db_sql_error_count_updated");
        String strRelease = StringBuilderCache.release(sb);
        Keva keva2 = c1754050vdYLJ.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C0FQE.LIZ());
        sb2.append("_");
        sb2.append("con_db_sql_error_count_updated");
        keva.storeLong(strRelease, keva2.getLong(StringBuilderCache.release(sb2), 0L) + 1);
    }

    public static void LJIIIIZZ(long j, String str, int i, Throwable th, String str2, String str3) throws JSONException {
        String stackTraceString;
        try {
            JSONObject jSONObject = new JSONObject();
            DBHelper dBHelper = DBHelper.LIZ;
            jSONObject.put("encrypted", String.valueOf(DBHelper.LJFF));
            jSONObject.put("dbop_type", str);
            jSONObject.put("dbop_costime", (System.nanoTime() - j) / 1000.0f);
            jSONObject.put("im_dbop_success", i);
            jSONObject.put("enable_wal", true);
            String message = "";
            if (th == null) {
                stackTraceString = "";
            } else {
                if (th.getMessage() != null) {
                    message = th.getMessage();
                }
                stackTraceString = Log.getStackTraceString(th);
                if (stackTraceString.length() > 2000) {
                    stackTraceString = stackTraceString.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                }
            }
            if (i == 0) {
                jSONObject.put(PushMessageHelper.ERROR_TYPE, str2);
                jSONObject.put("error_detail", str3);
                jSONObject.put("error_msg", message);
                jSONObject.put("error_stack", stackTraceString);
            }
            C1866710yZG.LJI("im_dbop_cost_time_report", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "rdbigsam2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            CrashlyticsWrapper.logException(e);
        }
    }
}
