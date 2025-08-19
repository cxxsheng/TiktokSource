package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JTF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JTF extends AbsAsyncApiHandler {
    public final IApiRuntime LIZ;
    public C0JTG LIZIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        PayService payService = (PayService) this.LIZ.getAppContext().getService(PayService.class);
        this.LIZIZ = payService.createPayNotification();
        payService.aliPay(apiInvokeInfo.getJsonParams().toString(), new SimpleOperateListenerWrapper() { // from class: X.0JTH
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public final void onSuccess() {
                C0JTG c0jtg = this.LIZIZ.LIZIZ;
                if (c0jtg != null) {
                    ((C0JTQ) c0jtg).LIZ();
                }
                this.LIZIZ.callbackOk();
            }

            {
                super(this.LIZIZ);
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper, com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public final void onCommonError(BaseOperateResult operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                C0JTG c0jtg = this.LIZIZ.LIZIZ;
                if (c0jtg != null) {
                    ((C0JTQ) c0jtg).LIZ();
                }
                super.onCommonError(operateResult);
            }
        });
        if (Intrinsics.areEqual(apiInvokeInfo.getApiRuntime().getType(), "JSC")) {
            ThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0JTE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((PayService) this.a.LIZ.getAppContext().getService(PayService.class)).reportPayInformation();
                }
            }, ThreadPools.longIO());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JTF(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = apiRuntime;
    }
}
