package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("use_basic_user_remark_name")
/* renamed from: X.00EX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EX {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("use_basic_user_remark_name", true);
}
