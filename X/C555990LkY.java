package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatarQueueShape;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0LkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C555990LkY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DuxAvatarQueueShape.values().length];
        try {
            iArr[DuxAvatarQueueShape.Group.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.ava.DuxAvatarQueueViewV2WithClip$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxAvatarQueueShape.Queue.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.ava.DuxAvatarQueueViewV2WithClip$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
