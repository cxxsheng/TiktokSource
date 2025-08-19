package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import org.json.JSONObject;

/* renamed from: X.0733, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0733 {
    public static final /* synthetic */ int LIZ = 0;

    public static VideoModel LIZ(String str) {
        if (str != null) {
            VideoRef videoRef = new VideoRef();
            try {
                videoRef.extractFields(new JSONObject(str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv4.uti.vsv2", "gvimod", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            VideoModel videoModel = new VideoModel();
            videoModel.setVideoRef(videoRef);
            return videoModel;
        }
        return null;
    }
}
