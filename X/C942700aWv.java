package X;

/* renamed from: X.0aWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942700aWv extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "poi";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC942680aWt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.ss.android.ugc.aweme.qrcode.handler.ScanResult r12) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            r11 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            super.LIZIZ(r12)
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L1e
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.value = r0
        L1e:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6 = 1
            if (r0 == 0) goto L49
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "暂时无法查看"
            com.bytedance.common.utility.UIUtils.displayToast(r1, r0)
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent r5 = new com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = r8
            r5.<init>(r6, r7, r8, r9, r10)
            r0.post(r5)
            return r6
        L49:
            java.lang.String r4 = r12.getResult()
            if (r4 == 0) goto La4
            java.lang.String r0 = r12.LJIILIIL
            if (r0 == 0) goto L7a
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5c
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L5c
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L5c
            goto L6f
        L5c:
            r5 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.re.dou.f.sha.sca1.act1.poi174"
            java.lang.String r2 = "doact"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r2)
        L6f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L76
            r2 = 0
        L76:
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            if (r2 != 0) goto L7f
        L7a:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        L7f:
            java.lang.String r1 = "offline_type"
            java.lang.String r0 = "poi_page"
            r2.put(r1, r0)
            java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.ss.android.ugc.aweme.poi.service.IPoiService r2 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            java.lang.String r0 = r12.LJFF
            java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r12.LJI
            com.ss.android.ugc.aweme.qrcode.handler.ScanFrom r0 = r12.LIZJ
            java.lang.String r0 = r0.getSourceType()
            r2.LJZI(r4, r1, r0, r3)
            return r6
        La4:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C942700aWv.LIZIZ(com.ss.android.ugc.aweme.qrcode.handler.ScanResult):boolean");
    }
}
