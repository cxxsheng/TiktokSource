package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2VideoCoverPresenter;

/* renamed from: X.03nN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public /* synthetic */ class C991003nN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Story2VideoCoverPresenter.SCENE.values().length];
        try {
            iArr[Story2VideoCoverPresenter.SCENE.HIGH_RES.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.car.q.vi.Story2VideoCoverPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Story2VideoCoverPresenter.SCENE.LOW_RES.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.fri2.car.q.vi.Story2VideoCoverPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
