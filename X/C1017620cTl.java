package X;

/* renamed from: X.0cTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017620cTl {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1017620cTl(com.ss.android.ugc.aweme.poi.model.PoiStruct r7) {
        /*
            r6 = this;
            java.lang.String r0 = "poi"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.<init>()
            com.ss.android.ugc.aweme.base.share.ShareInfo r0 = r7.shareInfo
            if (r0 == 0) goto L2a
            boolean r0 = r0.isEnableQRCodeShareLynx()
        L10:
            r6.LIZ = r0
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r7)
            r6.LIZIZ = r0
            com.ss.android.ugc.aweme.base.share.ShareInfo r0 = r7.shareInfo
            r5 = 0
            if (r0 == 0) goto L59
            java.lang.String r2 = r0.getQrCodeShareInfo()
            if (r2 == 0) goto L59
            int r0 = r2.length()
            if (r0 == 0) goto L59
            goto L2c
        L2a:
            r0 = 0
            goto L10
        L2c:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3b
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = "template_url"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> L3b
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L3b
            goto L4e
        L3b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.sha.qr.ly.poi158"
            java.lang.String r0 = "gpoiqrlytemur"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L4e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L55
            r5 = r1
        L55:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L5b
        L59:
            java.lang.String r5 = ""
        L5b:
            r6.LIZJ = r5
            r0 = 576(0x240, float:8.07E-43)
            r6.LIZLLL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1017620cTl.<init>(com.ss.android.ugc.aweme.poi.model.PoiStruct):void");
    }
}
