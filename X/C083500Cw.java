package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_visible_remove_items")
/* renamed from: X.00Cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C083500Cw {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_visible_remove_items", true);
}
