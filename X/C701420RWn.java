package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("dylite_red_packet_shoot_ways")
/* renamed from: X.0RWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701420RWn {
    public static final String[] LIZ;

    static {
        String[] strArr = {"task_page", "ug_millionaire_weekends_challenge", "ug_millionaire_weekends", "ug_millionaire_weekends_videocut", "yd_redpack", "video_redpacket", "video_play_redpacket"};
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("dylite_red_packet_shoot_ways", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZ = strArr;
    }
}
