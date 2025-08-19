package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("show_edit_birthday_verify_dialog")
/* renamed from: X.00EA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EA {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("show_edit_birthday_verify_dialog", false);
}
