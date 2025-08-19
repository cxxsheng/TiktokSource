package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONObject;

/* renamed from: X.0Ash, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280760Ash {
    public static void LIZ(int i, boolean z) {
        int i2;
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("success", i2);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, i);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("tt_porn_classify_init", jSONObject, "com.ss.android.ugc.aweme.bullet.safely.PornClassifyReporter", "com.ss.android.ugc.aweme.bullet.safely.PornClassifyReporter", "reportInit", "(ZI)V", ProfileManager.VERSION);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.por4", "rin", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
