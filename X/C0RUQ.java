package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RUQ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RUQ {
    public static String LIZ(Effect bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        String sdkExtra = bean.getSdkExtra();
        if (sdkExtra != null) {
            try {
                return new JSONObject(sdkExtra).optJSONObject("vl").optString("imgK");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.bac9.bac16", "paimgk", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
