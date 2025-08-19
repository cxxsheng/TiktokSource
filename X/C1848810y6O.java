package X;

import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y6O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848810y6O {
    public static final void LIZ(String str, String str2) {
        HashMap map = new HashMap();
        map.put("params_for_activity", "2025mango");
        map.put("chat_game_type", "new_year_call");
        map.put("from_prop_id", str);
        map.put("shoot_enter_method", str2);
        C1866710yZG.LJFF("im_shoot", map);
    }

    public static final void LIZIZ(String eventName, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        map.put("prop_name", str5);
        map.put("prop_id", str4);
        map.put("is_im_co_shoot", str6);
        map.put("enter_from", str);
        if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
            map.put("enter_method", str2);
        }
        map.put("chat_type", str3);
        map.put("conversation_id", str7);
        map.put("to_user_id", str8);
        map.put("group_category", str9);
        map.put("group_user_cnt", str10);
        if (IMExtensionsKt.isNonNullOrEmpty(str11)) {
            map.put("tab_name", str11);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str12)) {
            map.put("recent_played_friends_cnt", str12);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str13)) {
            map.put("show_rank", str13);
        }
        C1866710yZG.LJFF(eventName, map);
    }
}
