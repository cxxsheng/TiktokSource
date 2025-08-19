package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867610yai {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJFF(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return "null";
        }
        return str;
    }

    public static String LJII(String str) {
        if (str == null) {
            return "";
        }
        try {
            String scheme = Uri.parse(str).getScheme();
            if (scheme == null) {
                return "error";
            }
            return scheme;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.api.ses.gen42", "gscsaf1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static void LJIIJ(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", "long_press");
        c1849320y7D.LJJIFFI("chat_type", "inner_message");
        c1849320y7D.LJJIFFI("conversation_id", "");
        if (str == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("account_type", str);
        C1866710yZG.LJFF("chat_fold_click", c1849320y7D.builder());
    }

    public static String LJI(BaseNotice notice) {
        C15A3 c15a3LIZIZ;
        C15A3 c15a3LIZIZ2;
        C15A3 c15a3LIZJ;
        Intrinsics.checkNotNullParameter(notice, "notice");
        C205137158q generalNoticeStruct = notice.getGeneralNoticeStruct();
        if (generalNoticeStruct == null) {
            return "";
        }
        C15A7 c15a7LJIIJ = generalNoticeStruct.LJIIJ();
        if (c15a7LJIIJ != null && (c15a3LIZJ = c15a7LJIIJ.LIZJ()) != null && c15a3LIZJ.LJ()) {
            return "已拒收";
        }
        C15A7 c15a7LJIIJ2 = generalNoticeStruct.LJIIJ();
        if (c15a7LJIIJ2 != null && (c15a3LIZIZ2 = c15a7LJIIJ2.LIZIZ()) != null && c15a3LIZIZ2.LJ()) {
            return "已拒收";
        }
        C15A7 c15a7LJIIJ3 = generalNoticeStruct.LJIIJ();
        if (c15a7LJIIJ3 != null && (c15a3LIZIZ = c15a7LJIIJ3.LIZIZ()) != null && c15a3LIZIZ.LIZIZ()) {
            return "免打扰";
        }
        return "ect";
    }

    public static void LJIIL(String str, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(commonParams);
        mutableMap.put("click_position", str);
        C1866710yZG.LJFF("mp_click_official_business_message_panel", mutableMap);
    }

    public static void LJIILIIL(String str, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(commonParams);
        mutableMap.put("option", str);
        C1866710yZG.LJFF("mp_show_official_business_message_panel", mutableMap);
    }

    public static void LIZJ(String str, String str2, String str3) {
        Pair[] pairArr = new Pair[3];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("account_type", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("tab_name", str2);
        if (str3 == null) {
            str3 = "null";
        }
        pairArr[2] = TuplesKt.to("subtab_name", str3);
        C1866710yZG.LJFF("click_official_business_message_page_tab", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public static void LJIIIIZZ(String enterMethod, String str, String tabName) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        c1849320y7D.LJJIFFI("chat_type", "inner_message");
        c1849320y7D.LJJIFFI("conversation_id", "");
        if (str == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("account_type", str);
        c1849320y7D.LJJIFFI("enter_from", "message");
        AhaUtil.Companion.getClass();
        if (!C536350Kty.LIZJ(tabName)) {
            c1849320y7D.LJJIFFI("tab_name", tabName);
        }
        C1866710yZG.LJFF("chat_delete_click", c1849320y7D.builder());
    }

    public static void LJIIIZ(Boolean bool, String str, String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", "long_press");
        c1849320y7D.LJJIFFI("conversation_id", "");
        c1849320y7D.LJJIFFI("chat_type", "inner_message");
        if (str == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("account_type", str);
        c1849320y7D.LJIL(Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0, "is_fold");
        AhaUtil.Companion.getClass();
        if (!C536350Kty.LIZJ(tabName)) {
            c1849320y7D.LJJIFFI("tab_name", tabName);
        }
        C1866710yZG.LJFF("chat_cell_quick_access_toolbar", c1849320y7D.builder());
    }

    public static void LJIIJJI(String str, String tabName, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", "long_press");
        c1849320y7D.LJJIFFI("enter_from", "message");
        c1849320y7D.LJJIFFI("chat_type", "inner_message");
        c1849320y7D.LJJIFFI("conversation_id", "");
        if (str == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("account_type", str);
        if (z) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        c1849320y7D.LJJIFFI("to_status", str2);
        AhaUtil.Companion.getClass();
        if (!C536350Kty.LIZJ(tabName)) {
            c1849320y7D.LJJIFFI("tab_name", tabName);
        }
        C1866710yZG.LJFF("chat_top_click", c1849320y7D.builder());
    }

    public static void LIZLLL(String str, String str2, String clickPosition, String str3, String str4) {
        String str5 = str3;
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Pair[] pairArr = new Pair[3];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("type_id", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("type_name", str2);
        pairArr[2] = TuplesKt.to("click_position", clickPosition);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (StringExtKt.isNotNullOrEmpty(str5)) {
            if (str5 == null) {
                str5 = "";
            }
            mapMutableMapOf.put("sub_type_id", StringsKt__StringsJVMKt.replace$default(str5, "notice_", "", false, 4, (Object) null));
            if (str4 == null) {
                str4 = "";
            }
            mapMutableMapOf.put("sub_type_name", str4);
        }
        C1866710yZG.LJFF("official_message_popup_click", mapMutableMapOf);
    }

    public static void LJ(String str, String str2, String str3, String str4, String toStatus) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Pair[] pairArr = new Pair[5];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("account_type", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("group_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        pairArr[2] = TuplesKt.to("type_id", str3);
        if (str4 == null) {
            str4 = "";
        }
        pairArr[3] = TuplesKt.to("type_name", str4);
        pairArr[4] = TuplesKt.to("to_status", toStatus);
        C1866710yZG.LJFF("official_message_setting_click", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(String str, int i, int i2, int i3, String cid, Function1 fillParam, Function0 highLightHint) {
        String str2;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(fillParam, "fillParam");
        Intrinsics.checkNotNullParameter(highLightHint, "highLightHint");
        Pair[] pairArr = new Pair[2];
        String str3 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("account_type", str);
        pairArr[1] = TuplesKt.to("client_order", String.valueOf(i2));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (i3 != 0) {
            if (i == 1 || (i != 2 && i == 3)) {
                str2 = "yellow_dot";
            } else {
                str2 = "number_dot";
            }
            mapMutableMapOf.put("notice_type", str2);
            if (Intrinsics.areEqual(str2, "yellow_dot") && i3 > 0) {
                mapMutableMapOf.put("show_cnt", ProfileManager.VERSION);
            } else {
                if (i3 < 0) {
                    i3 = 0;
                }
                mapMutableMapOf.put("show_cnt", String.valueOf(i3));
            }
        }
        fillParam.invoke(mapMutableMapOf);
        mapMutableMapOf.put("homepage_message_filter_type", "message");
        if (!TextUtils.isEmpty((CharSequence) highLightHint.invoke())) {
            Object objInvoke = highLightHint.invoke();
            if (objInvoke != 0) {
                str3 = objInvoke;
            }
            mapMutableMapOf.put("hint_text", str3);
        }
        IMInternalProxy.get().getB2CService().LIZIZ();
        mapMutableMapOf.put("status_version", IMInternalProxy.get().getB2CService().LJII());
        C1866710yZG.LJFF("click_official_business_message", mapMutableMapOf);
    }

    public static Map LIZIZ(String str, String messageId, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, int i, String str9, String str10, Boolean bool) {
        String str11;
        String string;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Pair[] pairArr = new Pair[16];
        String str12 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("account_type", str);
        pairArr[1] = TuplesKt.to("message_id", messageId);
        pairArr[2] = TuplesKt.to("is_new", String.valueOf(!z ? 1 : 0));
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str11 = ProfileManager.VERSION;
        } else {
            str11 = "0";
        }
        pairArr[3] = TuplesKt.to("has_red_dot", str11);
        if (str3 == null) {
            str3 = "";
        }
        pairArr[4] = TuplesKt.to("poi_template_code", str3);
        pairArr[5] = TuplesKt.to("message_extra", LJFF(str2));
        pairArr[6] = TuplesKt.to("schema", LJII(str4));
        if (str5 == null) {
            str5 = "";
        }
        pairArr[7] = TuplesKt.to("type_id", str5);
        if (str6 == null) {
            str6 = "";
        }
        pairArr[8] = TuplesKt.to("template_id", str6);
        if (str7 == null) {
            str7 = "";
        }
        pairArr[9] = TuplesKt.to("message_from", str7);
        pairArr[10] = TuplesKt.to("message_from_id", str8);
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        pairArr[11] = TuplesKt.to("index", string);
        pairArr[12] = TuplesKt.to("message_status", String.valueOf(i));
        if (str9 != null) {
            str12 = str9;
        }
        pairArr[13] = TuplesKt.to("enter_from", str12);
        pairArr[14] = TuplesKt.to("msg_temp_status", str10);
        pairArr[15] = TuplesKt.to("status_version", IMInternalProxy.get().getB2CService().LJII());
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1866710yZG.LJFF("click_official_business_message_cell", mapMutableMapOf);
        return mapMutableMapOf;
    }
}
