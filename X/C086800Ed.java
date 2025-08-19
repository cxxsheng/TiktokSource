package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("favorite_guide_time_limit")
/* renamed from: X.00Ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C086800Ed {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("favorite_guide_time_limit", 168);
}
