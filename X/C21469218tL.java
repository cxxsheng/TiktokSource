package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18tL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21469218tL {
    public final IJsBridge LIZ;
    public int LIZIZ;
    public boolean LIZJ;

    public final void LIZ() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            int i = 1;
            jSONObject.putOpt("code", 1);
            jSONObject2.putOpt("status", Integer.valueOf(this.LIZIZ));
            if (this.LIZIZ == 0) {
                if (!this.LIZJ) {
                    i = 0;
                }
                jSONObject2.putOpt("ad_inspired", Integer.valueOf(i));
            } else {
                jSONObject2.putOpt("ad_inspired", 0);
            }
            jSONObject.putOpt("data", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.j.VideoInspireAdFinishedCallback", "sen", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.debug("VideoInspireAdFinishedCallback e: " + e);
        }
        this.LIZ.invokeJsCallback(jSONObject);
    }

    public C21469218tL(IJsBridge jsBridge) {
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.LIZ = jsBridge;
    }
}
