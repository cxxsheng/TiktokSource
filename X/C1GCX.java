package X;

/* renamed from: X.1GCX, reason: invalid class name */
/* loaded from: classes47.dex */
public final /* synthetic */ class C1GCX implements InterfaceC1508420pFN {
    public final /* synthetic */ C1GCT LIZ;
    public final /* synthetic */ InterfaceC1508420pFN LIZIZ;
    public final /* synthetic */ Class LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ InterfaceC1508420pFN LJ;
    public final /* synthetic */ Object LJFF;

    public /* synthetic */ C1GCX(C1GCT c1gct, InterfaceC1508420pFN interfaceC1508420pFN, Class cls, String str, InterfaceC1508420pFN interfaceC1508420pFN2, Object obj, long j) {
        this.LIZ = c1gct;
        this.LIZIZ = interfaceC1508420pFN;
        this.LIZJ = cls;
        this.LIZLLL = str;
        this.LJ = interfaceC1508420pFN2;
        this.LJFF = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[PHI: r11
      0x002a: PHI (r11v4 java.lang.Object) = (r11v2 java.lang.Object), (r11v5 java.lang.Object) binds: [B:20:0x0049, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // X.InterfaceC1508420pFN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void accept(java.lang.Object r11) {
        /*
            r10 = this;
            X.1GCT r9 = r10.LIZ
            X.0pFN r2 = r10.LIZIZ
            java.lang.Class r3 = r10.LIZJ
            java.lang.String r8 = r10.LIZLLL
            X.0pFN r7 = r10.LJ
            r9.getClass()
            if (r2 == 0) goto L3b
            java.lang.Class<X.0pFN> r1 = X.InterfaceC1508420pFN.class
            r0 = 0
            java.lang.Class r1 = X.C1291830jc2.LIZ(r0, r1, r2)
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            r6 = 0
            if (r0 == r3) goto L64
            java.lang.Class<kotlin.Unit> r0 = kotlin.Unit.class
            if (r0 == r3) goto L64
            r5 = -4
            if (r1 == 0) goto L3c
            boolean r0 = r1.isInstance(r11)
            if (r0 == 0) goto L3c
        L28:
            if (r11 != 0) goto L63
        L2a:
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            if (r0 == r1) goto L63
            java.lang.String r0 = "unsupported result type."
            r9.LIZJ(r5, r8, r0, r6)
            com.bytedance.pia.core.api.bridge.PiaMethod$InvalidResultError r0 = new com.bytedance.pia.core.api.bridge.PiaMethod$InvalidResultError
            r0.<init>()
            X.C1GCT.LIZLLL(r7, r0)
        L3b:
            return
        L3c:
            java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
            if (r0 != r1) goto L49
            com.google.gson.Gson r0 = com.bytedance.pia.core.utils.GsonUtils.LIZIZ()     // Catch: java.lang.Throwable -> L4b
            com.google.gson.JsonElement r11 = r0.toJsonTree(r11)     // Catch: java.lang.Throwable -> L4b
            goto L28
        L49:
            r11 = r6
            goto L2a
        L4b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.pi.co.br.pia"
            java.lang.String r0 = "lambda$call$3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r9.LIZJ(r5, r8, r6, r4)
            com.bytedance.pia.core.api.bridge.PiaMethod$InvalidResultError r0 = new com.bytedance.pia.core.api.bridge.PiaMethod$InvalidResultError
            r0.<init>()
            X.C1GCT.LIZLLL(r7, r0)
            return
        L63:
            r6 = r11
        L64:
            r2.accept(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GCX.accept(java.lang.Object):void");
    }
}
