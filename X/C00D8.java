package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("notice_list_bubble_unread_count")
/* renamed from: X.00D8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00D8 {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("notice_list_bubble_unread_count", 5);
}
