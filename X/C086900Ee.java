package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fix_publish_sticker_icon_showing")
/* renamed from: X.00Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C086900Ee {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("fix_publish_sticker_icon_showing", true);
}
