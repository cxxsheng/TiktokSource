package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Lt8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561310Lt8 extends C398670FdO {
    public static final C561310Lt8 LIZIZ = new C561310Lt8();

    public static void LJ(String str, boolean z) {
        String str2;
        HashMap<String, String> mapLJJJJLI = ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(str));
        if (z) {
            str2 = "success";
        } else {
            str2 = "failure";
        }
        mapLJJJJLI.put("status", str2);
        C1866710yZG.LJFF("set_group_entry_question_response", mapLJJJJLI);
    }

    public static void LIZIZ(String str, Long l, boolean z) {
        String str2;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_success", str2);
        c1849320y7D.LJI(l, "duration");
        C1866710yZG.LJFF("im_group_dynamic_config_request", c1849320y7D.builder());
    }

    public final void LIZJ(String str, String str2, String str3, String str4, String str5, Long l, Integer num, Integer num2, Map<String, String> map) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str2);
        c1849320y7D.LJJIFFI(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("conversation_id", str4);
        c1849320y7D.LJJIFFI("is_success", str5);
        c1849320y7D.LJI(num, "error_code");
        c1849320y7D.LJI(num2, "status_code");
        c1849320y7D.LJI(l, "duration");
        c1849320y7D.LIZ.appendParam(map);
        LIZ("in_group_monitor_manager_function", str4, c1849320y7D.builder());
    }
}
