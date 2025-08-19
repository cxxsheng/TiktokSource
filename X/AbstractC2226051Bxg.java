package X;

import android.widget.FrameLayout;
import com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.RequestWXH5PaymentApiHandler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Bxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2226051Bxg extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        final C2226061Bxh c2226061Bxh = new C2226061Bxh(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2226061Bxh.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final RequestWXH5PaymentApiHandler requestWXH5PaymentApiHandler = (RequestWXH5PaymentApiHandler) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Integer num = c2226061Bxh.LJFF;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.width");
        int iIntValue = num.intValue();
        Integer num2 = c2226061Bxh.LJI;
        Intrinsics.checkNotNullExpressionValue(num2, "paramParser.height");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue, num2.intValue());
        Integer num3 = c2226061Bxh.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(num3, "paramParser.x");
        layoutParams.leftMargin = num3.intValue();
        Integer num4 = c2226061Bxh.LJ;
        Intrinsics.checkNotNullExpressionValue(num4, "paramParser.y");
        layoutParams.topMargin = num4.intValue();
        PayService payService = requestWXH5PaymentApiHandler.LIZIZ;
        PayService.Channel channel = PayService.Channel.WEBVIEW;
        String str = c2226061Bxh.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
        payService.payOnSchema(channel, str, c2226061Bxh.LIZJ, layoutParams, new C0JTU() { // from class: X.1Bxe
            @Override // X.C0JTU
            public final void onTriggerClientPay() {
                RequestWXH5PaymentApiHandler requestWXH5PaymentApiHandler2 = requestWXH5PaymentApiHandler;
                requestWXH5PaymentApiHandler2.LIZJ = requestWXH5PaymentApiHandler2.LIZIZ.createPayNotification();
            }

            @Override // X.C0JTU
            public final int LIZ() {
                return ((Number) requestWXH5PaymentApiHandler.LIZLLL.getValue()).intValue() * 1000;
            }

            @Override // X.C0JTU
            public final void onPayOk() {
                C0JTG c0jtg = requestWXH5PaymentApiHandler.LIZJ;
                if (c0jtg != null) {
                    ((C0JTQ) c0jtg).LIZ();
                }
                requestWXH5PaymentApiHandler.callbackOk();
                C0JTR.LIZIZ(requestWXH5PaymentApiHandler.LIZ, c2226061Bxh.LIZIZ, "", true);
            }

            @Override // X.C0JTU
            public final void onClientNotInstalled() {
                RequestWXH5PaymentApiHandler requestWXH5PaymentApiHandler2 = requestWXH5PaymentApiHandler;
                requestWXH5PaymentApiHandler2.callbackData(ApiCallbackData.Builder.createFail(requestWXH5PaymentApiHandler2.getApiName(), "wechat is not installed", 21101, 2, "U").build());
                C0JTR.LIZIZ(requestWXH5PaymentApiHandler.LIZ, c2226061Bxh.LIZIZ, "onClientNotInstalled", false);
            }

            @Override // X.C0JTU
            public final boolean LIZIZ(String str2) {
                if (str2 == null) {
                    return false;
                }
                return StringsKt__StringsJVMKt.startsWith$default(str2, "weixin://wap/pay", false, 2, null);
            }

            @Override // X.C0JTU
            public final void onPayFail(String failMessage) {
                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                C0JTG c0jtg = requestWXH5PaymentApiHandler.LIZJ;
                if (c0jtg != null) {
                    ((C0JTQ) c0jtg).LIZ();
                }
                RequestWXH5PaymentApiHandler requestWXH5PaymentApiHandler2 = requestWXH5PaymentApiHandler;
                requestWXH5PaymentApiHandler2.callbackData(ApiCallbackData.Builder.createFail(requestWXH5PaymentApiHandler2.getApiName(), String.format("pay fail:%s", failMessage), 21100, 3, "F").build());
                C0JTR.LIZIZ(requestWXH5PaymentApiHandler.LIZ, c2226061Bxh.LIZIZ, failMessage, false);
            }
        });
    }

    public AbstractC2226051Bxg(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
