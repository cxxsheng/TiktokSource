package X;

/* renamed from: X.0jKJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280840jKJ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.lang.String r12, com.bytedance.bpea.cert.token.TokenCert r13) {
        /*
            java.lang.String r3 = com.ss.android.common.util.NetworkUtils.getShareCookieHost()
            android.webkit.CookieManager r2 = X.C1280830jKI.LIZJ()
            java.lang.String r5 = "live_bpea_switch"
            r8 = 0
            if (r2 == 0) goto L2b
            com.bytedance.android.livesdkapi.service.ILiveService r1 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r1 == 0) goto L34
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.getLiveSettingValue(r5, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L34
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L34
            com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry$Companion r0 = com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry.Companion
            java.lang.String r6 = r0.getCookie(r2, r3, r13)
        L29:
            if (r6 != 0) goto L2d
        L2b:
            java.lang.String r6 = ""
        L2d:
            android.webkit.CookieManager r4 = X.C1280830jKI.LIZJ()
            if (r4 != 0) goto L39
            return
        L34:
            java.lang.String r6 = r2.getCookie(r3)
            goto L29
        L39:
            r0 = 1
            r4.setAcceptCookie(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L83
            java.lang.String r0 = "; "
            java.lang.String[] r7 = new java.lang.String[]{r0}
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r1 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            java.lang.String[] r0 = new java.lang.String[r8]
            java.lang.Object[] r7 = r1.toArray(r0)
            java.lang.String[] r7 = (java.lang.String[]) r7
            int r6 = r7.length
            r3 = 0
        L5a:
            if (r3 >= r6) goto L83
            r2 = r7[r3]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.bytedance.android.livesdkapi.service.ILiveService r1 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r1 == 0) goto L7f
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.getLiveSettingValue(r5, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L7f
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7f
            com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry$Companion r0 = com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry.Companion
            r0.setCookie(r4, r12, r2, r13)
        L7c:
            int r3 = r3 + 1
            goto L5a
        L7f:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(r4, r12, r2)
            goto L7c
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1280840jKJ.LIZ(java.lang.String, com.bytedance.bpea.cert.token.TokenCert):void");
    }
}
