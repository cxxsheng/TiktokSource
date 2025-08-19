package X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMNewRecallContent;
import com.ss.android.ugc.aweme.im.abtest.ImStreamMultiLoadingSettings;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.TextRecallRewriteExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577340Mdt {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!ImStreamMultiLoadingSettings.LIZ() || C1709040uSx.LJIIJ(msg) || msg.getCreatedAt() + 15000 < TimeUtils.getServerTimeMillis()) {
            return true;
        }
        return false;
    }

    public static AudioContent LIZJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Intrinsics.areEqual("FakeVoiceMessage", msg.getContent())) {
            return null;
        }
        int msgType = msg.getMsgType();
        if (msgType != 17) {
            if (msgType != 109) {
                if (msgType != 501) {
                    return null;
                }
                return (AudioContent) C0K4F.LIZIZ(EncryptAudioContent.class, msg.getContent());
            }
            return (AudioContent) C0K4F.LIZIZ(EncryptAudioNewContent.class, msg.getContent());
        }
        return (AudioContent) C0K4F.LIZIZ(AudioContent.class, msg.getContent());
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x023d A[PHI: r0
      0x023d: PHI (r0v26 java.lang.String) = (r0v25 java.lang.String), (r0v36 java.lang.String) binds: [B:130:0x021e, B:120:0x01c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(com.bytedance.im.core.model.Message r12) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C577340Mdt.LIZIZ(com.bytedance.im.core.model.Message):java.lang.String");
    }

    public static String LIZLLL(Message message, String str) {
        Map<String, String> ext;
        Map<String, String> ext2;
        String str2;
        if (((Boolean) ABIMNewRecallContent.LIZ.getValue()).booleanValue() && (ext = message.getExt()) != null && ext.containsKey("a:recall_prompt_text") && (ext2 = message.getExt()) != null && (str2 = ext2.get("a:recall_prompt_text")) != null && !TextUtils.isEmpty(str2)) {
            return str2;
        }
        return str;
    }

    public static SystemContent LJ(Message chatMessage, boolean z) throws Resources.NotFoundException, NumberFormatException {
        String string;
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        SystemContent systemContent = new SystemContent();
        if (z && TextRecallRewriteExperiment.LIZ()) {
            String strLIZIZ = LIZIZ(chatMessage);
            if (chatMessage.isSelf() && chatMessage.getMsgType() == 7 && C0K4T.LIZIZ(chatMessage) && Intrinsics.areEqual(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472b), strLIZIZ) && !MsgExtKt.LIZIZ(chatMessage)) {
                strLIZIZ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472c);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
                SystemContent.Key key = new SystemContent.Key();
                key.setKey(ProfileManager.VERSION);
                key.setAction(9);
                key.setName(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148a9));
                systemContent.setTemplate(new SystemContent.Key[]{key});
            }
            systemContent.setTips(strLIZIZ);
            return systemContent;
        }
        if (C1736770vBg.LJIILIIL(chatMessage).booleanValue()) {
            if (chatMessage.isSelf()) {
                if (TextRecallRewriteExperiment.LIZ() && chatMessage.getMsgType() == 7 && C0K4T.LIZIZ(chatMessage)) {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472c);
                    SystemContent.Key key2 = new SystemContent.Key();
                    key2.setKey(ProfileManager.VERSION);
                    key2.setAction(9);
                    key2.setName(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148a9));
                    systemContent.setTemplate(new SystemContent.Key[]{key2});
                } else {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472b);
                }
            } else if (chatMessage.getConversationType() != IMEnum.ConversationType.GROUP_CHAT && chatMessage.getConversationType() != IMEnum.ConversationType.THREAD_CHAT) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(chatMessage.getSender());
                c0ff8.LIZ.LIZIZ = chatMessage.getSecSender();
                c0ff8.LIZ.LJ = "FlavorService-getRecallMsgContent";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
                if (iMUserLJJIFFI != null) {
                    String displayName = iMUserLJJIFFI.getDisplayName();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('\"');
                    sb.append(displayName);
                    sb.append('\"');
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472d));
                    string = StringBuilderCache.release(sb);
                } else {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472a);
                }
            } else {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String conversationId = chatMessage.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                long sender = chatMessage.getSender();
                chatMessage.getSecSender();
                IMMember iMMemberLJI = GroupMemberManager.LJI(sender, conversationId, "FlavorService-getRecallMsgContent");
                if (iMMemberLJI != null) {
                    String displayName2 = iMMemberLJI.getDisplayName();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('\"');
                    sb2.append(displayName2);
                    sb2.append('\"');
                    sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472d));
                    string = StringBuilderCache.release(sb2);
                } else {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472a);
                }
            }
        } else {
            Pair<Boolean, Integer> pairLJIIL = C1736770vBg.LJIIL(chatMessage);
            if (((Boolean) pairLJIIL.first).booleanValue()) {
                Integer num = (Integer) pairLJIIL.second;
                int value = GroupRole.OWNER.getValue();
                if (num != null && num.intValue() == value) {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114726);
                } else {
                    Integer num2 = (Integer) pairLJIIL.second;
                    int value2 = GroupRole.MANAGER.getValue();
                    if (num2 != null && num2.intValue() == value2) {
                        string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114725);
                    } else {
                        string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11444f);
                    }
                }
            } else if (CommonExtKt.LJJIJL(chatMessage)) {
                String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1163dd);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = LIZLLL(chatMessage, string2);
            } else if (chatMessage.isSelf() && TextRecallRewriteExperiment.LIZ() && chatMessage.getMsgType() == 7 && C0K4T.LIZIZ(chatMessage)) {
                string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472c);
                SystemContent.Key key3 = new SystemContent.Key();
                key3.setKey(ProfileManager.VERSION);
                key3.setAction(9);
                key3.setName(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148a9));
                systemContent.setTemplate(new SystemContent.Key[]{key3});
            } else if (chatMessage.isSelf()) {
                string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472b);
            } else {
                C0FF8 c0ff82 = new C0FF8();
                c0ff82.LIZ.LIZ = String.valueOf(chatMessage.getSender());
                c0ff82.LIZ.LIZIZ = chatMessage.getSecSender();
                c0ff82.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff82.LIZ;
                userRequestParam.LJ = "MessageViewType-getRecallTips";
                IMUser iMUserLJJIFFI2 = IMUserRepository.LJJIFFI(userRequestParam);
                if (iMUserLJJIFFI2 != null) {
                    String displayName3 = iMUserLJJIFFI2.getDisplayName();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("\"");
                    sb3.append(displayName3);
                    sb3.append("\"");
                    sb3.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472d));
                    string = StringBuilderCache.release(sb3);
                } else {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472a);
                }
            }
        }
        systemContent.setTips(string);
        return systemContent;
    }
}
