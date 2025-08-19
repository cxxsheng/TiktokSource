package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kOI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321750kOI {
    public static void LIZ(int i, int i2, String str) throws JSONException {
        String str2;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("notice_group", i);
            if (i2 == 0) {
                str2 = "server_empty";
            } else {
                str2 = "client_filter_empty";
            }
            jSONObject.put("type", str2);
            jSONObject.put(PlatformAbility.LIZIZ.getLegacy().LJJJJJ(), i2);
            jSONObject.put("request_id", str);
            CrashlyticsWrapper.log(3, "NoticeMonitor", O.C("notice_list_abnormal_monitor, ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            ApmAgent.monitorEvent("notice_list_abnormal_monitor", null, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.api.ut.not47", "monotliemp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
