package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.abtest.ImChatShareVideoPlaySuccessMonitorSetting;
import com.ss.android.ugc.aweme.im.share.abtest.ImShareListCompleteMonitorSetting;
import com.ss.android.ugc.aweme.im.share.abtest.ImShareSendMessageSuccessMonitorSetting;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0y4Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847670y4Y {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static List LIZ() {
        List<C1842020xvR> listLIZJ;
        ArrayList arrayList = new ArrayList();
        if (C1754050vdY.LJ().LIZ.getInt("last_share_sort_result_correct", -1) > 0) {
            IMLog2.LIZJ(IMModuleTag.SHARE, "getAbnormalArray: abnormal sorted");
            C1849480y7T c1849480y7TLJJJJI = C1754050vdY.LJ().LJJJJI();
            if (c1849480y7TLJJJJI == null || (listLIZJ = c1849480y7TLJJJJI.LIZJ()) == null || listLIZJ.isEmpty()) {
                arrayList.add("recommend");
            }
        }
        if (C1754050vdY.LJ().LIZ.getBoolean("last_mix_recent_result_abnormal", false)) {
            IMLog2.LIZJ(IMModuleTag.SHARE, "getAbnormalArray: abnormal mix recent");
            if (((InterfaceC821540W4n) ServiceManager.get().getService(InterfaceC821540W4n.class)).LJJI()) {
                arrayList.add("recentShare");
            }
        }
        return arrayList;
    }

    public static boolean LIZJ(String str) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_share_button", "click_share_button_more", "click_share_button_friends", "chat_forward", "fullscreen_vertical_share", "click_share_comment", "click_share_comment_more"}), str);
    }

    public static int LIZIZ(SharePackage sharePackage) {
        String string;
        if (sharePackage == null || (string = sharePackage.getExtras().getString("enter_method")) == null) {
            return 0;
        }
        switch (string.hashCode()) {
            case -1717242658:
                if (!string.equals("chat_forward")) {
                    return 0;
                }
                return 4;
            case -467673208:
                if (!string.equals("click_share_comment")) {
                    return 0;
                }
                return 3;
            case 239135977:
                if (!string.equals("click_share_button")) {
                    return 0;
                }
                Intrinsics.checkNotNullParameter(sharePackage, "<this>");
                if (Intrinsics.areEqual(sharePackage.getExtras().getString("enter_from"), "landscape_mode")) {
                    return 5;
                }
                return 1;
            case 611954923:
                if (!string.equals("click_share_button_more")) {
                    return 0;
                }
                return 4;
            case 1068033087:
                if (!string.equals("click_share_button_friends")) {
                    return 0;
                }
                return 4;
            case 1299483052:
                if (!string.equals("click_share_comment_more")) {
                    return 0;
                }
                return 4;
            case 1450757850:
                if (!string.equals("fullscreen_vertical_share")) {
                    return 0;
                }
                return 4;
            default:
                return 0;
        }
    }

    public static void LJIIIZ(int i, int i2, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
        c205096157b.LJIILLIIL(1, "panel_type");
        c205096157b.LJJIIZ("enter_from", enterFrom);
        c205096157b.LJIILLIIL(Integer.valueOf(i), "load_count");
        c205096157b.LJIILLIIL(Integer.valueOf(i2), "missed_count");
        C1866710yZG.LJI("open_im_share_panel", c205096157b.LJJIIZI());
    }

    public static boolean LIZLLL(Integer num, BaseContent baseContent, boolean z) {
        ImBulletViewContent imBulletViewContent;
        String itemId;
        if (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 77, 105}), num)) {
            return true;
        }
        if (num == null || num.intValue() != 110) {
            return false;
        }
        if (!z) {
            Boolean boolValueOf = null;
            if ((baseContent instanceof ImBulletViewContent) && (imBulletViewContent = (ImBulletViewContent) baseContent) != null && (itemId = imBulletViewContent.getItemId()) != null) {
                boolValueOf = Boolean.valueOf(IMExtensionsKt.isNonNullOrEmpty(itemId));
            }
            if (!C098S.LIZIZ(boolValueOf)) {
                return false;
            }
        }
        return true;
    }

    public static void LJI(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
        Integer numValueOf;
        Object contentObj;
        BaseContent baseContent;
        String checkMsg;
        JSONObject jSONObject;
        Integer numValueOf2;
        String string;
        Integer numValueOf3;
        if (!ImShareSendMessageSuccessMonitorSetting.LIZ()) {
            return;
        }
        String strLJJLIIIJJIZ = null;
        if (message != null) {
            numValueOf = Integer.valueOf(message.getMsgType());
            contentObj = message.getContentObj();
        } else {
            numValueOf = null;
            contentObj = null;
        }
        if (contentObj instanceof BaseContent) {
            baseContent = (BaseContent) contentObj;
        } else {
            baseContent = null;
        }
        if (!LIZLLL(numValueOf, baseContent, false)) {
            return;
        }
        if (iMError == null) {
            checkMsg = null;
        } else {
            try {
                checkMsg = iMError.getCheckMsg();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.mob.ShareSLOLogger", "getSendCheckMsg", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZJ(IMModuleTag.SHARE, O.C("getSendCheckMsg error: ", e.getMessage()));
                jSONObject = null;
            }
        }
        jSONObject = (JSONObject) GsonUtil.LJ(JSONObject.class, checkMsg);
        if (jSONObject != null) {
            numValueOf2 = Integer.valueOf(jSONObject.optInt("status_code"));
        } else {
            numValueOf2 = null;
        }
        C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
        c205096157b.LJIILLIIL(Integer.valueOf(LIZIZ(sharePackage)), "panel_type");
        if (sharePackage == null || (string = sharePackage.getExtras().getString("enter_from")) == null) {
            string = "";
        }
        c205096157b.LJJIIZ("enter_from", string);
        c205096157b.LJIILLIIL(numValueOf2, "status_code");
        if (message != null) {
            numValueOf3 = Integer.valueOf(message.getMsgType());
        } else {
            numValueOf3 = null;
        }
        c205096157b.LJIILLIIL(numValueOf3, PushMessageHelper.MESSAGE_TYPE);
        if (conversation != null) {
            strLJJLIIIJJIZ = ConversationExtKt.LJJLIIIJJIZ(conversation);
        }
        c205096157b.LJJIIZ("chat_type", strLJJLIIIJJIZ);
        C1866710yZG.LJI("send_share_message_completion", c205096157b.LJJIIZI());
    }

    public static void LJFF(int i, String enterFrom, String buttonType, int i2, Boolean bool) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        if (!((Boolean) ImShareListCompleteMonitorSetting.LIZ.getValue()).booleanValue()) {
            return;
        }
        C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
        c205096157b.LJIILLIIL(Integer.valueOf(i), "panel_type");
        c205096157b.LJJIIZ("enter_from", enterFrom);
        c205096157b.LJJIIZ("button_type", buttonType);
        c205096157b.LJIILLIIL(Integer.valueOf(i2), "select_user_count");
        if (Intrinsics.areEqual(buttonType, "send")) {
            if (i2 > 1) {
                c205096157b.LJJIIZ("button_type", "separate_send");
            } else {
                c205096157b.LJJIIZ("button_type", "direct_send");
            }
        }
        if (bool != null) {
            c205096157b.LJIILIIL(Boolean.valueOf(bool.booleanValue()), "panel_arch_v2");
        }
        C1866710yZG.LJI("click_send_share_message_button", c205096157b.LJJIIZI());
    }

    public static void LJII(boolean z, Integer num, SharePackage sharePackage, String str, Integer num2, List list) {
        int iLIZIZ;
        String string;
        int size;
        if (!ImShareSendMessageSuccessMonitorSetting.LIZ()) {
            return;
        }
        String string2 = null;
        if (sharePackage != null) {
            string2 = sharePackage.getExtras().getString("enter_method");
        }
        if (!LIZJ(string2)) {
            return;
        }
        C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
        c205096157b.LJIILIIL(Boolean.valueOf(z), "is_success");
        if (num != null) {
            iLIZIZ = num.intValue();
        } else {
            iLIZIZ = LIZIZ(sharePackage);
        }
        c205096157b.LJIILLIIL(Integer.valueOf(iLIZIZ), "panel_type");
        if (sharePackage == null || (string = sharePackage.getExtras().getString("enter_from")) == null) {
            string = "";
        }
        c205096157b.LJJIIZ("enter_from", string);
        c205096157b.LJJIIZ("error_msg", str);
        c205096157b.LJIILLIIL(num2, "target_type");
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        c205096157b.LJIILLIIL(Integer.valueOf(size), "select_user_count");
        C1866710yZG.LJI("share_message_completion", c205096157b.LJJIIZI());
    }

    public static void LJIIJ(int i, String enterFrom, boolean z, String str, List list, Boolean bool) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!((Boolean) ImShareListCompleteMonitorSetting.LIZ.getValue()).booleanValue()) {
            return;
        }
        C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
        c205096157b.LJIILLIIL(Integer.valueOf(i), "panel_type");
        c205096157b.LJJIIZ("enter_from", enterFrom);
        c205096157b.LJIILIIL(Boolean.valueOf(z), "is_empty");
        if (z) {
            c205096157b.LJJIIZ("empty_reason", str);
        }
        if (bool != null) {
            c205096157b.LJIILIIL(Boolean.valueOf(bool.booleanValue()), "panel_arch_v2");
        }
        JSONObject jSONObjectLJJIIZI = c205096157b.LJJIIZI();
        if (jSONObjectLJJIIZI != null) {
            if (list == null) {
                try {
                    list = LIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.mob.ShareSLOLogger", "logSharePanelDataStatus", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog2.LIZLLL(IMModuleTag.SHARE, "logSharePanelDataStatus", e);
                }
            }
            jSONObjectLJJIIZI.put("abnormal_array", list);
        } else {
            jSONObjectLJJIIZI = null;
        }
        C1866710yZG.LJI("open_im_share_panel", jSONObjectLJJIIZI);
    }

    public static void LJ(String str, String str2, String str3, Message message, Boolean bool, String str4, String msgType, Exception exc, Long l, int i) {
        String string;
        Integer numValueOf = null;
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            message = null;
        }
        if ((i & 16) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            msgType = "";
        }
        if ((i & 128) != 0) {
            exc = null;
        }
        if ((i & 256) != 0) {
            l = null;
        }
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        if (((Boolean) ImChatShareVideoPlaySuccessMonitorSetting.LIZ.getValue()).booleanValue()) {
            C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
            c205096157b.LJJIIZ("enter_from", str);
            c205096157b.LJJIIZ("enter_method", str2);
            if (message != null && (string = Integer.valueOf(message.getMsgType()).toString()) != null) {
                msgType = string;
            }
            c205096157b.LJJIIZ(PushMessageHelper.MESSAGE_TYPE, msgType);
            c205096157b.LJJIIZ("chat_type", str3);
            if (message != null) {
                numValueOf = Integer.valueOf(C1731290v2q.LIZJ(message));
            }
            c205096157b.LJIILLIIL(numValueOf, "aweme_type");
            c205096157b.LJIILIIL(bool, "is_share_video");
            if (str4 == null) {
                str4 = "unknown";
            }
            c205096157b.LJJIIZ("failed_reason", str4);
            if (l != null) {
                c205096157b.LJJIIJZLJL(Long.valueOf(l.longValue()));
            }
            if (exc != null) {
                c205096157b.LJJIIZ("error_msg", exc.getMessage());
                c205096157b.LJJIIZ(PushMessageHelper.ERROR_TYPE, exc.getClass().getSimpleName());
            }
            C1866710yZG.LJI("video_play_failed_reason", c205096157b.LJJIIZI());
        }
    }
}
