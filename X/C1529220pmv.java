package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.interaction.game.ext.goldenFinger.predefine.security.GoldenFingerFileValidate;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pmv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1529220pmv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GoldenFingerFileValidate.TypeEnum.values().length];
        try {
            iArr[GoldenFingerFileValidate.TypeEnum.MD5.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.int1.gam.ext2.gol.pre4.sec.GoldenFingerFileValidate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GoldenFingerFileValidate.TypeEnum.SHA256.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.int1.gam.ext2.gol.pre4.sec.GoldenFingerFileValidate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GoldenFingerFileValidate.TypeEnum.SIZE_SHA256.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.int1.gam.ext2.gol.pre4.sec.GoldenFingerFileValidate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
