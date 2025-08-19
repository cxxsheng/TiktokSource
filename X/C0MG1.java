package X;

import android.text.TextUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MG1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MG1 {
    public static void LIZ(RefMsgHint refMsgHint, InterfaceC576170Mc0 interfaceC576170Mc0, final Function1 bindContent) {
        Message currentMsg;
        String conversationId;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        Intrinsics.checkNotNullParameter(bindContent, "bindContent");
        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null) {
            C1732790v5G.LIZ.getClass();
            if (!TextUtils.isEmpty(C1732790v5G.LJ(currentMsg))) {
                String strLJ = C1732790v5G.LJ(currentMsg);
                if (strLJ == null) {
                    strLJ = "";
                }
                refMsgHint.setContent(strLJ);
            }
            long refMsgId = refMsgHint.getRefMsgId();
            Message currentMsg2 = refMsgHint.getCurrentMsg();
            final ShootTogetherContent shootTogetherContent = null;
            if (currentMsg2 != null) {
                conversationId = currentMsg2.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            BaseContent refMsgContent = refMsgHint.getRefMsgContent();
            if (refMsgContent instanceof ShootTogetherContent) {
                shootTogetherContent = (ShootTogetherContent) refMsgContent;
            }
            if (refMsgId > 0 && !TextUtils.isEmpty(conversationId) && conversationLJII != null) {
                C1745320vPT.LIZ().LJFF(refMsgId, conversationLJII, new IRequestListener<Message>() { // from class: X.0K4q
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        bindContent.invoke(shootTogetherContent);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message) {
                        Message message2 = message;
                        if (message2 != null) {
                            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message2, true);
                            if (baseContentLJLIL instanceof ShootTogetherContent) {
                                bindContent.invoke(baseContentLJLIL);
                                return;
                            } else {
                                bindContent.invoke(shootTogetherContent);
                                return;
                            }
                        }
                        bindContent.invoke(shootTogetherContent);
                    }
                });
            } else {
                bindContent.invoke(shootTogetherContent);
            }
        }
    }
}
