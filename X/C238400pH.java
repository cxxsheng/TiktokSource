package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("commerce_log_track_label")
/* renamed from: X.00pH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C238400pH {

    @Group(isDefault = true)
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        String[] strArr = new String[0];
        LIZ = strArr;
        try {
            String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("commerce_log_track_label", String[].class, strArr);
            if (strArr2 != null) {
                strArr = strArr2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.CommerceLogTrackLabelSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            strArr = LIZ;
        }
        LIZIZ = strArr;
    }
}
