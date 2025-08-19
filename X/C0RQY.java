package X;

/* renamed from: X.0RQY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RQY {
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.sticker.model.FaceStickerBean r6) {
        /*
            java.lang.String r0 = "GreenScreen"
            boolean r0 = X.C0RQX.LJJIJL(r0, r6)
            r5 = 1
            if (r0 != 0) goto L2a
            java.lang.String r1 = "BackgroundVideo"
            boolean r0 = X.C0RQX.LJJIJL(r1, r6)
            if (r0 != 0) goto L2a
            if (r6 == 0) goto L23
            com.ss.android.ugc.aweme.sticker.model.FaceStickerBean r0 = com.ss.android.ugc.aweme.sticker.model.FaceStickerBean.NONE
            if (r6 == r0) goto L2b
            java.lang.String r0 = r6.getSdkExtra()
            boolean r0 = X.C699860RQn.LJIILJJIL(r0, r1)
            if (r0 != 0) goto L2a
            if (r6 != 0) goto L2b
        L23:
            boolean r0 = X.C0RQX.LJIJJ(r6)
            if (r0 != 0) goto L2a
            r5 = 0
        L2a:
            return r5
        L2b:
            java.lang.String r0 = r6.getSdkExtra()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L23
            java.lang.String r0 = r6.getSdkExtra()
            java.lang.String r2 = "pl"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L23
            java.lang.String r1 = r6.getSdkExtra()
            java.lang.String r0 = "alg"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L23
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5d
            java.lang.String r0 = r6.getSdkExtra()     // Catch: java.lang.Exception -> L5d
            r1.<init>(r0)     // Catch: java.lang.Exception -> L5d
            boolean r0 = r1.has(r2)     // Catch: java.lang.Exception -> L5d
            if (r0 != 0) goto L2a
            goto L23
        L5d:
            r4 = move-exception
            java.lang.String r3 = "c.b.cre.rec1.st.co.upl23"
            java.lang.String r2 = "ispix1sti"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RQY.LIZ(com.ss.android.ugc.aweme.sticker.model.FaceStickerBean):boolean");
    }
}
