package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager;

/* renamed from: X.0Z1F, reason: invalid class name */
/* loaded from: classes15.dex */
public /* synthetic */ class C0Z1F {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StackCardLayoutManager.StackDirection.values().length];
        try {
            iArr[StackCardLayoutManager.StackDirection.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.stacklist.StackCardLayoutManager$mTouchListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StackCardLayoutManager.StackDirection.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xs.stacklist.StackCardLayoutManager$mTouchListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
