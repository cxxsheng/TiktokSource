package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabBarSkinPaddingDeviceTypeExp;

/* renamed from: X.0jon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1299740jon {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HpTabBarSkinPaddingDeviceTypeExp.PaddingDeviceType.values().length];
        try {
            iArr[HpTabBarSkinPaddingDeviceTypeExp.PaddingDeviceType.PAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ex.HpTabBarSkinPaddingDeviceTypeExp$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HpTabBarSkinPaddingDeviceTypeExp.PaddingDeviceType.FOLD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.ex.HpTabBarSkinPaddingDeviceTypeExp$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HpTabBarSkinPaddingDeviceTypeExp.PaddingDeviceType.PAD_AND_FOLD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ho.ex.HpTabBarSkinPaddingDeviceTypeExp$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
