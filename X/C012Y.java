package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fav_tab_load_more_fix")
/* renamed from: X.012Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C012Y {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("fav_tab_load_more_fix", true);
}
