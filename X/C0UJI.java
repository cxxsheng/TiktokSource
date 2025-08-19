package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.publish.JumpType;

/* renamed from: X.0UJI, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JumpType.values().length];
        LIZ = iArr;
        try {
            iArr[JumpType.LOCAL_VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.par3.PublishVideoJumpActivity$16", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[JumpType.REVIEW_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ext.par3.PublishVideoJumpActivity$16", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
