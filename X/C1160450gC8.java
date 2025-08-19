package X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160450gC8 implements InterfaceC1160840gCl {
    public static final Uri LIZLLL = Uri.parse("content://com.miui.providers.steps/item");
    public static final String[] LJ = {"_id", "_begin_time", "_end_time", "_steps"};
    public boolean LIZ;
    public String LIZIZ = "failed";
    public Context LIZJ;

    @Override // X.InterfaceC1160840gCl
    public final int LIZJ() {
        return 0;
    }

    @Override // X.InterfaceC1160840gCl
    public final boolean isSupport() {
        C1160440gC7.LIZIZ(this.LIZIZ, this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is support:");
        sb.append(this.LIZ);
        sb.append(",reason:");
        sb.append(this.LIZIZ);
        C1160470gCA.LIZ("XiaomiPedometer", StringBuilderCache.release(sb));
        return this.LIZ;
    }

    @Override // X.InterfaceC1160840gCl
    public final int LIZ() throws JSONException {
        int i = -1;
        if (!this.LIZ) {
            return -1;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 0;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZJ.getContentResolver(), LIZLLL, LJ, "_end_time >= ? and _end_time <= ?", new String[]{String.valueOf(calendar.getTimeInMillis()), String.valueOf(System.currentTimeMillis())}, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.stepcounter.im.man.XiaomiPedometer", "getTodaySteps", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.stepcounter.im.man.XiaomiPedometer", "getTodaySteps", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
                C1160470gCA.LIZ("XiaomiPedometer", th.getMessage());
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
            } catch (Throwable th2) {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    try {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        throw th2;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.stepcounter.im.man.XiaomiPedometer", "getTodaySteps", "java/lang/Exception", ProfileManager.VERSION);
                        throw th2;
                    }
                }
                throw th2;
            }
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            return -1;
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
            i2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(3);
            while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                i2 += cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(3);
            }
        }
        i = i2;
        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("today_step", i);
            jSONObject.put("support_type", "xiaomi");
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ug.sd.stepcounter.im.mo.PedometerEvent", "sendGetXiaomiTodayStepEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        C1160500gCD.LIZ.onAppLogEvent("ug_sdk_pedometer_get_today_step_event", jSONObject);
        return i;
    }
}
