package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel;

/* renamed from: X.10MY, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10MY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PrivateTabViewModel.EntranceStatus.values().length];
        try {
            iArr[PrivateTabViewModel.EntranceStatus.RETRY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.com3.my.PostTabCombineMixListMyComponent$init$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivateTabViewModel.EntranceStatus.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab2.pos.com3.my.PostTabCombineMixListMyComponent$init$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
