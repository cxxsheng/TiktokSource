package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.core.rtc.PublicStreamType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P2T, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P2T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublicStreamType.values().length];
        try {
            iArr[PublicStreamType.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.rt.PublicStreamManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublicStreamType.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.im.co.rt.PublicStreamManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublicStreamType.VIDEO_AUDIO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.l.liv92.km.im.co.rt.PublicStreamManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
