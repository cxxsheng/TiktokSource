package X;

import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0edS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100510edS<CONV_TYPE extends IConversationBCModel> extends AbstractC1100590eda<CONV_TYPE> {
    public final InterfaceC1100530edU<CONV_TYPE, ?> LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100510edS(InterfaceC1100530edU<CONV_TYPE, ?> pigeonChannelBC) {
        super(pigeonChannelBC);
        Intrinsics.checkNotNullParameter(pigeonChannelBC, "pigeonChannelBC");
        this.LIZLLL = pigeonChannelBC;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0125 A[PHI: r5 r6 r9
      0x0125: PHI (r5v8 java.lang.Long) = (r5v5 java.lang.Long), (r5v3 java.lang.Long) binds: [B:78:0x0123, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0125: PHI (r6v8 java.lang.Long) = (r6v5 java.lang.Long), (r6v3 java.lang.Long) binds: [B:78:0x0123, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0125: PHI (r9v5 java.lang.Long) = (r9v3 java.lang.Long), (r9v1 java.lang.Long) binds: [B:78:0x0123, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void createConversation(com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCreateModel r12, final com.ss.android.ecom.pigeon.base.api.IOperationCallback<? super CONV_TYPE> r13) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1100510edS.createConversation(com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCreateModel, com.ss.android.ecom.pigeon.base.api.IOperationCallback):void");
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final void fetchConversationInfo(String bizConversationId, String conversationShortId, final IOperationCallback<? super CONV_TYPE> callback) {
        String str;
        Long longOrNull;
        String str2;
        Long longOrNull2;
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zIsForCMode = this.LIZLLL.isForCMode();
        int inboxType = this.LIZLLL.getInboxType();
        String pigeonBizType = this.LIZLLL.getPigeonBizType();
        long jLongValue = 0;
        if (zIsForCMode) {
            IMProxyClient proxyClient = this.LIZLLL.getProxyClient();
            C1100350edC c1100350edCLIZ = C1100360edD.LIZ(bizConversationId, pigeonBizType);
            if (c1100350edCLIZ != null && (str2 = c1100350edCLIZ.LIZJ) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                jLongValue = longOrNull2.longValue();
            }
            bizConversationId = proxyClient.findConversationIdByUid(inboxType, jLongValue);
        } else if (!StringsKt__StringsJVMKt.startsWith$default(bizConversationId, "1:1", false, 2, null)) {
            IMProxyClient proxyClient2 = this.LIZLLL.getProxyClient();
            C1100350edC c1100350edCLIZ2 = C1100360edD.LIZ(bizConversationId, pigeonBizType);
            if (c1100350edCLIZ2 != null && (str = c1100350edCLIZ2.LIZ) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                jLongValue = longOrNull.longValue();
            }
            bizConversationId = proxyClient2.findConversationIdByUid(inboxType, jLongValue);
        }
        Long longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(conversationShortId);
        if (longOrNull3 == null) {
            callback.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10500, "conversationShortId is null", null, 4, null));
        } else {
            this.LIZLLL.getProxyClient().createConversationModel(bizConversationId).getConversationInfoFromHandler(inboxType, longOrNull3.longValue(), 1, new IMProxyCallback<IMProxyConversation>(this) { // from class: X.0edY
                public final /* synthetic */ C1100510edS<CONV_TYPE> LIZ;

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                public final void onFailure(IMProxyError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    IOperationCallback<CONV_TYPE> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZJ(error));
                }

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                public final void onSuccess(IMProxyConversation iMProxyConversation) {
                    IMProxyConversation result = iMProxyConversation;
                    Intrinsics.checkNotNullParameter(result, "result");
                    IConversationModel iConversationModelMapConversation = this.LIZ.LIZLLL.mapConversation(result);
                    if (iConversationModelMapConversation != null) {
                        callback.onSuccess(iConversationModelMapConversation);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                    callback.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10500, "map conversation return null", null, 4, null));
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZ = this;
                }
            });
        }
    }
}
