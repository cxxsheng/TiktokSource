package X;

import Y.AObjectS748S0100000_36;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0yXT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865600yXT {
    public static void LIZJ(String str) {
        String str2;
        HashMap map = new HashMap();
        map.put("enter_method", str);
        if (C1754270vdu.LJI().isSupportImEnterpriseMode()) {
            if (C1754270vdu.LJI().LJIIIIZZ()) {
                str2 = "企业版";
            } else {
                str2 = "个人版本";
            }
            map.put("status_version", str2);
        }
        C1866710yZG.LJFF("create_chat_click", map);
    }

    public static void LIZLLL(String str, String str2) {
        String str3;
        HashMap map = new HashMap();
        map.put("enter_method", str);
        map.put("enter_from", str2);
        if (C1754270vdu.LJI().isSupportImEnterpriseMode()) {
            if (C1754270vdu.LJI().LJIIIIZZ()) {
                str3 = "企业版";
            } else {
                str3 = "个人版本";
            }
            map.put("status_version", str3);
        }
        C1866710yZG.LJFF("create_chat_click", map);
    }

    public static void LIZIZ(String str, String str2, boolean z) {
        String str3;
        HashMap map = new HashMap();
        PlatformAbility.LIZIZ.getSocialNotice().LIZLLL();
        map.put("enter_from", str);
        map.put("other_shape", str2);
        if (C1754270vdu.LJI().isSupportImEnterpriseMode()) {
            if (C1754270vdu.LJI().LJIIIIZZ()) {
                str3 = "企业版";
            } else {
                str3 = "个人版本";
            }
            map.put("status_version", str3);
        }
        if (z) {
            map.put("from_homepage_familiar", ProfileManager.VERSION);
        }
        C1866710yZG.LJFF("click_corner_plus_icon", map);
    }

    public static void LIZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject, JSONObject jSONObject2, User user, String str8, JSONObject jSONObject3) {
        String str9;
        String str10;
        String str11;
        List<Long> roleIds;
        int i = 1;
        if (user != null && (roleIds = user.getRoleIds()) != null && roleIds.contains(32L)) {
            str9 = "ai_role";
        } else {
            str9 = "private";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("author_id", str);
        c1849320y7D.LJJIFFI("relation_tag", str2);
        c1849320y7D.LJJIFFI("enter_from", str8);
        c1849320y7D.LJJIFFI("enter_type", "normal_way");
        c1849320y7D.LJJIFFI("group_id", str3);
        c1849320y7D.LJJIFFI("from_group_id", str3);
        c1849320y7D.LJJIFFI("previous_page", str4);
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(str5);
        c1849320y7D.LJJIFFI("log_pb", GsonProtectorUtils.toJson(new Gson(), logPbBean));
        c1849320y7D.LJJIFFI("to_user_id", str);
        c1849320y7D.LJJIFFI("chat_type", str9);
        c1849320y7D.LJJIFFI("extra_ad_type", str7);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getTeen().isChildrenMode() || platformAbility.getSecurityCompliance().isTeenModeON()) {
            i = 2;
        }
        c1849320y7D.LJIL(i, "is_child_mode");
        c1849320y7D.LJJIFFI("enter_method", str6);
        c1849320y7D.LJJIFFI("request_id", str5);
        c1849320y7D.LJJIFFI("action_type", "click");
        c1849320y7D.LJJIFFI("enter_from_merge", "others_homepage");
        platformAbility.getEnterprise().LJJII();
        c1849320y7D.LJJIFFI("role_id", platformAbility.getEnterprise().LIZJ(user));
        platformAbility.getEnterprise().LJIIZILJ();
        String str12 = "0";
        if (!platformAbility.getEnterprise().isEnterpriseVerified(user)) {
            str10 = "0";
        } else {
            str10 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_enterprise", str10);
        platformAbility.getEnterprise().LJIILJJIL();
        if (platformAbility.getEnterprise().LIZ(user, "Employee")) {
            str12 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_employee", str12);
        platformAbility.getEnterprise().LJJIIZ();
        if (str3 != null) {
            str11 = "live";
        } else {
            str11 = UGCMonitor.TYPE_VIDEO;
        }
        c1849320y7D.LJJIFFI("scene_channel", str11);
        c1849320y7D.LJIL(C1865620yXV.LIZ(), "privacy_security_seq");
        c1849320y7D.LJIL(C1754270vdu.LIZIZ().LJJLIIIJL(), "room_id");
        c1849320y7D.LJJIFFI("user_press_send_time", String.valueOf(C19912912ou.LIZ()));
        Aweme awemeById = platformAbility.getAweme().getAwemeById(str3);
        if (awemeById != null) {
            platformAbility.getClueAd().LIZ(c1849320y7D, awemeById);
        }
        if (jSONObject3 != null && jSONObject3.length() > 0) {
            try {
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    c1849320y7D.LJJIFFI(next, jSONObject3.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.Logger", "enterChatV3", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e("ImLog", e);
            }
        }
        if (jSONObject2 != null && jSONObject2.length() > 0) {
            try {
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    c1849320y7D.LJJIFFI(next2, jSONObject2.optString(next2));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.Logger", "enterChatV3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C579310Mh4.LIZJ().getClass();
        c1849320y7D.LJJIFFI("conversation_id", IMInternalProxy.get().getConversationService().LJIJJ(str));
        if (TextUtils.equals(str8, "others_homepage")) {
            PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
            platformAbility2.getNearby().LIZIZ(platformAbility2.getAweme().getAwemeById(str3), str4, "enter_chat", new AObjectS748S0100000_36(c1849320y7D, 0));
        } else {
            PlatformAbility platformAbility3 = PlatformAbility.LIZIZ;
            platformAbility3.getNearby().LIZIZ(platformAbility3.getAweme().getAwemeById(str3), str8, "enter_chat", new AObjectS748S0100000_36(c1849320y7D, 1));
        }
        PlatformAbility.LIZIZ.getProfile().LJJJIL(c1849320y7D.builder(), jSONObject);
    }
}
