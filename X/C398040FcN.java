package X;

import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.IMError;
import java.util.List;
import java.util.Map;

/* renamed from: X.0FcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398040FcN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, Long l, List list, final IRequestListener2 iRequestListener2) {
        if (str != null && l != null && list != null) {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
            conversationModelImplLIZ.LJIJJ().removeConversationBots(str, l.longValue(), list, null, new IRequestListener2<List<? extends ChatBot>>() { // from class: X.0Fad
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IRequestListener2<List<ChatBot>> iRequestListener22 = iRequestListener2;
                    if (iRequestListener22 != null) {
                        iRequestListener22.onFailure(iMError);
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(List<? extends ChatBot> list2, IMError iMError) {
                    IRequestListener2<List<ChatBot>> iRequestListener22 = iRequestListener2;
                    if (iRequestListener22 != null) {
                        iRequestListener22.onSuccessWithInfo(list2, iMError);
                    }
                }
            });
            return;
        }
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LJ = "params is invalid";
        iRequestListener2.onFailure(iMError);
    }

    public static void LIZ(String str, Long l, List list, final IRequestListener2 iRequestListener2, Map map) {
        if (str != null && l != null && list != null) {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
            conversationModelImplLIZ.LJIJJ().addConversationBots(str, l.longValue(), list, map, new IRequestListener2<List<? extends ChatBot>>() { // from class: X.0FbP
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IRequestListener2<List<ChatBot>> iRequestListener22 = iRequestListener2;
                    if (iRequestListener22 != null) {
                        iRequestListener22.onFailure(iMError);
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    IRequestListener2<List<ChatBot>> iRequestListener22 = iRequestListener2;
                    if (iRequestListener22 != null) {
                        iRequestListener22.onSuccess(obj);
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(List<? extends ChatBot> list2, IMError iMError) {
                    IRequestListener2<List<ChatBot>> iRequestListener22 = iRequestListener2;
                    if (iRequestListener22 != null) {
                        iRequestListener22.onSuccessWithInfo(list2, iMError);
                    }
                }
            });
            return;
        }
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LJ = "params is invalid";
        iRequestListener2.onFailure(iMError);
    }
}
