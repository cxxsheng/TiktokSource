package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONObject;

/* renamed from: X.0Iaw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473590Iaw {
    public static String LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 86400000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(jCurrentTimeMillis);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("today_");
        sb.append("video_2_incentive_card");
        String strLIZLLL = C483820IrR.LIZLLL(StringBuilderCache.release(sb), "");
        if (!TextUtils.isEmpty(strLIZLLL)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strLIZLLL).optJSONObject(LIZIZ());
                if (jSONObjectOptJSONObject == null) {
                    return "0";
                }
                return jSONObjectOptJSONObject.optString(str, "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.tod", "gtodspd", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.d("TodayProcessSpData", e.getMessage());
            }
        }
        return "0";
    }

    public static void LIZJ(String str, String str2) {
        JSONObject jSONObject;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("today_");
            sb.append("video_2_incentive_card");
            String strLIZLLL = C483820IrR.LIZLLL(StringBuilderCache.release(sb), "");
            if (!TextUtils.isEmpty(strLIZLLL) && (jSONObject = new JSONObject(strLIZLLL).optJSONObject(LIZIZ())) != null) {
                jSONObject.putOpt(str, str2);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.putOpt(str, str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt(LIZIZ(), jSONObject);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("today_");
            sb2.append("video_2_incentive_card");
            BdpPool.execute(BdpTask.TaskType.IO, new RunnableC473620Iaz(StringBuilderCache.release(sb2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.tod", "satodspd", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("TodayProcessSpData", e);
        }
    }
}
