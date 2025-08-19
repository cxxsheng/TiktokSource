package X;

import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CLO, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CLO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILinkMediaManager.StreamType.values().length];
        try {
            iArr[ILinkMediaManager.StreamType.AUDIO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv92.mul3.med.LinkMediaManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILinkMediaManager.StreamType.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv92.mul3.med.LinkMediaManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILinkMediaManager.StreamType.AUDIO_VIDEO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv92.mul3.med.LinkMediaManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
