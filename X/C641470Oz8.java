package X;

import com.bytedance.android.livelinksdk.Client;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Oz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C641470Oz8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Client.RTCWaterMarkRegion.TranscoderImageRenderMode.values().length];
        LIZ = iArr;
        try {
            iArr[Client.RTCWaterMarkRegion.TranscoderImageRenderMode.RENDER_HIDDEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.mix5.StreamMixManager$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Client.RTCWaterMarkRegion.TranscoderImageRenderMode.RENDER_FIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.liv6.mix5.StreamMixManager$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Client.RTCWaterMarkRegion.TranscoderImageRenderMode.RENDER_ADAPTIVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.liv6.mix5.StreamMixManager$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
