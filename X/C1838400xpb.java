package X;

import Y.AConsumerS123S0100000_36;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.sticker.repository.api.FavoriteModifyFrom;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS33S0310000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838400xpb extends AbstractC1838410xpc implements StatefulMethod {
    public final void LIZJ(String str, CompletionBlock completionBlock) {
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, str, null, 4, null);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        final InterfaceC1838380xpZ params = (InterfaceC1838380xpZ) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory == null) {
            LIZJ("ContextProviderFactory not found", callback);
            return;
        }
        final C0RHL c0rhl = (C0RHL) contextProviderFactory.provideInstance(C0RHL.class);
        if (c0rhl == null) {
            LIZJ("StickerCoreApiComponent not found", callback);
            return;
        }
        final InterfaceC288860BDt interfaceC288860BDt = (InterfaceC288860BDt) contextProviderFactory.provideInstance(InterfaceC288860BDt.class);
        if (interfaceC288860BDt == null) {
            LIZJ("FavoriteStickerProcessor not found", callback);
            return;
        }
        if (params.getProp_id().length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prop_id is ");
            sb.append(params.getProp_id());
            LIZJ(StringBuilderCache.release(sb), callback);
            return;
        }
        C700060RRh.LIZJ(c0rhl, CollectionsKt__CollectionsJVMKt.listOf(params.getProp_id()), null, new IFetchEffectListByIdsListener() { // from class: X.0xpY
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                C1838400xpb c1838400xpb = this;
                CompletionBlock<InterfaceC1838390xpa> completionBlock = callback;
                if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                    msg = "fetch effectList fail";
                }
                c1838400xpb.LIZJ(msg, completionBlock);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) {
                List<Effect> listEmptyList;
                EffectListResponse effectListResponse2 = effectListResponse;
                if (effectListResponse2 == null || (listEmptyList = effectListResponse2.getData()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!listEmptyList.isEmpty()) {
                    Effect effect = listEmptyList.get(0);
                    boolean zLJIILIIL = c0rhl.B().LJJIJIIJIL().LJIJ().LJIILIIL(params.getProp_id());
                    if (zLJIILIIL == params.getFavorite()) {
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1838390xpa.class), null, 2, null);
                        return;
                    } else {
                        Intrinsics.checkNotNullExpressionValue(c0rhl.B().LJJIJIIJIL().LJIJ().LIZJ(effect, zLJIILIIL, FavoriteModifyFrom.PANEL).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS33S0310000_36(interfaceC288860BDt, (InterfaceC288860BDt) effect, (Effect) zLJIILIIL, (boolean) callback, (CompletionBlock<InterfaceC1838390xpa>) 1), 6), new AConsumerS123S0100000_36((Function1) new ALambdaS896S0100000_12((CompletionBlock) callback, (CompletionBlock<InterfaceC528190Kgo>) 364), 6)), "subscribe(...)");
                        return;
                    }
                }
                this.LIZJ("fetch success, but data size is zero", callback);
            }
        });
    }
}
