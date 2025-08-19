package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;

/* renamed from: X.0WJW, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0WJW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CaptionDismissReason.values().length];
        try {
            iArr[CaptionDismissReason.CLICK_CAPTION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.mai4.ho.SearchEntrance$showCaptionByHomePageAbility$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CaptionDismissReason.CLICK_CLOSE_ICON.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ent.mai4.ho.SearchEntrance$showCaptionByHomePageAbility$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CaptionDismissReason.AUTO_DISMISS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ent.mai4.ho.SearchEntrance$showCaptionByHomePageAbility$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
