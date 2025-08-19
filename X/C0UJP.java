package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.pendant_base.view.video.AnimationType;

/* renamed from: X.0UJP, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnimationType.values().length];
        try {
            iArr[AnimationType.OPEN_RED_PACKET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.blo.RedPacketBlock$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AnimationType.PROGRESS_ANIMATION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pen.v.blo.RedPacketBlock$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
