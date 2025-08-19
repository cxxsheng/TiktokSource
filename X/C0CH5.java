package X;

import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CH5, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CH5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UserType.values().length];
        try {
            iArr[UserType.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.pub.VideoShareAppLogger$sendVideoCommentClick$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UserType.ANCHOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.pub.VideoShareAppLogger$sendVideoCommentClick$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UserType.AUDIENCE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.pub.VideoShareAppLogger$sendVideoCommentClick$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UserType.GUEST.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.ch.pub.VideoShareAppLogger$sendVideoCommentClick$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
