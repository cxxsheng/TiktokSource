package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("friends_list_fix_remove_last_cf")
/* renamed from: X.00Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C084000Db {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("friends_list_fix_remove_last_cf", true);
}
