package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13nK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20157913nK implements InterfaceC20158313nO, InterfaceC20158113nM {
    public final C20158513nQ LIZ;
    public C20158713nS LIZIZ;
    public final C20157213nD LIZJ;
    public String LIZLLL;

    public void LIZLLL(String str) {
    }

    public C20157213nD LJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC20158113nM
    public final void LIZ(C20158713nS c20158713nS) {
        this.LIZIZ = c20158713nS;
    }

    public C20157913nK(C20158513nQ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZJ = new C20157213nD(this);
        this.LIZ = config;
    }

    @Override // X.InterfaceC20158313nO
    public void LIZIZ(C20156813n9 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LJ().LIZ(info);
        LJFF(info.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r3) {
        /*
            r2 = this;
            X.13nS r0 = r2.LIZIZ
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.String r1 = "background"
            if (r3 == 0) goto L17
            java.lang.String r0 = r2.LIZLLL
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L17
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L27
        L17:
            java.lang.String r0 = r2.LIZLLL
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L38
            if (r3 == 0) goto L38
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L38
        L27:
            java.lang.String r0 = r2.LIZLLL
        L29:
            r2.LIZLLL(r0)
            X.13nD r0 = r2.LJ()
            r0.LIZJ()
        L33:
            if (r3 == 0) goto L37
            r2.LIZLLL = r3
        L37:
            return
        L38:
            X.13nS r0 = r2.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.LIZJ
            if (r0 <= 0) goto L33
            X.13nD r0 = r2.LJ()
            int r1 = r0.LIZIZ
            X.13nS r0 = r2.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.LIZJ
            if (r1 < r0) goto L33
            r0 = r3
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20157913nK.LJFF(java.lang.String):void");
    }

    @Override // X.InterfaceC20158113nM
    public final void LIZJ(String str, C20158713nS c20158713nS) {
        this.LIZIZ = c20158713nS;
        LJFF(str);
    }
}
