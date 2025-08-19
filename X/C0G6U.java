package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;

/* renamed from: X.0G6U, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0G6U {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FlsFragmentTab.values().length];
        try {
            iArr[FlsFragmentTab.SearchLive.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.scr1.mo.FlsSearchVideoModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FlsFragmentTab.SearchVideo.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fee4.scr1.mo.FlsSearchVideoModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
