package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747770vTQ {
    public static boolean LIZ(Message message) {
        String conversationId;
        String strLIZ;
        String content;
        String string;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII == null || (strLIZ = C1747640vTD.LIZ(conversationLJII)) == null || !(!Intrinsics.areEqual(strLIZ, "0"))) {
            return true;
        }
        if (message != null) {
            content = message.getContent();
        } else {
            content = null;
        }
        FlamePetSynopsisContent flamePetSynopsisContent = (FlamePetSynopsisContent) GsonUtil.LJII(FlamePetSynopsisContent.class, content);
        if (flamePetSynopsisContent != null) {
            string = Integer.valueOf(flamePetSynopsisContent.getPetId()).toString();
        } else {
            string = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlamePetSynopsisCardArgeeViewHolder isSamePet convPetId");
        sb.append(strLIZ);
        sb.append(" msgPetId");
        sb.append(string);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Intrinsics.areEqual(strLIZ, string);
    }
}
