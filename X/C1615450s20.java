package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0s20, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1615450s20 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IBaseUser.Status.values().length];
        try {
            iArr[IBaseUser.Status.Login.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.LiveInteractiveHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IBaseUser.Status.Logout.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.int5.LiveInteractiveHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IBaseUser.Status.Update.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.int.int5.LiveInteractiveHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
