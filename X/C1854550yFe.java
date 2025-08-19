package X;

import Y.AObjectS738S0100000_13;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.FollowActionType;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.LabelType;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.ImSocialSceneMobRepairV2;
import com.ss.android.ugc.aweme.im.service.model.BackFlowInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0yFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854550yFe {
    public static final Map<String, C1726210uue> LIZ = new HashMap();
    public static final HashSet<String> LIZIZ;
    public static long LIZJ;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLILZIL(com.ss.android.ugc.aweme.sharer.ui.SharePackage r42, com.ss.android.ugc.aweme.im.service.model.IMContact r43, boolean r44, boolean r45, java.lang.String r46, java.lang.String r47) {
        /*
            Method dump skipped, instructions count: 3568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1854550yFe.LLILZIL(com.ss.android.ugc.aweme.sharer.ui.SharePackage, com.ss.android.ugc.aweme.im.service.model.IMContact, boolean, boolean, java.lang.String, java.lang.String):void");
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        LIZIZ = hashSet;
        hashSet.add("duoshan_banner_show");
        hashSet.add("duoshan_banner_click");
        hashSet.add("duoshan_download_notice");
        LIZJ = -1L;
    }

    public static String LJJIIZ(String str) {
        return LJJIIZI(str).LIZ;
    }

    public static SessionInfo LJJIJ(String str) {
        return LJJIIZI(str).LIZJ;
    }

    public static void LJIJI(String str) {
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("prop_id", str);
        C1866710yZG.LJFF("enter_prop_detail", map);
    }

    public static String LJJIII(SessionInfo sessionInfo) {
        if (sessionInfo == null || sessionInfo.getChatType() != 3 || !(sessionInfo instanceof GroupSessionInfo)) {
            return "";
        }
        return ((GroupSessionInfo) sessionInfo).getGroupType();
    }

    public static C1726210uue LJJIIZI(String str) {
        Map<String, C1726210uue> map = LIZ;
        C1726210uue c1726210uue = (C1726210uue) ((HashMap) map).get(str);
        if (c1726210uue == null) {
            C1726210uue c1726210uue2 = new C1726210uue();
            ((HashMap) map).put(str, c1726210uue2);
            return c1726210uue2;
        }
        return c1726210uue;
    }

    public static boolean LJJIJLIJ(Message message) {
        if (message == null || !(message.getContentObj() instanceof SystemContent) || 148 != ((BaseContent) message.getContentObj()).getType()) {
            return false;
        }
        return true;
    }

    public static boolean LJJIL(Message message) {
        if (message == null) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (!(contentObj instanceof SystemContent) || 126 != ((BaseContent) contentObj).getType()) {
            return false;
        }
        return true;
    }

    public static boolean LJJIZ(Message message) {
        if (message == null || !(message.getContentObj() instanceof SystemContent) || 146 != ((BaseContent) message.getContentObj()).getType()) {
            return false;
        }
        return true;
    }

    public static void LJJLIIIIJ(int i) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "member_list_type");
        C1866710yZG.LJFF("event_relation_select_list", c1849320y7D.builder());
    }

    public static void LJLJI(int i) {
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        map.put("announceexist", StringBuilderCache.release(sb));
        C1866710yZG.LJFF("livesdk_imliveannouncepanel_show", map);
    }

    public static void LJLJJL(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("fansettingnotice_type", str);
        C1866710yZG.LJFF("livesdk_fansgroup_settingnotice_click", c1849320y7D.builder());
    }

    public static void LJLJJLL(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("fansettingnotice_type", str);
        C1866710yZG.LJFF("livesdk_fansgroup_settingnotice_show", c1849320y7D.builder());
    }

    public static void LJLLILLLL(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        C1866710yZG.LJFF("chat_join_allowance_click", c1849320y7D.builder());
    }

    public static void LLIIIL(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action", "click");
        c1849320y7D.LJJIFFI("media_type", str);
        C1866710yZG.LJFF("video_call_start_group_call", c1849320y7D.builder());
    }

    public static void LLIIIZ(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action", "show");
        c1849320y7D.LJJIFFI("media_type", str);
        C1866710yZG.LJFF("video_call_start_group_call", c1849320y7D.builder());
    }

    public static void LLIIJI(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("media_type", str);
        C1866710yZG.LJFF("video_call_join_banner_confirm", c1849320y7D.builder());
    }

    public static void LJII(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("contact_num", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.Logger", "confirmShareChat", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
        c1854620yFl.LIZ.setEventName("share_chat");
        c1854620yFl.LIZ.setLabelName("confirm");
        c1854620yFl.LIZ.setJsonObject(jSONObject);
        C1866710yZG.onEvent(c1854620yFl);
    }

    public static void LJIIIIZZ(String str) {
        long jLJ = C1754620veT.LJ(str);
        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
        c1854620yFl.LIZ.setEventName("delete");
        c1854620yFl.LIZ.setLabelName("message");
        c1854620yFl.LIZ.setValue(String.valueOf(jLJ));
        C1866710yZG.onEvent(c1854620yFl);
    }

    public static String LJIL(IMContact iMContact) {
        if (iMContact instanceof IMUser) {
            return "private";
        }
        if (iMContact instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) iMContact;
            if (iMConversation.getConversationType() == 1) {
                return "private";
            }
            if (iMConversation.getConversationType() == 2) {
                return "group";
            }
            return "";
        }
        return "";
    }

    public static String LJJ(SessionInfo sessionInfo) {
        if (sessionInfo == null) {
            return "";
        }
        if (sessionInfo.getChatType() == 3) {
            return "group";
        }
        if (sessionInfo.getChatType() == 10) {
            return "thread";
        }
        if (sessionInfo.getChatType() == 7) {
            return "ai_private";
        }
        return "private";
    }

    public static String LJJIFFI(SessionInfo sessionInfo) {
        Conversation conversationLJII;
        if (sessionInfo == null || (conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId())) == null || conversationLJII.getCoreInfo() == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(conversationLJII.getCoreInfo().getOwner());
        return StringBuilderCache.release(sb);
    }

    public static String LJJIIJ(SessionInfo sessionInfo) {
        BackFlowInfo backFlowInfo = sessionInfo.getBackFlowInfo();
        if (backFlowInfo != null && backFlowInfo.getExt() != null) {
            return sessionInfo.getBackFlowInfo().getExt().get("reflow_channel");
        }
        int enterFrom = sessionInfo.getEnterFrom();
        if (enterFrom == 3) {
            return "message";
        }
        if (enterFrom != 10 && enterFrom != 5) {
            return "";
        }
        return "others_homepage";
    }

    public static String LJJIJIIJIL(int i) {
        if (i == GroupRole.ORDINARY.getValue()) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        if (i == GroupRole.OWNER.getValue()) {
            return "owner";
        }
        if (i == GroupRole.MANAGER.getValue()) {
            return "admin";
        }
        return "";
    }

    public static String LJJIJIL(Conversation conversation) {
        Member member;
        if (conversation == null || !conversation.isGroupChat() || (member = conversation.getMember()) == null) {
            return "unknown";
        }
        if (member.getRole() == GroupRole.ORDINARY.getValue()) {
            return "member";
        }
        if (member.getRole() == GroupRole.OWNER.getValue()) {
            return "owner";
        }
        if (member.getRole() != GroupRole.MANAGER.getValue()) {
            return "unknown";
        }
        return "manager";
    }

    public static void LJLZ(String str) {
        if (!ImSocialSceneMobRepairV2.LIZ()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("guide_type", "text");
        map.put("selection_type", "only_friend");
        map.put("show_reason", "open_call_push_notice");
        map.put("event_type", str);
        C1866710yZG.LJFF("out_app_notify_guide", map);
    }

    public static void LLIIII(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("action_type", str);
        map.put("enter_from", "chat");
        map.put("message_style", "duoshan_unable");
        if (LIZIZ.contains("duoshan_banner_show")) {
            map.remove("message_style");
            map.remove("enter_method");
        }
        C1866710yZG.LJFF("duoshan_banner_show", map);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LLIIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r4) {
        /*
            java.lang.String r3 = ""
            if (r4 != 0) goto L5
            return r3
        L5:
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r0 = r4.getStrongTemplate()
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r0 = r4.getStrongTemplate()
            int r1 = r0.length
            r0 = 1
            if (r1 < r0) goto L3d
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r1 = r4.getStrongTemplate()
            r0 = 0
            r2 = r1[r0]
            java.util.Map r0 = r2.getExtra()
            if (r0 == 0) goto L3d
            java.util.Map r0 = r2.getExtra()
            java.lang.String r1 = "hit_words"
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L3d
            java.util.Map r0 = r2.getExtra()
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L3f
            return r1
        L3d:
            r1 = 0
            goto L36
        L3f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1854550yFe.LLIIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LLIL(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r4) {
        /*
            java.lang.String r3 = "risk_user_fraud"
            if (r4 != 0) goto L5
            return r3
        L5:
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r0 = r4.getStrongTemplate()
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r0 = r4.getStrongTemplate()
            int r1 = r0.length
            r0 = 1
            if (r1 < r0) goto L3d
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r1 = r4.getStrongTemplate()
            r0 = 0
            r2 = r1[r0]
            java.util.Map r0 = r2.getExtra()
            if (r0 == 0) goto L3d
            java.util.Map r0 = r2.getExtra()
            java.lang.String r1 = "warning_type"
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L3d
            java.util.Map r0 = r2.getExtra()
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L3f
            return r1
        L3d:
            r1 = 0
            goto L36
        L3f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1854550yFe.LLIL(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent):java.lang.String");
    }

    public static void LLIZ(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        String strLIZ = C1835300xkb.LIZ(conversation);
        HashMap map = new HashMap();
        map.put("group_type", ConversationExtKt.LJJJLZIJ(conversation));
        map.put("conversation_id", conversation.getConversationId());
        map.put("enter_from", "group_mute_notice");
        map.put("user_type", LJJIJIL(conversation));
        map.put("status", strLIZ);
        C1866710yZG.LJFF("message_notification_set_show", map);
    }

    public static String LJJII(SessionInfo sessionInfo) {
        List<Long> roleIds;
        if (sessionInfo != null && sessionInfo.getChatType() == 3 && (sessionInfo instanceof GroupSessionInfo)) {
            MutableLiveData<IMUser> groupOwner = ((GroupSessionInfo) sessionInfo).getGroupOwner();
            if (groupOwner != null) {
                IMUser value = groupOwner.getValue();
                if (value != null && value.isEnterprise()) {
                    return "bluev";
                }
                if (value != null && (roleIds = value.getRoleIds()) != null && roleIds.contains(10L)) {
                    return "life_daren";
                }
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            IMLog.LIZJ("the liveData is null");
        }
        return "";
    }

    public static String LJJIIJZLJL(SessionInfo sessionInfo) {
        List<Long> roleIds;
        List<Long> roleIds2;
        if (sessionInfo == null || sessionInfo.getChatType() == 10 || sessionInfo.getChatType() == 3) {
            return "";
        }
        if (C1748700vUv.LJIIZILJ(sessionInfo)) {
            return "bluev";
        }
        if (sessionInfo.isSingleChat()) {
            IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
            if (singleChatFromUser == null || (roleIds2 = singleChatFromUser.getRoleIds()) == null || !roleIds2.contains(10L)) {
                User userLIZIZ = C0FQE.LIZIZ();
                if (userLIZIZ != null && (roleIds = userLIZIZ.getRoleIds()) != null && roleIds.contains(10L)) {
                    return "life_daren";
                }
            } else {
                return "life_daren";
            }
        }
        return "";
    }

    public static Map<String, String> LJJIJIIJI(SharePackage sharePackage) {
        String strOptString;
        HashMap map = new HashMap();
        try {
            strOptString = new JSONObject(sharePackage.getExtras().getString("extra_data")).optString("log_params");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.Logger", "getShareBusinessLogParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (strOptString.isEmpty()) {
            return map;
        }
        GsonUtil.LIZ.getClass();
        for (Map.Entry entry : ((Map) GsonUtil.LIZJ().fromJson(strOptString, new TypeToken<Map<String, Object>>() { // from class: X.01nf
        }.getType())).entrySet()) {
            Object value = entry.getValue();
            if (value instanceof String) {
                map.put((String) entry.getKey(), (String) value);
            } else {
                map.put((String) entry.getKey(), value.toString());
            }
        }
        return map;
    }

    public static String LJJI(IMMember iMMember) {
        String strRelease;
        if (iMMember == null || iMMember.getFansValueInfo() == null || iMMember.getFansValueInfo().getFansTagsList() == null) {
            strRelease = "";
        } else {
            List<GroupMemberLabelStruct> fansTagsList = iMMember.getFansValueInfo().getFansTagsList();
            strRelease = "";
            for (int i = 0; i < fansTagsList.size(); i++) {
                if (fansTagsList.get(i).getType() == LabelType.HighValueFan.getValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append("loyal_fans");
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    strRelease = StringBuilderCache.release(sb);
                } else if (fansTagsList.get(i).getType() == LabelType.LiveFans.getValue()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("live_fans");
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    strRelease = StringBuilderCache.release(sb2);
                } else if (fansTagsList.get(i).getType() == LabelType.WebcastSubscribe.getValue()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("live_member");
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    strRelease = StringBuilderCache.release(sb3);
                } else if (fansTagsList.get(i).getType() == LabelType.EcomSubscribe.getValue()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append("shopping_member");
                    sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    strRelease = StringBuilderCache.release(sb4);
                }
            }
        }
        if (strRelease.isEmpty()) {
            return "";
        }
        return strRelease.substring(0, strRelease.length() - 1);
    }

    public static void LJJJJL(String str, String str2) {
        LJJJJLI(str, str2, "", null);
    }

    public static void LJJJJIZL(int i, String str) {
        if (i > 0) {
            HashMap map = new HashMap();
            map.put("show_cnt", String.valueOf(i));
            C1866710yZG.LJFF(str, map);
        }
    }

    public static void LJJJLL(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("action_type", str2);
        C1866710yZG.LJFF("co_play_watch_create_group_hint", c1849320y7D.builder());
    }

    public static void LJJJLZIJ(String str, String str2) {
        HashMap map = new HashMap();
        map.put("enter_method", str);
        map.put("enter_from", str2);
        C1866710yZG.LJFF("create_group_click", map);
    }

    public static void LJJLIIIJILLIZJL(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("to_status", str2);
        c1849320y7D.LJJIFFI("is_host", ProfileManager.VERSION);
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    public static void LJJZZI(String str, boolean z) {
        String str2;
        HashMap map = new HashMap();
        if (z) {
            str2 = "fans";
        } else {
            str2 = "creator_fans";
        }
        map.put("group_type", str2);
        C1866710yZG.LJFF(str, map);
    }

    public static void LJLJLJ(Boolean bool, Long l) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(bool.booleanValue() ? 1 : 0, "load_groups_net_success");
        c1849320y7D.LJI(l, "total_cost");
        C1866710yZG.LJFF("event_load_groups_net", c1849320y7D.builder());
    }

    public static void LLIILZL(String str, String str2) {
        HashMap map = new HashMap();
        map.put("show_type", str);
        map.put("click_type", str2);
        C1866710yZG.LJFF("group_fans_bless_card_click", map);
    }

    public static void LJFF(String str, String str2) {
        String str3;
        String strValueOf;
        long jLJ = C1754620veT.LJ(str);
        if (jLJ > 0) {
            str3 = "private";
            strValueOf = String.valueOf(jLJ);
        } else {
            str3 = "group";
            strValueOf = "";
        }
        HashMap map = new HashMap();
        map.put("chat_type", str3);
        map.put("conversation_id", str);
        map.put("to_user_id", strValueOf);
        map.put("lite_emoji_id", str2);
        C1866710yZG.LJFF("click_lite_emoji", map);
    }

    public static void LJIIJJI(String str, String str2) {
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("enter_method", "chat_click");
        map.put("compilation_id", str);
        map.put("author_id", str2);
        C1866710yZG.LJFF("enter_compilation_detail", map);
    }

    public static void LJJJZ(int i, Long l) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "member_list_type");
        c1849320y7D.LJIJJLI(l.longValue() - LIZJ, "total_cost");
        C1866710yZG.LJFF("event_enter_group_list", c1849320y7D.builder());
    }

    public static void LJJL(String str, String str2) {
        HashMap map = new HashMap();
        map.put("conversation_id", str);
        map.put("enter_from", str2);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        map.put("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
        ConversationExtKt.LJJIJIIJI(conversationLJII, new AObjectS738S0100000_13(map, 2));
    }

    public static void LJJZZIII(Boolean bool, String str) {
        HashMap map = new HashMap();
        map.put("to_user_id", str);
        map.put("to_role_id", "EAccountS");
        if (bool.booleanValue()) {
            map.put("is_enterprise", ProfileManager.VERSION);
        } else {
            map.put("is_enterprise", "0");
        }
        C1866710yZG.LJFF("im_chat_inforLogo_click", map);
    }

    public static void LLII(String str, HashMap map) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from_merge", "inner_push");
        c1849320y7D.LJJIFFI("action_type", str);
        c1849320y7D.LJJIFFI("anchor_id", C0FQE.LIZ());
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        C1866710yZG.LJFF("livesdk_video_live_push", c1849320y7D.builder());
    }

    public static void LLILIL(long j, String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("group_id", str);
        c1849320y7D.LJIJJLI(j, "duration");
        C1866710yZG.LJFF("not_fullscreen_play_time", c1849320y7D.builder());
    }

    public static void LIZ(Map<String, String> map, IMContact iMContact) {
        if (iMContact == null) {
            HashMap map2 = (HashMap) map;
            map2.put("to_user_id", "null");
            map2.put("conversation_id", "null");
        } else {
            if (iMContact instanceof IMUser) {
                IMUser iMUser = (IMUser) iMContact;
                HashMap map3 = (HashMap) map;
                map3.put("to_user_id", iMUser.getUid());
                map3.put("conversation_id", C1754620veT.LIZIZ(Long.valueOf(Long.parseLong(iMUser.getUid())).longValue()));
                return;
            }
            if (!(iMContact instanceof IMConversation)) {
                return;
            }
            HashMap map4 = (HashMap) map;
            map4.put("conversation_id", ((IMConversation) iMContact).getConversationId());
            map4.put("to_user_id", "null");
        }
    }

    public static void LJJLIIIJ(String str, C1854560yFf c1854560yFf) {
        HashMap map = new HashMap();
        map.put("enter_from", c1854560yFf.LIZ);
        map.put("chat_type", c1854560yFf.LIZIZ);
        map.put("to_user_id", c1854560yFf.LIZJ);
        map.put("conversation_id", c1854560yFf.LIZLLL);
        String str2 = c1854560yFf.LJ;
        if (str2 != null) {
            map.put("relation_tag", str2);
        }
        String str3 = c1854560yFf.LJFF;
        if (str3 != null) {
            map.put("group_type", str3);
        }
        map.put("message_show_cnt", c1854560yFf.LJI);
        map.put("online_dot", c1854560yFf.LJII);
        map.put("index", c1854560yFf.LJIIIIZZ);
        C1866710yZG.LJFF(str, map);
    }

    public static void LJLIIL(String str, C1854570yFg c1854570yFg) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", str);
        String str7 = ProfileManager.VERSION;
        if (c1854570yFg == null || c1854570yFg.LJI() == null) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("self_send_title", str2);
        if (c1854570yFg == null || c1854570yFg.LIZJ() == null) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("peer_send_title", str3);
        if (c1854570yFg == null || c1854570yFg.LJFF() == null) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("self_send_subtitle", str4);
        if (c1854570yFg == null || c1854570yFg.LIZIZ() == null) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("peer_send_subtitle", str5);
        if (c1854570yFg == null || c1854570yFg.LJ() == null) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("self_send_btn", str6);
        if (c1854570yFg == null || c1854570yFg.LIZ() == null) {
            str7 = "0";
        }
        c1849320y7D.LJJIFFI("peer_send_btn", str7);
        C1866710yZG.LJFF("incentive_msg_card_text_from_server", c1849320y7D.builder());
    }

    public static void LJLLJ(Message message, SessionInfo sessionInfo) {
        String str;
        if (message != null && (sessionInfo instanceof GroupSessionInfo)) {
            long groupOwnerId = ((GroupSessionInfo) sessionInfo).getGroupOwnerId();
            if (TextUtils.equals(message.getExt().get("a:vip_expire_day"), "0")) {
                str = "expired_day";
            } else {
                str = "7d_before";
            }
            String conversationId = message.getConversationId();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(C568800MCl.LIZLLL(), "user_id");
            c1849320y7D.LJJIFFI("group_id", conversationId);
            c1849320y7D.LJIJJLI(groupOwnerId, "anchor_id");
            c1849320y7D.LJJIFFI("remind_type", str);
            C1866710yZG.LJFF("livesdk_livevip_autoclean_notice_show", c1849320y7D.builder());
        }
    }

    public final void LJIILIIL(String str, String str2, String str3) {
        LJIIZILJ(str, str2, str3, "", "", "");
    }

    public static void LJJJJLL(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("conversation_id", str2);
        c1849320y7D.LJJIFFI("to_status", str3);
        C1866710yZG.LJFF("click_fold_group", c1849320y7D.builder());
    }

    public static void LJJJJZ(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("author_id", str);
        map.put("message_id", str2);
        map.put(PushMessageHelper.MESSAGE_TYPE, str3);
        C1866710yZG.LJFF("click_in_message", map);
    }

    public static void LJJJLIIL(int i, String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("room_id", str);
        c1849320y7D.LJIL(i, "group_user_cnt");
        c1849320y7D.LJJIFFI("action_type", str2);
        C1866710yZG.LJFF("livesdk_co_play_invite_create_group_entrance", c1849320y7D.builder());
    }

    public static void LJJLIIIJJI(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("emoji_type", str);
        c1849320y7D.LJJIFFI("chat_type", str2);
        c1849320y7D.LJJIFFI("user_role", str3);
        C1866710yZG.LJFF("greet_emoji_click", c1849320y7D.builder());
    }

    public static void LJJLIIIJJIZ(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("emoji_type", str);
        c1849320y7D.LJJIFFI("chat_type", str2);
        c1849320y7D.LJJIFFI("user_role", str3);
        C1866710yZG.LJFF("greet_emoji_show", c1849320y7D.builder());
    }

    public static void LJJLJ(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("search_type", str2);
        c1849320y7D.LJJIFFI("to_status", str3);
        C1866710yZG.LJFF("group_enable_search_click", c1849320y7D.builder());
    }

    public static void LJLL(int i, String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("group_type", str2);
        c1849320y7D.LJIL(i, "status");
        C1866710yZG.LJFF("chat_coupon_click", c1849320y7D.builder());
    }

    public static void LLFF(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("author_id", str2);
        c1849320y7D.LJJIFFI("follow_status", str3);
        C1866710yZG.LJFF("show_fan_group_invite_card", c1849320y7D.builder());
    }

    public static void LLIIIJ(String str, String str2, boolean z) {
        String str3;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str2);
        if (z) {
            str3 = "on";
        } else {
            str3 = "off";
        }
        c1849320y7D.LJJIFFI("to_status", str3);
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    public static void LJ(Conversation conversation, String str, String str2) {
        HashMap map = new HashMap();
        map.put("enter_from", str);
        if (conversation != null) {
            map.put("group_type", ConversationExtKt.LJJJLZIJ(conversation));
            map.put("conversation_id", conversation.getConversationId());
            map.put("user_type", LJJIJIL(conversation));
        }
        map.put("notice_type", str2);
        C1866710yZG.LJFF("message_notification_setting", map);
    }

    public static void LJIIJ(String str, String str2, boolean z) {
        String str3;
        HashMap map = new HashMap();
        map.put("conversation_id", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put("enter_from", str2);
        }
        if (z) {
            str3 = "clear";
        } else {
            str3 = "post";
        }
        map.put("action_type", str3);
        C1866710yZG.LJFF("group_notice_edit", map);
    }

    public static void LJIJJ(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("to_user_id", str2);
        map.put("conversation_id", str3);
        map.put("enter_from", "chat");
        map.put("tag_id", str);
        C1866710yZG.LJFF("enter_tag_detail", map);
    }

    public static void LJL(Boolean bool, String str, String str2) {
        HashMap map = new HashMap();
        map.put("to_user_id", str);
        map.put("to_role_id", str2);
        if (bool.booleanValue()) {
            map.put("is_enterprise", ProfileManager.VERSION);
        } else {
            map.put("is_enterprise", "0");
        }
        C1866710yZG.LJFF("im_chat_inforLogo_show", map);
    }

    public static void LJLIL(int i, String str, String str2) {
        HashMap map = new HashMap();
        map.put("fangroup_id", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        map.put("show_type", StringBuilderCache.release(sb));
        map.put("user_id", str2);
        C1866710yZG.LJFF("livesdk_imannouncecard_click", map);
    }

    public static void LJLILLLLZI(int i, String str, String str2) {
        HashMap map = new HashMap();
        map.put("fangroup_id", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        map.put("show_type", StringBuilderCache.release(sb));
        map.put("user_id", str2);
        C1866710yZG.LJFF("livesdk_imannouncecard_show", map);
    }

    public static void LJLJL(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "message");
        c1849320y7D.LJJIFFI("anchor_id", str);
        c1849320y7D.LJJIFFI("event_page", str3);
        c1849320y7D.LJJIFFI("function_type", str2);
        C1866710yZG.LJFF("livesdk_co_play_icon_click", c1849320y7D.builder());
    }

    public static void LJLLLL(int i, Object obj, String str) {
        String simpleName = obj.getClass().getSimpleName();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.FALSE, "is_success");
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJIL(0, "duration");
        c1849320y7D.LJIL(i, "enter_from");
        c1849320y7D.LJJIFFI("exception_name", simpleName);
        C1866710yZG.LJFF("single_chat_user_request", c1849320y7D.builder());
    }

    public static void LJZ(long j, String str, boolean z) {
        String str2;
        HashMap map = new HashMap(4, 1.0f);
        map.put("rip_media_type", str);
        map.put("conversation_id", String.valueOf(j));
        if (z) {
            str2 = "sender";
        } else {
            str2 = "receiver";
        }
        map.put("user_role", str2);
        C1866710yZG.LJFF("chat_rip_media_show", map);
    }

    public static void LLFII(String str, String str2, Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("conversation_id", str);
        map2.put("to_user_id", str2);
        map2.put("chat_type", "private");
        if (map != null) {
            map2.putAll(map);
        }
        C1866710yZG.LJFF("chat_setting_click", map2);
    }

    public static void LLFZ(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("to_user_id", str2);
        c1849320y7D.LJJIFFI("company_name", str3);
        c1849320y7D.LJJIFFI("chat_type", "private");
        C1866710yZG.LJFF("staff_info_show", c1849320y7D.builder());
    }

    public static void LLIIJLIL(Integer num, String str, Integer num2) {
        HashMap map = new HashMap();
        map.put("conversation_id", str);
        map.put("room_id", "");
        map.put("chat_type", "group");
        map.put("user_cnt", num.toString());
        map.put("add_cnt", num2.toString());
        C1866710yZG.LJFF("video_call_add_complete_click", map);
    }

    public static void LLIILII(Conversation conversation, String str, String str2) {
        if (conversation == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("status", str);
        map.put("group_type", ConversationExtKt.LJJJLZIJ(conversation));
        map.put("conversation_id", conversation.getConversationId());
        map.put("enter_from", str2);
        map.put("user_type", LJJIJIL(conversation));
        C1866710yZG.LJFF("msg_set_notice_show", map);
    }

    public static void LLILL(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("warning_type", str2);
        c1849320y7D.LJJIFFI("from_user_id", str);
        c1849320y7D.LJJIFFI("button_type", "report");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("");
        c1849320y7D.LJJIFFI("to_user_id", StringBuilderCache.release(sb));
        C1866710yZG.LJFF("im_warning_click", c1849320y7D.builder());
    }

    public static void LJIJ(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", "chat");
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("group_id", str2);
            }
            jSONObject.put("enter_method", "click_head");
            jSONObject.put("user_type", str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.Logger", "enterProfile", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
        c1854620yFl.LIZ.setEventName("enter_detail");
        c1854620yFl.LIZ.setLabelName("personal_homepage");
        c1854620yFl.LIZ.setValue(str);
        c1854620yFl.LIZ.setJsonObject(jSONObject);
        C1866710yZG.onEvent(c1854620yFl);
    }

    public static void LLD(int i, Conversation conversation, boolean z) {
        String str;
        String str2;
        if (i > 0 && conversation != null) {
            if (conversation.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            if (i == 1 && z) {
                str2 = "only_link";
            } else {
                str2 = "text";
            }
            String conversationId = conversation.getConversationId();
            String strLJIL = ConversationExtKt.LJIL(conversation);
            if (GeckoXAdapter.INVALID_BUCKET_ID.equals(strLJIL) || strLJIL == null) {
                strLJIL = "";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "chat");
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("to_user_id", strLJIL);
            c1849320y7D.LJIL(i, "link_cnt");
            c1849320y7D.LJJIFFI("link_type", str2);
            C1866710yZG.LJFF("send_link", c1849320y7D.builder());
        }
    }

    public static void LLF(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("conversation_id", str2);
        c1849320y7D.LJJIFFI("to_status", str3);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        if (conversationLJII != null) {
            c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
            c1849320y7D.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            c1849320y7D.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
        }
        C1866710yZG.LJFF("set_group_notification_status", c1849320y7D.builder());
    }

    public static void LLIFFJFJJ(String str, String str2, String str3) {
        String str4;
        HashMap map = new HashMap();
        map.put("conversation_id", str2);
        map.put("action_type", str3);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        if (conversationLJII != null) {
            map.put("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
            if (conversationLJII.isGroupChat()) {
                str4 = "group";
            } else {
                str4 = "private";
            }
            map.put("chat_type", str4);
            map.put("group_category", ConversationExtKt.LJJJI(conversationLJII));
            map.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            map.put("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
            if (conversationLJII.isGroupChat()) {
                map.put("user_role", ChatProfileLogger.LIZLLL(conversationLJII));
            }
        }
        C1866710yZG.LJFF(str, map);
    }

    public static void LLIZLLLIL(String str, String str2, String str3) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("to_user_id", str);
        }
        map.put("enter_from", "message_chat");
        map.put("log_pb", str3);
        if (!TextUtils.isEmpty(str2)) {
            map.put("conversation_id", str2);
        }
        C1866710yZG.LJFF("unblock", map);
        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
        c1854620yFl.LIZ.setEventName("unblock");
        c1854620yFl.LIZ.setLabelName("chat");
        c1854620yFl.LIZ.setValue(str);
        C1866710yZG.onEvent(c1854620yFl);
    }

    public static void LLILZLL(IMContact iMContact, SharePackage sharePackage, boolean z) {
        String str;
        String string;
        HashMap map = new HashMap();
        LIZ(map, iMContact);
        map.put("anchor_id", sharePackage.getExtras().getString("live_id"));
        map.put("room_id", sharePackage.getIdentifier());
        map.put("request_id", sharePackage.getExtras().getString("request_id"));
        map.put("user_type", sharePackage.getExtras().getString("user_type"));
        map.put("previous_page", sharePackage.getExtras().getString("previous_type"));
        if (z) {
            str = "chat_merge";
        } else {
            str = "chat";
        }
        map.put("platform", str);
        Bundle extras = sharePackage.getExtras();
        Bundle extras2 = sharePackage.getExtras();
        PlatformAbility.LIZIZ.getShopping().LJJ();
        String string2 = extras.getString(extras2.getString("ecom_share_track_params"));
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.Logger", "shareLiveV3", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(string2)) {
            string = JSONObjectProtectorUtils.getString(new JSONObject(string2), "shop_guide_id");
        } else {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            map.put("is_from_shopping_guide", "0");
        } else {
            map.put("is_from_shopping_guide", ProfileManager.VERSION);
            map.put("shopping_guide_id", string);
        }
        PlatformAbility.LIZIZ.getShare().fillLogParams(sharePackage, map);
        C1866710yZG.LJFF("share_live", map);
    }

    public final void LJIILJJIL(String str, String str2, String str3, String str4) {
        LJIIZILJ(str, str2, str3, "", "", str4);
    }

    public static void LIZLLL(Integer num, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("to_user_id", str2);
        map.put("from_user_id", str3);
        if (num != null) {
            map.put("relation_tag", String.valueOf(num));
        }
        map.put("content_type", str);
        C1866710yZG.LJFF("chat_video_share_error_show", map);
    }

    public static void LJIIL(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("to_user_id", str2);
        map.put("conversation_id", str3);
        map.put("enter_from", "chat");
        map.put("music_id", str);
        map.put("process_id", str4);
        C1866710yZG.LJFF("enter_music_detail", map);
    }

    public static void LJIILLIIL(String str, String str2, String str3, String str4) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("to_user_id", str);
        c1849320y7D.LJJIFFI("relation_tag", str2);
        c1849320y7D.LJJIFFI("enter_from", str3);
        c1849320y7D.LJJIFFI("label_type", "");
        c1849320y7D.LJJIFFI("enter_method", str4);
        c1849320y7D.LJJIFFI("card_type", "big");
        C1866710yZG.LJFF("enter_personal_detail", c1849320y7D.builder());
    }

    public static void LJJJIL(String str, String str2, String str3, String str4) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", "click_chat_video_emoji");
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("relation_tag", str);
        c1849320y7D.LJJIFFI("author_id", str3);
        c1849320y7D.LJJIFFI("group_id", str4);
        c1849320y7D.LJJIFFI("reply_uid", str2);
        C1866710yZG.LJFF("post_comment", c1849320y7D.builder());
    }

    public static void LJJJJ(int i, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("conversation_id", str2);
        if (!str.isEmpty()) {
            map.put("enter_from", str);
        }
        map.put("group_type", str3);
        map.put("user_role", LJJIJIIJIL(i));
        C1866710yZG.LJFF("chat_intro_click", map);
    }

    public static void LJJJJJL(long j, long j2, long j3, boolean z) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(j, "cost");
        c1849320y7D.LJIJJLI(j3, "attachment_info_size");
        c1849320y7D.LJI(Boolean.valueOf(z), "success");
        c1849320y7D.LJIJJLI(j2, "total_size");
        C1866710yZG.LJFF("chat_disk_total_cal", c1849320y7D.builder());
    }

    public static void LJJLIIIJL(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("conversation_id", str);
        map.put("enter_from", str2);
        map.put("enter_method", str3);
        if (!TextUtils.isEmpty(str4)) {
            map.put("group_type", str4);
        }
        C1866710yZG.LJFF("group_add_click", map);
    }

    public static void LJLLL(boolean z, Conversation conversation, int i, long j) {
        if (conversation == null) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.valueOf(z), "is_success");
        c1849320y7D.LJJIFFI("conversation_id", conversation.getConversationId());
        c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversation));
        c1849320y7D.LJIL(i, "cnt");
        c1849320y7D.LJIJJLI(j, "duration");
        C1866710yZG.LJFF("remove_member_group_conversation", c1849320y7D.builder());
    }

    public static void LJLLLLLL(int i, long j, String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.TRUE, "is_success");
        c1849320y7D.LJJIFFI("conversation_id", str2);
        c1849320y7D.LJIJJLI(j, "duration");
        c1849320y7D.LJJIFFI("user_id", str);
        c1849320y7D.LJIL(i, "enter_from");
        C1866710yZG.LJFF("single_chat_user_request", c1849320y7D.builder());
    }

    public static void LLFFF(String str, String str2, String str3, String str4) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", "group");
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("enter_from", str2);
        c1849320y7D.LJJIFFI("enter_method", str3);
        c1849320y7D.LJJIFFI("tab_name", str4);
        C1866710yZG.LJFF("chat_emoji_feedback_group_detail", c1849320y7D.builder());
    }

    public static void LJJJJJ(String str, String str2, SessionInfo sessionInfo, Map<String, String> map) {
        IMUser singleChatFromUser;
        String str3;
        HashMap map2 = new HashMap();
        map2.put("notice_type", str);
        map2.put("process_id", LJJIIZ(str2));
        map2.put("conversation_id", str2);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        if (conversationLJII != null) {
            map2.put("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
            if (conversationLJII.isGroupChat()) {
                str3 = "group";
            } else {
                str3 = "private";
            }
            map2.put("chat_type", str3);
            map2.put("group_category", ConversationExtKt.LJJJI(conversationLJII));
            map2.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            map2.put("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
        }
        if (map != null) {
            map2.putAll(map);
        }
        if ("close_friends_invitation".equals(str) && sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
            map2.put("relation_tag", String.valueOf(singleChatFromUser.getFollowStatus()));
        }
        C1866710yZG.LJFF("show_chat_notice", map2);
    }

    public static void LJJJJLI(String str, String str2, String str3, Map map) {
        String str4;
        HashMap map2 = new HashMap();
        map2.put("notice_type", str);
        map2.put("process_id", LJJIIZ(str2));
        map2.put("conversation_id", str2);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        if (conversationLJII != null) {
            map2.put("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
            if (conversationLJII.isGroupChat()) {
                str4 = "group";
            } else {
                str4 = "private";
            }
            map2.put("chat_type", str4);
            map2.put("group_category", ConversationExtKt.LJJJI(conversationLJII));
            map2.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            map2.put("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
        }
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("continued_chat_type", str3);
        C1866710yZG.LJFF("click_chat_notice", map2);
    }

    public static void LJLJJI(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        int i;
        int i2;
        int i3;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        int i4 = 1;
        if (bool.booleanValue()) {
            i = 1;
        } else {
            i = 2;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i, "fansgroup_admin_check");
        if (bool2.booleanValue()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        c1849320y7D.LJIL(i2, "fansgroup_gift_check");
        if (bool3.booleanValue()) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        c1849320y7D.LJIL(i3, "fansgroup_dur_check");
        if (!bool4.booleanValue()) {
            i4 = 2;
        }
        c1849320y7D.LJIL(i4, "fansgroup_club_check");
        C1866710yZG.LJFF("livesdk_fansgroup_anchorinvitecard_click", c1849320y7D.builder());
    }

    public static void LL(String str, String str2, String str3, List list) {
        HashMap map = new HashMap();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str3);
        if (conversationLJII != null) {
            map.put("conversation_id", str3);
            String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
            if (strLJJJI != null) {
                map.put("group_category", strLJJJI);
            }
            String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
            if (strLJJJI != null) {
                map.put("group_create_type_new", strLJJLIIIJLLLLLLLZ);
            }
        }
        map.put("enter_method", "add");
        map.put("type", str);
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                sb.append((String) list.get(i));
                if (i != list.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            map.put("to_user_list", sb.toString());
        } else {
            map.put("to_user_list", "null");
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "null";
        }
        map.put("action", str2);
        C1866710yZG.LJFF("group_chat_member_notice", map);
    }

    public static void LLIIIILZ(String str, String str2, String str3, BaseContent baseContent) {
        HashMap map = new HashMap();
        map.put("message_category", str);
        map.put("to_user_id", str3);
        map.put("conversation_id", str2);
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        map.put("from_user_id", strLIZ);
        if ("poi_coupon".equals(str) && (baseContent instanceof ShareCouponContent)) {
            ShareCouponContent shareCouponContent = (ShareCouponContent) baseContent;
            map.put("coupon_id", shareCouponContent.getCouponId());
            map.put("activity_id", shareCouponContent.getActivityId());
        }
        C1866710yZG.LJFF("message_forward", map);
    }

    public static void LLIIL(Conversation conversation, String str, String str2, boolean z) {
        int i;
        if (conversation == null) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("notice_type", str);
        c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversation));
        c1849320y7D.LJJIFFI("enter_from", str2);
        c1849320y7D.LJJIFFI("user_type", LJJIJIL(conversation));
        c1849320y7D.LJJIFFI("conversation_id", conversation.getConversationId());
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        c1849320y7D.LJIL(i, "is_close");
        C1866710yZG.LJFF("msg_set_notice_click", c1849320y7D.builder());
    }

    public static void LLILLL(String str, String str2, Boolean bool, boolean z) {
        Object obj;
        boolean zBooleanValue = bool.booleanValue();
        String str3 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        if (!z) {
            str3 = "0";
        }
        HashMap map = new HashMap();
        map.put("conversation_id", str);
        map.put("enter_from", str2);
        map.put("is_host", obj);
        map.put("is_first_time", str3);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            map.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            map.put("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
            map.put("group_category", ConversationExtKt.LJJJI(conversationLJII));
            String str4 = C1848800y6N.LIZ;
            C1848800y6N.LIZIZ(conversationLJII, map);
        }
        C1866710yZG.LJFF("set_group_chat_name", map);
    }

    public static void LJZI(int i, String str, String str2, String str3, HashMap map) {
        LJZL(i, "send_at_message", str, str2, str3, "", map);
    }

    public static void LLILZ(SharePackage sharePackage, IMContact iMContact, boolean z, boolean z2, String str) {
        LLILZIL(sharePackage, iMContact, z, z2, str, null);
    }

    public static void LIZJ(String str, String str2, String str3, String str4, String str5) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("to_status", str2);
        c1849320y7D.LJJIFFI("group_create_type", str3);
        c1849320y7D.LJJIFFI("enter_from", str4);
        c1849320y7D.LJJIFFI("click_type", str5);
        C1866710yZG.LJFF("chat_homepage_display_click", c1849320y7D.builder());
    }

    public static void LJI(String str, String str2, String str3, String str4, String str5) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("chat_type", str4);
        c1849320y7D.LJJIFFI("conversation_id", str2);
        c1849320y7D.LJJIFFI("to_user_id", str3);
        c1849320y7D.LJJIFFI("action_type", str5);
        C1866710yZG.LJFF("im_quickchat_close", c1849320y7D.builder());
    }

    public static void LJIILL(String str, String str2, String str3, String str4, String str5) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("to_user_id", str);
        c1849320y7D.LJJIFFI("relation_tag", str2);
        c1849320y7D.LJJIFFI("enter_from", str3);
        c1849320y7D.LJJIFFI("label_type", str4);
        c1849320y7D.LJJIFFI("enter_method", str5);
        C1866710yZG.LJFF("enter_personal_detail", c1849320y7D.builder());
    }

    public static void LJJJJI(int i, String str, String str2, String str3, String str4) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("enter_method", str3);
        c1849320y7D.LJJIFFI("enter_from", str2);
        c1849320y7D.LJJIFFI("group_type", str4);
        c1849320y7D.LJJIFFI("user_role", LJJIJIIJIL(i));
        C1866710yZG.LJFF("chat_intro_submit", c1849320y7D.builder());
    }

    public static void LJJZ(String str, String str2, String str3, String str4, String str5) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        map.put("conversation_id", str2);
        map.put("enter_method", str3);
        map.put("enter_from", str4);
        if (TextUtils.isEmpty(str5)) {
            str5 = "";
        }
        map.put("previous_page", str5);
        C1866710yZG.LJFF(str, map);
    }

    public static void LIZIZ(Integer num, String str, String str2, String str3, String str4) throws JSONException {
        HashMap map = new HashMap();
        map.put("log_pb", str4);
        map.put("status", num.toString());
        if (!TextUtils.isEmpty(str2)) {
            map.put("to_user_id", str2);
        }
        map.put("enter_from", "message_chat");
        if (!TextUtils.isEmpty(str3)) {
            map.put("conversation_id", str3);
        }
        C1866710yZG.LJFF("block", map);
        if (!TextUtils.isEmpty("message_chat")) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("enter_from", "message_chat");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.Logger", "block", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
            c1854620yFl.LIZ.setEventName("block");
            c1854620yFl.LIZ.setLabelName(str);
            c1854620yFl.LIZ.setValue(str2);
            c1854620yFl.LIZ.setJsonObject(jSONObject);
            C1866710yZG.onEvent(c1854620yFl);
        }
    }

    public static void LJJLIIIJLJLI(String str, String str2, String str3, String str4, List list) {
        HashMap map = new HashMap();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str4);
        if (conversationLJII != null) {
            map.put("conversation_id", str4);
            String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
            if (strLJJJI != null) {
                map.put("group_category", strLJJJI);
            }
            String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
            if (strLJJJI != null) {
                map.put("group_create_type_new", strLJJLIIIJLLLLLLLZ);
            }
        }
        map.put("enter_method", str);
        map.put("type", str2);
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                sb.append(((IMUser) list.get(i)).getUid());
                if (i != list.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            map.put("to_user_list", sb.toString());
        } else {
            map.put("to_user_list", "null");
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "null";
        }
        map.put("action", str3);
        C1866710yZG.LJFF("group_chat_member_notice", map);
    }

    public static void LLI(int i, String str, String str2, String str3, boolean z) {
        String str4;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("user_role", str2);
        c1849320y7D.LJJIFFI("group_type", str3);
        c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
        c1849320y7D.LJIL(i, "upgrade_level");
        if (z) {
            str4 = "success";
        } else {
            str4 = "failure";
        }
        c1849320y7D.LJJIFFI("status", str4);
        C1866710yZG.LJFF("group_scale_upgrade_submit", c1849320y7D.builder());
    }

    public static void LLILLIZIL(String str, String str2, String str3, String str4, String str5) {
        String str6;
        String strValueOf;
        long jLJ = C1754620veT.LJ(str);
        if (jLJ > 0) {
            str6 = "private";
            strValueOf = String.valueOf(jLJ);
        } else {
            str6 = "group";
            strValueOf = "";
        }
        HashMap map = new HashMap();
        map.put("conversation_id", DigestUtils.md5Hex(str));
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        map.put("from_user_id", strLIZ);
        map.put("to_user_id", strValueOf);
        map.put("chat_type", str6);
        map.put("source", str2);
        map.put("show_ids", str3);
        map.put("emoji_id", str4);
        map.put("click_joker_id", str5);
        C1866710yZG.LJFF("greeting_emoji", map);
    }

    public static void LLILII(String str, String str2, List list, boolean z, HashMap map) {
        HashMap map2 = new HashMap();
        StringBuilder sb = new StringBuilder("[");
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                Long lValueOf = Long.valueOf(((Emoji) list.get(i)).getId());
                if (lValueOf.longValue() == 0) {
                    sb.append(((Emoji) list.get(i)).getJokerId());
                } else {
                    sb.append(lValueOf);
                }
                if (i != list.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        sb.append("]");
        map2.put("conversation_id", str2);
        map2.put("emoji_id", sb.toString());
        map2.put("chat_type", map.get("chat_type"));
        map2.put("emoji_situation", map.get("emoji_situation"));
        if (map.get("chat_type") == "private") {
            map2.put("relation_tag", map.get("relation_tag"));
            map2.put("to_user_id", str);
        }
        if (z) {
            C1866710yZG.LJFF("greeting_emoji_alert_close", map2);
        } else {
            C1866710yZG.LJFF("greeting_emoji_alert_show", map2);
        }
    }

    public static void LJJJJZI(int i, int i2, int i3, String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("author_id", str);
        c1849320y7D.LJJIFFI("menu_level", str2);
        c1849320y7D.LJIL(i, "first_menu_order");
        c1849320y7D.LJIL(i2, "second_menu_order");
        c1849320y7D.LJJIFFI("function", str3);
        c1849320y7D.LJIL(i3, "target_function");
        C1866710yZG.LJFF("click_private_chat_menu", c1849320y7D.builder());
    }

    public static void LJJLI(String str, String str2, String str3, String str4, String str5, String str6) {
        HashMap map = new HashMap();
        map.put("enter_from", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put("enter_method", str2);
        }
        map.put("to_user_id", str3);
        map.put("conversation_id", str4);
        map.put("group_type", str5);
        map.put("user_role", str6);
        C1866710yZG.LJFF("enter_personal_detail", map);
    }

    public static void LJJLL(String str, String str2, String str3, String str4, String str5, Map map) {
        HashMap map2 = new HashMap();
        map2.put("conversation_id", str);
        map2.put("from_user_id", str2);
        map2.put("to_user_id", str3);
        map2.put("status", str4);
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("enter_from", str5);
        C1866710yZG.LJFF("group_chat_show_invite", map2);
    }

    public final void LJIIZILJ(final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Logger-enterPersonalDetail-enterFrom");
        sb.append(str2);
        sb.append("enterMethod");
        sb.append(str3);
        c0ff8.LIZJ(StringBuilderCache.release(sb));
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new Function1() { // from class: X.0FRP
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String strValueOf;
                C1854550yFe c1854550yFe = this.a;
                String str7 = str;
                String str8 = str2;
                String str9 = str3;
                String str10 = str4;
                String str11 = str5;
                String str12 = str6;
                IMUser iMUser = (IMUser) obj;
                c1854550yFe.getClass();
                HashMap map = new HashMap();
                map.put("to_user_id", str7);
                if (iMUser != null) {
                    if (TextUtils.equals(iMUser.getUid(), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                        strValueOf = "0";
                    } else {
                        strValueOf = String.valueOf(iMUser.getFollowStatus());
                    }
                } else {
                    strValueOf = "";
                }
                map.put("relation_tag", strValueOf);
                map.put("enter_from", str8);
                map.put("enter_method", str9);
                map.put("conversation_id", str10);
                map.put("to_conversation_id", str11);
                map.put("fans_tag", str12);
                C1866710yZG.LJFF("enter_personal_detail", map);
                return null;
            }
        });
    }

    public static void LJJLIIIJLLLLLLLZ(int i, Boolean bool, String str, String str2, String str3, Map map) {
        HashMap map2 = new HashMap();
        map2.put("conversation_id", str);
        map2.put("to_user_id", "");
        map2.put("chat_type", "group");
        map2.put("group_type", str2);
        map2.put("enter_method", str3);
        if (bool.booleanValue()) {
            if (i == GroupRole.ORDINARY.getValue()) {
                map2.put("user_role", "user");
            } else if (i == GroupRole.OWNER.getValue()) {
                map2.put("user_role", "owner");
            } else if (i == GroupRole.MANAGER.getValue()) {
                map2.put("user_role", "admin");
            }
        }
        if (map != null) {
            map2.putAll(map);
        }
        C1866710yZG.LJFF("chat_setting_click", map2);
    }

    public static void LJIJJLI(String str, int i, Boolean bool, SessionInfo sessionInfo, String str2, Map map) {
        Object obj;
        HashMap map2 = new HashMap();
        map2.put("enter_from", "chat");
        map2.put("previous_page", LJJIIJ(sessionInfo));
        map2.put("from_user_id", str);
        map2.put("to_user_id", str);
        if (sessionInfo.getLogExtras() != null && !TextUtils.isEmpty(sessionInfo.getLogExtras().get("activity_name"))) {
            map2.put("previous_page_position", sessionInfo.getLogExtras().get("activity_name"));
        } else {
            map2.put("previous_page_position", "other_places");
        }
        map2.put("enter_method", str2);
        String str3 = ProfileManager.VERSION;
        if (bool != null) {
            if (!bool.booleanValue()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map2.put("is_familiar", obj);
        }
        map2.put("follow_status", String.valueOf(i));
        if (!ConversationExtKt.LLJJIJI(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()))) {
            str3 = "0";
        }
        map2.put("from_stranger_box", str3);
        map2.put("second_previous_page", sessionInfo.getSecondPreviousPage());
        if (i == FollowActionType.FOLLOW_BACK_ACTION.getValue()) {
            map2.put("follow_type", "mutual");
        } else if (i == FollowActionType.FOLLOW_ACTION.getValue()) {
            map2.put("follow_type", "single");
        }
        Map mapLJFF = C1717280ugF.LJFF(str);
        if (!mapLJFF.isEmpty()) {
            map2.putAll(mapLJFF);
        }
        if (map != null) {
            map2.putAll(map);
        }
        PlatformAbility.LIZIZ.getAwemeMain().M0(C1740710vI2.LJ(), map2);
        C1866710yZG.LJFF("follow", map2);
    }

    public static void LJJJ(String str, String str2, String str3, boolean z, String str4, boolean z2) {
        Object obj;
        String str5;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        HashMap map = new HashMap();
        map.put("kicked_user", str2);
        map.put("conversation_id", str);
        map.put("enter_from", str3);
        String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
        if ((TextUtils.equals(strLJJJLZIJ, "creator_fans") || TextUtils.equals(strLJJJLZIJ, "fans")) && ConversationExtKt.LLJJIJIIJIL(conversationLJII)) {
            strLJJJLZIJ = "livevip";
        }
        map.put("group_type", strLJJJLZIJ);
        String str6 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_host", obj);
        map.put("from_uid", str4);
        if (!z2) {
            str6 = "0";
        }
        map.put("is_in_blacklist", str6);
        if (conversationLJII.getMember().getRole() == GroupRole.OWNER.getValue()) {
            str5 = "owner";
        } else if (conversationLJII.getMember().getRole() == GroupRole.MANAGER.getValue()) {
            str5 = "admin";
        } else {
            str5 = "";
        }
        map.put("user_role", str5);
        if (ConversationExtKt.LLLIIIIL(conversationLJII)) {
            map.put("previous_page", "group_management_page");
        }
        C1866710yZG.LJFF("kick_group", map);
    }

    public static void LJZL(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final HashMap map) {
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        ConversationExtKt.LJJII(conversationLJII, Boolean.FALSE, new Function1<List<IMUser>, Unit>() { // from class: X.0uXH
            /* JADX WARN: Removed duplicated region for block: B:28:0x00ab  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Unit invoke(java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> r9) {
                /*
                    Method dump skipped, instructions count: 368
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1711720uXH.invoke(java.lang.Object):java.lang.Object");
            }
        });
    }

    public static void LJLIIIL(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "private_chat");
        c1849320y7D.LJJIFFI("card_status", str4);
        c1849320y7D.LJJIFFI("card_type", str);
        c1849320y7D.LJIL(z ? 1 : 0, "is_invite_user");
        c1849320y7D.LJJIFFI("to_user_id", str2);
        c1849320y7D.LJJIFFI("from_user_id", str3);
        c1849320y7D.LJIL(z2 ? 1 : 0, "is_relation_exit");
        c1849320y7D.LJJIFFI("invalid_reason", str5);
        C1866710yZG.LJFF("invite_chat_card_show", c1849320y7D.builder());
    }

    public static void LJLLI(long j, boolean z, String str, String str2, int i, int i2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.valueOf(z), "is_success");
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("group_type", str2);
        c1849320y7D.LJIJJLI(j, "duration");
        c1849320y7D.LJIL(i, "code_common");
        c1849320y7D.LJIL(i2, "code_custom");
        c1849320y7D.LJJIFFI("from", str3);
        C1866710yZG.LJFF("create_group_conversation", c1849320y7D.builder());
    }

    public static void LJJIJL(int i, String str, String str2, String str3, String str4, Map map, boolean z) {
        String str5;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        map2.put("conversation_id", str);
        map2.put("enter_from", str2);
        map2.put("enter_method", str3);
        map2.put("previous_page", str4);
        map2.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
        map2.put("invite_cnt", String.valueOf(i));
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        map2.put("is_host", str5);
        C1866710yZG.LJFF("group_add_complete_click", map2);
    }

    public static void LJLI(String str, boolean z, boolean z2, String str2, String str3, String str4, String str5, String str6) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "private_chat");
        c1849320y7D.LJJIFFI("card_status", str4);
        c1849320y7D.LJJIFFI("card_type", str);
        c1849320y7D.LJIL(z ? 1 : 0, "is_invite_user");
        c1849320y7D.LJJIFFI("to_user_id", str2);
        c1849320y7D.LJJIFFI("from_user_id", str3);
        c1849320y7D.LJJIFFI("click_location", str6);
        c1849320y7D.LJJIFFI("invalid_reason", str5);
        c1849320y7D.LJIL(z2 ? 1 : 0, "is_relation_exit");
        C1866710yZG.LJFF("invite_chat_card_click", c1849320y7D.builder());
    }

    public static void LLILLJJLI(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        HashMap map2 = new HashMap();
        map2.put("enter_from", str5);
        if (!TextUtils.isEmpty(str6)) {
            map2.put("enter_method", str6);
        }
        map2.put("conversation_id", str);
        map2.put("chat_type", str2);
        map2.put("to_status", str3);
        if (!TextUtils.isEmpty(str7)) {
            map2.put("group_type", str7);
            if (TextUtils.equals(str5, "chat_setting") || TextUtils.equals(str5, "chat_more_setting")) {
                map2.put("user_role", C1754270vdu.LJFF().LJJJJLL(C1723450uqC.LIZ().LJII(str)));
            }
        }
        map2.putAll(map);
        C1866710yZG.LJFF(str4, map2);
    }

    public static void LJJLIIJ(String str, int i, String str2, String str3, Map map, String str4, String str5, String str6) {
        HashMap map2 = new HashMap();
        map2.put("conversation_id", str);
        map2.put("toast_type", "floating_layer");
        map2.put("group_type", ConversationExtKt.LJJJLZIJ(C1723450uqC.LIZ().LJII(str)));
        map2.put("follow_show_cnt", String.valueOf(i));
        map2.put("follow_auto_cnt", String.valueOf(0));
        map2.put("follow_cnt", String.valueOf(0));
        map2.put("group_create_type", str2);
        map2.put("enter_method", "offsite");
        if (str3 != null && !str3.isEmpty()) {
            map2.put("invite_from", str3);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        map2.put("enter_method", str4);
        map2.put("source", str5);
        if (str6 != null) {
            map2.put("inflow_type", str6);
        }
        C1866710yZG.LJFF("group_inflow_toast_click", map2);
    }

    public static void LJJLJLI(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, Map map) {
        HashMap map2 = new HashMap();
        map2.put("conversation_id", str);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            map2.put("from_group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
        }
        map2.put("from_user_id", str2);
        map2.put("member", String.valueOf(i));
        map2.put("chat_type", str3);
        map2.put("to_conversation_id", str4);
        map2.put("group_id", str4);
        map2.put("card_type", str5);
        if (!TextUtils.isEmpty(str6)) {
            map2.put("group_type", str6);
        }
        map2.put("group_create_type", str7);
        map2.putAll(map);
        C1866710yZG.LJFF("group_chat_confirm_join", map2);
    }

    public static void LJIIIZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        HashMap map = new HashMap();
        map.put("enter_from_merge", str);
        map.put("enter_method", str2);
        map.put("anchor_id", str4);
        map.put("room_id", str3);
        map.put("action_type", "click");
        map.put("request_id", str6);
        map.put("live_type", str7);
        map.put("function_type", str8);
        map.put("from_user_id", str5);
        map.put("from_user_type", str9);
        map.put("_params_live_platform", "live");
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
            if (mapCreateReportParams.isEmpty()) {
                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
            }
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    map.put(key, value.toString());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.Logger", "directInviteMsgShow", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1866710yZG.LJFF("livesdk_live_show", map);
    }

    public static void LJJLIL(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("conversation_id", str);
        map2.put("group_type", str2);
        map2.put("group_create_type", str3);
        map2.put("join_allowance", str4);
        map2.put("enter_method", str5);
        map2.put("source", str6);
        if (str7 != null) {
            map2.put("is_new_member", str7);
        }
        if (str8 != null) {
            map2.put("invite_from", str8);
        }
        if (str9 != null) {
            map2.put("inflow_type", str9);
        }
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                map2.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        C1866710yZG.LJFF("group_inflow_toast_show", map2);
    }

    public static void LJLJLLL(String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Map map) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("icon_type", str);
        c1849320y7D.LJJIFFI("event_type", str2);
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, str3);
        c1849320y7D.LJJIFFI("chat_type", str4);
        c1849320y7D.LJJIFFI("fans_tag", str5);
        c1849320y7D.LJIL(z ? 1 : 0, "is_recall");
        c1849320y7D.LJJIFFI("enter_from", str7);
        if (str8 != null && !str8.isEmpty()) {
            c1849320y7D.LJJIFFI("moment_enter_from", str8);
        }
        if (str6 != null && !str6.isEmpty()) {
            c1849320y7D.LJJIFFI("conversation_id", str6);
        }
        if (str9 != null && !str9.isEmpty()) {
            c1849320y7D.LJJIFFI("group_create_type", str9);
        }
        if (str10 != null && !str10.isEmpty()) {
            c1849320y7D.LJJIFFI("group_create_type_new", str10);
        }
        if (str11 != null && !str11.isEmpty()) {
            c1849320y7D.LJJIFFI("group_category", str11);
        }
        if (map != null && !map.isEmpty()) {
            c1849320y7D.LJIIZILJ(map);
        }
        C1866710yZG.LJFF("long_press_message", c1849320y7D.builder());
    }

    public static void LJJJI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Long l, String str12, HashMap<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("emoji_name_list", str6);
        map2.put("emoji_id_list", str7);
        map2.put("chat_type", str5);
        map2.put("search_query", str10);
        map2.put("to_user_id", str9);
        map2.put("conversation_id", str8);
        map2.put("emoji_show_source", str);
        map2.put("emoji_click_source", str2);
        map2.put("leave_type", str4);
        map2.put("click_emoji_id", str3);
        map2.put("search_log_id", str11);
        map2.put("show_duration", String.valueOf(l));
        map2.put("is_successfully_show_combine_emoji", str12);
        map2.put("is_from_cache", map.get("is_from_cache"));
        C1866710yZG.LJFF("auto_emoji_leave", map2);
    }
}
