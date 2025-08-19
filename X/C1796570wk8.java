package X;

import com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0wk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796570wk8 extends AbstractC1796580wk9 implements InterfaceC487990IyA {
    @Override // X.InterfaceC487990IyA
    public final void onFail(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "abnormal payment end", 21003, 99, "F").build());
                        return;
                    }
                    return;
                }
                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "can not open cashier", 21001, 1, "D").build());
                return;
            }
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "pay check failed", 21004, 4, "D").build());
            return;
        }
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "previous payment is in process", 21002, 2, "D").build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1796570wk8(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.0wk9
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C1796590wkA c1796590wkA = new C1796590wkA(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c1796590wkA.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                C1796570wk8 c1796570wk8 = (C1796570wk8) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                BdpLogger.i("PayGameDiamonds-ApiHandler", "params invalid, orderId=", c1796590wkA.LIZJ, ", diamonds=", c1796590wkA.LIZIZ, ", tag=", c1796590wkA.LIZLLL);
                String str = c1796590wkA.LIZJ;
                Intrinsics.checkNotNullExpressionValue(str, "paramParser.orderId");
                if (str.length() != 0) {
                    String str2 = c1796590wkA.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str2, "paramParser.diamonds");
                    if (str2.length() != 0) {
                        String str3 = c1796590wkA.LIZLLL;
                        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.tag");
                        if (str3.length() != 0) {
                            PayDiamondsService payDiamondsService = (PayDiamondsService) c1796570wk8.LIZ.getService(PayDiamondsService.class);
                            String str4 = c1796590wkA.LIZJ;
                            Intrinsics.checkNotNullExpressionValue(str4, "paramParser.orderId");
                            String string = StringsKt__StringsKt.trim((CharSequence) str4).toString();
                            String str5 = c1796590wkA.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(str5, "paramParser.diamonds");
                            String string2 = StringsKt__StringsKt.trim((CharSequence) str5).toString();
                            String str6 = c1796590wkA.LIZLLL;
                            Intrinsics.checkNotNullExpressionValue(str6, "paramParser.tag");
                            payDiamondsService.startPay("0", string, string2, StringsKt__StringsKt.trim((CharSequence) str6).toString(), c1796570wk8);
                            return;
                        }
                    }
                }
                c1796570wk8.callbackData(ApiCallbackData.Builder.createFail(c1796570wk8.getApiName(), "invalid params", 20000, 99, "D").build());
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.LIZ = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.InterfaceC487990IyA
    public final void onSuccess(int i, String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        C1796600wkB c1796600wkB = new C1796600wkB();
        c1796600wkB.LIZ.put("payStatus", Integer.valueOf(i));
        c1796600wkB.LIZ.put("orderId", orderId);
        callbackOk(c1796600wkB.LIZ);
    }
}
