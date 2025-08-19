package X;

import Y.ACallableS20S1200000_13;
import Y.ACallableS400S0100000_13;
import Y.ACallableS9S2100000_36;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0MLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571090MLg {
    public static final Set<Integer> LIZ = SetsKt__SetsKt.mutableSetOf(20, 58, 74, 140, 8, 21, 26, 70, 66, 61, 93, 94, 67, 84, 98, 101);

    @JvmStatic
    public static final void LJII(Message message) {
        if (message == null) {
            return;
        }
        ImTask.callInBackground("IMEnterpriseMobHelper_mobShowCompanyMessage", new ACallableS400S0100000_13(message, 25));
    }

    public static JSONObject LJIIIIZZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            return new JSONObject(content);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.com1.ime3", "tra3mecon2", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LIZLLL(Message message) {
        SystemContent systemContent;
        Map<String, String> extra;
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        String str = null;
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        if (contentObj instanceof SystemContent) {
            systemContent = (SystemContent) contentObj;
        } else {
            systemContent = null;
        }
        if (systemContent != null && systemContent.getTemplate() != null) {
            SystemContent.Key[] template = systemContent.getTemplate();
            Intrinsics.checkNotNull(template);
            if (template.length != 0) {
                SystemContent.Key[] template2 = systemContent.getTemplate();
                Intrinsics.checkNotNull(template2);
                SystemContent.Key key = template2[0];
                if (key != null && (extra = key.getExtra()) != null) {
                    str = extra.get("is_enterprise_user_notice");
                }
                if (TextUtils.equals(ProfileManager.VERSION, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJ(Message message, String eventName) {
        HashMap map = new HashMap();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (message != null) {
            ImTask.callInBackground("IMEnterpriseMobHelper_mobMsgEnterprise", new ACallableS20S1200000_13(message, eventName, map, 1));
        }
    }

    @JvmStatic
    public static final void LJFF(SessionInfo sessionInfo, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (sessionInfo == null) {
            return;
        }
        ImTask.callInBackground("IMEnterpriseMobHelper_mobMsgEnterpriseToolsData", new ACallableS9S2100000_36(sessionInfo, eventName, 3));
    }

    public static String LIZIZ(JSONObject jSONObject, Message msg) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((jSONObject == null || (objOpt = jSONObject.opt("saiyan_component_id")) == null) && (objOpt = msg.getExt().get("saiyan_component_id")) == null && (objOpt = msg.getExt().get("a:saiyan_component_id")) == null && (objOpt = msg.getExt().get("s:saiyan_component_id")) == null) {
            return null;
        }
        return objOpt.toString();
    }

    public static String LIZJ(JSONObject jSONObject, Message msg) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((jSONObject == null || (objOpt = jSONObject.opt("saiyan_component_type")) == null) && (objOpt = msg.getExt().get("saiyan_component_type")) == null && (objOpt = msg.getExt().get("a:saiyan_component_type")) == null && (objOpt = msg.getExt().get("s:saiyan_component_type")) == null) {
            return null;
        }
        return objOpt.toString();
    }

    public static void LJI(final Message message, final String eventName, final HashMap extraParams, final Function2 function2, int i) {
        if ((i & 4) != 0) {
            extraParams = new HashMap();
        }
        if ((i & 8) != 0) {
            function2 = null;
        }
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (message != null) {
            ImTask.callInBackground("IMEnterpriseMobHelper_mobMsgEnterpriseTrackReason", new Callable() { // from class: X.0MLf
                /* JADX WARN: Removed duplicated region for block: B:14:0x0096  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x0106  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x010a  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() {
                    /*
                        Method dump skipped, instructions count: 274
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC571080MLf.call():java.lang.Object");
                }
            });
        }
    }

    public static Map LIZ(Message msg, IMUser fromUser, IMUser toUser, JSONObject jSONObject, HashMap extraParams) {
        String str;
        Object objOpt;
        Object objOpt2;
        Object objOpt3;
        Object objOpt4;
        Object objOpt5;
        Object objOpt6;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(msg.getMsgId(), "message_id");
        c1849320y7D.LJIJJLI(System.currentTimeMillis(), "current_time");
        c1849320y7D.LJJIFFI("from_user_id", fromUser.getUid());
        String str2 = "3";
        if (fromUser.isEnterprise()) {
            str = ProfileManager.VERSION;
        } else if (fromUser.isEnterpriseEmployee()) {
            str = "3";
        } else {
            str = "2";
        }
        c1849320y7D.LJJIFFI("from_user_role", str);
        c1849320y7D.LJJIFFI("to_user_id", toUser.getUid());
        if (toUser.isEnterprise()) {
            str2 = ProfileManager.VERSION;
        } else if (!toUser.isEnterpriseEmployee()) {
            str2 = "2";
        }
        c1849320y7D.LJJIFFI("to_user_role", str2);
        c1849320y7D.LJIL(fromUser.getFollowStatus(), "relation_type");
        c1849320y7D.LJIL(msg.getConversationType(), "conversation_type");
        c1849320y7D.LJJIFFI("conversation_id", msg.getConversationId());
        c1849320y7D.LJIL(msg.getMsgType(), "msg_type");
        Object objOpt7 = null;
        if (jSONObject != null) {
            objOpt = jSONObject.opt("aweType");
        } else {
            objOpt = null;
        }
        c1849320y7D.LJI(objOpt, "awe_type");
        c1849320y7D.LJJIFFI("component_type", LIZJ(jSONObject, msg));
        c1849320y7D.LJJIFFI("component_id", LIZIZ(jSONObject, msg));
        if (jSONObject != null) {
            objOpt2 = jSONObject.opt("poi_id");
        } else {
            objOpt2 = null;
        }
        c1849320y7D.LJI(objOpt2, "shop_POI_id");
        if (jSONObject != null) {
            objOpt3 = jSONObject.opt("aweme_invite_card");
        } else {
            objOpt3 = null;
        }
        JSONObject jSONObject2 = (JSONObject) objOpt3;
        if (jSONObject2 != null) {
            objOpt4 = jSONObject2.opt("conversation_id");
        } else {
            objOpt4 = null;
        }
        c1849320y7D.LJI(objOpt4, "group_invite_id");
        if (jSONObject != null) {
            objOpt5 = jSONObject.opt("hongbao_id");
        } else {
            objOpt5 = null;
        }
        c1849320y7D.LJI(objOpt5, "hongbao_id");
        if (jSONObject != null) {
            objOpt6 = jSONObject.opt("itemId");
        } else {
            objOpt6 = null;
        }
        c1849320y7D.LJI(objOpt6, "video_id");
        if (jSONObject != null) {
            objOpt7 = jSONObject.opt("room_id");
        }
        c1849320y7D.LJI(objOpt7, "live_id");
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) extraParams);
        return c1849320y7D.builder();
    }
}
