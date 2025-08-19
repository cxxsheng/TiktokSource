package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0avB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957740avB {
    @JvmStatic
    public static boolean LIZ(UserProfileEvent userProfileEvent) {
        String str;
        if (userProfileEvent != null) {
            str = userProfileEvent.mSource;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "50") && new SettingKey<Boolean>() { // from class: X.07zT
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }
}
