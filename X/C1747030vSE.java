package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMNewRecallContent;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupAIDoubleFuncSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseVideoRedEnvelopeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonRedEnvelopeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0vSE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747030vSE {
    public static String LIZLLL(Message message, String str) {
        if (((Boolean) ABIMNewRecallContent.LIZ.getValue()).booleanValue() && message != null && message.getExt() != null && message.getExt().containsKey("a:recall_prompt_text")) {
            String str2 = message.getExt().get("a:recall_prompt_text");
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            return str2;
        }
        return str;
    }

    public static boolean LIZIZ(Message message, BaseContent baseContent) {
        if ((baseContent.getType() != 151 && baseContent.getType() != 180 && baseContent.getType() != 143 && baseContent.getType() != 164 && baseContent.getType() != 238 && baseContent.getType() != 169 && baseContent.getType() != 168 && baseContent.getType() != 0) || !(baseContent instanceof SystemContent) || message.getMsgType() != 1) {
            return false;
        }
        return C239800pV.LIZ();
    }

    public static void LIZ(String str, StringBuilder sb, Message lastMessage) {
        sb.append(str);
        Intrinsics.checkNotNullParameter(lastMessage, "lastMessage");
        if ((IMGroupAIDoubleFuncSetting.LIZ() & 4) == 4 && !lastMessage.isSelf() && C20456814uR.LIZIZ(lastMessage) && C1709040uSx.LJII(lastMessage)) {
            sb.append("￼");
            sb.append(Constants.COLON_SEPARATOR);
        } else {
            sb.append(": ");
        }
    }

    public static String LJFF(final GroupSession groupSession, final BaseContent baseContent, final Message message, boolean z) throws NumberFormatException {
        long j;
        if (C1731290v2q.LJIIL(message)) {
            return C1731290v2q.LJI(message);
        }
        StringBuilder sb = new StringBuilder();
        String strLIZJ = null;
        if (message.isRecalled()) {
            String str = message.getExt().get("s:recall_uid");
            if (str != null && !TextUtils.isEmpty(str)) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            if (!message.isSelf() && !z) {
                Intrinsics.checkNotNullParameter(groupSession, "<this>");
                if (C579200Mgt.LIZ(j)) {
                    strLIZJ = C579200Mgt.LIZJ("session.content", String.valueOf(j), null, null, groupSession.v, null, 36);
                }
                if (!TextUtils.isEmpty(strLIZJ)) {
                    sb.append(strLIZJ);
                    sb.append(": ");
                }
            }
            Pair<Boolean, Integer> pairLJJIJIL = CommonExtKt.LJJIJIL(message);
            if (((Boolean) pairLJJIJIL.first).booleanValue()) {
                if (((Integer) pairLJJIJIL.second).intValue() == GroupRole.OWNER.getValue()) {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114726));
                } else if (((Integer) pairLJJIJIL.second).intValue() == GroupRole.MANAGER.getValue()) {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114725));
                } else {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11444f));
                }
            } else if (CommonExtKt.LJJIJL(message)) {
                sb.append(LIZLLL(message, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1163dd)));
            } else if (message.isSelf()) {
                sb.append(baseContent.getMsgHint());
            } else {
                sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114488));
            }
        } else {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            String str2 = groupSession.v;
            long sender = message.getSender();
            message.getSecSender();
            IMMember iMMemberLJI = GroupMemberManager.LJI(sender, str2, "GroupSession-wrapGroupContentMsgHint-1");
            if (!message.isSelf() && message.getMsgType() != 1002 && message.getMsgType() != 1001 && message.getMsgType() != 1) {
                if (iMMemberLJI != null) {
                    sb.append(C1729700v0H.LJIL(iMMemberLJI, groupSession.v));
                    sb.append(": ");
                } else if (groupSession.LJJLIL() <= 0) {
                    groupSession.LJL();
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(message.getSender());
                    c0ff8.LIZ.LIZIZ = message.getSecSender();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "Api-wrapGroupContentMsgHint";
                    IMUserRepository.LJIILJJIL(userRequestParam, new Function1() { // from class: X.0vSF
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) throws NumberFormatException {
                            GroupSession groupSession2 = groupSession;
                            BaseContent baseContent2 = baseContent;
                            Message message2 = message;
                            if (obj != null) {
                                String strLJFF = C1747030vSE.LJFF(groupSession2, baseContent2, message2, false);
                                groupSession2.LJJJ(strLJFF);
                                EventBus.getDefault().post(new C1859100yMz(groupSession2.v, strLJFF));
                                return null;
                            }
                            return null;
                        }
                    });
                }
            }
            if (baseContent instanceof StoryReplyContent) {
                sb.append(StoryReplyContent.wrapMessageHint(message, baseContent.getMsgHint()));
            } else if (!(baseContent instanceof CommonRedEnvelopeContent) && !(baseContent instanceof BaseVideoRedEnvelopeContent)) {
                if (baseContent instanceof EmojiContent) {
                    sb.append(baseContent.wrapMsgHint(!message.isSelf(), false, "", message.getConversationType(), message));
                } else if (baseContent instanceof GroupNoticeContent) {
                    if (baseContent.getType() == 102) {
                        return "";
                    }
                    sb.append(((GroupNoticeContent) baseContent).wrapMsgHint(!message.isSelf(), false, null, groupSession.v));
                } else if (baseContent instanceof SystemContent) {
                    sb.append(((SystemContent) baseContent).wrapMsgHint(!message.isSelf(), false, null, groupSession.v));
                } else {
                    sb.append(baseContent.wrapMsgHint(!message.isSelf(), false, null, message.getConversationType(), message));
                }
            } else {
                sb.append(C394360FRn.LIZ(message, baseContent.getMsgHint()));
            }
            if (baseContent instanceof GroupAnnouncementContent) {
                sb = new StringBuilder();
                sb.append(baseContent.getMsgHint());
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession LIZJ(com.bytedance.im.core.model.Conversation r16, java.lang.String r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1747030vSE.LIZJ(com.bytedance.im.core.model.Conversation, java.lang.String, boolean, boolean):com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(com.bytedance.im.core.model.Message r12, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r13, boolean r14, boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1747030vSE.LJ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, boolean, boolean, boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJI(java.lang.String r13, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r14, com.bytedance.im.core.model.Message r15, X.C1862880yT5 r16, boolean r17, boolean r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1747030vSE.LJI(java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, com.bytedance.im.core.model.Message, X.0yT5, boolean, boolean):java.lang.String");
    }
}
