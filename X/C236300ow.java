package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("upload_contacts_sword_encrypt_switch")
/* renamed from: X.00ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C236300ow {
    public static final int LIZ;

    static {
        int intValue = 1;
        try {
            intValue = SettingsManager.getInstance().getIntValue("upload_contacts_sword_encrypt_switch", 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con21.ex.ContactUploadSwordEncryptSetting", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
