package X;

import com.bytedance.android.live.revlink.impl.multianchor.ui.TeamPkMatchView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.175D, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C175D {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TeamPkMatchView.Gender.values().length];
        try {
            iArr[TeamPkMatchView.Gender.MALE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.ui.TeamPkItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TeamPkMatchView.Gender.FEMALE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.mul1.ui.TeamPkItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
