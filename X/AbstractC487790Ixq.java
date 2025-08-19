package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.business.im.GetPlatformIMSchemaRequester;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ixq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC487790Ixq extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C487800Ixr c487800Ixr = new C487800Ixr(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c487800Ixr.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C487810Ixs c487810Ixs = (C487810Ixs) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).supportOpenPlatformIMContainer()) {
            c487810Ixs.callbackFeatureNotSupport();
            return;
        }
        BdpAppContext context = c487810Ixs.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        GetPlatformIMSchemaRequester getPlatformIMSchemaRequester = new GetPlatformIMSchemaRequester(context);
        String str = c487800Ixr.LIZIZ;
        String str2 = c487800Ixr.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.platformIMType");
        getPlatformIMSchemaRequester.LIZIZ(str, str2, new AwemeService.GetPlatformIMSchemaListener() { // from class: X.0Ixp
            @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService.GetPlatformIMSchemaListener
            public final void onSuccess(String str3) {
                if (!TextUtils.isEmpty(str3)) {
                    RouterService routerService = (RouterService) c487810Ixs.LIZ.getService(RouterService.class);
                    Uri uri = Uri.parse(str3);
                    Intrinsics.checkNotNullExpressionValue(uri, "uri");
                    routerService.openSchema(new RouterService.OpenSchemaEntity(uri, false, true), new ExtendOperateListenerWrapper<OpenSchemaError>(str3) { // from class: X.0Ixn
                        public final /* synthetic */ String LIZIZ;

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onSuccess() {
                            callbackOk();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(this.LIZ);
                            this.LIZIZ = str3;
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onBusinessError(Enum r7, ExtendOperateResult operateResult) {
                            OpenSchemaError failType = (OpenSchemaError) r7;
                            Intrinsics.checkNotNullParameter(failType, "failType");
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            if (C487750Ixm.LIZ[failType.ordinal()] == 1) {
                                C487810Ixs c487810Ixs2 = this.LIZ;
                                c487810Ixs2.callbackData(ApiCallbackData.Builder.createFail(c487810Ixs2.getApiName(), String.format("host cannot open schema, schema = %s", this.LIZIZ), 10401, 91, "F").build());
                                return;
                            }
                            callbackInternalError("open schema fail");
                        }
                    });
                    return;
                }
                callbackInternalError("schema is empty");
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService.GetPlatformIMSchemaListener
            public final void onFail(int i, String str3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request failed: code: ");
                sb.append(i);
                sb.append(", msg: ");
                sb.append(str3);
                BdpLogger.e("InvokePlatformIMContainerApiHandler", StringBuilderCache.release(sb));
                if (i != 11015 && i != 11020) {
                    if (i != 11021) {
                        C487810Ixs c487810Ixs2 = c487810Ixs;
                        c487810Ixs2.callbackData(ApiCallbackData.Builder.createFail(c487810Ixs2.getApiName(), String.format("internal error, code = %s, msg = %s", String.valueOf(i), str3), 10401, 91, "F").build());
                        return;
                    } else {
                        C487810Ixs c487810Ixs3 = c487810Ixs;
                        c487810Ixs3.callbackData(ApiCallbackData.Builder.createFail(c487810Ixs3.getApiName(), String.format("platform auth deny, code = %s", String.valueOf(i)), 10101, 83, "D").build());
                        return;
                    }
                }
                C487810Ixs c487810Ixs4 = c487810Ixs;
                c487810Ixs4.callbackData(ApiCallbackData.Builder.createFail(c487810Ixs4.getApiName(), String.format("invalid params %s, code = %s", "platformImType", String.valueOf(i)), 20000, 1, "D").build());
            }
        });
    }

    public AbstractC487790Ixq(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
