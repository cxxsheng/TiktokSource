package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* renamed from: X.1Bxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2226041Bxf extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r11) {
        /*
            r10 = this;
            X.1Bxi r2 = new X.1Bxi
            r2.<init>(r11)
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r2.LIZ
            if (r0 == 0) goto Ld
            r10.callbackData(r0)
            return
        Ld:
            r1 = r10
            com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.RequestSchemaPaymentApiHandler r1 = (com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.RequestSchemaPaymentApiHandler) r1
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            kotlin.jvm.internal.Ref$BooleanRef r3 = new kotlin.jvm.internal.Ref$BooleanRef
            r3.<init>()
            java.lang.String r5 = r2.LIZJ
            int r4 = r5.hashCode()
            r0 = -1414960566(0xffffffffaba96a4a, float:-1.2037673E-12)
            if (r4 == r0) goto L50
            r0 = -791770330(0xffffffffd0ce8b26, float:-2.77218058E10)
            if (r4 != r0) goto L5b
            java.lang.String r0 = "wechat"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L5b
            r0 = 1
            r3.element = r0
            com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService$Channel r5 = com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService.Channel.WEBVIEW
        L37:
            com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService r4 = r1.LIZIZ
            java.lang.String r6 = r2.LIZIZ
            java.lang.String r0 = "paramParser.url"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r7 = 0
            android.widget.FrameLayout$LayoutParams r8 = new android.widget.FrameLayout$LayoutParams
            r0 = 0
            r8.<init>(r0, r0)
            X.1Bxd r9 = new X.1Bxd
            r9.<init>()
            r4.payOnSchema(r5, r6, r7, r8, r9)
            return
        L50:
            java.lang.String r0 = "alipay"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L5b
            com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService$Channel r5 = com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService.Channel.INTENT
            goto L37
        L5b:
            r5 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2226041Bxf.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }

    public AbstractC2226041Bxf(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
