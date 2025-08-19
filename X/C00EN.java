package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("format_enable_create_fanscount")
/* renamed from: X.00EN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EN {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("format_enable_create_fanscount", 500000);
}
