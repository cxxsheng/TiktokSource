package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_mob_auto_enable")
/* renamed from: X.00lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C216000lf {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_mob_auto_enable", true);
}
