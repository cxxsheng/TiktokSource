package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.controller.VideoController;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.ttvideoengine.utils.Error;
import org.json.JSONObject;

/* renamed from: X.0lT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363140lT3 extends C469410IMe {
    public final VideoController LIZ;

    @Override // X.C469410IMe
    public final void LIZIZ() {
    }

    public C1363140lT3(VideoController videoController) {
        this.LIZ = videoController;
    }

    @Override // X.C469410IMe
    public final void LIZ(final int i, final String str) {
        GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.0lG0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strOptString;
                C1363140lT3 c1363140lT3 = this.c;
                VideoController videoController = c1363140lT3.LIZ;
                if (videoController != null) {
                    int i2 = i;
                    String str2 = str;
                    c1363140lT3.getClass();
                    try {
                        strOptString = new JSONObject(str2).optString("info");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con2.fea.ExternalSubtitlesHelper", "getSubContent", "java/lang/Exception", ProfileManager.VERSION);
                        strOptString = "";
                    }
                    videoController.handleSubInfoCallback(i2, 0, strOptString);
                }
            }
        });
    }

    @Override // X.C469410IMe
    public final void LIZJ(final Error error, final String str) {
        GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.0lT4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoController videoController = this.c.LIZ;
                if (videoController != null) {
                    videoController.handleSubPathInfo(str, error);
                }
            }
        });
    }

    @Override // X.C469410IMe
    public final void LIZLLL(final int i, final int i2) {
        GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.0lG1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoController videoController = this.c.LIZ;
                if (videoController != null) {
                    videoController.handleSubSwitchCompleted(i, i2);
                }
            }
        });
    }
}
