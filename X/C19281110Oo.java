package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;

/* renamed from: X.10Oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C19281110Oo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IProfileTabVisibleListener.VisibleChangeType.values().length];
        try {
            iArr[IProfileTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.tab.fra1.com10.pr.SocialTabProfileComponentCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IProfileTabVisibleListener.VisibleChangeType.PARENT_SWITCH_CHANGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.tab.fra1.com10.pr.SocialTabProfileComponentCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IProfileTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fa.tab.fra1.com10.pr.SocialTabProfileComponentCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
