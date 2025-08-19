package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_feed_enter_group_entrance_block_list")
/* renamed from: X.01Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C349401Hd {
    public static final String[] LIZ;

    static {
        String[] strArr = {"personal_homepage", "message", "close_friends_moment"};
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("im_feed_enter_group_entrance_block_list", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZ = strArr;
    }
}
