package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("playlet_history_record_config")
/* renamed from: X.0mNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1398200mNb {

    @Group(isDefault = true)
    public static final C1398210mNc LIZ = new C1398210mNc();

    @JvmStatic
    public static final C1398210mNc LIZ() {
        C1398210mNc c1398210mNc = (C1398210mNc) SettingsManager.getInstance().getValueSafely("playlet_history_record_config", C1398210mNc.class, LIZ);
        if (c1398210mNc == null) {
            return new C1398210mNc();
        }
        return c1398210mNc;
    }
}
