package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;

/* renamed from: X.16L1, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C16L1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AwemeListFragment.AwemeListCategory.values().length];
        LIZ = iArr;
        try {
            iArr[AwemeListFragment.AwemeListCategory.Collection.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.mo.AwemeModel$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AwemeListFragment.AwemeListCategory.PublishOther.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab.mo.AwemeModel$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AwemeListFragment.AwemeListCategory.PublishMine.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.tab.mo.AwemeModel$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
