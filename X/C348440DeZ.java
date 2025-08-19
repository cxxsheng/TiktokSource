package X;

/* renamed from: X.0DeZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348440DeZ {
    /* JADX WARN: Removed duplicated region for block: B:180:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0352  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO LIZLLL(com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInfoResponseDTO r98) {
        /*
            Method dump skipped, instructions count: 1693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348440DeZ.LIZLLL(com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInfoResponseDTO):com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO");
    }

    public static final String LIZ(Integer num, String str) {
        if (C348120De3.LIZ(str) && num != null && num.intValue() > 0) {
            return C5804027z.LIZ(str, "height_percent", num.toString());
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(int r7, java.lang.String r8, java.lang.String r9, java.util.List r10) throws org.json.JSONException {
        /*
            r4 = 0
            r3 = 1
            if (r7 != r3) goto L12
            if (r9 == 0) goto L10
            int r0 = r9.length()
            if (r0 == 0) goto L10
            r0 = 0
        Ld:
            if (r0 == 0) goto L12
            return r8
        L10:
            r0 = 1
            goto Ld
        L12:
            r0 = 2
            if (r7 != r0) goto L18
            java.lang.String r0 = ""
            return r0
        L18:
            android.net.Uri r0 = android.net.Uri.parse(r8)
            android.net.Uri$Builder r6 = r0.buildUpon()
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.util.Iterator r1 = r10.iterator()
        L29:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r1.next()
            org.json.JSONObject r0 = com.bytedance.fastgjson.FastJSONObject.anyToJSONObject(r0)
            r2.put(r0)
            goto L29
        L3b:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r0 = "images"
            r5.put(r0, r2)
            if (r7 != r3) goto L57
            if (r9 == 0) goto L4f
            int r0 = r9.length()     // Catch: java.lang.Throwable -> L5d
            if (r0 != 0) goto L50
        L4f:
            r4 = 1
        L50:
            if (r4 != 0) goto L57
            java.lang.String r0 = "track_params"
            r5.put(r0, r9)     // Catch: java.lang.Throwable -> L5d
        L57:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5d
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L5d
            goto L70
        L5d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.com.im.sk.mo.sku21"
            java.lang.String r0 = "gecha13ent1ur"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L70:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L79
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
        L79:
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)
            java.lang.String r0 = "mega_object"
            r6.appendQueryParameter(r0, r1)
            android.net.Uri r0 = r6.build()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348440DeZ.LIZIZ(int, java.lang.String, java.lang.String, java.util.List):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C09AV LIZJ(com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO r10, android.content.Context r11, int r12, java.lang.Integer r13, int r14, java.lang.String r15, java.lang.Integer r16) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348440DeZ.LIZJ(com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO, android.content.Context, int, java.lang.Integer, int, java.lang.String, java.lang.Integer):X.09AV");
    }
}
