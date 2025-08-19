package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;

/* renamed from: X.16iH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20891016iH implements InterfaceC20891216iJ {
    public final /* synthetic */ PkDoubleAudienceDataContext LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // X.InterfaceC20891216iJ
    public final void LIZ() {
        C21223317um.LIZJ(4, "ttlive_PkDoubleDataContext", "link_preload PkAudienceDataContext preload getBattleStats failed", null);
        this.LIZ.al1(this.LIZIZ);
    }

    public C20891016iH(PkDoubleAudienceDataContext pkDoubleAudienceDataContext, int i) {
        this.LIZ = pkDoubleAudienceDataContext;
        this.LIZIZ = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    @Override // X.InterfaceC20891216iJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final long r19, final long r21, final com.bytedance.android.live.network.response.ExtraResponse<com.bytedance.android.livesdk.link.model.IAnchorLinkUserList, com.bytedance.android.live.base.model.Extra> r23, boolean r24) {
        /*
            r18 = this;
            java.lang.String r0 = "preloadData"
            r6 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "link_preload hit preload cache logID: "
            r1.append(r0)
            java.lang.String r0 = r6.logId
            r1.append(r0)
            java.lang.String r0 = ", preload="
            r1.append(r0)
            DATA r0 = r6.LIZJ
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2 = 4
            java.lang.String r1 = "ttlive_PkDoubleDataContext"
            r0 = 0
            X.C21223317um.LIZJ(r2, r1, r3, r0)
            r4 = r18
            com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext r0 = r4.LIZ
            X.16hG r0 = r0.S2()
            r10 = r19
            if (r0 == 0) goto L38
            r0.LJIILLIIL = r10
        L38:
            com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext r0 = r4.LIZ
            X.16hG r0 = r0.S2()
            r15 = 1
            r1 = r24
            if (r0 == 0) goto L47
            r0.LJIL = r15
            r0.LJJI = r1
        L47:
            DATA r0 = r6.LIZJ
            com.bytedance.android.livesdk.link.model.IAnchorLinkUserList r0 = (com.bytedance.android.livesdk.link.model.IAnchorLinkUserList) r0
            if (r0 == 0) goto L83
            com.bytedance.android.livesdk.link.model.IBattleStatsMeta r0 = r0.getBattleStatsMeta()
            if (r0 == 0) goto L83
            r12 = 0
            r14 = 0
            if (r1 == 0) goto L84
            X.16zz r3 = X.C21000816zz.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.C21000816zz.LJIJJLI
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C21000816zz.LIZIZ
            r0 = 19
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L84
        L71:
            com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext r5 = r4.LIZ
            int r9 = r4.LIZIZ
            X.16iO r4 = new X.16iO
            r7 = r21
            r4.<init>()
            r17 = 3
            r16 = r4
            X.C21120817eF.LIZ(r12, r14, r15, r16, r17)
        L83:
            return
        L84:
            r15 = 0
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20891016iH.LIZIZ(long, long, com.bytedance.android.live.network.response.ExtraResponse, boolean):void");
    }
}
