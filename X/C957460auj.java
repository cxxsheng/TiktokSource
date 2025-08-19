package X;

import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0auj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C957460auj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProfileMode.values().length];
        try {
            iArr[ProfileMode.USER_BEFORE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.seeselftransition.NewProfileSeeSelfTransitionDialogLauncher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileMode.USER_CURRENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.seeselftransition.NewProfileSeeSelfTransitionDialogLauncher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
