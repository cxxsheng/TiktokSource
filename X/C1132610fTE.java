package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.pendant.feed_vv_style.FeedVVType;

/* renamed from: X.0fTE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1132610fTE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedVVType.values().length];
        try {
            iArr[FeedVVType.PLAYLET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pip1.vi.VideoAwardPipeline$doRealStartAward$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedVVType.LIFE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pen.pip1.vi.VideoAwardPipeline$doRealStartAward$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
