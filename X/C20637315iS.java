package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarType;

/* renamed from: X.15iS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20637315iS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FamiliarTitleBarType.values().length];
        try {
            iArr[FamiliarTitleBarType.STORY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.tit.FamiliarTabTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FamiliarTitleBarType.IM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.inn4.tit.FamiliarTabTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FamiliarTitleBarType.MULTI_TAB.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fa.inn4.tit.FamiliarTabTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FamiliarTitleBarType.DEFAULT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fa.inn4.tit.FamiliarTabTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
