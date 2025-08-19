package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("f2f_group_use_cache_im")
/* renamed from: X.00F6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00F6 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("f2f_group_use_cache_im", false);
}
