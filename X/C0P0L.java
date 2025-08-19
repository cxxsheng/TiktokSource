package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.video.VideoDataType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P0L, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P0L {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoDataType.values().length];
        try {
            iArr[VideoDataType.Texture.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.vi.pip1.pu.output.VideoPublishPushNode$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoDataType.I420.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.im.co.vi.pip1.pu.output.VideoPublishPushNode$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoDataType.Nv12.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.l.liv92.km.im.co.vi.pip1.pu.output.VideoPublishPushNode$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
