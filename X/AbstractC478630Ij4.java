package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.business.im.GetIMSchemaRequester;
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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ij4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC478630Ij4 extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ij7] */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C478640Ij5 c478640Ij5 = new C478640Ij5(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c478640Ij5.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C478650Ij6 c478650Ij6 = (C478650Ij6) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpAppContext context = c478650Ij6.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        GetIMSchemaRequester getIMSchemaRequester = new GetIMSchemaRequester(context);
        String str = c478640Ij5.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.dataSet");
        getIMSchemaRequester.LIZIZ(str, new InterfaceC477640IhT() { // from class: X.0Ij7
            @Override // X.InterfaceC477640IhT
            public final void onSuccess(final String str2) {
                if (!TextUtils.isEmpty(str2)) {
                    RouterService routerService = (RouterService) c478650Ij6.LIZ.getService(RouterService.class);
                    Uri uri = Uri.parse(str2);
                    Intrinsics.checkNotNullExpressionValue(uri, "uri");
                    RouterService.OpenSchemaEntity openSchemaEntity = new RouterService.OpenSchemaEntity(uri, false, true);
                    final C478650Ij6 c478650Ij62 = c478650Ij6;
                    routerService.openSchema(openSchemaEntity, new ExtendOperateListenerWrapper<OpenSchemaError>(str2) { // from class: X.0Ixk
                        public final /* synthetic */ String LIZIZ;

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onSuccess() {
                            callbackOk();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(this.LIZ);
                            this.LIZIZ = str2;
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onBusinessError(Enum r9, ExtendOperateResult operateResult) {
                            OpenSchemaError failType = (OpenSchemaError) r9;
                            Intrinsics.checkNotNullParameter(failType, "failType");
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            if (C487740Ixl.LIZ[failType.ordinal()] == 1) {
                                C478650Ij6 c478650Ij63 = this.LIZ;
                                String errMsg = operateResult.getErrMsg();
                                if (errMsg == null) {
                                    errMsg = "";
                                }
                                c478650Ij63.callbackData(ApiCallbackData.Builder.createFail(c478650Ij63.getApiName(), String.format("host cannot open schema failInfo: %s, schema = %s", errMsg, this.LIZIZ), 21102, 2, "D").build());
                                return;
                            }
                            callbackInternalError("open fail");
                        }
                    });
                    return;
                }
                LIZ("schema is empty", "-2");
            }

            @Override // X.InterfaceC477640IhT
            public final void onFail(int i, String str2) {
                if (i == 28005061) {
                    C478650Ij6 c478650Ij62 = c478650Ij6;
                    c478650Ij62.callbackData(ApiCallbackData.Builder.createFail(c478650Ij62.getApiName(), "awemeId not exist", 21103, 3, "D").build());
                    return;
                }
                if (i == 28005063) {
                    C478650Ij6 c478650Ij63 = c478650Ij6;
                    c478650Ij63.callbackData(ApiCallbackData.Builder.createFail(c478650Ij63.getApiName(), "awemeId not support", 21104, 4, "D").build());
                    return;
                }
                if (14007 <= i) {
                    if (i < 14012) {
                        C478650Ij6 c478650Ij64 = c478650Ij6;
                        c478650Ij64.callbackData(ApiCallbackData.Builder.createFail(c478650Ij64.getApiName(), String.format("service error : %s , code = %s", str2, String.valueOf(i)), 21100, 1, "F").build());
                        return;
                    } else if (i == 14013) {
                        C478650Ij6 c478650Ij65 = c478650Ij6;
                        c478650Ij65.callbackData(ApiCallbackData.Builder.createFail(c478650Ij65.getApiName(), "imId not support", 20000, 99, "U").build());
                        return;
                    }
                }
                LIZ(str2, String.valueOf(i));
            }
        });
    }

    public AbstractC478630Ij4(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }

    public final void LIZ(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("Internal error , %s , code = %s", str, str2), 10103, 85, "U").build());
    }
}
