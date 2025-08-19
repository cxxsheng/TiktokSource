package X;

import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.conv.channel.IScopedPigeonMessageObserver;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1100070eck<CONV_TYPE extends IConversationBCModel, MSG_TYPE extends IMessageBCModel> extends AbsMessageDataSource<CONV_TYPE, MSG_TYPE> {
    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final IMessageModel LIZ() {
        IMProxyMessage iMProxyMessageBuild = this.LIZIZ.createMsgBuilder().conversation(LIZJ()).msgType(1000).content("").build();
        CONV_TYPE conv_typeLJFF = LJFF();
        if (conv_typeLJFF != null) {
            IMessageModel iMessageModelMapMessage = LJ().mapMessage(iMProxyMessageBuild);
            iMessageModelMapMessage.LJ(conv_typeLJFF.getBizConversationId());
            iMessageModelMapMessage.setPigeonBizType(conv_typeLJFF.getPigeonBizType());
            return iMessageModelMapMessage;
        }
        return null;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final void LJIILIIL(List<? extends MSG_TYPE> messageList) {
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        if (LJ().getPigeonOptions().LJJIIZ) {
            IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = this.LJI;
            if (iScopedPigeonMessageObserver != 0) {
                iScopedPigeonMessageObserver.onInitLoadMessage(messageList);
                return;
            }
            return;
        }
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver2 = this.LJI;
        if (iScopedPigeonMessageObserver2 == 0) {
            return;
        }
        iScopedPigeonMessageObserver2.onLoadHistoryMessage(messageList, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1100070eck(PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannelMsg, IMProxyClient proxyClient, IMProxyConversation imProxyConversation) {
        super(pigeonChannelMsg, proxyClient, imProxyConversation);
        Intrinsics.checkNotNullParameter(pigeonChannelMsg, "pigeonChannelMsg");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(imProxyConversation, "imProxyConversation");
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void recallMessage(IMessageModel msg, String pigeonCommerceEntityId, IOperationCallback callback) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(pigeonCommerceEntityId, "pigeonCommerceEntityId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CONV_TYPE conv_typeLJFF = LJFF();
        if (conv_typeLJFF != null) {
            LJ().getPaasInternalContext().LIZJ.LIZIZ().LJII(msg.getPigeonBizType(), String.valueOf(msg.getServerMessageId()), conv_typeLJFF.getBizConversationId(), conv_typeLJFF.getPigeonShopId(), pigeonCommerceEntityId, callback);
        }
    }
}
