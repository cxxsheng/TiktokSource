package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.helper.LayoutState;

/* renamed from: X.0UNW, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UNW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LayoutState.values().length];
        try {
            iArr[LayoutState.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uns.h.RemindNotSlideUpLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LayoutState.FADE_IN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.mai1.uns.h.RemindNotSlideUpLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
