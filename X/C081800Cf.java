package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fix_comment_page_manager_setting")
/* renamed from: X.00Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C081800Cf {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("fix_comment_page_manager_setting", true);
}
