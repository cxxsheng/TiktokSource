package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fix_comment_keyboard_mob_setting")
/* renamed from: X.00Cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C081600Cd {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("fix_comment_keyboard_mob_setting", true);
}
