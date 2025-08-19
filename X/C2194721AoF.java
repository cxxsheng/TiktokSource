package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.publish.PublishLunaMusicAnchorSelectFragment;

/* renamed from: X.1AoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2194721AoF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublishLunaMusicAnchorSelectFragment.Companion.PageStatus.values().length];
        try {
            iArr[PublishLunaMusicAnchorSelectFragment.Companion.PageStatus.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pu.PublishLunaMusicAnchorSelectFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishLunaMusicAnchorSelectFragment.Companion.PageStatus.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pu.PublishLunaMusicAnchorSelectFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishLunaMusicAnchorSelectFragment.Companion.PageStatus.SEARCH_EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.pu.PublishLunaMusicAnchorSelectFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishLunaMusicAnchorSelectFragment.Companion.PageStatus.RECOMMAND_EMPTY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ds.pu.PublishLunaMusicAnchorSelectFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishLunaMusicAnchorSelectFragment.Companion.PageStatus.RECOMMAND.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ds.pu.PublishLunaMusicAnchorSelectFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishLunaMusicAnchorSelectFragment.Companion.PageStatus.SEARCH.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ds.pu.PublishLunaMusicAnchorSelectFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
