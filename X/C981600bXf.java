package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0bXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C981600bXf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AppBarStateChangeListener.State.values().length];
        try {
            iArr[AppBarStateChangeListener.State.EXPANDED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.com7.NearbyC2MultiTabComponent$appBarStateChangeListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AppBarStateChangeListener.State.COLLAPSED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.con.im.com7.NearbyC2MultiTabComponent$appBarStateChangeListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AppBarStateChangeListener.State.IDLE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.aw.groupon.con.im.com7.NearbyC2MultiTabComponent$appBarStateChangeListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
