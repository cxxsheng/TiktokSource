package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1572890qvM {
    public final C1566260qkf LIZ;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "preload_result"
            r4.LIZ(r0, r5)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.LIZ
            X.0qkf r0 = r4.LIZ
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = r0.s
            com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum r2 = com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.MixCard
            if (r5 == 0) goto L29
            java.lang.String r0 = "result"
            java.lang.Object r1 = r5.get(r0)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L29
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0 = 1
            if (r0 != r1) goto L29
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper$CommonProcess r1 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.CommonProcess.LOAD_FAILED
        L24:
            r0 = 0
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.LJIIIIZZ(r3, r2, r1, r0)
            return
        L29:
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper$CommonProcess r1 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.CommonProcess.LOAD_SUCCESS
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1572890qvM.LIZIZ(java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "show_result"
            r4.LIZ(r0, r5)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.LIZ
            X.0qkf r0 = r4.LIZ
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = r0.s
            com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum r2 = com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.MixCard
            if (r5 == 0) goto L29
            java.lang.String r0 = "result"
            java.lang.Object r1 = r5.get(r0)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L29
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0 = 1
            if (r0 != r1) goto L29
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper$CommonProcess r1 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.CommonProcess.SHOW_FAILED
        L24:
            r0 = 0
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.LJIIIIZZ(r3, r2, r1, r0)
            return
        L29:
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper$CommonProcess r1 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.CommonProcess.SHOW_SUCCESS
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1572890qvM.LIZJ(java.util.Map):void");
    }

    public C1572890qvM(String refer, C1566260qkf model) {
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    public final void LIZ(String label, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(label, "label");
        C1566280qkh c1566280qkh = this.LIZ.h;
        C1572920qvP c1572920qvP = c1566280qkh.LIZ;
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP(c1572920qvP.LIZ, label, c1572920qvP.LIZJ, c1572920qvP.LIZLLL, String.valueOf(c1572920qvP.LJ), c1572920qvP.LJFF, c1572920qvP.LJI));
        c1570200qr1LIZ.LJI = c1566280qkh.LIZIZ;
        c1570200qr1LIZ.LJIILIIL.LIZ(map);
        Integer num = c1566280qkh.LIZJ;
        if (num != null) {
            c1570200qr1LIZ.LIZLLL = Integer.valueOf(num.intValue());
        }
        c1570200qr1LIZ.LIZIZ();
    }
}
