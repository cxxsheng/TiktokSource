package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;

/* renamed from: X.0mbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1406750mbO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMomentPost.SCENE.values().length];
        try {
            iArr[IMomentPost.SCENE.HIGH_RES.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.f.mo.aw.MomentImageImpByAwemeWhenDual$getContentUri$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMomentPost.SCENE.LOW_RES.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.mom1.f.mo.aw.MomentImageImpByAwemeWhenDual$getContentUri$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
