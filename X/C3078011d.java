package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("familiar_tab_aweme_null_illegal_serialized_name_settings")
/* renamed from: X.011d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3078011d {

    @Group(isDefault = true, value = "默认值")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        String[] strArr = {"aweme_id"};
        LIZ = strArr;
        try {
            String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("familiar_tab_aweme_null_illegal_serialized_name_settings", String[].class, strArr);
            if (strArr2 != null) {
                strArr = strArr2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.exp1.FTAwemeIllegalNullSerializedNameSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            strArr = LIZ;
        }
        LIZIZ = strArr;
    }
}
