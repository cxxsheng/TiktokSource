package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* renamed from: X.0wqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1800750wqs extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002e, code lost:
    
        if (r0.booleanValue() != false) goto L8;
     */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r8) {
        /*
            r7 = this;
            X.0wqt r6 = new X.0wqt
            r6.<init>(r8)
            r4 = r7
            X.0wqu r4 = (X.C1800770wqu) r4
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.LIZ
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            boolean r0 = r0.isLiveInteractTool()
            java.lang.String r5 = "paramParser.isFullExitWithRemoveTask"
            if (r0 == 0) goto L61
            java.lang.Boolean r1 = r6.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L30
            java.lang.Boolean r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L61
        L30:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r4.LIZ
            java.lang.Class<com.bytedance.bdp.appbase.exit.ExitReasonService> r0 = com.bytedance.bdp.appbase.exit.ExitReasonService.class
            com.bytedance.bdp.appbase.context.service.ContextService r2 = r1.getService(r0)
            com.bytedance.bdp.appbase.exit.ExitReasonService r2 = (com.bytedance.bdp.appbase.exit.ExitReasonService) r2
            com.bytedance.bdp.appbase.exit.ExitReason r1 = com.bytedance.bdp.appbase.exit.ExitReason.API
            java.lang.String r0 = r4.getApiName()
            r2.setExitReason(r1, r0)
            r4.callbackOk()
            java.lang.Boolean r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5e
            r2 = 202(0xca, float:2.83E-43)
        L53:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r4.LIZ
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.bdp.app.miniapp.core.AppContextManager.finishAppContext(r1, r2)
            return
        L5e:
            r2 = 200(0xc8, float:2.8E-43)
            goto L53
        L61:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r4.LIZ
            java.lang.Class<com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService> r0 = com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService.class
            com.bytedance.bdp.appbase.context.service.ContextService r3 = r1.getService(r0)
            com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService r3 = (com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService) r3
            java.lang.Boolean r0 = r6.LIZ
            if (r0 != 0) goto L71
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L71:
            boolean r2 = r0.booleanValue()
            java.lang.Boolean r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            boolean r1 = r0.booleanValue()
            X.0wqr r0 = new X.0wqr
            r0.<init>()
            r3.exitApp(r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1800750wqs.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }

    public AbstractC1800750wqs(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
