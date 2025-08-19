package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396670FaA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, int i, Integer num, int i2, Map map) {
        int iCoerceAtLeast;
        if (num != null) {
            iCoerceAtLeast = num.intValue();
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, i2 - i);
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        String strValueOf = String.valueOf(iCoerceAtLeast);
        String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
        Object obj = map.get("enter_method");
        String str2 = (String) map.get("enter_from");
        HashMap map2 = new HashMap();
        map2.put("enter_method", obj);
        if (TextUtils.isEmpty(str2)) {
            map2.put("enter_from", "chat_setting");
        } else {
            map2.put("enter_from", str2);
        }
        map2.put("is_host", ProfileManager.VERSION);
        map2.put("add_cnt", strValueOf);
        map2.put("conversation_id", str);
        map2.put("group_create_type", C1838840xqJ.LIZIZ.LIZJ().LIZJ(str));
        map2.put("group_type", strLJJJLZIJ);
        map2.put("previous_page", "");
        C1866710yZG.LJFF("group_add_complete_click", map2);
    }

    public static void LIZ(String str, List list, int i, int i2, int i3, Map map) {
        if (str != null && str.length() != 0 && !list.isEmpty()) {
            if (i2 == 0) {
                LIZIZ(str, list.size(), null, i3, map);
            } else {
                LIZIZ(str, list.size(), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(0, (i3 - i2) - list.size())), i3, map);
            }
            C579050Mge.LIZ.getClass();
            C579050Mge.LIZJ(str, list, false, 0, null, null);
            DuxToast.showText(C1740710vI2.LIZJ(), i);
        }
    }
}
