package X;

import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0C2C, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0C2C {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KtvSingMode.values().length];
        try {
            iArr[KtvSingMode.AUDIO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.switchmode.KTVSingModeSettingDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KtvSingMode.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ktv.ktv1.switchmode.KTVSingModeSettingDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KtvSingMode.DIGIT_AVATAR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ktv.ktv1.switchmode.KTVSingModeSettingDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
