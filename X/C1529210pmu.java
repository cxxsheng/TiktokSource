package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.interaction.predefine.security.PredefineFileValidate;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pmu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1529210pmu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PredefineFileValidate.TypeEnum.values().length];
        try {
            iArr[PredefineFileValidate.TypeEnum.MD5.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.int1.pre4.sec.PredefineFileValidate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PredefineFileValidate.TypeEnum.SHA256.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.int1.pre4.sec.PredefineFileValidate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PredefineFileValidate.TypeEnum.SIZE_SHA256.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.bul.int1.pre4.sec.PredefineFileValidate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
