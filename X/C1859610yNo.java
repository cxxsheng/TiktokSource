package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859610yNo {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(C1859600yNn params) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(params, "params");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.LJ);
        HashMap mapLIZLLL = LIZLLL(params, conversationLJII);
        LJ(mapLIZLLL, params, conversationLJII);
        if (Intrinsics.areEqual("incentive_red_packet", params.LJIILJJIL)) {
            mapLIZLLL.put("coin_guide_type", "lite_interaction");
        }
        boolean zEquals = TextUtils.equals((CharSequence) mapLIZLLL.get("notice_type"), "yellow_dot");
        String str = ProfileManager.VERSION;
        if (zEquals && !TextUtils.isEmpty((CharSequence) mapLIZLLL.get("notice_type"))) {
            mapLIZLLL.put("show_cnt", ProfileManager.VERSION);
        } else {
            mapLIZLLL.put("show_cnt", String.valueOf(params.LJFF));
        }
        if (!params.LJII) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        mapLIZLLL.put("from_stranger_box", obj);
        if (!params.LJIIIIZZ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        mapLIZLLL.put("is_fold_cell", obj2);
        if (!TextUtils.isEmpty(params.LJIIJ)) {
            String str2 = params.LJIIJ;
            if (str2 == null) {
                str2 = "";
            }
            mapLIZLLL.put("enter_method", str2);
            mapLIZLLL.put("enter_from", "message");
        }
        if (conversationLJII != null && conversationLJII.getDraftContent() != null) {
            String draftContent = conversationLJII.getDraftContent();
            Intrinsics.checkNotNullExpressionValue(draftContent, "getDraftContent(...)");
            if (draftContent.length() <= 0) {
                str = "0";
            }
            mapLIZLLL.put("has_draft", str);
        }
        C1866710yZG.LJFF("chat_cell_show", mapLIZLLL);
    }

    @JvmStatic
    public static final void LIZJ(C1859620yNp params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", params.LIZIZ);
        c1849320y7D.LJJIFFI("chat_type", params.LIZJ);
        c1849320y7D.LJJIFFI("conversation_id", params.LIZLLL);
        if (params.LJII) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1849320y7D.LJJIFFI("is_stranger", str);
        c1849320y7D.LJJIFFI("account_type", params.LJ);
        if (params.LJFF.length() > 0) {
            c1849320y7D.LJJIFFI("enter_from", params.LJFF);
        }
        if (params.LJI.length() > 0) {
            c1849320y7D.LJJIFFI("group_type", params.LJI);
        }
        if (params.LJIIIZ) {
            c1849320y7D.LJJIFFI("is_with_quit_group", ProfileManager.VERSION);
        }
        HashMap<String, String> map = params.LJIIJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                c1849320y7D.LJJIFFI(entry.getKey(), entry.getValue());
            }
        }
        C1866710yZG.LJFF(params.LIZ, c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LIZ(C1859600yNn params) {
        Object obj;
        Object obj2;
        boolean z;
        Object obj3;
        String str;
        Message lastHintMessage;
        Intrinsics.checkNotNullParameter(params, "params");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.LJ);
        HashMap mapLIZLLL = LIZLLL(params, conversationLJII);
        LJ(mapLIZLLL, params, conversationLJII);
        int i = params.LJFF;
        String str2 = ProfileManager.VERSION;
        if (i != 0 && TextUtils.equals((CharSequence) mapLIZLLL.get("notice_type"), "yellow_dot") && !TextUtils.isEmpty((CharSequence) mapLIZLLL.get("notice_type"))) {
            mapLIZLLL.put("show_cnt", ProfileManager.VERSION);
        } else {
            mapLIZLLL.put("show_cnt", String.valueOf(params.LJFF));
        }
        if (!params.LJII) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        mapLIZLLL.put("from_stranger_box", obj);
        if (!params.LJIIIIZZ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        mapLIZLLL.put("is_fold_cell", obj2);
        Map<String, String> map = params.LJIILL;
        String str3 = "";
        if (map != null && (!map.isEmpty())) {
            String str4 = map.get("message_page_from");
            if (!TextUtils.isEmpty(str4)) {
                if (str4 == null) {
                    str4 = "";
                }
                mapLIZLLL.put("message_page_from", str4);
            }
            String str5 = map.get("exchange_photo_type");
            if (!TextUtils.isEmpty(str5)) {
                if (str5 == null) {
                    str5 = "";
                }
                mapLIZLLL.put("exchange_photo_type", str5);
            }
            String str6 = map.get("high_hint_type");
            if (!TextUtils.isEmpty(str6)) {
                if (str6 == null) {
                    str6 = "";
                }
                mapLIZLLL.put("high_hint_type", str6);
            }
            String str7 = map.get("is_red_packet_show");
            if (!TextUtils.isEmpty(str7)) {
                if (str7 == null) {
                    str7 = "";
                }
                mapLIZLLL.put("is_red_packet_show", str7);
            }
            String str8 = map.get("red_packet_status");
            if (!TextUtils.isEmpty(str8)) {
                if (str8 != null) {
                    str3 = str8;
                }
                mapLIZLLL.put("red_packet_status", str3);
            }
        } else {
            String str9 = params.LJIILIIL;
            if (str9 != null && str9.length() > 0) {
                String str10 = params.LJIILIIL;
                if (str10 != null) {
                    str3 = str10;
                }
            } else {
                str3 = "click_message_tab";
            }
            mapLIZLLL.put("message_page_from", str3);
            mapLIZLLL.put("enter_from", "message");
        }
        if (conversationLJII != null) {
            if (TextUtils.isEmpty(params.LJIILLIIL) || (str = params.LJIILLIIL) == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "[语音]", false, 2, (Object) null) || (lastHintMessage = conversationLJII.getLastHintMessage()) == null || lastHintMessage.isSelf() || lastHintMessage.getLocalExt() == null || ((lastHintMessage.getMsgType() != 17 && lastHintMessage.getMsgType() != 109 && lastHintMessage.getMsgType() != 501) || Objects.equals(lastHintMessage.getLocalExt().get("isPlayed"), ProfileManager.VERSION))) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            mapLIZLLL.put("show_unread_audio_hint", obj3);
        }
        String str11 = params.LJ;
        if (str11 != null && str11.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && C1855070yGU.LIZIZ.LIZJ().LIZLLL(str11)) {
            mapLIZLLL.put("is_in_incentive_chat", ProfileManager.VERSION);
        } else {
            mapLIZLLL.put("is_in_incentive_chat", "0");
        }
        if (conversationLJII != null && conversationLJII.getDraftContent() != null) {
            String draftContent = conversationLJII.getDraftContent();
            Intrinsics.checkNotNullExpressionValue(draftContent, "getDraftContent(...)");
            if (draftContent.length() <= 0) {
                str2 = "0";
            }
            mapLIZLLL.put("has_draft", str2);
        }
        C1866710yZG.LJFF("chat_cell_click", mapLIZLLL);
    }

    public static void LJFF(String str, Map map) {
        if (str != null && str.length() > 0) {
            C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
            if (c20553215Nv.LJIIJJI().LJ(str)) {
                String strLIZLLL = c20553215Nv.LJIIJJI().LIZLLL(str);
                if (!TextUtils.isEmpty(strLIZLLL)) {
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    ((HashMap) map).put("show_lite_interaction", strLIZLLL);
                }
            }
        }
    }

    public static HashMap LIZLLL(C1859600yNn c1859600yNn, Conversation conversation) {
        String strLJJJJ;
        boolean z;
        HashMap map = new HashMap();
        Map<String, String> map2 = c1859600yNn.LJIILL;
        String str = "";
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                map.put(key, value);
            }
        }
        String str2 = c1859600yNn.LIZ;
        if (str2 == null) {
            str2 = "";
        }
        map.put("to_user_id", str2);
        int i = c1859600yNn.LIZIZ;
        if (i >= 0) {
            map.put("relation_tag", String.valueOf(i));
        }
        if (Intrinsics.areEqual("private", c1859600yNn.LIZLLL) && c1859600yNn.LIZIZ != 2) {
            String str3 = c1859600yNn.LJIIIZ;
            if (str3 == null) {
                str3 = "";
            }
            map.put("to_relation_tag", str3);
        }
        map.put("cell_order", String.valueOf(c1859600yNn.LIZJ));
        String str4 = c1859600yNn.LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        map.put("chat_type", str4);
        if (conversation == null) {
            strLJJJJ = "";
        } else {
            strLJJJJ = ConversationExtKt.LJJJJ(conversation);
        }
        map.put("group_create_type", strLJJJJ);
        if (conversation != null && ConversationExtKt.LLJJ(conversation)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map.put("group_type_new", "social_group");
        } else if (conversation != null && ConversationExtKt.LLILZ(conversation)) {
            map.put("group_type_new", "public_group");
        }
        String str5 = c1859600yNn.LJ;
        if (str5 == null) {
            str5 = "";
        }
        map.put("conversation_id", str5);
        String str6 = c1859600yNn.LJ;
        if (str6 == null) {
            str6 = "";
        }
        map.put("account_type", str6);
        String str7 = c1859600yNn.LJI;
        if (str7 != null) {
            str = str7;
        }
        map.put("cell_type", str);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.util.HashMap r9, X.C1859600yNn r10, com.bytedance.im.core.model.Conversation r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859610yNo.LJ(java.util.HashMap, X.0yNn, com.bytedance.im.core.model.Conversation):void");
    }
}
