package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;

/* renamed from: X.10px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C19409810px {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IProfileCardEntryView.CardAppearance.CurrentPage.values().length];
        try {
            iArr[IProfileCardEntryView.CardAppearance.CurrentPage.MY_PROFILE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.CardEntriesMob$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IProfileCardEntryView.CardAppearance.CurrentPage.USER_PROFILE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.uti.CardEntriesMob$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IProfileCardEntryView.CardAppearance.CurrentPage.ALL_FUNCTION.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.uti.CardEntriesMob$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IProfileCardEntryView.CardAppearance.CurrentPage.ALL_SERVICE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pr.uti.CardEntriesMob$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
