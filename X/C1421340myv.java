package X;

import com.bytedance.android.annie.bridge.method.abs.PrerenderParamModel;
import com.bytedance.android.annie.bridge.method.abs.PrerenderResultModel;

/* renamed from: X.0myv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421340myv extends AbstractC1411200miZ<PrerenderParamModel, PrerenderResultModel> {
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r8, com.bytedance.ies.web.jsbridge2.CallContext r9) {
        /*
            r7 = this;
            com.bytedance.android.annie.bridge.method.abs.PrerenderParamModel r8 = (com.bytedance.android.annie.bridge.method.abs.PrerenderParamModel) r8
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = r8.LIZIZ()
            if (r0 != 0) goto L25
            com.bytedance.android.annie.bridge.method.abs.PrerenderResultModel r1 = new com.bytedance.android.annie.bridge.method.abs.PrerenderResultModel
            r1.<init>()
            com.bytedance.android.annie.bridge.method.abs.PrerenderResultModel$Code r0 = com.bytedance.android.annie.bridge.method.abs.PrerenderResultModel.Code.Failed
            r1.LIZ(r0)
            java.lang.String r0 = "schema is null"
            r1.LIZIZ(r0)
            r7.finishWithResult(r1)
            return
        L25:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.annie.ng.AnnieBizConfig> r2 = X.C1482800oa3.LIZJ
            java.lang.String r0 = r9.getBizKey()
            java.lang.Object r0 = r2.get(r0)
            com.bytedance.android.annie.ng.AnnieBizConfig r0 = (com.bytedance.android.annie.ng.AnnieBizConfig) r0
            if (r0 == 0) goto L92
            com.bytedance.android.annie.ng.config.PrerenderConfig r0 = r0.getMPrerenderConfig()
            if (r0 == 0) goto L92
            boolean r1 = r0.LIZIZ
            r0 = 1
            if (r1 != r0) goto L92
            java.lang.Integer r0 = r8.LIZ()
            if (r0 != 0) goto L84
            java.lang.String r0 = r9.getBizKey()
            java.lang.Object r0 = r2.get(r0)
            com.bytedance.android.annie.ng.AnnieBizConfig r0 = (com.bytedance.android.annie.ng.AnnieBizConfig) r0
            if (r0 == 0) goto L8f
            com.bytedance.android.annie.ng.config.PrerenderConfig r0 = r0.getMPrerenderConfig()
            if (r0 == 0) goto L8f
            int r4 = r0.getExpiredTime()
        L5a:
            com.bytedance.android.annie.bridge.method.abs.PrerenderParamModel$Strategy r5 = r8.LIZJ()
            if (r5 != 0) goto L62
            com.bytedance.android.annie.bridge.method.abs.PrerenderParamModel$Strategy r5 = com.bytedance.android.annie.bridge.method.abs.PrerenderParamModel.Strategy.Onidle
        L62:
            android.content.Context r1 = r9.getContext()
            java.lang.String r0 = "context.context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r2 = r8.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r3 = r9.getBizKey()
            java.lang.String r0 = "context.bizKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            X.0myH r6 = new X.0myH
            r6.<init>()
            com.bytedance.android.annie.Annie.prerenderWithSchema(r1, r2, r3, r4, r5, r6)
            return
        L84:
            java.lang.Integer r0 = r8.LIZ()
            if (r0 == 0) goto L8f
            int r4 = r0.intValue()
            goto L5a
        L8f:
            r4 = 10
            goto L5a
        L92:
            com.bytedance.android.annie.bridge.method.abs.PrerenderResultModel r1 = new com.bytedance.android.annie.bridge.method.abs.PrerenderResultModel
            r1.<init>()
            com.bytedance.android.annie.bridge.method.abs.PrerenderResultModel$Code r0 = com.bytedance.android.annie.bridge.method.abs.PrerenderResultModel.Code.Failed
            r1.LIZ(r0)
            java.lang.String r0 = "not enable"
            r1.LIZIZ(r0)
            r7.finishWithResult(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1421340myv.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
