package X;

import Y.AConsumerS118S0100000_31;
import android.app.Activity;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0owY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1496750owY extends AbstractC1496660owP implements StatefulMethod {
    public Disposable d;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Disposable disposable;
        Disposable disposable2 = this.d;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
            disposable.dispose();
        }
        this.d = null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        Disposable disposable;
        InterfaceC1496670owQ params = (InterfaceC1496670owQ) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity != null) {
            Disposable disposable2 = this.d;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
                disposable.dispose();
            }
            this.d = ((IFormatSDKService) ServiceManager.LJIIJ(IFormatSDKService.class)).createArtifact(ownerActivity, params.getGenParamsJsonStr(), params.getExtraJsonStr()).subscribe(new AConsumerS118S0100000_31((Function1) new Function1<Pair<? extends Integer, ? extends String>, Unit>() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.FormatCreateArtifactMethod$handle$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends String> pair) {
                    Pair<? extends Integer, ? extends String> pair2 = pair;
                    int iIntValue = pair2.getFirst().intValue();
                    String second = pair2.getSecond();
                    if (iIntValue != 0) {
                        CompletionBlock<Object> completionBlock = callback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("biz err code ");
                        sb.append(iIntValue);
                        sb.append(", msg ");
                        sb.append(second);
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb), null, 4, null);
                    } else {
                        CompletionBlock<Object> completionBlock2 = callback;
                        XBaseResultModel xBaseResultModel = new XBaseResultModel() { // from class: X.01pc
                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final Map<String, Object> convert() {
                                return new LinkedHashMap();
                            }

                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final JSONObject toJSON() {
                                return new JSONObject();
                            }
                        };
                        if (second == null) {
                            second = "";
                        }
                        completionBlock2.onSuccess(xBaseResultModel, second);
                    }
                    return Unit.INSTANCE;
                }
            }, 14), new AConsumerS118S0100000_31((Function1) new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 33), 14));
        }
    }
}
