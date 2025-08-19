package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;

/* renamed from: X.0McQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576430McQ {
    public static void LIZ(final Context context, RefMsgHint refMsgHint) {
        final FragmentActivity fragmentActivity;
        String conversationId;
        Conversation conversationLJII;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !PlatformAbility.LIZIZ.getAwemeFund().LJJIIJ(fragmentActivity) && refMsgHint != null) {
            long refMsgId = refMsgHint.getRefMsgId();
            Message currentMsg = refMsgHint.getCurrentMsg();
            if (currentMsg == null || (conversationId = currentMsg.getConversationId()) == null || (conversationLJII = C1723450uqC.LIZ().LJII(conversationId)) == null) {
                return;
            }
            C576790Md0.LJIIJ(context, refMsgHint);
            C1745320vPT.LIZ().LJFF(refMsgId, conversationLJII, new IRequestListener<Message>() { // from class: X.0v3q
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(com.bytedance.im.core.model.Message r12) {
                    /*
                        Method dump skipped, instructions count: 308
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1731910v3q.onSuccess(java.lang.Object):void");
                }
            });
        }
    }
}
