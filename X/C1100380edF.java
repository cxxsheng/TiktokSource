package X;

import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCreateModel;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelGroup;
import com.ss.android.ecom.pigeon.conv.model.impl.PigeonGroupConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0edF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100380edF extends AbstractC1100590eda<PigeonGroupConversation> {
    public final PigeonChannelGroup LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100380edF(PigeonChannelGroup pigeonChannelGroup) {
        super(pigeonChannelGroup);
        Intrinsics.checkNotNullParameter(pigeonChannelGroup, "pigeonChannelGroup");
        this.LIZLLL = pigeonChannelGroup;
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final void createConversation(IMConversationCreateModel model, IOperationCallback<? super PigeonGroupConversation> iOperationCallback) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (iOperationCallback != null) {
            PigeonError pigeonError = new PigeonError(-1);
            pigeonError.LIZJ = "不支持的行为";
            iOperationCallback.onFail(pigeonError);
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final void fetchConversationInfo(String bizConversationId, String conversationShortId, final IOperationCallback<? super PigeonGroupConversation> callback) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMProxyConversationModel iMProxyConversationModelCreateConversationModel = this.LIZLLL.getProxyClient().createConversationModel(bizConversationId);
        int inboxType = this.LIZLLL.getInboxType();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(conversationShortId);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        iMProxyConversationModelCreateConversationModel.getConversationInfoFromHandler(inboxType, jLongValue, 2, new IMProxyCallback<IMProxyConversation>() { // from class: X.0edE
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<PigeonGroupConversation> iOperationCallback = callback;
                PigeonError.Companion.getClass();
                iOperationCallback.onFail(PigeonError.Companion.LIZJ(error));
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(IMProxyConversation iMProxyConversation) {
                IMProxyConversation result = iMProxyConversation;
                Intrinsics.checkNotNullParameter(result, "result");
                PigeonChannelGroup pigeonChannelGroup = this.LIZ.LIZLLL;
                pigeonChannelGroup.getClass();
                callback.onSuccess(new PigeonGroupConversation(pigeonChannelGroup, pigeonChannelGroup.getProxyClient(), result));
                if (Unit.INSTANCE == null) {
                    callback.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10500, "mapConversation return null", null, 4, null));
                }
            }
        });
    }
}
