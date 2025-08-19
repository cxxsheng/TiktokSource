package X;

import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0okm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1489450okm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PoiBundle a;

    public RunnableC1489450okm(PoiBundle poiBundle) {
        this.a = poiBundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws org.json.JSONException {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.poi.model.PoiBundle r1 = r13.a
            r5 = 0
            if (r1 == 0) goto Lc6
            java.lang.String r4 = r1.sessionId
            if (r4 == 0) goto Lc6
            java.lang.String r9 = "c.b.lo.p.new1.com3.poi82"
            java.lang.String r8 = "1"
            java.lang.String r7 = "life_extra_info"
            java.lang.String r10 = "life_homepage_fresh_type"
            r12 = 0
            r6 = 1
            if (r1 == 0) goto Lc6
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.nearbyMobParams
            if (r0 == 0) goto L3e
            java.lang.Object r11 = r0.get(r10)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto L3e
            int r0 = r11.length()
            if (r0 <= 0) goto L3e
        L27:
            X.0oqd r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJJJL()
            org.json.JSONObject r0 = r0.LIZJ(r4)
            if (r0 == 0) goto L94
            java.lang.String r1 = r0.optString(r7)
            if (r1 == 0) goto L94
            int r0 = r1.length()
            if (r0 <= 0) goto L94
            goto L77
        L3e:
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r1.extraSessionParams
            if (r0 == 0) goto L51
            java.lang.Object r11 = r0.get(r10)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto L51
            int r0 = r11.length()
            if (r0 <= 0) goto L51
            goto L27
        L51:
            java.lang.String r0 = r1.sessionId
            if (r0 == 0) goto Lc6
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            X.0Fyv r0 = X.C412030Fyw.LIZ(r0)
            if (r0 == 0) goto L63
            r0.LIZ(r5, r1)
        L63:
            java.lang.Object r1 = r1.get(r7)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto Lc6
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb4
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r11 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r10)     // Catch: java.lang.Throwable -> Lb4
            if (r11 == 0) goto Lc6
            goto L27
        L77:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L7d
            r3.<init>(r1)     // Catch: java.lang.Exception -> L7d
            goto L86
        L7d:
            r2 = move-exception
            java.lang.String r1 = "ulifexi"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r9, r1, r0, r8)
            goto L94
        L86:
            java.lang.String r0 = r3.optString(r10)
            if (r0 == 0) goto L92
            int r0 = r0.length()
            if (r0 != 0) goto Lc6
        L92:
            if (r3 != 0) goto L99
        L94:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
        L99:
            r3.put(r10, r11)
            X.0oqd r2 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJJJL()
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
            r1[r12] = r0
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r1)
            r2.LJI(r4, r0, r5)
            return
        Lb4:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "glifhomfre2ty"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r9, r0, r1, r8)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result.m1865boximpl(r0)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1489450okm.run():void");
    }
}
