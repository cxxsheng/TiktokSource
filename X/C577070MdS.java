package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577070MdS {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            String str = msg.getExt().get("a:s_sender_role");
            if (str != null) {
                return Integer.parseInt(str);
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.con27.imc18", "gmsrol1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("msg ext role is invalid");
            return -1;
        }
    }

    public static String LIZLLL(Message msg) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            str = msg.getExt().get("a:s_sender_nickname");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.con27.imc18", "gmssen4na", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("msg sender name is invalid");
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static Map LIZ(String conId) {
        String alias;
        Intrinsics.checkNotNullParameter(conId, "conId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conId);
        if (conversationLJII == null || !conversationLJII.isConsultChat() || conversationLJII.getCoreInfo() == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (conversationLJII.getCoreInfo().getOwner() == C568800MCl.LIZLLL()) {
            linkedHashMap.put("a:s_sender_role", String.valueOf(C1858710yMM.LIZ));
            return linkedHashMap;
        }
        linkedHashMap.put("a:s_sender_role", String.valueOf(C1858710yMM.LIZIZ));
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        long jLIZLLL = C568800MCl.LIZLLL();
        C568800MCl.LIZJ();
        IMMember iMMemberLJIIIIZZ = GroupMemberManager.LJIIIIZZ(jLIZLLL, null, conId, "getConsultStaffName-media");
        if (iMMemberLJIIIIZZ != null && iMMemberLJIIIIZZ.getMember() != null) {
            Member member = iMMemberLJIIIIZZ.getMember();
            if (member == null || (alias = member.getAlias()) == null) {
                alias = "";
            }
            linkedHashMap.put("a:s_sender_nickname", alias);
            return linkedHashMap;
        }
        IMLog.i("getConsultMsgExt member cache null");
        return linkedHashMap;
    }

    public static int LIZJ(IMConsultSessionInfo iMConsultSessionInfo, Message msg) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            str = msg.getExt().get("a:s_sender_role");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.con27.imc18", "gmsrol1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("msg ext role is invalid");
        }
        if (str != null) {
            i = Integer.parseInt(str);
            if (-1 == i) {
            }
            return i;
        }
        i = -1;
        if (msg.isSelf()) {
            if (iMConsultSessionInfo == null) {
                return -1;
            }
            return (int) iMConsultSessionInfo.getConsultRole();
        }
        return i;
    }
}
