package X;

import android.content.Context;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldSetting;
import com.ss.android.ugc.aweme.im.abtest.SpamMsgTextConfig;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mdm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577270Mdm {
    public static final WeakHashMap<Context, Map<String, Set<String>>> LIZ = new WeakHashMap<>();

    public static boolean LIZIZ(int i) {
        if (i == 7 || C0MS7.LJII.containsKey(Integer.valueOf(i)) || C0MS8.LJII.containsKey(Integer.valueOf(i))) {
            return true;
        }
        return false;
    }

    public static boolean LJI(Message message) {
        if (!IMMsgPunishFoldSetting.LIZ() || message == null || !Intrinsics.areEqual(message.getExt().get("im_callback_status_code"), "8106") || !C1729600v07.LJJIJIIJIL(message)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(RefMsgHint refMsgHint) {
        if (!IMMsgPunishFoldSetting.LIZ() || refMsgHint == null) {
            return false;
        }
        String refMsgUid = refMsgHint.getRefMsgUid();
        if (refMsgUid != null && refMsgUid.length() != 0) {
            InterfaceC577330Mds.LIZ.getClass();
            C577320Mdr.LIZ();
            if (Intrinsics.areEqual(String.valueOf(SDKManager.o.getUid()), refMsgHint.getRefMsgUid())) {
                return false;
            }
        }
        if (!LIZIZ(refMsgHint.getRefMsgType()) || !C576650Mcm.LIZ(refMsgHint)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJ(Message message) {
        Map mapLIZ;
        Integer numLIZIZ;
        Conversation conversationLJII;
        Member member;
        if (!IMMsgPunishFoldSetting.LIZ() || message == null || message.isSelf() || message.isRecalled() || message.isDeleted() || !LIZIZ(message.getMsgType()) || !C1729600v07.LJJIJIIJIL(message)) {
            return false;
        }
        int msgType = message.getMsgType();
        if ((msgType == 111 || msgType == 116) && !CommonExtKt.LJIILIIL(message)) {
            return false;
        }
        if (C1729600v07.LJJJI(message) && !MsgExtKt.LIZIZ(message) && (mapLIZ = SpamMsgTextConfig.LIZ()) != null && !mapLIZ.isEmpty()) {
            C2065207wF c2065207wF = (C2065207wF) SpamMsgTextConfig.LIZ().get(message.getExt().get("a:spam_msg"));
            if (c2065207wF != null && (numLIZIZ = c2065207wF.LIZIZ()) != null && numLIZIZ.intValue() == 1 && StringUtilKt.isNotNullOrEmpty(c2065207wF.LIZ()) && (conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId())) != null && (member = conversationLJII.getMember()) != null && conversationLJII.isGroupChat() && (member.getRole() == GroupRole.OWNER.getValue() || member.getRole() == GroupRole.MANAGER.getValue())) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZ(Message message, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        WeakHashMap<Context, Map<String, Set<String>>> weakHashMap = LIZ;
        Intrinsics.checkNotNullExpressionValue(message.getConversationId(), "getConversationId(...)");
        Intrinsics.checkNotNullExpressionValue(message.getUuid(), "getUuid(...)");
        return !C576310McE.LIZIZ(weakHashMap, context, r2, r1);
    }

    public static void LIZLLL(Message message, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        String conversationId = message.getConversationId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId:");
        sb.append(conversationId);
        sb.append(", uuid:");
        sb.append(message.getUuid());
        IMLog.LIZ(StringBuilderCache.release(sb));
        WeakHashMap<Context, Map<String, Set<String>>> weakHashMap = LIZ;
        Intrinsics.checkNotNull(conversationId);
        String uuid = message.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        C576310McE.LIZ(weakHashMap, context, conversationId, uuid);
    }

    public static void LIZJ(Context context, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (!IMMsgPunishFoldSetting.LIZ() || context == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear for context with conversationId:");
        sb.append(conversationId);
        IMLog.LIZ(StringBuilderCache.release(sb));
        C576310McE.LIZJ(LIZ, context, conversationId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("clear for context with conversationId:");
        sb2.append(conversationId);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        C576310McE.LIZJ(C576790Md0.LIZ, context, conversationId);
        C576310McE.LIZJ(C576790Md0.LIZIZ, context, conversationId);
    }
}
