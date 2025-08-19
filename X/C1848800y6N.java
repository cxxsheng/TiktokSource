package X;

import O.O;
import X.C1866710yZG;
import Y.ACallableS410S0100000_23;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.SettingsQuickAlbumBehaviorTrack;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPublicGroupCreateMobFix;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDbReportConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.TaskListItem;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.setting.ImFrescoPreloadMobSamplingRateSettings;
import com.ss.android.ugc.aweme.im.sdk.setting.ImGetUserIoAsyncMobSamplingSettings;
import com.ss.android.ugc.aweme.im.sdk.setting.ImGetUserIoSyncMobSamplingSettings;
import com.ss.android.ugc.aweme.im.sdk.setting.ImGetUserV2SyncMobCacheSamplingSettings;
import com.ss.android.ugc.aweme.im.sdk.setting.ImGetUserV2SyncMobSamplingSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.sharer.ui.SerializableMap;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS2S1310000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0y6N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848800y6N {
    public static final String LIZ;

    @JvmStatic
    public static final void LJJIJIL() {
        C1866710yZG.LJFF("create_group_enter_search", C1866710yZG.LIZLLL().builder());
    }

    static {
        Intrinsics.checkNotNullExpressionValue(new C1848800y6N().getClass().getSimpleName(), "getSimpleName(...)");
        LIZ = "initial_enter_method";
    }

    public static String LJ() {
        FragmentActivity fragmentActivity;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) topActivity;
        } else {
            fragmentActivity = null;
        }
        C579310Mh4.LIZJ().getClass();
        if (C1736950vBy.LJI(fragmentActivity, false, true)) {
            return "chat_room";
        }
        C579310Mh4.LIZJ().getClass();
        if (C1736950vBy.LJIIIIZZ(fragmentActivity)) {
            return "session_list";
        }
        return "others";
    }

    @JvmStatic
    public static final String LJII(IMContact iMContact) {
        if (iMContact == null) {
            return "";
        }
        if (iMContact instanceof IMUser) {
            return "user";
        }
        if (!(iMContact instanceof IMConversation) || ((IMConversation) iMContact).getConversationType() != IMEnum.ConversationType.GROUP_CHAT) {
            return "";
        }
        return "group";
    }

    public static boolean LJIIIIZZ(String str) {
        if (!Intrinsics.areEqual(str, "inspire_share_publish_panel") && !Intrinsics.areEqual(str, "flash_mob") && !Intrinsics.areEqual(str, "sf_publish_task_inspire_share_publish")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJIIJ(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        C1866710yZG.LJFF("album_enter_click", c1849320y7D.builder());
    }

    public static void LJJIJIIJI(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", str);
        C1866710yZG.LJFF("create_group_cell_click", c1849320y7D.builder());
    }

    public static void LJJJJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("conversation_id", str);
        map.put("enter_method", "guide_card");
        C1866710yZG.LJFF("group_add_click", map);
    }

    public static String LJFF(IMUser iMUser) {
        List<Long> roleIds;
        if (iMUser != null && (roleIds = iMUser.getRoleIds()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : roleIds) {
                long jLongValue = ((Number) obj).longValue();
                if (jLongValue == 19 || jLongValue == 8) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(String.valueOf(((Number) it.next()).longValue()));
            }
            String strLIZ = C0MS0.LIZ(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "listToString(...)");
            return strLIZ;
        }
        return "";
    }

    public static void LJIIL(String cid) {
        String str;
        String strLJIL;
        String str2;
        String strLJJJLZIJ;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("conversation_id", cid);
        if (conversationLJII != null) {
            if (conversationLJII.isGroupChat()) {
                strLJIL = "0";
            } else {
                strLJIL = ConversationExtKt.LJIL(conversationLJII);
            }
        } else {
            strLJIL = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", strLJIL);
        if (conversationLJII != null && conversationLJII.isFolded()) {
            str2 = "folding_box";
        } else {
            str2 = "message";
        }
        c1849320y7D.LJJIFFI("enter_from", str2);
        c1849320y7D.LJJIFFI("enter_method", "long_press");
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(cid);
        if (conversationLJII2 != null) {
            strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII2);
        } else {
            strLJJJLZIJ = "";
        }
        c1849320y7D.LJJIFFI("group_type", strLJJJLZIJ);
        C1866710yZG.LJFF("cell_delete_entry_click", c1849320y7D.builder());
    }

    public static InterfaceC559030LpS LIZLLL(Conversation conversation) {
        boolean z;
        String str;
        Integer numValueOf;
        String str2;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (conversation != null && conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            z = true;
        } else {
            z = false;
        }
        String conversationId = null;
        if (z) {
            str = "private";
        } else if (conversation != null && conversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversation));
            String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversation);
            if (strLJJIJIIJIL == null) {
                strLJJIJIIJIL = "0";
            }
            c1849320y7D.LJJIFFI("group_create_type", strLJJIJIIJIL);
            if (conversation != null) {
                Member member = conversation.getMember();
                if (member != null) {
                    numValueOf = Integer.valueOf(member.getRole());
                } else {
                    numValueOf = null;
                }
                int value = GroupRole.OWNER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value) {
                    str2 = "owner";
                } else {
                    int value2 = GroupRole.MANAGER.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value2) {
                        str2 = "admin";
                    } else {
                        str2 = "user";
                    }
                }
                c1849320y7D.LJJIFFI("user_role", str2);
                String strLJJJI = ConversationExtKt.LJJJI(conversation);
                if (strLJJJI != null) {
                    c1849320y7D.LJJIFFI("group_category", strLJJJI);
                }
            }
            str = "group";
        } else {
            str = "";
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("chat_type", str);
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        c1849320y7D2.LJJIFFI("conversation_id", conversationId);
        return c1849320y7D2;
    }

    @JvmStatic
    public static final void LJJIJL(int i, String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i + 1, "index");
        c1849320y7D.LJJIFFI("click_type", str);
        C1866710yZG.LJFF("create_group_select_search_result", c1849320y7D.builder());
    }

    public static void LJJIJLIJ(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("enter_method", str2);
        C1866710yZG.LJFF("click_create_public_group_entry", c1849320y7D.builder());
    }

    public static void LJJIL(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("enter_method", str2);
        C1866710yZG.LJFF("show_create_public_group_entry", c1849320y7D.builder());
    }

    public static void LJJJIL(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", str);
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, str2);
        C1866710yZG.LJFF("doing_what_reply_button", c1849320y7D.builder());
    }

    public static void LJJLIL(long j, String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("page_name", pageName);
        c1849320y7D.LJIJJLI(j, "enter_rank");
        C1866710yZG.LJFF("livestream_window_play_show", c1849320y7D.builder());
    }

    public static void LJJZZIII(String str, String str2) {
        C1866710yZG.LJFF("chat_pk_emoji_click", MapsKt__MapsKt.mapOf(TuplesKt.to("group_type", str2), TuplesKt.to("chat_type", str)));
    }

    @JvmStatic
    public static final void LJLLLL(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJIL(i, "show_cnt");
        C1866710yZG.LJFF("show_group_list", c1849320y7D.builder());
    }

    public static void LJZI(String conversationId, String enterType) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        HashMap map = new HashMap();
        map.put("conversation_id", conversationId);
        map.put("enter_type", enterType);
        C1866710yZG.LJFF("show_stranger_report_button", map);
    }

    @JvmStatic
    public static final void LLFZ(String eventType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            str = "open";
        } else {
            str = "install";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("action_type", str);
        C1866710yZG.LJFF(eventType, c1849320y7D.builder());
    }

    public static void LIZJ(InterfaceC559030LpS interfaceC559030LpS, Bundle bundle) {
        try {
            interfaceC559030LpS.LJIIZILJ(C1837340xnt.LIZIZ(bundle, "share_icon_flip_params"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.LoggerKt", "fillMobParamsFromShareIcon", "org/json/JSONException", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.SHARE, O.C("fillMobParamsIfNotNull: ", e.getMessage()));
        }
    }

    public static void LJIIIZ(int i, String str) {
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("to_user_id", str);
        map.put("enter_method", "label_click");
        map.put("to_status", String.valueOf(i));
        C1866710yZG.LJFF("accept_manage_setting", map);
    }

    public static void LJIJJ(String conversationId, boolean z) {
        long jLJ;
        String str;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (z) {
            jLJ = -1;
        } else {
            jLJ = C1754620veT.LJ(conversationId);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        if (z) {
            str = "group";
        } else {
            str = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        if (jLJ > 0) {
            c1849320y7D.LJIJJLI(jLJ, "to_user_id");
        }
        C1866710yZG.LJFF("chat_voice_click", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJIJJLI(String clickType, String keyWords) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(keyWords, "keyWords");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("click_type", clickType);
        c1849320y7D.LJJIFFI("keywords", keyWords);
        C1866710yZG.LJFF("click_edit_keywords_reply", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJIII(String clickType, String keyWords) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(keyWords, "keyWords");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("click_type", clickType);
        c1849320y7D.LJJIFFI("keywords", keyWords);
        C1866710yZG.LJFF("click_keywords_reply_settings", c1849320y7D.builder());
    }

    public static void LJJIIJ(String conversationId, String enterFrom) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        C1849320y7D c1849320y7D = (C1849320y7D) LIZLLL(conversationLJII);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
        C1866710yZG.LJFF("click_remove_group_member", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJIZ(String processName, String funName) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        Intrinsics.checkNotNullParameter(funName, "funName");
        C1866710yZG.LJFF("cross_process", MapsKt__MapsKt.mapOf(TuplesKt.to("process_name", processName), TuplesKt.to("fun_name", funName)));
    }

    @JvmStatic
    public static final void LJJJJIZL(String eventType, String actionType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", eventType);
        if (Intrinsics.areEqual(eventType, "click")) {
            jSONObject.put("action_type", actionType);
        }
        C1866710yZG.LJI("livesdk_co_play_offsite_invite_popup", jSONObject);
    }

    @JvmStatic
    public static final void LJJJJJL(String str, boolean z) {
        String str2;
        if (Math.random() > ((Number) ImFrescoPreloadMobSamplingRateSettings.LIZ.getValue()).doubleValue()) {
            return;
        }
        Pair[] pairArr = new Pair[2];
        if (z) {
            str2 = "disk";
        } else {
            str2 = "memory";
        }
        pairArr[0] = TuplesKt.to("type", str2);
        pairArr[1] = TuplesKt.to("scene_tag", str);
        C1866710yZG.LJFF("im_image_preload", MapsKt__MapsKt.mapOf(pairArr));
    }

    public static void LJJL(String conversationId, String actionType) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("action_type", actionType);
        C1866710yZG.LJFF("group_shield_cell", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJLIIJ(String message, String messageId) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("error_msg", message);
        c1849320y7D.LJJIFFI("message_id", messageId);
        C1866710yZG.LJFF("live_time_parse_error", c1849320y7D.builder());
    }

    public static void LJLIL(String conversationId, String category) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(category, "category");
        C1849320y7D c1849320y7D = (C1849320y7D) LIZLLL(C1723450uqC.LIZ().LJII(conversationId));
        c1849320y7D.LJJIFFI("enter_from", "chat_setting");
        c1849320y7D.LJJIFFI("category", category);
        C1866710yZG.LJFF("select_chat_history_category", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJLZ(int i, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJIL(i, "group_create_type");
        c1849320y7D.LJJIFFI("enter_method", "long_press");
        C1866710yZG.LJFF("show_group_quick_access_toolbar", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJZ(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("to_user_id", str);
        c1849320y7D.LJJIFFI("enter_method", "chat");
        c1849320y7D.LJJIFFI("chat_type", str2);
        C1866710yZG.LJFF("show_quick_shoot_reply", c1849320y7D.builder());
    }

    public static void LL(String conversationId, String hintType) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(hintType, "hintType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("chat_type", "private");
        c1849320y7D.LJIJJLI(C1754620veT.LJ(conversationId), "to_user_id");
        c1849320y7D.LJJIFFI("hint_type", hintType);
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) null);
        C1866710yZG.LJFF("chat_cell_hint_show", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LLF(String source, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("source", source);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("allowed", str);
        C1866710yZG.LJFF("top_online_fetch", MapsKt__MapsKt.mapOf(pairArr));
    }

    @JvmStatic
    public static final void LLFFF(String str, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1866710yZG.LJFF("student_identity_verify_popup", MapsKt__MapsKt.mapOf(TuplesKt.to("conversation_id", str), TuplesKt.to("event_type", eventType)));
    }

    public static void LLIIII(String chatType, String str) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        C1866710yZG.LJFF("chat_friend_card_notice_show", MapsKt__MapsKt.mapOf(TuplesKt.to("conversation_id", str), TuplesKt.to("chat_type", chatType)));
    }

    public static void LLIILII(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("reward_type", str);
        c1849320y7D.LJJIFFI("conversation_id", str2);
        C1866710yZG.LJFF("new_group_reward_notice_show", c1849320y7D.builder());
    }

    public static void LIZIZ(Conversation conversation, Map map) {
        Integer numValueOf;
        String str;
        Member member;
        Intrinsics.checkNotNullParameter(map, "map");
        if (conversation != null && (member = conversation.getMember()) != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            str = "owner";
        } else {
            int value2 = GroupRole.MANAGER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                str = "admin";
            } else {
                str = "user";
            }
        }
        ((HashMap) map).put("user_role", str);
    }

    public static void LJLJJI(int i, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        for (int i2 = 0; i2 < i; i2++) {
            Bundle extras = sharePackage.getExtras();
            String string = extras.getString("enter_from");
            long j = extras.getLong("emoji_resource_id");
            String string2 = extras.getString("author_id");
            String string3 = extras.getString(Scene.SCENE_SERVICE);
            String string4 = extras.getString("enter_method");
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", string);
            c1849320y7D.LJIJJLI(j, "emoji_set_id");
            c1849320y7D.LJJIFFI("emoji_author_id", string2);
            c1849320y7D.LJJIFFI("platform", "chat_merge");
            c1849320y7D.LJJIFFI("share_mode", "normal_share");
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, string3);
            c1849320y7D.LJJIFFI("enter_method", string4);
            C1866710yZG.LJFF("share_emoji", c1849320y7D.builder());
        }
    }

    @JvmStatic
    public static final void LJJIFFI(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_category", str);
        c1849320y7D.LJJIFFI("group_create_type", str2);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        C1866710yZG.LJFF("click_group_profile_pic", c1849320y7D.builder());
    }

    public static void LJJJLIIL(String event, String str, Map map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("conversation_id", str));
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        C1866710yZG.LJFF(event, mapMutableMapOf);
    }

    @JvmStatic
    public static final void LJJJLZIJ(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("enter_from", str2);
        c1849320y7D.LJJIFFI("click_type", str3);
        C1866710yZG.LJFF("im_group_invite_panel_click", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJLIIIJJI(int i, long j, boolean z) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(j, "cost");
        c1849320y7D.LJIL(z ? 1 : 0, "is_success");
        c1849320y7D.LJIL(i, "error_code");
        C1866710yZG.LJFF("im_media_check_error", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJLILLLLZI(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_category", str);
        c1849320y7D.LJJIFFI("group_create_type", str2);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        C1866710yZG.LJFF("select_group_profile_pic", c1849320y7D.builder());
    }

    public static void LJJII(String conversationId, String enterFrom, String platform) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(platform, "platform");
        C1849320y7D c1849320y7D = (C1849320y7D) LIZLLL(C1723450uqC.LIZ().LJII(conversationId));
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("platform", platform);
        C1866710yZG.LJFF("click_im_group_invite_panel", c1849320y7D.builder());
    }

    public static void LJJIJIIJIL(String str, String str2, Map map) {
        HashMap map2 = new HashMap();
        if (str != null) {
            map2.put("enter_method", str);
        }
        if (str2 != null) {
            map2.put("enter_from", str2);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        C1866710yZG.LJFF("create_group_click", map2);
    }

    public static void LJJJZ(String conversationId, String enterFrom, String groupNum) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupNum, "groupNum");
        C1849320y7D c1849320y7D = (C1849320y7D) LIZLLL(C1723450uqC.LIZ().LJII(conversationId));
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("group_chat_id", groupNum);
        C1866710yZG.LJFF("im_group_id_click", c1849320y7D.builder());
    }

    public static void LJJLI(String enterFrom, String conversationId, String actionType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("action_type", actionType);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        C1866710yZG.LJFF("group_shield_icon", c1849320y7D.builder());
    }

    public static void LJJLIIIJ(String enterFrom, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str2);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("enter_method", str);
        C1866710yZG.LJFF("group_wx_invite_click", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJLIIIJLLLLLLLZ(IMContact inviteUser, String fromUid, String str) {
        IMUser iMUser;
        String uid;
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        Intrinsics.checkNotNullParameter(inviteUser, "inviteUser");
        HashMap map = new HashMap();
        map.put("from_uid", fromUid);
        if (inviteUser instanceof IMUser) {
            iMUser = (IMUser) inviteUser;
        } else {
            iMUser = null;
        }
        if (iMUser == null || (uid = iMUser.getUid()) == null) {
            uid = "";
        }
        map.put("invite_uid", uid);
        if (str == null) {
            str = "";
        }
        map.put("conversation_id", str);
        C1866710yZG.LJFF("invite_blacklist_user_click", map);
    }

    public static void LJJLJ(Integer num, Long l, String str) {
        C1866710yZG.LJFF("manage_member_notice", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", str), TuplesKt.to("con_short_id", String.valueOf(l)), TuplesKt.to("user_type", String.valueOf(num))));
    }

    public static void LJLJI(Conversation conversation, SessionInfo sessionInfo, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C20553215Nv.LIZIZ.LJIJJLI().LJIIL(conversation.getConversationId(), new ALambdaS2S1310000_12(true, (boolean) conversation, (Conversation) sessionInfo, (SessionInfo) eventName, (String) null, (Map<String, String>) 0));
    }

    @JvmStatic
    public static final void LJZL(String conversationId, String hintType, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(hintType, "hintType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("hint_type", hintType);
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        C1866710yZG.LJFF("chat_cell_hint_click", c1849320y7D.builder());
    }

    public static void LLFII(String enterFrom, String actionType, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("action_type", actionType);
        c1849320y7D.LJJIFFI("click_button", str);
        C1866710yZG.LJFF("visual_message_reply", c1849320y7D.builder());
    }

    public static void LLII(String str, String str2, String str3) {
        C1866710yZG.LJFF("chat_friend_card_notice_click", MapsKt__MapsKt.mapOf(TuplesKt.to("conversation_id", str2), TuplesKt.to("chat_type", str), TuplesKt.to("button_name", str3)));
    }

    public static void LJIILLIIL(String conversationId, boolean z, boolean z2) {
        long jLJ;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (z) {
            jLJ = -1;
        } else {
            jLJ = C1754620veT.LJ(conversationId);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        if (z) {
            str = "group";
        } else {
            str = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        if (z2) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_efficient", str2);
        if (jLJ > 0) {
            c1849320y7D.LJIJJLI(jLJ, "to_user_id");
        }
        C1866710yZG.LJFF("chat_location_click", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJJ(long j, String tag, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(map, "map");
        Lazy lazy = ImDbReportConfigSetting.LIZIZ;
        if (((ImDbReportConfigSetting.ReportConfig) lazy.getValue()).getFullReport() || Math.random() < ((ImDbReportConfigSetting.ReportConfig) lazy.getValue()).getReportRate()) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("tag", tag);
            c1849320y7D.LJIJJLI(System.currentTimeMillis() - j, "cost_time");
            c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
            C1866710yZG.LJFF("im_db_op_cost", c1849320y7D.builder());
        }
    }

    public static void LJJJJZI(long j, String str, Map map) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        if (j > 0) {
            c1849320y7D.LJIJJLI(j, "duration");
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c1849320y7D.LJJIFFI((String) entry.getKey(), (String) entry.getValue());
            }
        }
        C1866710yZG.LJFF("group_code_panel_show", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJLJJL(SharePackage sharePackage, String str, Long l) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Bundle extras = sharePackage.getExtras();
        String string = extras.getString("enter_from");
        long j = extras.getLong("emoji_resource_id");
        String string2 = extras.getString("author_id");
        String string3 = extras.getString("enter_method");
        String string4 = extras.getString(Scene.SCENE_SERVICE);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", string);
        c1849320y7D.LJIJJLI(j, "emoji_set_id");
        c1849320y7D.LJJIFFI("emoji_author_id", string2);
        c1849320y7D.LJJIFFI("platform", "chat_merge");
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, string4);
        c1849320y7D.LJJIFFI("enter_method", string3);
        if (str != null) {
            c1849320y7D.LJJIFFI("conversation_id", str);
        }
        if (l != null) {
            c1849320y7D.LJIJJLI(l.longValue(), "to_user_id");
        }
        C1866710yZG.LJFF("share_emoji_success", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJLL(String actionType, String conversationId, String str) {
        String strValueOf;
        String str2;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        long jLJ = C1754620veT.LJ(conversationId);
        if (jLJ > 0) {
            strValueOf = String.valueOf(jLJ);
            str2 = "private";
        } else {
            strValueOf = "";
            str2 = "group";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", actionType);
        c1849320y7D.LJJIFFI("chat_type", str2);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("to_user_id", strValueOf);
        c1849320y7D.LJJIFFI("content_type", str);
        C1866710yZG.LJFF("im_share_mini_app_card", c1849320y7D.builder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final Map<String, String> LJI(SharePackage sharePackage, List<IMContact> contactList, Map<String, String> map) {
        Map map2;
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        if (sharePackage == null) {
            return new LinkedHashMap();
        }
        String string = sharePackage.getExtras().getString("platform", "chat");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("platform", string);
        c1849320y7D.LJJIFFI("group_id", sharePackage.getExtras().getString("aid"));
        c1849320y7D.LJJIFFI("from_group_id", sharePackage.getExtras().getString("from_group_id"));
        c1849320y7D.LJJIFFI("author_id", sharePackage.getExtras().getString("author_id"));
        c1849320y7D.LJJIFFI("enter_from", sharePackage.getExtras().getString("enter_from"));
        c1849320y7D.LJJIFFI("conversation_id", C1748520vUd.LJ(contactList).toString());
        c1849320y7D.LJIL(contactList.size(), "chat_cnt");
        c1849320y7D.LIZ.appendParam(map);
        Map<String, String> mapBuilder = c1849320y7D.builder();
        String string2 = sharePackage.getExtras().getString("vs_room_log_params");
        if (string2 != null && string2.length() != 0 && (map2 = (Map) GsonUtil.LJFF(string2, new TypeToken<Map<String, ? extends String>>() { // from class: X.01ng
        }.getType())) != null) {
            for (Map.Entry entry : map2.entrySet()) {
                CharSequence charSequence = (CharSequence) entry.getValue();
                if (charSequence != null && charSequence.length() != 0) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    mapBuilder.put(key, value);
                }
            }
        }
        return mapBuilder;
    }

    public static void LJIJ(String str, GroupUpgradeInfoResponse groupUpgradeInfoResponse, int i) {
        int i2;
        List<TaskListItem> taskList;
        Object next;
        List<TaskListItem> taskList2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        String strRelease = "";
        if (groupUpgradeInfoResponse != null && (taskList2 = groupUpgradeInfoResponse.getTaskList()) != null) {
            i2 = 0;
            for (TaskListItem taskListItem : taskList2) {
                Integer taskStatus = taskListItem.getTaskStatus();
                if (taskStatus == null || taskStatus.intValue() != 1) {
                    i2++;
                    if (i2 > 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(',');
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(taskListItem.getTaskName());
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
        } else {
            i2 = 0;
        }
        Integer taskStatus2 = null;
        if (groupUpgradeInfoResponse != null && (taskList = groupUpgradeInfoResponse.getTaskList()) != null) {
            Iterator<T> it = taskList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Integer taskType = ((TaskListItem) next).getTaskType();
                    if (taskType != null && taskType.intValue() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TaskListItem taskListItem2 = (TaskListItem) next;
            if (taskListItem2 != null) {
                taskStatus2 = taskListItem2.getTaskStatus();
            }
        }
        String strValueOf = String.valueOf(taskStatus2);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("verify_status", strValueOf);
        c1849320y7D.LJIL(i2, "item_cnt");
        c1849320y7D.LJJIFFI("item_name", strRelease);
        c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
        c1849320y7D.LJIL(i, "upgrade_level");
        C1866710yZG.LJFF("chat_upgrade_enter", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJIILIIL(String str, String str2, String str3, String str4) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_category", str);
        c1849320y7D.LJJIFFI("group_create_type", str2);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("group_type", str4);
        C1866710yZG.LJFF("change_group_profile_pic", c1849320y7D.builder());
    }

    public static void LJJIIJZLJL(String showType, String clickType, String str, String str2) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1866710yZG.LJFF("close_friends_card_click", MapsKt__MapsKt.mapOf(TuplesKt.to("show_type", showType), TuplesKt.to("click_type", clickType), TuplesKt.to("user_id", str), TuplesKt.to("to_user_id", str2)));
    }

    public static void LJJIIZ(String showType, String str, String str2, boolean z) {
        String str3;
        Intrinsics.checkNotNullParameter(showType, "showType");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("show_type", showType);
        pairArr[1] = TuplesKt.to("user_id", str);
        pairArr[2] = TuplesKt.to("to_user_id", str2);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[3] = TuplesKt.to("is_expired", str3);
        C1866710yZG.LJFF("close_friends_card_show", MapsKt__MapsKt.mapOf(pairArr));
    }

    public static void LJJIIZI(String str, String str2, String str3, String str4) {
        C1866710yZG.LJFF("chat_product_click", MapsKt__MapsKt.mapOf(TuplesKt.to("conversation_id", str), TuplesKt.to("group_type", str2), TuplesKt.to("status", str3), TuplesKt.to("is_group_owner", str4)));
    }

    public static void LJJJI(String scene, String str, int i, Long l) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
        c1849320y7D.LJIL(i, "status");
        c1849320y7D.LJJIFFI("error_code", str);
        c1849320y7D.LJI(l, "req_duration");
        C1866710yZG.LJFF("im_damu_emoji_image_tech", c1849320y7D.builder());
    }

    public static void LJJLIIIIJ(String enterFrom, String conversationId, String actionType, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("action_type", actionType);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJ("button_name", str);
        C1866710yZG.LJFF("group_shield_popup", c1849320y7D.builder());
    }

    public static void LJJLJLI(String enterFrom, String enterMethod, String eventType, String otherGroupCnt) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(otherGroupCnt, "otherGroupCnt");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        c1849320y7D.LJJIFFI("event_type", eventType);
        c1849320y7D.LJJIFFI("other_group_cnt", otherGroupCnt);
        C1866710yZG.LJFF("my_other_group_entrance", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJZ(int i, String aweType, String str, boolean z) {
        Intrinsics.checkNotNullParameter(aweType, "aweType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", "friend");
        c1849320y7D.LJJIFFI("awe_type", aweType);
        c1849320y7D.LJIL(i + 1, "index");
        c1849320y7D.LJJIFFI("click_type", "button");
        c1849320y7D.LJJIFFI("content_type", str);
        if (z) {
            c1849320y7D.LJJIFFI("from_homepage_familiar", ProfileManager.VERSION);
        }
        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJLIIIL(String str, String str2, String str3, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_category", str);
        c1849320y7D.LJJIFFI("group_create_type", str2);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("status", status);
        C1866710yZG.LJFF("save_group_profile_pic_response", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LLD(long j, long j2, long j3, String evntTye) {
        Intrinsics.checkNotNullParameter(evntTye, "evntTye");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(j, "message_id");
        c1849320y7D.LJIJJLI(j2, "card_id");
        c1849320y7D.LJIJJLI(j3, "article_id");
        C1866710yZG.LJFF(evntTye, c1849320y7D.builder());
    }

    public static void LLI(String str, String str2, String str3, String str4) {
        C1866710yZG.LJFF("chat_group_notice_click", MapsKt__MapsKt.mapOf(TuplesKt.to("chat_type", str), TuplesKt.to("to_user_id", str2), TuplesKt.to("conversation_id", str3), TuplesKt.to("chat_game_type", "group_photo"), TuplesKt.to("notice_type", str4)));
    }

    public static void LLIFFJFJJ(String str, String str2, String str3, String str4) {
        C1866710yZG.LJFF("chat_group_notice_show", MapsKt__MapsKt.mapOf(TuplesKt.to("chat_type", str), TuplesKt.to("to_user_id", str2), TuplesKt.to("conversation_id", str3), TuplesKt.to("chat_game_type", "group_photo"), TuplesKt.to("notice_type", str4)));
    }

    public static void LLIIL(String str, String str2, String str3, String str4) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("media_type", str);
        c1849320y7D.LJJIFFI("s_key", str2);
        c1849320y7D.LJJIFFI("t_key", str3);
        c1849320y7D.LJJIFFI("vid", str4);
        C1866710yZG.LJFF("im_media_upload_check", c1849320y7D.builder());
    }

    public static void LLIILZL(String str, String str2, String str3, String str4) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("media_type", str2);
        c1849320y7D.LJJIFFI("notice_type", str3);
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("to_user_id", str4);
        C1866710yZG.LJFF("chat_call_ringtone_notice_show", c1849320y7D.builder());
    }

    public static void LLILL(String conversationId, String chatType, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        HashMap map = new HashMap();
        map.put("chat_type", chatType);
        map.put("conversation_id", conversationId);
        map.put("enter_from", enterFrom);
        if (str != null) {
            map.put("enter_type", str);
        }
        C1866710yZG.LJFF("chat_report_click", map);
    }

    public static void LJLIIL(String eventName, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", str);
        c1849320y7D.LJJIFFI("chat_type", "group");
        c1849320y7D.LJJIFFI("conversation_id", str2);
        c1849320y7D.LJI(Boolean.FALSE, "is_stranger");
        c1849320y7D.LJJIFFI("is_school_recommend", ProfileManager.VERSION);
        if (str3.length() != 0) {
            c1849320y7D.LJJIFFI("enter_from", str3);
        }
        c1849320y7D.LJJIFFI("group_type", "school_group");
        C1866710yZG.LJFF(eventName, c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJLLLLLL(String type, Conversation conversation, String groupType, String str) {
        String conversationId;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversation));
        c1849320y7D.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversation));
        c1849320y7D.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation));
        c1849320y7D.LJJIFFI("owner_id", ConversationExtKt.LJJJJZ(conversation));
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("type", type);
        c1849320y7D.LJJIFFI("group_type", groupType);
        if (str != null) {
            c1849320y7D.LJJIFFI("user_role", str);
        }
        c1849320y7D.LJJIFFI("ab_exp", ProfileManager.VERSION);
        C1866710yZG.LJFF("show_group_notice_banner", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJJJJ(String fromUid, String conversationId, List inviteUids, boolean z) {
        boolean z2;
        String str;
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        Intrinsics.checkNotNullParameter(inviteUids, "inviteUids");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        HashMap map = new HashMap();
        map.put("from_uid", fromUid);
        AFLambdaS377S0000000_19 toLogString = AFLambdaS377S0000000_19.get$arr$(385);
        Intrinsics.checkNotNullParameter(toLogString, "toLogString");
        if (inviteUids.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strSubstring = "";
        if (!z2) {
            StringBuilder sb = new StringBuilder();
            Iterator it = inviteUids.iterator();
            while (it.hasNext()) {
                sb.append((String) toLogString.invoke(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() != 0) {
                strSubstring = string.substring(0, string.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
        }
        map.put("invite_uid", strSubstring);
        map.put("conversation_id", conversationId);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_all_in_blacklist", str);
        C1866710yZG.LJFF("forbid_invite_enter_group", map);
    }

    @JvmStatic
    public static final void LJLLL(Conversation conversation, GeneralFloatingBar generalFloatingBar, int i, Integer num) {
        String conversationId;
        Map<String, String> mobExtra;
        String str;
        Member member;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversation));
        c1849320y7D.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversation));
        c1849320y7D.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation));
        c1849320y7D.LJJIFFI("owner_id", ConversationExtKt.LJJJJZ(conversation));
        Integer numValueOf = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversation));
        if (generalFloatingBar != null) {
            mobExtra = generalFloatingBar.getMobExtra();
        } else {
            mobExtra = null;
        }
        c1849320y7D.LIZ.appendParam(mobExtra);
        if (conversation != null && (member = conversation.getMember()) != null) {
            numValueOf = Integer.valueOf(member.getRole());
        }
        int value = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            str = "owner";
        } else {
            int value2 = GroupRole.MANAGER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                str = "manager";
            } else {
                str = "member";
            }
        }
        c1849320y7D.LJJIFFI("user_role", str);
        if (i == 0) {
            c1849320y7D.LJJIFFI("type", "multiple");
        }
        c1849320y7D.LJJIFFI("ab_exp", ProfileManager.VERSION);
        if (num != null) {
            c1849320y7D.LJIL(num.intValue(), "awe_type");
        }
        C1866710yZG.LJFF("show_group_notice_banner", c1849320y7D.builder());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final void LJLJLLL(SharePackage sharePackage, String str, List<IMContact> contactList, Map<String, String> map) {
        int i;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        if (CommonExtKt.LJJIII(sharePackage)) {
            if (!contactList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : contactList) {
                    if (obj instanceof IMUser) {
                        arrayList.add(obj);
                    }
                }
                String string = C1748520vUd.LJ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList)).toString();
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "system_upload");
                c1849320y7D.LJJIFFI("enter_method", "system_upload");
                c1849320y7D.LJJIFFI("platform", "chat");
                c1849320y7D.LJJIFFI("conversation_id", C1748520vUd.LJ(contactList).toString());
                c1849320y7D.LJJIFFI("to_user_id", string);
                c1849320y7D.LJIL(contactList.size(), "chat_cnt");
                c1849320y7D.LIZ.appendParam(map);
                C1866710yZG.LJFF("share_video_to_chat_system_upload", c1849320y7D.builder());
            }
            return;
        }
        String itemType = sharePackage.getItemType();
        switch (itemType.hashCode()) {
            case -1709545048:
                if (itemType.equals("live_episode")) {
                    Map<String, String> mapLJI = LJI(sharePackage, contactList, null);
                    Bundle extras = sharePackage.getExtras();
                    SerializableMap serializableMap = new SerializableMap();
                    serializableMap.setMap(mapLJI);
                    extras.putSerializable("vs_log_map", serializableMap);
                    C1866710yZG.LJFF("vs_video_share_to_chat", LJI(sharePackage, contactList, map));
                    C1866710yZG.LJFF("vs_livesdk_share_to_chat", LJI(sharePackage, contactList, map));
                    break;
                }
                break;
            case -1567554875:
                if (itemType.equals("close_friend")) {
                    LJLLJ(sharePackage, str, contactList, map);
                    break;
                }
                break;
            case -913038159:
                if (itemType.equals("story_video") && !contactList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : contactList) {
                        if (obj2 instanceof IMUser) {
                            arrayList2.add(obj2);
                        }
                    }
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                    String string2 = C1748520vUd.LJ(mutableList).toString();
                    C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D2.LJJIFFI("enter_from", "message");
                    c1849320y7D2.LJJIFFI("forward_from", sharePackage.getExtras().getString("enter_from"));
                    c1849320y7D2.LJJIFFI("to_user_id", string2);
                    c1849320y7D2.LJIL(mutableList.size(), "forward_to_private_cnt");
                    c1849320y7D2.LJIL(contactList.size() - mutableList.size(), "forward_to_group_cnt");
                    if (str.length() == 0) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    c1849320y7D2.LJIL(i ^ 1, "is_with_text");
                    c1849320y7D2.LIZ.appendParam(map);
                    C1866710yZG.LJFF("forward_video_to_chat", c1849320y7D2.builder());
                    break;
                }
                break;
            case -493561241:
                if (itemType.equals("playlet")) {
                    LJLLJ(sharePackage, str, contactList, map);
                    break;
                }
                break;
            case 93227207:
                if (itemType.equals("aweme")) {
                    LJLLJ(sharePackage, str, contactList, map);
                    break;
                }
                break;
        }
    }

    @JvmStatic
    public static final void LJLLJ(SharePackage sharePackage, String str, List<IMContact> contactList, Map<String, String> map) {
        int i;
        String str2;
        String string;
        String str3;
        String str4;
        IMConversation iMConversation;
        Integer num;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        String string2 = sharePackage.getExtras().getString("enter_method");
        if (!Intrinsics.areEqual(string2, "long_press") && !Intrinsics.areEqual(string2, "long_press_more") && !Intrinsics.areEqual(string2, "outside_share_more") && !Intrinsics.areEqual(string2, "download_more") && !Intrinsics.areEqual(string2, "share_after_publish") && !Intrinsics.areEqual(string2, "im_forward") && !Intrinsics.areEqual(string2, InterfaceC1843170xxI.LIZ) && !Intrinsics.areEqual(string2, "share_like_video") && !Intrinsics.areEqual(string2, "share_mine_video") && !Intrinsics.areEqual(string2, "click_share_to_friend") && !Intrinsics.areEqual(string2, "coin_share_video_bottom_btn")) {
            string2 = "more_button";
        }
        String str5 = "chat";
        String string3 = sharePackage.getExtras().getString("platform", "chat");
        if (!TextUtils.equals(string3, "chat_list") || Intrinsics.areEqual(sharePackage.getExtras().getString("panel_type"), "publish_share_panel") || Intrinsics.areEqual(sharePackage.getExtras().getString("select_panel_v2"), "select_panel_v2")) {
            str5 = string3;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("platform", str5);
        c1849320y7D.LJJIFFI("group_id", sharePackage.getExtras().getString("aid"));
        c1849320y7D.LJJIFFI("from_group_id", sharePackage.getExtras().getString("from_group_id"));
        c1849320y7D.LJJIFFI("author_id", sharePackage.getExtras().getString("author_id"));
        c1849320y7D.LJJIFFI("enter_from", sharePackage.getExtras().getString("enter_from"));
        c1849320y7D.LJJIFFI("conversation_id", C1748520vUd.LJ(contactList).toString());
        c1849320y7D.LJIL(contactList.size(), "chat_cnt");
        c1849320y7D.LJIL(sharePackage.getExtras().getInt("aweme_type"), "aweme_type");
        if (str.length() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        c1849320y7D.LJIL(i ^ 1, "is_with_text");
        c1849320y7D.LJJIFFI("enter_method", string2);
        c1849320y7D.LJJIFFI("log_pb", sharePackage.getExtras().getString("log_pb"));
        c1849320y7D.LJJIFFI("to_user_id", C1748520vUd.LJIIIIZZ(contactList).toString());
        c1849320y7D.LJJIFFI("playlet_id", sharePackage.getExtras().getString("playlet_id"));
        c1849320y7D.LJJIFFI("panel_type", sharePackage.getExtras().getString("panel_type"));
        c1849320y7D.LJIL(C1748520vUd.LJI(contactList), "top_chat_cnt");
        String string4 = sharePackage.getExtras().getString("recent_share_cnt");
        String str6 = "0";
        if (string4 == null) {
            string4 = "0";
        }
        c1849320y7D.LJJIFFI("recent_share_cnt", string4);
        if (!platformAbility.getShare().isContactListContainFlow(contactList)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_flow", str2);
        c1849320y7D.LJIL(platformAbility.getAccount().getCurUser().negativeSocialUserType, "negative_social_user_type");
        if (C1737140vCH.LIZ(awemeExtractAwemeFromSharePackage)) {
            c1849320y7D.LJIIZILJ(platformAbility.getFamiliarFeed().LJFF(awemeExtractAwemeFromSharePackage));
        }
        if (awemeExtractAwemeFromSharePackage == null || (num = awemeExtractAwemeFromSharePackage.categoryDa) == null || (string = num.toString()) == null) {
            string = "null";
        }
        c1849320y7D.LJJIFFI("category_da", string);
        if (awemeExtractAwemeFromSharePackage == null || !awemeExtractAwemeFromSharePackage.isStory()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_story", str3);
        if (sharePackage.getExtras().getString("poi_id") != null) {
            c1849320y7D.LJJIFFI("poi_id", sharePackage.getExtras().getString("poi_id"));
            c1849320y7D.LJJIFFI("poi_type", sharePackage.getExtras().getString("poi_type"));
            String string5 = sharePackage.getExtras().getString("poi_city");
            if (!TextUtils.isEmpty(string5)) {
                c1849320y7D.LJJIFFI("poi_city", string5);
                String string6 = sharePackage.getExtras().getString("poi_device_samecity");
                if (TextUtils.isEmpty(string6)) {
                    if (platformAbility.getPoi().LIZ(string5)) {
                        str6 = ProfileManager.VERSION;
                    }
                    c1849320y7D.LJJIFFI("poi_device_samecity", str6);
                } else {
                    c1849320y7D.LJJIFFI("poi_device_samecity", string6);
                }
            }
            c1849320y7D.LJJIFFI("poi_label_type", sharePackage.getExtras().getString("poi_label_type"));
            c1849320y7D.LJJIFFI("poi_backend_type", sharePackage.getExtras().getString("poi_backend_type"));
        }
        if (!TextUtils.isEmpty(sharePackage.getExtras().getString("product_type"))) {
            c1849320y7D.LJJIFFI("product_type", sharePackage.getExtras().getString("product_type"));
        }
        if (!TextUtils.isEmpty(sharePackage.getExtras().getString("product_bizline"))) {
            c1849320y7D.LJJIFFI("product_bizline", sharePackage.getExtras().getString("product_bizline"));
        }
        if (!TextUtils.isEmpty(sharePackage.getExtras().getString("life_share_ext"))) {
            c1849320y7D.LJJIFFI("life_share_ext", sharePackage.getExtras().getString("life_share_ext"));
        }
        if (!TextUtils.isEmpty(sharePackage.getExtras().getString("clue_is_biz_account"))) {
            c1849320y7D.LJJIFFI("clue_is_biz_account", sharePackage.getExtras().getString("clue_is_biz_account"));
        }
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"im_forward", "share_like_video", "share_mine_video", "long_press"}).contains(string2) && contactList.size() == 1) {
            IMContact iMContact = contactList.get(0);
            if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && iMConversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                str4 = "group";
            } else {
                str4 = "private";
            }
            c1849320y7D.LJJIFFI("chat_type", str4);
        }
        c1849320y7D.LJIIZILJ(map);
        LIZJ(c1849320y7D, sharePackage.getExtras());
        Bundle extras = sharePackage.getExtras();
        try {
            c1849320y7D.LJIIZILJ(C1837340xnt.LIZIZ(extras, "start_share_params"));
            c1849320y7D.LJIL(extras.getBoolean("is_select_mark_time_share") ? 1 : 0, "share_with_timestamp");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.LoggerKt", "fillMobParamsFromMarkTimeShare", "org/json/JSONException", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.SHARE, O.C("fillMobParamsIfNotNull: ", e.getMessage()));
        }
        C1866710yZG.LJFF("share_video_to_chat", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LLIIIZ(boolean z, String source, UserRequestParam.Scene scene, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LLIIIJ(z, source, scene, "db", z2, j, 0, 0);
    }

    @JvmStatic
    public static final void LJIILJJIL(Integer num, String str, String str2, String str3, String str4) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_category", str);
        c1849320y7D.LJJIFFI("group_create_type", str2);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("profile_pic_type", str4);
        c1849320y7D.LJI(num, "color_type");
        C1866710yZG.LJFF("change_group_profile_pic_success", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJIILL(int i, String event, String conversationId, String str, String str2) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("group_type", str);
        c1849320y7D.LJJIFFI("anchor_type", str2);
        c1849320y7D.LJIL(i, "message_cnt");
        C1866710yZG.LJFF(event, c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJI(String ownerId, String conversationId, String groupType, String type, String clickType) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("owner_id", ownerId);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("group_type", groupType);
        c1849320y7D.LJJIFFI("type", type);
        c1849320y7D.LJJIFFI("click_type", clickType);
        C1866710yZG.LJFF("click_group_notice_banner_dialog", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJJJL(long j, int i, long j2, long j3, boolean z) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(j, "duration");
        c1849320y7D.LJI(Boolean.valueOf(z), "is_success");
        c1849320y7D.LJIL(i, "avatar_type");
        c1849320y7D.LJIJJLI(j2, "draw_time");
        c1849320y7D.LJIJJLI(j3, "upload_time");
        C1866710yZG.LJFF("group_avatar_update", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJJJLL(String conversationId, String str, String hintType, HashMap extra, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(hintType, "hintType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("group_type", str);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_host", str2);
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) extra);
        c1849320y7D.LJJIFFI("hint_type", hintType);
        C1866710yZG.LJFF("chat_cell_hint_click", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJZZI(int i, String type, String aweType, String str, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(aweType, "aweType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", type);
        c1849320y7D.LJJIFFI("awe_type", aweType);
        c1849320y7D.LJIL(i + 1, "index");
        c1849320y7D.LJJIFFI("content_type", str);
        if (z) {
            c1849320y7D.LJJIFFI("from_homepage_familiar", ProfileManager.VERSION);
        }
        C1866710yZG.LJFF("online_board_cell_show", c1849320y7D.builder());
    }

    public static void LJLI(String str, String str2, String str3, String str4, String str5) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("chat_type", str2);
        c1849320y7D.LJJIFFI("is_own_bullet", str3);
        c1849320y7D.LJJIFFI("play_status", str4);
        c1849320y7D.LJJIFFI("comment_words", str5);
        C1866710yZG.LJFF("bullet_comment_play", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJLLILLLL(String str, String str2, String str3, String str4, String str5) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_id", str);
        c1849320y7D.LJJIFFI("author_id", str2);
        c1849320y7D.LJJIFFI("target_id", str3);
        c1849320y7D.LJJIFFI("remind_type", str4);
        c1849320y7D.LJJIFFI("notice_text", str5);
        C1866710yZG.LJFF("share_risk_remind_bar_show", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LLFF(final String event, final String str, final String str2, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(event, "event");
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.utils.LoggerKt$logUserActiveStatusShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int i;
                String str3;
                JSONObject jSONObject = new JSONObject();
                try {
                    if (z2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("online_dot", i);
                    jSONObject.put("online_status", str);
                    jSONObject.put("to_user_id", str2);
                    if (z) {
                        str3 = "group";
                    } else {
                        str3 = "personal";
                    }
                    jSONObject.put("chat_type", str3);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.LoggerKt$logUserActiveStatusShow$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
                C1866710yZG.LJI(event, jSONObject);
                return Unit.INSTANCE;
            }
        };
        if (C503630JiI.LIZ()) {
            ImTask.callInBackground("logUserActiveStatusShow", new ACallableS410S0100000_23((Function0) function0, 18));
        } else {
            function0.invoke();
        }
    }

    public static void LJIJI(String conversationId, String mediaType, String clickFrom, String isOnline, boolean z) {
        long jLJ;
        String str;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(isOnline, "isOnline");
        if (z) {
            jLJ = -1;
        } else {
            jLJ = C1754620veT.LJ(conversationId);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        if (z) {
            str = "group";
        } else {
            str = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        if (jLJ > 0) {
            c1849320y7D.LJIJJLI(jLJ, "to_user_id");
        }
        c1849320y7D.LJJIFFI("click_from", clickFrom);
        c1849320y7D.LJJIFFI("media_type", mediaType);
        c1849320y7D.LJJIFFI("is_online", isOnline);
        C1866710yZG.LJFF("chat_video_call_click", c1849320y7D.builder());
    }

    public static void LJL(String showEvent, String cid, Map map, String str, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(showEvent, "showEvent");
        Intrinsics.checkNotNullParameter(cid, "cid");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", cid);
        c1849320y7D.LJJIFFI("group_create_type", C1838840xqJ.LIZIZ.LIZJ().LIZJ(cid));
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        c1849320y7D.LJIL(i, "is_host");
        c1849320y7D.LJJ("share_type", str);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c1849320y7D.LJJIFFI((String) entry.getKey(), (String) entry.getValue());
            }
        }
        C1866710yZG.LJFF(showEvent, c1849320y7D.builder());
    }

    public static void LLIIJLIL(int i, String str, int i2, int i3, List list) {
        int i4;
        int i5;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str);
        c1849320y7D.LJIL(i, "send_cnt");
        c1849320y7D.LJIL(i2, "un_choose_cnt");
        c1849320y7D.LJIL(i3, "choose_cnt");
        if (((Boolean) SettingsQuickAlbumBehaviorTrack.LIZ.getValue()).booleanValue()) {
            int i6 = 0;
            if (list != null) {
                Iterator it = list.iterator();
                int i7 = 0;
                i5 = 0;
                while (it.hasNext()) {
                    int type = ((MediaModel) it.next()).getType();
                    if (type != 0) {
                        if (type != 1) {
                            if (type == 2) {
                                i5++;
                            }
                        } else {
                            i6++;
                        }
                    } else {
                        i7++;
                    }
                }
                i4 = i6;
                i6 = i7;
            } else {
                i4 = 0;
                i5 = 0;
            }
            c1849320y7D.LJIL(i6, "send_cnt_pic");
            c1849320y7D.LJIL(i4, "send_cnt_video");
            c1849320y7D.LJIL(i5, "send_cnt_gif");
        }
        C1866710yZG.LJFF("im_album_media_send", c1849320y7D.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIZILJ(java.lang.String r12, boolean r13, boolean r14, boolean r15, java.lang.Boolean r16) {
        /*
            java.lang.String r0 = "conversationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r4 = r0.LJII(r12)
            r3 = 0
            if (r4 == 0) goto Ld7
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJIJIL(r4)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            r0 = 1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJILJIL(r4, r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L21:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r8)
            if (r0 == 0) goto Lbf
            java.lang.String r10 = "ai_private"
        L2b:
            if (r13 == 0) goto Ld1
        L2d:
            r1 = -1
        L2f:
            java.lang.String r7 = "1"
            java.lang.String r6 = "0"
            if (r15 == 0) goto Lbc
            r9 = r7
        L36:
            X.0LpS r5 = X.C1866710yZG.LIZLLL()
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0uoM r11 = r0.getEnterprise()
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C0FQE.LIZIZ()
            boolean r0 = r11.isEnterpriseVerified(r0)
            if (r0 == 0) goto Lba
            r11 = r7
        L4b:
            X.0y7D r5 = (X.C1849320y7D) r5
            java.lang.String r0 = "is_bluev"
            r5.LJJIFFI(r0, r11)
            java.lang.String r0 = "conversation_id"
            r5.LJJIFFI(r0, r12)
            java.lang.String r0 = "chat_type"
            r5.LJJIFFI(r0, r10)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r8)
            if (r0 == 0) goto L79
            java.lang.String r3 = "format_owner_id"
            if (r4 == 0) goto L74
            java.util.Map r0 = r4.getLocalExt()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L76
        L74:
            java.lang.String r0 = ""
        L76:
            r5.LJJIFFI(r3, r0)
        L79:
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L84
            java.lang.String r0 = "to_user_id"
            r5.LJIJJLI(r1, r0)
        L84:
            if (r14 == 0) goto L8b
            java.lang.String r0 = "album_preview"
            r5.LJJIFFI(r0, r9)
        L8b:
            r2 = r16
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r8)
            java.lang.String r1 = "album_preview_permission"
            if (r0 == 0) goto Lae
            r5.LJJIFFI(r1, r7)
        L98:
            if (r14 == 0) goto Lab
            java.lang.String r1 = "open"
        L9c:
            java.lang.String r0 = "to_status"
            r5.LJJIFFI(r0, r1)
            java.util.Map r1 = r5.builder()
            java.lang.String r0 = "chat_more_click"
            X.C1866710yZG.LJFF(r0, r1)
            return
        Lab:
            java.lang.String r1 = "close"
            goto L9c
        Lae:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L98
            r5.LJJIFFI(r1, r6)
            goto L98
        Lba:
            r11 = r6
            goto L4b
        Lbc:
            r9 = r6
            goto L36
        Lbf:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r0 == 0) goto Lc9
            java.lang.String r10 = "ai_role"
            goto L2b
        Lc9:
            if (r13 == 0) goto Lcf
            java.lang.String r10 = "group"
            goto L2d
        Lcf:
            java.lang.String r10 = "private"
        Ld1:
            long r1 = X.C1754620veT.LJ(r12)
            goto L2f
        Ld7:
            r1 = r3
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1848800y6N.LJIIZILJ(java.lang.String, boolean, boolean, boolean, java.lang.Boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LJJJJZ(String conversationId, String str, String hintType, HashMap extra, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(hintType, "hintType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("group_type", str);
        c1849320y7D.LJJIFFI("chat_type", "group");
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_host", str2);
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) extra);
        c1849320y7D.LJJIFFI("hint_type", hintType);
        Map<String, String> mapBuilder = c1849320y7D.builder();
        for (Map.Entry entry : C1711950uXe.LIZ(conversationId, null).entrySet()) {
            try {
                if (!mapBuilder.containsKey(entry.getKey())) {
                    mapBuilder.put(entry.getKey(), entry.getValue());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.LoggerKt", "lgrcha3celhins", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        C1866710yZG.LJFF("chat_cell_hint_show", mapBuilder);
    }

    public static void LJIIJJI(int i, String source, String str, String str2, String str3, boolean z) {
        int i2;
        Intrinsics.checkNotNullParameter(source, "source");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("source", source);
        c1849320y7D.LJJIFFI("text", str);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        c1849320y7D.LJIL(i2, "is_recommend");
        c1849320y7D.LJIL(i, "index");
        if (str2 != null) {
            c1849320y7D.LJJIFFI("log_id", str2);
        }
        if (str3 != null) {
            c1849320y7D.LJJIFFI("group_id", str3);
        }
        C1866710yZG.LJFF("im_aweme_fast_emoji_show", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJLIIIJILLIZJL(String str, String str2, String str3, String str4, String str5, String str6) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("msg_type", str4);
        c1849320y7D.LJJIFFI(PushMessageHelper.ERROR_TYPE, str5);
        c1849320y7D.LJJIFFI("msg_id", str6);
        c1849320y7D.LJJIFFI("local_md5", str);
        c1849320y7D.LJJIFFI("remote_md5", str2);
        c1849320y7D.LJJIFFI("oid", str3);
        C1866710yZG.LJFF("im_media_check_error", c1849320y7D.builder());
    }

    public static void LLILIL(String hangupCode, String str, String str2, String str3, String chatType, String conversationId) {
        Intrinsics.checkNotNullParameter(hangupCode, "hangupCode");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("media_type", str2);
        c1849320y7D.LJJIFFI("hangup_code", hangupCode);
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("chat_type", chatType);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("to_user_id", str3);
        C1866710yZG.LJFF("chat_call_notice_show", c1849320y7D.builder());
    }

    public static void LJJJLL(String event, String str, boolean z, Map map, String str2, String str3) {
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap map2 = new HashMap();
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        map2.put("conversation_id", str4);
        map2.put("status", str2);
        if (str3 != null) {
            map2.put("share_type", str3);
        }
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        map2.put("is_host", str5);
        map2.put("group_create_type", C1838840xqJ.LIZIZ.LIZJ().LIZJ(str));
        if (map != null) {
            map2.putAll(map);
        }
        C1866710yZG.LJFF(event, map2);
    }

    @JvmStatic
    public static final void LJJLIIIJJIZ(String str, String str2, String str3, boolean z, String str4, boolean z2) {
        String str5;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (str3 == null || str3.length() == 0) {
            str3 = "im_story";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("shoot_way", str3);
        c1849320y7D.LJIL(z ? 1 : 0, "is_sync_daily");
        if (z2) {
            str5 = "group";
        } else {
            str5 = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str5);
        if (str != null && str.length() != 0) {
            c1849320y7D.LJJIFFI("entrance", str);
        }
        if (str2 != null && str2.length() != 0) {
            c1849320y7D.LJJIFFI("content_source", str2);
        }
        if (str4 != null && str4.length() != 0) {
            c1849320y7D.LJJIFFI("content_type", str4);
        }
        C1866710yZG.LJFF("im_publish", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJLLI(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_id", str);
        c1849320y7D.LJJIFFI("author_id", str2);
        c1849320y7D.LJJIFFI("target_id", str3);
        c1849320y7D.LJJIFFI("remind_type", str4);
        c1849320y7D.LJJIFFI("notice_text", str5);
        c1849320y7D.LJI(Boolean.valueOf(z), "enter");
        c1849320y7D.LJI(Boolean.valueOf(z2), "close");
        C1866710yZG.LJFF("share_risk_remind_bar_click", c1849320y7D.builder());
    }

    public static void LLIIIILZ(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C1866710yZG.LJFF("multiple_enter_group_notice", MapsKt__MapsKt.mapOf(TuplesKt.to("chat_type", str), TuplesKt.to("conversation_id", str2), TuplesKt.to("notice_cnt", str3), TuplesKt.to("action_type", str4), TuplesKt.to("group_category", str5), TuplesKt.to("group_create_type", str6), TuplesKt.to("group_create_type_new", str7)));
    }

    public static void LJJLL(String eventName, int i, String str, String str2, Conversation conversation, DynamicAreaInfoResponse dynamicAreaInfoResponse, SessionInfo sessionInfo) {
        String str3;
        String conversationId;
        String enterFromForMob;
        Integer numLJJZ;
        String schema;
        String queryParameter;
        String previousPage;
        String conversationId2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        String str4 = "";
        switch (i) {
            case 1:
                str3 = "enter_shop";
                break;
            case 2:
                str3 = "enter_window";
                break;
            case 3:
                str3 = "live";
                break;
            case 4:
                str3 = "urge_for_live";
                break;
            case 5:
                str3 = "new_work";
                break;
            case 6:
                str3 = "urge_for_update";
                break;
            case 7:
                str3 = "fans_group";
                break;
            default:
                str3 = "";
                break;
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("show_type", str3);
        }
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            map.put("group_type", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            map.put("to_user_id", str2);
        }
        if (Intrinsics.areEqual("group_top_function_area_click", eventName)) {
            map.put("chat_type", "group");
            if (conversation == null || (conversationId2 = conversation.getConversationId()) == null) {
                conversationId2 = "";
            }
            map.put("conversation_id", conversationId2);
            map.put("owner_id", ConversationExtKt.LJJJJZ(conversation));
            map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        }
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        map.put("conversation_id", conversationId);
        if (sessionInfo == null || (enterFromForMob = sessionInfo.getEnterFromForMob()) == null) {
            enterFromForMob = "";
        }
        map.put("enter_from", enterFromForMob);
        if (sessionInfo != null && (previousPage = sessionInfo.getPreviousPage()) != null) {
            str4 = previousPage;
        }
        map.put("previous_page", str4);
        if (dynamicAreaInfoResponse != null && (numLJJZ = dynamicAreaInfoResponse.LJJZ()) != null && numLJJZ.intValue() == 2 && (schema = dynamicAreaInfoResponse.getSchema()) != null && schema.length() > 0 && (queryParameter = Uri.parse(schema).getQueryParameter("microapp_params")) != null) {
            try {
                JSONObject jSONObject = new JSONObject(queryParameter);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.LoggerKt", "logOnDynamicAreaEvent", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
            }
        }
        C1866710yZG.LJFF(eventName, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJLJJLL(int r14, com.ss.android.ugc.aweme.im.service.model.IMContact r15, com.ss.android.ugc.aweme.feed.model.Aweme r16, boolean r17, java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1848800y6N.LJLJJLL(int, com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033 A[PHI: r0 r1 r2 r8 r10 r11 r15
      0x0033: PHI (r0v21 java.lang.Boolean) = (r0v22 java.lang.Boolean), (r0v28 java.lang.Boolean) binds: [B:8:0x0031, B:50:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r1v21 java.lang.String) = (r1v22 java.lang.String), (r1v23 java.lang.String) binds: [B:8:0x0031, B:50:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r2v4 java.lang.String) = (r2v5 java.lang.String), (r2v6 java.lang.String) binds: [B:8:0x0031, B:50:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r8v3 java.lang.String) = (r8v5 java.lang.String), (r8v6 java.lang.String) binds: [B:8:0x0031, B:50:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r10v1 int) = (r10v2 int), (r10v3 int) binds: [B:8:0x0031, B:50:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r11v2 java.lang.String) = (r11v3 java.lang.String), (r11v4 java.lang.String) binds: [B:8:0x0031, B:50:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r15v2 java.lang.Float) = (r15v3 java.lang.Float), (r15v4 java.lang.Float) binds: [B:8:0x0031, B:50:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJLJL(java.lang.Integer r16, com.ss.android.ugc.aweme.im.service.model.IMContact r17, com.ss.android.ugc.aweme.feed.model.Aweme r18, boolean r19, java.lang.String r20, java.lang.String r21, java.util.HashMap r22) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1848800y6N.LJLJL(java.lang.Integer, com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, java.lang.String, java.lang.String, java.util.HashMap):void");
    }

    @JvmStatic
    public static final void LLIIIJ(boolean z, String source, UserRequestParam.Scene scene, String str, boolean z2, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LLIIIL(z, source, scene, str, true, z2, j, true, i, i2);
    }

    public static void LIZ(int i, String conversationId, String isHost, String enterMethod, int i2, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(isHost, "isHost");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HashMap map = new HashMap();
        map.put("add_cnt", String.valueOf(i));
        map.put("conversation_id", conversationId);
        map.put("invite_cnt", String.valueOf(i2));
        map.put("group_type", LiveAudienceAvatarConfig.DEFAULT);
        map.put("is_host", isHost);
        if (str != null) {
            map.put("enter_from", str);
        }
        if (str2 != null) {
            map.put("group_create_type", str2);
        }
        map.put("enter_method", enterMethod);
        if (str3 != null) {
            map.put("chat_game_type", str3);
        }
        C1866710yZG.LJFF("group_add_complete_click", map);
    }

    @JvmStatic
    public static final void LJJLIIIJLJLI(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3) {
        String str6;
        String str7;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("user_id", str);
        if (z) {
            str6 = "group";
        } else {
            str6 = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str6);
        c1849320y7D.LJJIFFI("last_emoji_id", str2);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("effect_name", str4);
        c1849320y7D.LJJIFFI("effect_type", str5);
        String str8 = ProfileManager.VERSION;
        c1849320y7D.LJJIFFI("show_success", ProfileManager.VERSION);
        if (!z2) {
            str7 = "0";
        } else {
            str7 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_last_message", str7);
        if (!z3) {
            str8 = "0";
        }
        c1849320y7D.LJJIFFI("is_self", str8);
        C1866710yZG.LJFF("effect_show", c1849320y7D.builder());
    }

    public static void LLILII(int i, String conversationId, String enterMethod, String iconType, String groupId, String userRole, String str, String str2) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(userRole, "userRole");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        c1849320y7D.LJJIFFI("icon_type", iconType);
        c1849320y7D.LJJIFFI("group_id", groupId);
        c1849320y7D.LJJIFFI("user_role", userRole);
        c1849320y7D.LJIL(i, "awe_type");
        c1849320y7D.LJJIFFI("anchor_id", str);
        c1849320y7D.LJJIFFI("appointment_id", str2);
        C1866710yZG.LJFF("top_message_confirm", c1849320y7D.builder());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cf  */
    /* JADX WARN: Type inference failed for: r0v52, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJLJLJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r10, java.lang.String r11, java.util.Set r12, java.util.Set r13, boolean r14, boolean r15, java.util.HashMap r16, int r17) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1848800y6N.LJLJLJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.lang.String, java.util.Set, java.util.Set, boolean, boolean, java.util.HashMap, int):void");
    }

    public static void LLIIZ(String str, String str2, LinkedHashMap linkedHashMap, boolean z, String str3, String clickFrom, String str4, String str5, Map map) {
        String str6;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : linkedHashMap.entrySet()) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                Map.Entry entry = (Map.Entry) obj;
                sb.append((String) entry.getKey());
                sb.append(',');
                sb2.append(entry.getValue());
                sb2.append(',');
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
                sb.deleteCharAt(sb.length() - 1);
            }
            if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == ',') {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", DigestUtils.md5Hex(str));
            c1849320y7D.LJJIFFI("md5", str2);
            c1849320y7D.LJJIFFI("emoji_name", sb.toString());
            c1849320y7D.LJJIFFI("cnt", sb2.toString());
            if (str3 == null) {
                str3 = "chat";
            }
            c1849320y7D.LJJIFFI("enter_from", str3);
            c1849320y7D.LJJIFFI("click_from", clickFrom);
            long jLJ = C1754620veT.LJ(str);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(jLJ);
            sb3.append("");
            c1849320y7D.LJJIFFI("to_user_id", StringBuilderCache.release(sb3));
            c1849320y7D.LJJIFFI("chat_type", str4);
            c1849320y7D.LJJIFFI("emoji_log_id", str5);
            if (z) {
                str6 = "only_emoji";
            } else {
                str6 = "text";
            }
            c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, str6);
            c1849320y7D.LJIIZILJ(map);
            C1866710yZG.LJFF("send_emoji", c1849320y7D.builder());
        }
    }

    @JvmStatic
    public static final void LLIIIL(boolean z, String source, UserRequestParam.Scene scene, String str, boolean z2, boolean z3, long j, boolean z4, int i, int i2) {
        Object obj;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean zAreEqual = Intrinsics.areEqual(str, "cache");
        String str2 = ProfileManager.VERSION;
        if (zAreEqual) {
            if (Math.random() < ((Number) ImGetUserV2SyncMobCacheSamplingSettings.LIZ.getValue()).doubleValue()) {
                Pair[] pairArr = new Pair[8];
                if (!z) {
                    str2 = "0";
                }
                pairArr[0] = TuplesKt.to("success", str2);
                pairArr[1] = TuplesKt.to("source", source);
                pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, scene.getMobName());
                pairArr[3] = TuplesKt.to("from", "cache");
                pairArr[4] = TuplesKt.to("time_cost", String.valueOf(j));
                pairArr[5] = TuplesKt.to("page", LJ());
                pairArr[6] = TuplesKt.to("input_count", String.valueOf(i));
                pairArr[7] = TuplesKt.to("output_count", String.valueOf(i2));
                C1866710yZG.LJFF("im_get_user_v2", MapsKt__MapsKt.mapOf(pairArr));
                return;
            }
            return;
        }
        if (Math.random() < ((Number) ImGetUserV2SyncMobSamplingSettings.LIZ.getValue()).doubleValue()) {
            Pair[] pairArr2 = new Pair[8];
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr2[0] = TuplesKt.to("success", obj);
            pairArr2[1] = TuplesKt.to("source", source);
            pairArr2[2] = TuplesKt.to(Scene.SCENE_SERVICE, scene.getMobName());
            pairArr2[3] = TuplesKt.to("from", str);
            pairArr2[4] = TuplesKt.to("time_cost", String.valueOf(j));
            pairArr2[5] = TuplesKt.to("page", LJ());
            pairArr2[6] = TuplesKt.to("input_count", String.valueOf(i));
            pairArr2[7] = TuplesKt.to("output_count", String.valueOf(i2));
            C1866710yZG.LJFF("im_get_user_v2", MapsKt__MapsKt.mapOf(pairArr2));
        }
        if (z3) {
            if (z2 && z4) {
                if (Math.random() < ((Number) ImGetUserIoSyncMobSamplingSettings.LIZ.getValue()).doubleValue()) {
                    Pair[] pairArr3 = new Pair[7];
                    pairArr3[0] = TuplesKt.to("source", source);
                    if (!z) {
                        str2 = "0";
                    }
                    pairArr3[1] = TuplesKt.to("success", str2);
                    pairArr3[2] = TuplesKt.to("from", str);
                    pairArr3[3] = TuplesKt.to("time_cost", String.valueOf(j));
                    pairArr3[4] = TuplesKt.to("page", LJ());
                    pairArr3[5] = TuplesKt.to("input_count", String.valueOf(i));
                    pairArr3[6] = TuplesKt.to("output_count", String.valueOf(i2));
                    C1866710yZG.LJFF("im_get_user_io", MapsKt__MapsKt.mapOf(pairArr3));
                    return;
                }
                return;
            }
            return;
        }
        if (z2 || !z4) {
            return;
        }
        if (Math.random() >= ((Number) ImGetUserIoAsyncMobSamplingSettings.LIZ.getValue()).doubleValue()) {
            return;
        }
        Pair[] pairArr4 = new Pair[7];
        pairArr4[0] = TuplesKt.to("source", source);
        if (!z) {
            str2 = "0";
        }
        pairArr4[1] = TuplesKt.to("success", str2);
        pairArr4[2] = TuplesKt.to("from", str);
        pairArr4[3] = TuplesKt.to("time_cost", String.valueOf(j));
        pairArr4[4] = TuplesKt.to("page", LJ());
        pairArr4[5] = TuplesKt.to("input_count", String.valueOf(i));
        pairArr4[6] = TuplesKt.to("output_count", String.valueOf(i2));
        C1866710yZG.LJFF("im_get_user_io_async", MapsKt__MapsKt.mapOf(pairArr4));
    }

    @JvmStatic
    public static final void LJIL(String ownerId, String conversationId, String str, String clickType, String groupType, String str2, Map<String, String> map, String str3, Integer num, String str4, String str5) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LIZ.appendParam(map);
        c1849320y7D.LJJIFFI("owner_id", ownerId);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("click_type", clickType);
        c1849320y7D.LJJIFFI("group_type", groupType);
        c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
        c1849320y7D.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
        c1849320y7D.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
        if (str2 != null) {
            c1849320y7D.LJJIFFI("user_role", str2);
        }
        if (str3 != null) {
            c1849320y7D.LJJIFFI("group_id", str3);
        }
        c1849320y7D.LJI(num, "awe_type");
        if (str4 != null) {
            c1849320y7D.LJJIFFI("anchor_id", str4);
        }
        if (str5 != null) {
            c1849320y7D.LJJIFFI("appointment_id", str5);
        }
        if (str != null) {
            c1849320y7D.LJJIFFI("type", str);
        }
        c1849320y7D.LJJIFFI("ab_exp", ProfileManager.VERSION);
        C1866710yZG.LJFF("click_group_notice_banner", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJJJ(int i, int i2, String event, String productId, String shopId, String groupOwnerId, String couponId, String conversationId, String str, String groupType, String enterFrom, String couponStatus, String couponType) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(groupOwnerId, "groupOwnerId");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(couponStatus, "couponStatus");
        Intrinsics.checkNotNullParameter(couponType, "couponType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("EVENT_ORIGIN_FEATURE", "TEMAI");
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("product_id", productId);
        c1849320y7D.LJJIFFI("shop_id", shopId);
        c1849320y7D.LJJIFFI("author_id", groupOwnerId);
        c1849320y7D.LJJIFFI("coupon_id", couponId);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("group_type", groupType);
        c1849320y7D.LJJIFFI("status", couponStatus);
        c1849320y7D.LJJIFFI("coupon_type", couponType);
        c1849320y7D.LJIL(i, "msg_type");
        c1849320y7D.LJIL(i2, "awe_type");
        C1866710yZG.LJFF(event, c1849320y7D.builder());
    }

    public static void LJJIJ(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, Map map, int i) {
        String str12;
        String str13;
        String str14 = str10;
        String str15 = str9;
        String str16 = str8;
        String str17 = str7;
        String str18 = str6;
        String str19 = str5;
        String str20 = str11;
        String str21 = str4;
        Boolean bool2 = bool;
        String str22 = str3;
        Map map2 = null;
        if ((i & 4) != 0) {
            str22 = null;
        }
        if ((i & 8) != 0) {
            str21 = null;
        }
        if ((i & 16) != 0) {
            str19 = null;
        }
        if ((i & 32) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i & 64) != 0) {
            str18 = null;
        }
        if ((i & 256) != 0) {
            str17 = null;
        }
        if ((i & 512) != 0) {
            str16 = null;
        }
        if ((i & 2048) != 0) {
            str15 = null;
        }
        if ((i & 4096) != 0) {
            str14 = null;
        }
        if ((i & 8192) != 0) {
            str20 = null;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            map2 = map;
        }
        if (((Boolean) IMPublicGroupCreateMobFix.LIZ.getValue()).booleanValue()) {
            C1838840xqJ.LIZIZ.create().LIZ(new C1838900xqP(str, str2, str22, str21, str19, bool2, str18, null, str17, str16, null, str15, str14, str20, null, null, map2));
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("conversation_id", str);
        map3.put("chat_type", "group");
        map3.put("master_id", C0FQE.LIZ());
        map3.put("status", str2);
        String str23 = LIZ;
        if (str22 == null) {
            str12 = "";
        } else {
            str12 = str22;
        }
        map3.put(str23, str12);
        map3.put("enter_method", str22);
        map3.put("enter_from", str21);
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool2, bool3)) {
            str13 = ProfileManager.VERSION;
        } else {
            str13 = "0";
        }
        map3.put("is_invite_weixin_friend", str13);
        if (Intrinsics.areEqual(bool2, bool3)) {
            map3.put("user_cnt", ProfileManager.VERSION);
        }
        if (str17 != null) {
            map3.put("user_cnt", str17);
        }
        if (str19 != null) {
            map3.put("is_share_to_group", str19);
        }
        if (str18 == null || str18.length() == 0) {
            str18 = LiveAudienceAvatarConfig.DEFAULT;
        }
        map3.put("group_type", str18);
        if (!TextUtils.isEmpty(null)) {
            map3.put("recommend_reason", null);
        }
        if (str16 != null && str16.length() != 0) {
            map3.put("group_id", str16);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str15)) {
            map3.put("group_create_type", str15);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str14)) {
            map3.put("group_create_type_new", str14);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str20)) {
            map3.put("group_category", str20);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(null)) {
            map3.put("is_show_at_profile", null);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(null)) {
            map3.put("group_name", null);
        }
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                if (!map3.containsKey(entry.getKey())) {
                    map3.put(entry.getKey(), entry.getValue());
                }
            }
        }
        C1866710yZG.LJFF("create_group", map3);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLIIIJL(java.lang.String r18, boolean r19, boolean r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, int r27, java.lang.String r28, com.bytedance.im.core.model.Message r29, X.C1732900v5R r30, int r31) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1848800y6N.LJJLIIIJL(java.lang.String, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, com.bytedance.im.core.model.Message, X.0v5R, int):void");
    }
}
