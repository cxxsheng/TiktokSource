package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.BlockSource;
import com.bytedance.im.core.proto.BlockStatus;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711270uWY {
    public static boolean LIZ(Context context, String str) {
        Conversation conversationLJII;
        Intrinsics.checkNotNullParameter(context, "context");
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII2 == null) {
            return false;
        }
        if (conversationLJII2.isGroupChat() && !conversationLJII2.isMember()) {
            C1745020vOz.LJIIIIZZ(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114c45), 0, 12);
            return true;
        }
        if (conversationLJII2.isGroupChat() && conversationLJII2.isDissolved()) {
            C1745020vOz.LJIIIIZZ(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114133), 0, 12);
            return true;
        }
        if (conversationLJII2.isThreadChat() && (conversationLJII = C1723450uqC.LIZ().LJII(String.valueOf(conversationLJII2.getRootConversationShortId()))) != null) {
            if (!conversationLJII.isMember()) {
                C1745020vOz.LJIIIIZZ(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114c45), 0, 12);
                return true;
            }
            if (conversationLJII.isDissolved()) {
                C1745020vOz.LJIIIIZZ(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114133), 0, 12);
                return true;
            }
        }
        Member member = conversationLJII2.getMember();
        if (member == null) {
            return false;
        }
        C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
        if (((Boolean) C531960Kmt.LIZ.LIZIZ(conversationLJII2.getConversationId(), GroupOwnerABConstantsKt.LJI)).booleanValue()) {
            if (C1711230uWU.LIZ(member)) {
                C1745020vOz.LJIIIIZZ(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ad2), 0, 12);
                return true;
            }
            if ((conversationLJII2.getCoreInfo().getSilent() != BlockStatus.BLOCK.getValue() && conversationLJII2.getCoreInfo().getSilent() != BlockStatus.SERVER_BLOCK.getValue()) || conversationLJII2.getCoreInfo().getSilentSource() != BlockSource.BlockType_Punish.getValue()) {
                return false;
            }
            C1745020vOz.LJIIIIZZ(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ad2), 0, 12);
            return true;
        }
        if (!C1711230uWU.LIZLLL(member)) {
            return false;
        }
        C1745020vOz.LJIIIIZZ(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ad2), 0, 12);
        return true;
    }
}
