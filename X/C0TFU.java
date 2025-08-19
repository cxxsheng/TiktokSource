package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.AdvanceSettingType;

/* renamed from: X.0TFU, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0TFU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AdvanceSettingType.values().length];
        try {
            iArr[AdvanceSettingType.SECRET_PUBLISH_GUIDE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.PrivacyPermissionAlertDialog$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdvanceSettingType.SECRET_ENTER_GUIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pri.PrivacyPermissionAlertDialog$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdvanceSettingType.DAILY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pri.PrivacyPermissionAlertDialog$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdvanceSettingType.DOWNLOAD.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pri.PrivacyPermissionAlertDialog$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdvanceSettingType.DUET.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pri.PrivacyPermissionAlertDialog$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
