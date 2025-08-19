package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16cC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20853316cC extends AbstractC20853516cE {
    public long d;
    public CompletionBlock<InterfaceC20853716cG> e;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        final InterfaceC20853616cF params = (InterfaceC20853616cF) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        this.d = System.currentTimeMillis();
        String msgId = params.getMsgId();
        if (msgId != null && msgId.length() != 0) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(params.getMsgId());
            if (longOrNull == null) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "msgId invalid", null, 4, null);
                C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "msgId is null", null);
                return;
            }
            this.e = callback;
            C1745320vPT.LIZ().LJFF(longOrNull.longValue(), C1723450uqC.LIZ().LJII(params.getConversationId()), new IRequestListener<Message>() { // from class: X.16cD
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getMsgByServerId, queryMsg fail, error=");
                    sb.append(iMError);
                    IMLog.e("ExchangeAnswerDiggMetho", StringBuilderCache.release(sb));
                    CompletionBlock<InterfaceC20853716cG> completionBlock = this.a.e;
                    if (completionBlock != null) {
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "getMsgByServer error", null, 4, null);
                    }
                    String str = this.a.a;
                    String strValueOf = String.valueOf(params.toJSON());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getMsgByServerId, queryMsg fail, error=");
                    sb2.append(iMError);
                    C553401yz.LIZ(1, str, System.currentTimeMillis() - this.a.d, strValueOf, StringBuilderCache.release(sb2), null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    OPERATION_TYPE operation_type;
                    Message message2 = message;
                    if (message2 == null) {
                        IMLog.e("ExchangeAnswerDiggMetho", "getMsgByServerId query reply msg is null");
                        C553401yz.LIZ(1, this.a.a, System.currentTimeMillis() - this.a.d, String.valueOf(params.toJSON()), "getMsgByServerId query reply msg is null", null);
                        CompletionBlock<InterfaceC20853716cG> completionBlock = this.a.e;
                        if (completionBlock != null) {
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "query msg is null", null, 4, null);
                            return;
                        }
                        return;
                    }
                    C20853316cC c20853316cC = this.a;
                    InterfaceC20853616cF params2 = params;
                    c20853316cC.getClass();
                    Intrinsics.checkNotNullParameter(params2, "params");
                    if (!C1731290v2q.LJII(message2)) {
                        CompletionBlock<InterfaceC20853716cG> completionBlock2 = c20853316cC.e;
                        if (completionBlock2 == null) {
                            return;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, "error msg type", null, 4, null);
                        return;
                    }
                    if (params2.isDigg()) {
                        operation_type = OPERATION_TYPE.ADD_PROPERTY_ITEM;
                    } else {
                        operation_type = OPERATION_TYPE.REMOVE_PROPERTY_ITEM;
                    }
                    C1712620uYj.LIZJ(operation_type, "[爱心]", message2, "chat", "click_detail", null);
                    CompletionBlock<InterfaceC20853716cG> completionBlock3 = c20853316cC.e;
                    if (completionBlock3 != null) {
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC20853716cG.class), null, 2, null);
                    }
                    C553401yz.LIZ(0, c20853316cC.a, System.currentTimeMillis() - c20853316cC.d, String.valueOf(params2.toJSON()), null, null);
                }
            });
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "argument invalid", null, 4, null);
        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "params.msgId.isNullOrEmpty()", null);
    }
}
