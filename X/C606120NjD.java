package X;

/* renamed from: X.0NjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606120NjD {
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098 A[PHI: r8
      0x0098: PHI (r8v3 int) = (r8v1 int), (r8v5 int) binds: [B:20:0x004f, B:25:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C611250NrU LIZ(com.bytedance.android.ec.model.response.ECRitTag r15, java.lang.String r16, int r17, int r18) {
        /*
            r9 = r18
            r8 = r17
            java.lang.String r0 = "tag"
            r1 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.List r4 = r1.getText()
            r3 = 0
            if (r4 == 0) goto L9b
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9b
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r4, r3)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L9b
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L9b
            r0 = -1
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
            com.bytedance.android.ec.model.response.ECUIConfig r0 = r1.getUiConfig()
            if (r0 == 0) goto L3f
            java.lang.String r2 = r0.getTextColor()
            if (r2 == 0) goto L3f
            com.bytedance.android.ec.core.utils.ECColorUtils r0 = com.bytedance.android.ec.core.utils.ECColorUtils.INSTANCE
            r0.getClass()
            int r8 = com.bytedance.android.ec.core.utils.ECColorUtils.LIZ(r2, r8)
        L3f:
            java.util.Map r0 = r1.getExtraColors()
            if (r0 == 0) goto L7f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L7f
            java.util.Map r2 = r1.getExtraColors()
            if (r2 == 0) goto L98
            java.lang.String r0 = "text_color"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L5f
            int r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
        L5f:
            java.lang.String r0 = "border_color"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L98
            int r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
        L6d:
            java.lang.String r0 = "text_bg_color"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L7f
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
        L7f:
            X.0NrU r5 = new X.0NrU
            r6 = 0
            java.lang.Object r7 = kotlin.collections.CollectionsKt.getOrNull(r4, r3)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Class<com.bytedance.android.ec.model.response.ECRitTag> r10 = com.bytedance.android.ec.model.response.ECRitTag.class
            r18 = 864(0x360, float:1.211E-42)
            r16 = r16
            r11 = r6
            r12 = r6
            r14 = r6
            r15 = r6
            r17 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r5
        L98:
            if (r2 == 0) goto L7f
            goto L6d
        L9b:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C606120NjD.LIZ(com.bytedance.android.ec.model.response.ECRitTag, java.lang.String, int, int):X.0NrU");
    }
}
