package X;

import com.bytedance.android.shopping.store.mall.follows.ThemeStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04FP, reason: invalid class name */
/* loaded from: classes12.dex */
public /* synthetic */ class C04FP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ThemeStatus.values().length];
        try {
            iArr[ThemeStatus.COMMON_LIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.ma.fol2.FollowStoreLoadingView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ThemeStatus.BIG_SALE_LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.ma.fol2.FollowStoreLoadingView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ThemeStatus.COMMON_DARK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.sto.ma.fol2.FollowStoreLoadingView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ThemeStatus.BIG_SALE_DARK.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.sh.sto.ma.fol2.FollowStoreLoadingView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
