package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;

/* renamed from: X.10q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C19410210q1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IProfileCardEntryView.CardAppearance.CardShowingPage.values().length];
        try {
            iArr[IProfileCardEntryView.CardAppearance.CardShowingPage.CARD_ENTRY_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.CardEntryManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
