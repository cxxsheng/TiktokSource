package X;

import android.text.TextUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MG0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MG0 {
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.base.model.UrlModel LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent r3) {
        /*
            r2 = 0
            if (r3 == 0) goto L45
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r0 = r3.getResultCoverUrl()
            if (r0 == 0) goto L48
            java.lang.String r0 = r0.getSkey()
            if (r0 == 0) goto L46
            int r0 = r0.length()
            if (r0 == 0) goto L46
            if (r3 == 0) goto L45
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r1 = r3.getResultCoverUrl()
            if (r1 == 0) goto L2b
            java.lang.String r0 = "medium"
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel.convert(r1, r0)
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = X.C0MGX.LJ(r1, r0)
        L29:
            if (r0 != 0) goto L4d
        L2b:
            if (r3 == 0) goto L45
            com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo r0 = r3.getStyleInfo()
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r0 = r0.getCoverImagePreviewUrl()
            if (r0 != 0) goto L4d
            if (r3 == 0) goto L45
        L3b:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo r0 = r3.getStyleInfo()
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r2 = r0.getCoverImageUrlNew()
        L45:
            return r2
        L46:
            if (r3 == 0) goto L45
        L48:
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r0 = r3.getResultCoverUrl()
            goto L29
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MG0.LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent):com.ss.android.ugc.aweme.base.model.UrlModel");
    }

    public static void LIZ(InterfaceC576170Mc0 interfaceC576170Mc0, final RefMsgHint refMsgHint, final Function3 callback) {
        Message currentMsg;
        String conversationId;
        final NewShootTogetherContent newShootTogetherContent;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null) {
            C1732790v5G.LIZ.getClass();
            if (!TextUtils.isEmpty(C1732790v5G.LJ(currentMsg))) {
                String strLJ = C1732790v5G.LJ(currentMsg);
                if (strLJ == null) {
                    strLJ = "";
                }
                refMsgHint.setContent(strLJ);
            }
            final long refMsgId = refMsgHint.getRefMsgId();
            Message currentMsg2 = refMsgHint.getCurrentMsg();
            if (currentMsg2 != null) {
                conversationId = currentMsg2.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            BaseContent refMsgContent = refMsgHint.getRefMsgContent();
            if (refMsgContent instanceof NewShootTogetherContent) {
                newShootTogetherContent = (NewShootTogetherContent) refMsgContent;
            } else {
                newShootTogetherContent = null;
            }
            if (refMsgId > 0 && !TextUtils.isEmpty(conversationId) && conversationLJII != null) {
                C1745320vPT.LIZ().LJFF(refMsgId, conversationLJII, new IRequestListener<Message>() { // from class: X.0MG2
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        callback.invoke(newShootTogetherContent, refMsgHint.getCurrentMsg(), Boolean.FALSE);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message) {
                        Message message2 = message;
                        RefMsgHint refMsgHint2 = refMsgHint;
                        boolean zIsSelf = false;
                        if (refMsgHint2 != null && refMsgId == refMsgHint2.getRefMsgId() && message2 != null) {
                            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message2, true);
                            if (baseContentLJLIL != null && (baseContentLJLIL instanceof NewShootTogetherContent)) {
                                callback.invoke(baseContentLJLIL, refMsgHint.getCurrentMsg(), Boolean.valueOf(message2.isSelf()));
                                return;
                            } else {
                                callback.invoke(newShootTogetherContent, refMsgHint.getCurrentMsg(), Boolean.valueOf(message2.isSelf()));
                                return;
                            }
                        }
                        Function3<NewShootTogetherContent, Message, Boolean, Unit> function3 = callback;
                        NewShootTogetherContent newShootTogetherContent2 = newShootTogetherContent;
                        Message currentMsg3 = refMsgHint.getCurrentMsg();
                        if (message2 != null) {
                            zIsSelf = message2.isSelf();
                        }
                        function3.invoke(newShootTogetherContent2, currentMsg3, Boolean.valueOf(zIsSelf));
                    }
                });
            } else {
                callback.invoke(newShootTogetherContent, refMsgHint.getCurrentMsg(), Boolean.FALSE);
            }
        }
    }
}
