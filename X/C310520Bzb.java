package X;

import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Bzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C310520Bzb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILinkmicAudienceSetting.LinkmicSettingStatus.values().length];
        try {
            iArr[ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.w.w.LinkDistributeSettingDialog$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.w.w.LinkDistributeSettingDialog$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.w.w.LinkDistributeSettingDialog$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
