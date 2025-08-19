package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import org.json.JSONObject;

/* renamed from: X.0Gir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427540Gir {
    public static void LIZ(int i, int i2, Aweme aweme) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aweme_id", aweme.getAid());
            jSONObject.put(PushMessageHelper.ERROR_TYPE, String.valueOf(i));
            jSONObject.put("ad_id", AwemeRawAdExtensions.LIZIZ(aweme).getAdId());
            jSONObject.put("status", String.valueOf(i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adx6", "mo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TerminalMonitor.monitorStatusRate("aweme_adx_video_error_log", i2, jSONObject);
    }
}
