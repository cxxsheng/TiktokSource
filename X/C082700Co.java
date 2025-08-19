package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("comment_post_mgr_text_setting")
/* renamed from: X.00Co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C082700Co {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("comment_post_mgr_text_setting", true);
}
