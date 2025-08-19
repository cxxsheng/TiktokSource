package X;

import com.im.platform.PlatformAbility;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552950Lfe {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Map map) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", "show");
        String str10 = "";
        if (map == null || (str = (String) map.get("pic_rank")) == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("pic_rank", str);
        if (map == null || (str2 = (String) map.get("pic_key")) == null) {
            str2 = "";
        }
        c1849320y7D.LJJIFFI("pic_key", str2);
        if (map == null || (str3 = (String) map.get("enter_from")) == null) {
            str3 = "";
        }
        c1849320y7D.LJJIFFI("enter_from", str3);
        if (map == null || (str4 = (String) map.get("enter_method")) == null) {
            str4 = "";
        }
        c1849320y7D.LJJIFFI("enter_method", str4);
        if (map == null || (str5 = (String) map.get("page")) == null) {
            str5 = "";
        }
        c1849320y7D.LJJIFFI("page", str5);
        if (map == null || (str6 = (String) map.get("chat_type")) == null) {
            str6 = "";
        }
        c1849320y7D.LJJIFFI("chat_type", str6);
        if (map == null || (str7 = (String) map.get("to_user_id")) == null) {
            str7 = "";
        }
        c1849320y7D.LJJIFFI("to_user_id", str7);
        if (map == null || (str8 = (String) map.get("conversation_id")) == null) {
            str8 = "";
        }
        c1849320y7D.LJJIFFI("conversation_id", str8);
        if (map != null && (str9 = (String) map.get("relation_tag")) != null) {
            str10 = str9;
        }
        c1849320y7D.LJJIFFI("relation_tag", str10);
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("chat_background_setting", c1849320y7D.builder());
    }

    public static void LIZ(String clickAction, HashMap map) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", "click");
        c1849320y7D.LJJIFFI("click_button", clickAction);
        String str10 = "";
        if (map == null || (str = (String) map.get("enter_from")) == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("enter_from", str);
        if (map == null || (str2 = (String) map.get("enter_method")) == null) {
            str2 = "";
        }
        c1849320y7D.LJJIFFI("enter_method", str2);
        if (map == null || (str3 = (String) map.get("page")) == null) {
            str3 = "";
        }
        c1849320y7D.LJJIFFI("page", str3);
        if (map == null || (str4 = (String) map.get("chat_type")) == null) {
            str4 = "";
        }
        c1849320y7D.LJJIFFI("chat_type", str4);
        if (map == null || (str5 = (String) map.get("to_user_id")) == null) {
            str5 = "";
        }
        c1849320y7D.LJJIFFI("to_user_id", str5);
        if (map == null || (str6 = (String) map.get("conversation_id")) == null) {
            str6 = "";
        }
        c1849320y7D.LJJIFFI("conversation_id", str6);
        if (map == null || (str7 = (String) map.get("pic_rank")) == null) {
            str7 = "";
        }
        c1849320y7D.LJJIFFI("pic_rank", str7);
        if (map == null || (str8 = (String) map.get("pic_key")) == null) {
            str8 = "";
        }
        c1849320y7D.LJJIFFI("pic_key", str8);
        if (map != null && (str9 = (String) map.get("relation_tag")) != null) {
            str10 = str9;
        }
        c1849320y7D.LJJIFFI("relation_tag", str10);
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("chat_background_setting", c1849320y7D.builder());
    }
}
