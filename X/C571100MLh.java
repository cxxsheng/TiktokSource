package X;

import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571100MLh {
    public static void LIZ(Message msg, boolean z) {
        SystemContent systemContent;
        String str;
        String str2;
        String uuid;
        SystemContent.Key[] template;
        Map<String, String> extra;
        String str3;
        String uid;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object contentObj = msg.getContentObj();
        if (contentObj instanceof SystemContent) {
            systemContent = (SystemContent) contentObj;
        } else {
            systemContent = null;
        }
        int i = 0;
        if (systemContent != null && (template = systemContent.getTemplate()) != null) {
            int length = template.length;
            boolean zAreEqual = false;
            while (i < length) {
                SystemContent.Key key = template[i];
                if (key != null && (extra = key.getExtra()) != null && (str3 = extra.get("luckiest_uid")) != null) {
                    User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
                    if (curUser != null) {
                        uid = curUser.getUid();
                    } else {
                        uid = null;
                    }
                    zAreEqual = Intrinsics.areEqual(uid, str3);
                }
                i++;
            }
            i = zAreEqual ? 1 : 0;
        }
        if (z) {
            str = "visit_redpacket";
        } else if (i != 0) {
            str = "send_redpacket";
        } else {
            str = "send_lite_interaction";
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (C20456814uR.LIZJ(msg)) {
            str2 = "private";
        } else {
            str2 = "group";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("chat_type", str2);
        c1849320y7D.LJJIFFI("conversation_id", msg.getConversationId());
        if (C20456814uR.LIZJ(msg)) {
            uuid = msg.getUuid();
        } else {
            uuid = "";
        }
        c1849320y7D.LJJIFFI("to_user_id", uuid);
        c1849320y7D.LJJIFFI("params_for_activity", "ug_activity");
        c1849320y7D.LJIL(i, "is_lucky_king");
        c1849320y7D.LJJIFFI("click_type", str);
        C1866710yZG.LJFF("chat_lucky_king_notice_click", c1849320y7D.builder());
    }
}
