package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0y5B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848060y5B {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1848030y58 c1848030y58, String messageType) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        if (c1848030y58 == null) {
            return;
        }
        Map<String, String> map = c1848030y58.LJFF;
        if (map != null) {
            str = map.get("REPLY_WHERE");
        } else {
            str = null;
        }
        if ("NOTICE_PRIVATE_REPLY".equals(str)) {
            HashMap map2 = new HashMap();
            Map<String, String> map3 = c1848030y58.LJFF;
            if (map3 == null || (str2 = map3.get("account_type")) == null) {
                str2 = "";
            }
            map2.put("account_type", str2);
            map2.put("action_type", "send");
            map2.put(PushMessageHelper.MESSAGE_TYPE, messageType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_reply_im", map2, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.aweme.ImFastReplyLogManager", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.aweme.ImFastReplyLogManager", "mobFastReplyOrNormalMessage", "(Lcom/ss/android/ugc/aweme/im/service/model/FastReplyParams;Ljava/lang/String;)V", "0");
        }
    }

    public static void LIZ(Bundle bundle, IMContact iMContact, String type) {
        String string;
        String conversationId;
        Intrinsics.checkNotNullParameter(type, "type");
        String str = null;
        if (bundle != null && (string = bundle.getString("track_data")) != null && string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (iMContact instanceof IMUser) {
                    conversationId = ((IMUser) iMContact).getUid();
                } else if (iMContact instanceof IMConversation) {
                    conversationId = ((IMConversation) iMContact).getConversationId();
                } else {
                    conversationId = null;
                }
                jSONObject.put("target_id", conversationId);
                jSONObject.put("target", type);
                if (iMContact instanceof IMUser) {
                    str = "user";
                } else if (iMContact instanceof IMConversation) {
                    str = "chat";
                }
                jSONObject.put("target_type", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("message_edit_page_click", jSONObject, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.aweme.ImFastReplyLogManager", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.aweme.ImFastReplyLogManager", "logClickEvent", "(Landroid/os/Bundle;Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/service/model/IMContact;)V", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.inp3.aw.imf2", "lcle", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }
}
