package X;

/* renamed from: X.1DHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257541DHp implements InterfaceC2257861DIv {
    public final /* synthetic */ C2257331DGu LIZ;

    public C2257541DHp(C2257331DGu c2257331DGu) {
        this.LIZ = c2257331DGu;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a A[PHI: r1
      0x004a: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v7 java.lang.String) binds: [B:54:0x00ae, B:20:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075 A[PHI: r0
      0x0075: PHI (r0v14 java.lang.String) = (r0v6 java.lang.String), (r0v16 java.lang.String) binds: [B:50:0x00a7, B:32:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.Object r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof X.C1DI2
            if (r0 != 0) goto L5
            return
        L5:
            X.1DI2 r9 = (X.C1DI2) r9
            X.1DGv r1 = r9.LIZJ
            com.ss.ugc.live.sdk.msg.data.SdkResponse r5 = r9.LIZLLL
            com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWEventData r6 = r9.LIZ
            X.1DGu r0 = r8.LIZ
            r0.LIZ = r1
            java.util.List<com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData> r0 = r6.params
            java.lang.String r1 = X.C2257601DHv.LIZLLL(r0)
            if (r1 != 0) goto L1d
            java.lang.String r1 = r5.internal_ext
            if (r1 == 0) goto L21
        L1d:
            X.1DGu r0 = r8.LIZ
            r0.LIZIZ = r1
        L21:
            java.util.List<com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData> r0 = r6.params
            r4 = 1
            r7 = 0
            if (r0 == 0) goto Lac
            java.util.Iterator r3 = r0.iterator()
        L2b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData r0 = (com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData) r0
            java.lang.String r1 = r0.key
            java.lang.String r0 = "im-cursor"
            boolean r0 = kotlin.text.StringsKt.equals(r0, r1, r4)
            if (r0 == 0) goto L2b
        L42:
            com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData r2 = (com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData) r2
            if (r2 == 0) goto Lac
            java.lang.String r1 = r2.value
            if (r1 == 0) goto Lac
        L4a:
            X.1DGu r0 = r8.LIZ
            r0.LIZJ = r1
        L4e:
            java.util.List<com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData> r0 = r6.params
            if (r0 == 0) goto La5
            java.util.Iterator r3 = r0.iterator()
        L56:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData r0 = (com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData) r0
            java.lang.String r1 = r0.key
            java.lang.String r0 = "im-live_cursor"
            boolean r0 = kotlin.text.StringsKt.equals(r0, r1, r4)
            if (r0 == 0) goto L56
        L6d:
            com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData r2 = (com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData) r2
            if (r2 == 0) goto La5
            java.lang.String r0 = r2.value
            if (r0 == 0) goto La5
        L75:
            X.C2257331DGu.LJIIJ = r0
        L77:
            java.util.List<com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData> r0 = r6.params
            if (r0 == 0) goto La0
            java.util.Iterator r3 = r0.iterator()
        L7f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData r0 = (com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData) r0
            java.lang.String r1 = r0.key
            java.lang.String r0 = "im-wrds_preload_ext"
            boolean r0 = kotlin.text.StringsKt.equals(r0, r1, r4)
            if (r0 == 0) goto L7f
        L96:
            com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData r2 = (com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData) r2
            if (r2 == 0) goto La0
            java.lang.String r0 = r2.value
            if (r0 == 0) goto La0
            X.C2257331DGu.LJIIJJI = r0
        La0:
            return
        La1:
            r2 = r7
            goto L96
        La3:
            r2 = r7
            goto L6d
        La5:
            java.lang.String r0 = r5.live_cursor
            if (r0 == 0) goto L77
            goto L75
        Laa:
            r2 = r7
            goto L42
        Lac:
            java.lang.String r1 = r5.cursor
            if (r1 == 0) goto L4e
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2257541DHp.LIZIZ(java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    @Override // X.InterfaceC2257861DIv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1DI2 LIZ(com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWEventData r22, boolean r23, long r24) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2257541DHp.LIZ(com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWEventData, boolean, long):X.1DI2");
    }
}
