package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.publish.PublishLunaMusicAnchorSelectFragment;

/* renamed from: X.1AoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2194741AoH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublishLunaMusicAnchorSelectFragment.Companion.LoadMoreStatus.values().length];
        try {
            iArr[PublishLunaMusicAnchorSelectFragment.Companion.LoadMoreStatus.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pu.PublishLunaMusicAnchorSelectFragment$observeLiveData$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishLunaMusicAnchorSelectFragment.Companion.LoadMoreStatus.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pu.PublishLunaMusicAnchorSelectFragment$observeLiveData$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
