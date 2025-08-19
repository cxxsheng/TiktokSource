package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("f2f_group_use_cache")
/* renamed from: X.00DH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DH {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("f2f_group_use_cache", false);
}
