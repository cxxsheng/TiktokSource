package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("is_enable_collection_visibility_monitor")
/* renamed from: X.00Cm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C082500Cm {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("is_enable_collection_visibility_monitor", true);
}
