package X;

import com.bytedance.android.live.browser.jsbridge.base.GetAnchorPkInfoResultModel;

/* renamed from: X.1720, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1720 extends C17NC<AnonymousClass1723, GetAnchorPkInfoResultModel> {
    public final InterfaceC20901816k1 a;
    public final InterfaceC20971716vI b;
    public final C21247817yj c;

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        return this.c;
    }

    public AnonymousClass1720(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20971716vI interfaceC20971716vI) {
        this.a = interfaceC20901816k1;
        this.b = interfaceC20971716vI;
        AnonymousClass1723.LJIL.getClass();
        this.c = C17TU.LIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    @Override // X.C17NC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.InterfaceC21248317yo r10, com.bytedance.ies.web.jsbridge2.CallContext r11) throws org.json.JSONException {
        /*
            r9 = this;
            X.1723 r10 = (X.AnonymousClass1723) r10
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "callContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.bytedance.android.live.browser.jsbridge.base.GetAnchorPkInfoResultModel r3 = new com.bytedance.android.live.browser.jsbridge.base.GetAnchorPkInfoResultModel
            r3.<init>()
            com.bytedance.android.live.browser.jsbridge.base.GetAnchorPkInfoResultModel$Code r0 = com.bytedance.android.live.browser.jsbridge.base.GetAnchorPkInfoResultModel.Code.Success
            r3.LIZIZ(r0)
            X.16vI r6 = r9.b
            r1 = 0
            if (r6 != 0) goto L23
            X.16k1 r0 = r9.a
            if (r0 == 0) goto L69
            X.16vI r6 = r0.Y()
        L23:
            java.util.List r0 = X.AnonymousClass1724.LIZ(r10)
            java.lang.String r8 = "link_anchor_list_v2"
            r5 = 1
            if (r0 == 0) goto L85
            boolean r0 = r0.contains(r8)
            if (r0 != r5) goto L85
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            X.16k1 r0 = r9.a
            if (r0 == 0) goto L76
            X.16qO r0 = r0.I0()
            if (r0 == 0) goto L76
            java.util.List r0 = r0.LLILZIL()
            if (r0 == 0) goto L76
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r0.iterator()
        L50:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r2.next()
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r0 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r0
            java.lang.String r1 = X.C20972216vN.LJ(r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r1)
            r4.add(r0)
            goto L50
        L69:
            r6 = r1
            goto L23
        L6b:
            java.lang.Object r1 = org.json.JSONObject.wrap(r4)
            java.lang.String r0 = "null cannot be cast to non-null type org.json.JSONArray"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            if (r1 != 0) goto L7b
        L76:
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
        L7b:
            r7.put(r8, r1)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r7)
            r3.LIZJ(r0)
        L85:
            java.lang.String r4 = ""
            if (r6 == 0) goto Lc6
            java.util.List r0 = X.AnonymousClass1724.LIZ(r10)
            org.json.JSONObject r0 = r6.LIZJ(r0)
            if (r0 == 0) goto L9a
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            if (r0 == 0) goto L9a
            r4 = r0
        L9a:
            r3.LIZJ(r4)
        L9d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "param："
            r1.append(r0)
            java.util.List r0 = X.AnonymousClass1724.LIZ(r10)
            r1.append(r0)
            java.lang.String r0 = " res.data："
            r1.append(r0)
            java.lang.String r0 = r3.LIZ()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "GetAnchorPkInfoMethod"
            X.C21223317um.LIZLLL(r0, r1)
            r9.finishWithResult(r3)
            return
        Lc6:
            java.util.List r0 = X.AnonymousClass1724.LIZ(r10)
            java.lang.String r2 = "lynx_data"
            if (r0 == 0) goto L9d
            boolean r0 = r0.contains(r2)
            if (r0 != r5) goto L9d
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            X.16k1 r0 = r9.a
            if (r0 == 0) goto Lf0
            X.16lg r0 = r0.U1()
            if (r0 == 0) goto Lf0
            X.16lQ r0 = r0.getBattleSettings()
            if (r0 == 0) goto Lf0
            java.lang.String r0 = r0.getLynxData()
            if (r0 == 0) goto Lf0
            r4 = r0
        Lf0:
            r1.put(r2, r4)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
            r3.LIZJ(r0)
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1720.LJIIIZ(X.17yo, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
