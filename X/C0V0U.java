package X;

/* renamed from: X.0V0U, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0V0U extends AbstractC794700Uzh implements C0V0Y {
    public final String LIZIZ;
    public final String LIZLLL;
    public String LJ;
    public String LJFF;
    public C0V0T LJI;
    public String LJIIIIZZ;
    public final C0V0G LIZJ = C798630VEk.LIZ();
    public final boolean LJII = true;

    @Override // X.C0V0Y
    public final void LIZIZ() {
    }

    public abstract void LJII(C0V1C c0v1c);

    public abstract void LJIIIIZZ(C795340V1t c795340V1t);

    @Override // X.C0VIV
    public final void LJ(C0V1C c0v1c) throws NumberFormatException {
        AbstractC794700Uzh.LJI(c0v1c);
        LJII(c0v1c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (r1.endsWith(r2) != false) goto L19;
     */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0V0T] */
    @Override // X.C0VIV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.os.Bundle r8) {
        /*
            r7 = this;
            boolean r0 = r7.LJII
            if (r0 == 0) goto L58
            java.lang.String r0 = r7.LIZLLL
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4f
            java.lang.String r0 = r7.LIZLLL
            int r0 = r0.length()
            r2 = 11
            if (r0 != r2) goto L4f
            java.lang.String r0 = r7.LIZIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4f
            java.lang.String r1 = r7.LIZLLL
            r0 = 0
            r4 = 3
            java.lang.String r3 = r1.substring(r0, r4)
            java.lang.String r1 = r7.LIZLLL
            r0 = 7
            java.lang.String r2 = r1.substring(r0, r2)
            java.lang.String r0 = r7.LIZIZ
            java.lang.String r1 = r0.trim()
            java.lang.String r0 = "+86"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto L43
            java.lang.String r0 = r1.substring(r4)
            java.lang.String r1 = r0.trim()
        L43:
            boolean r0 = r1.startsWith(r3)
            if (r0 == 0) goto L4f
            boolean r0 = r1.endsWith(r2)
            if (r0 != 0) goto L58
        L4f:
            X.0V1B r0 = new X.0V1B
            r0.<init>()
            r7.LJII(r0)
            return
        L58:
            java.lang.String r0 = "access_token"
            java.lang.String r0 = r8.getString(r0)
            r7.LJ = r0
            java.lang.String r0 = "carrier_from"
            java.lang.String r0 = r8.getString(r0)
            r7.LJFF = r0
            java.lang.String r0 = "carrier_app_id"
            java.lang.String r0 = r8.getString(r0)
            r7.LJIIIIZZ = r0
            X.0V0T r0 = new X.0V0T
            r0.<init>()
            r7.LJI = r0
            java.util.Map<java.lang.String, java.lang.String> r0 = r7.LIZ
            if (r0 != 0) goto L82
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r7.LIZ = r0
        L82:
            java.util.Map<java.lang.String, java.lang.String> r2 = r7.LIZ
            java.lang.String r1 = "provider_app_id"
            java.lang.String r0 = r7.LJIIIIZZ
            r2.put(r1, r0)
            X.0V0G r0 = r7.LIZJ
            java.lang.String r1 = r7.LIZLLL
            java.lang.String r2 = r7.LIZIZ
            java.lang.String r3 = r7.LJ
            java.lang.String r4 = r7.LJFF
            java.util.Map<java.lang.String, java.lang.String> r5 = r7.LIZ
            X.0V0T r6 = r7.LJI
            r0.LJJIL(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0V0U.LIZ(android.os.Bundle):void");
    }

    public C0V0U(String str, String str2) {
        this.LIZIZ = str2;
        this.LIZLLL = str;
    }
}
