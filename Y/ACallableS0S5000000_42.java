package Y;

import java.util.concurrent.Callable;

/* loaded from: classes38.dex */
public class ACallableS0S5000000_42 implements Callable {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cc A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS0S5000000_42 r29) {
        /*
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager r8 = com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZ
            r0 = r29
            java.lang.String r6 = r0.s0
            java.lang.String r10 = r0.s1
            java.lang.String r11 = r0.s2
            java.lang.String r5 = r0.s3
            java.lang.String r2 = r0.s4
            r3 = 0
            com.bytedance.locallife.dito.data.DitoPage r7 = r8.LIZJ()     // Catch: java.lang.Throwable -> Lb2
            r4 = 4
            java.lang.String r1 = "GoodsDetailPrefetch"
            if (r7 != 0) goto L34
            java.lang.String r0 = "handlePrefetchPageData: page struct is null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r1, r0)     // Catch: java.lang.Throwable -> Lb2
            X.16No r0 = X.C20807216Nn.LIZ     // Catch: java.lang.Throwable -> Lb2
            boolean r0 = r0.LIZJ()     // Catch: java.lang.Throwable -> Lb2
            if (r0 == 0) goto L9b
            X.16Ni r7 = new X.16Ni     // Catch: java.lang.Throwable -> Lb2
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb2
            r12 = r5
            r13 = r2
            r7.<init>(r8, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Lb2
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LJIIJ(r6, r7)     // Catch: java.lang.Throwable -> Lb2
            goto L9b
        L34:
            com.bytedance.locallife.dito.data.DitoPageInfo r0 = r7.getPageInfo()     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto L3c
            r9 = r3
            goto L72
        L3c:
            com.bytedance.locallife.dito.data.DitoPageInfo r9 = new com.bytedance.locallife.dito.data.DitoPageInfo     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r25 = r0.getBizCode()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r10 = ""
            r11 = r10
            r12 = r10
            r13 = r10
            r14 = r10
            r15 = r10
            r16 = r10
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r17 = r0.toString()     // Catch: java.lang.Throwable -> Lb2
            r18 = r10
            java.util.LinkedHashMap r21 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lb2
            r21.<init>()     // Catch: java.lang.Throwable -> Lb2
            java.util.LinkedHashMap r22 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lb2
            r22.<init>()     // Catch: java.lang.Throwable -> Lb2
            r19 = r3
            r20 = r3
            r23 = r3
            r24 = r3
            r26 = r3
            r27 = r3
            r28 = r3
            r29 = r3
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)     // Catch: java.lang.Throwable -> Lb2
        L72:
            java.util.Map r6 = r7.getNodes()     // Catch: java.lang.Throwable -> Lb2
            X.16No r5 = X.C20807216Nn.LIZ     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r0 = r5.LJ()     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r2 = com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LJII(r2, r6, r0)     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r0 = r5.LJFF()     // Catch: java.lang.Throwable -> Lb2
            boolean r0 = com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZ(r2, r0)     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto L9d
            java.lang.String r0 = "handlePrefetchPageData: check resource failed"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r1, r0)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r1 = "check_node_resources_error"
            r0 = 0
            r8.getClass()     // Catch: java.lang.Throwable -> Lb2
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LJ(r1, r3, r0)     // Catch: java.lang.Throwable -> Lb2
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZIZ()     // Catch: java.lang.Throwable -> Lb2
        L9b:
            r1 = r3
            goto Lae
        L9d:
            java.util.Map r1 = r7.getLayout()     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r0 = r5.LJ()     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r0 = com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LJI(r1, r0, r2)     // Catch: java.lang.Throwable -> Lb2
            com.bytedance.locallife.dito.data.DitoPage r1 = new com.bytedance.locallife.dito.data.DitoPage     // Catch: java.lang.Throwable -> Lb2
            r1.<init>(r9, r0, r2)     // Catch: java.lang.Throwable -> Lb2
        Lae:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> Lb2
            goto Lc5
        Lb2:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.hos.p.plu.pd.del1.DeliveryGoodsDetailPrefetchDataManager$handlePrefetchPageData$1"
            java.lang.String r0 = "cal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r1)
        Lc5:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lcc
            return r1
        Lcc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S5000000_42.call$0(Y.ACallableS0S5000000_42):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cc A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS0S5000000_42 r29) {
        /*
            com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager r8 = com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LIZ
            r0 = r29
            java.lang.String r6 = r0.s0
            java.lang.String r10 = r0.s1
            java.lang.String r11 = r0.s2
            java.lang.String r5 = r0.s3
            java.lang.String r2 = r0.s4
            r3 = 0
            com.bytedance.ies.ugc.aweme.dito.data.DitoPage r7 = r8.LIZJ()     // Catch: java.lang.Throwable -> Lb2
            r4 = 4
            java.lang.String r1 = "GoodsDetailPrefetch"
            if (r7 != 0) goto L34
            java.lang.String r0 = "handlePrefetchPageData: page struct is null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r1, r0)     // Catch: java.lang.Throwable -> Lb2
            X.16Np r0 = X.C20807516Nq.LIZ     // Catch: java.lang.Throwable -> Lb2
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Lb2
            if (r0 == 0) goto L9b
            X.16Nj r7 = new X.16Nj     // Catch: java.lang.Throwable -> Lb2
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb2
            r12 = r5
            r13 = r2
            r7.<init>(r8, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Lb2
            com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LJIIJ(r6, r7)     // Catch: java.lang.Throwable -> Lb2
            goto L9b
        L34:
            com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo r0 = r7.getPageInfo()     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto L3c
            r9 = r3
            goto L72
        L3c:
            com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo r9 = new com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r25 = r0.getBizCode()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r10 = ""
            r11 = r10
            r12 = r10
            r13 = r10
            r14 = r10
            r15 = r10
            r16 = r10
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r17 = r0.toString()     // Catch: java.lang.Throwable -> Lb2
            r18 = r10
            java.util.LinkedHashMap r21 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lb2
            r21.<init>()     // Catch: java.lang.Throwable -> Lb2
            java.util.LinkedHashMap r22 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lb2
            r22.<init>()     // Catch: java.lang.Throwable -> Lb2
            r19 = r3
            r20 = r3
            r23 = r3
            r24 = r3
            r26 = r3
            r27 = r3
            r28 = r3
            r29 = r3
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)     // Catch: java.lang.Throwable -> Lb2
        L72:
            java.util.Map r6 = r7.getNodes()     // Catch: java.lang.Throwable -> Lb2
            X.16Np r5 = X.C20807516Nq.LIZ     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r0 = r5.LIZLLL()     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r2 = com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LJIIIIZZ(r2, r6, r0)     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r0 = r5.LJ()     // Catch: java.lang.Throwable -> Lb2
            boolean r0 = com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LIZ(r2, r0)     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto L9d
            java.lang.String r0 = "handlePrefetchPageData: check resource failed"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r1, r0)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r1 = "check_node_resources_error"
            r0 = 0
            r8.getClass()     // Catch: java.lang.Throwable -> Lb2
            com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LJFF(r1, r3, r0)     // Catch: java.lang.Throwable -> Lb2
            com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LIZIZ()     // Catch: java.lang.Throwable -> Lb2
        L9b:
            r1 = r3
            goto Lae
        L9d:
            java.util.Map r1 = r7.getLayout()     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r0 = r5.LIZLLL()     // Catch: java.lang.Throwable -> Lb2
            java.util.Map r0 = com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LJII(r1, r0, r2)     // Catch: java.lang.Throwable -> Lb2
            com.bytedance.ies.ugc.aweme.dito.data.DitoPage r1 = new com.bytedance.ies.ugc.aweme.dito.data.DitoPage     // Catch: java.lang.Throwable -> Lb2
            r1.<init>(r9, r0, r2)     // Catch: java.lang.Throwable -> Lb2
        Lae:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> Lb2
            goto Lc5
        Lb2:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.tra16.goo.biz.del1.pre3.DeliveryGoodsDetailPrefetchDataManager$handlePrefetchPageData$1"
            java.lang.String r0 = "cal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r1)
        Lc5:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lcc
            return r1
        Lcc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S5000000_42.call$1(Y.ACallableS0S5000000_42):java.lang.Object");
    }

    public ACallableS0S5000000_42(String str, String str2, String str3, String str4, String str5, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
        this.s4 = str5;
    }
}
