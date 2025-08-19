package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.sidebar.mob.PadSideBarGameShowOrClick;

/* renamed from: X.0ULH, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PadSideBarGameShowOrClick.values().length];
        try {
            iArr[PadSideBarGameShowOrClick.MP_CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.mob.PadSideBarMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadSideBarGameShowOrClick.MP_SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pad.si.mob.PadSideBarMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
