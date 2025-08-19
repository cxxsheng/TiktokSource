package X;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725930uuC {
    public static void LIZ(C1725910uuA info, Conversation it) {
        Pair pair;
        String str;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            C1725950uuE c1725950uuE = new C1725950uuE(ConversationExtKt.LJIL(it));
            info.LJ = "single";
            info.LIZIZ = c1725950uuE;
            return;
        }
        if (it.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            C1838770xqC.LIZ.getClass();
            String strLIZ = C1835430xko.LIZ(it);
            C1835430xko c1835430xko = C1838770xqC.LIZ;
            String strLJI = C1838770xqC.LJI(it);
            if (strLJI == null) {
                strLJI = "聊天会话";
            }
            C1725940uuD c1725940uuD = new C1725940uuD(strLIZ, strLJI);
            info.LJ = "group";
            info.LIZLLL = c1725940uuD;
            return;
        }
        if (it.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT) {
            ConversationCoreInfo coreInfo = it.getCoreInfo();
            int i = C1858710yMM.LIZ;
            String str2 = null;
            if (C1858710yMM.LIZ(it.getRole())) {
                if (coreInfo != null && coreInfo.getExt() != null) {
                    pair = new Pair(coreInfo.getExt().get("a:s_service_provider_sec_uid"), coreInfo.getExt().get("a:s_service_provider_uid"));
                } else {
                    pair = null;
                }
            } else {
                if (C1858710yMM.LIZJ(it.getRole())) {
                    if (it.getCoreInfo() != null) {
                        pair = new Pair(it.getCoreInfo().getSecOwner(), String.valueOf(it.getCoreInfo().getOwner()));
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("role=");
                    sb.append(it.getRole());
                    sb.append(", is invalid");
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }
                pair = null;
            }
            int role = it.getRole();
            if (pair != null) {
                str = (String) pair.getFirst();
                str2 = (String) pair.getSecond();
            } else {
                str = null;
            }
            C1725920uuB c1725920uuB = new C1725920uuB(role, str, str2);
            info.LJ = "consult";
            info.LIZJ = c1725920uuB;
            return;
        }
        if (it.getConversationType() == IMEnum.ConversationType.THREAD_CHAT) {
            return;
        }
        String conversationId = it.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        new C1433305cW(conversationId);
    }
}
