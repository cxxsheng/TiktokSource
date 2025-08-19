package X;

import Y.AContinuationS673S0100000_25;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129660fOT extends AbstractC1133610fUq implements InterfaceC1129680fOV {
    public C1132960fTn c;
    public C1132960fTn d;
    public C1132960fTn e;
    public boolean f;
    public boolean g;
    public boolean h;

    @Override // X.InterfaceC1129680fOV
    public final void LJZ() {
        if (!this.f && this.c != null) {
            this.f = true;
            Task.delay(1000L).continueWith(new AContinuationS673S0100000_25(this, 7), Task.UI_THREAD_EXECUTOR);
        }
        if (!this.g && this.d != null) {
            this.g = true;
            Task.delay(1000L).continueWith(new AContinuationS673S0100000_25(this, 6), Task.UI_THREAD_EXECUTOR);
        }
        if (!this.h && this.e != null) {
            this.h = true;
            Task.delay(1000L).continueWith(new AContinuationS673S0100000_25(this, 5), Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1129660fOT(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004e A[PHI: r2
      0x004e: PHI (r2v1 X.0fTn) = (r2v0 X.0fTn), (r2v4 X.0fTn), (r2v4 X.0fTn) binds: [B:29:0x004b, B:10:0x0017, B:12:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1133610fUq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLJ(X.C1133640fUt r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L3a
            X.0fTq r0 = r5.LJIILIIL()
            if (r0 == 0) goto L4a
            X.0fTx r0 = r0.LJI()
            if (r0 == 0) goto L4a
            X.0fTn r2 = r0.LIZ()
        L13:
            X.0fTq r0 = r5.LJIILIIL()
            if (r0 == 0) goto L4e
            X.0fTo r0 = r0.LJFF()
            if (r0 == 0) goto L4e
            X.0fTn r1 = r0.LJFF()
        L23:
            X.0fTq r0 = r5.LJIILIIL()
            if (r0 == 0) goto L33
            X.0fTp r0 = r0.LIZJ()
            if (r0 == 0) goto L33
            X.0fTn r3 = r0.LJFF()
        L33:
            if (r2 == 0) goto L3b
            r0 = 48
            r4.LJJLJ(r2, r0)
        L3a:
            return
        L3b:
            if (r1 == 0) goto L42
            r0 = 5
            r4.LJJLJ(r1, r0)
            return
        L42:
            if (r3 == 0) goto L3a
            r0 = 80
            r4.LJJLJ(r3, r0)
            return
        L4a:
            r2 = r3
            if (r5 == 0) goto L4e
            goto L13
        L4e:
            r1 = r3
            if (r5 == 0) goto L33
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1129660fOT.LJLLJ(X.0fUt):void");
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        C1132960fTn c1132960fTnLIZ;
        C1132960fTn c1132960fTnLJFF;
        C1132990fTq c1132990fTqLJIJI;
        C1132980fTp c1132980fTpLIZJ;
        C1132990fTq c1132990fTqLJIJI2;
        C1132970fTo c1132970fToLJFF;
        C1132990fTq c1132990fTqLJIJI3;
        C1133060fTx c1133060fTxLJI;
        C1132960fTn c1132960fTnLJFF2 = null;
        if (c1133650fUu != null && (c1132990fTqLJIJI3 = c1133650fUu.LJIJI()) != null && (c1133060fTxLJI = c1132990fTqLJIJI3.LJI()) != null) {
            c1132960fTnLIZ = c1133060fTxLJI.LIZ();
        } else {
            c1132960fTnLIZ = null;
        }
        this.c = c1132960fTnLIZ;
        if (c1133650fUu != null && (c1132990fTqLJIJI2 = c1133650fUu.LJIJI()) != null && (c1132970fToLJFF = c1132990fTqLJIJI2.LJFF()) != null) {
            c1132960fTnLJFF = c1132970fToLJFF.LJFF();
        } else {
            c1132960fTnLJFF = null;
        }
        this.d = c1132960fTnLJFF;
        if (c1133650fUu != null && (c1132990fTqLJIJI = c1133650fUu.LJIJI()) != null && (c1132980fTpLIZJ = c1132990fTqLJIJI.LIZJ()) != null) {
            c1132960fTnLJFF2 = c1132980fTpLIZJ.LJFF();
        }
        this.e = c1132960fTnLJFF2;
        this.f = false;
        this.g = false;
        this.h = false;
    }

    public final void LJJLJ(final C1132960fTn c1132960fTn, int i) {
        InterfaceC1128600fMl interfaceC1128600fMl;
        if (c1132960fTn != null && (interfaceC1128600fMl = (InterfaceC1128600fMl) this.a.query(InterfaceC1128600fMl.class)) != null) {
            interfaceC1128600fMl.LJJJJLL(c1132960fTn, i, new C1128850fNA() { // from class: X.0fN9
                @Override // X.InterfaceC1134090fVc
                public final void LIZ() {
                    String curShowScene;
                    String strLJII;
                    if (Intrinsics.areEqual(c1132960fTn.LIZJ(), "gold_pendant_allowance_guide_bubble")) {
                        Keva keva = C1127640fLD.LIZ;
                        InterfaceC1128920fNH interfaceC1128920fNH = (InterfaceC1128920fNH) this.a.query(InterfaceC1128920fNH.class);
                        String str = "";
                        if (interfaceC1128920fNH == null || (curShowScene = interfaceC1128920fNH.getCurShowScene()) == null) {
                            curShowScene = "";
                        }
                        String strLIZIZ = C1127640fLD.LIZIZ(curShowScene);
                        C1132930fTk c1132930fTkLJIIJJI = c1132960fTn.LJIIJJI();
                        if (c1132930fTkLJIIJJI != null && (strLJII = c1132930fTkLJIIJJI.LJII()) != null) {
                            str = strLJII;
                        }
                        C1128870fNC.LIZLLL(strLIZIZ, str, "act_end");
                    }
                }

                @Override // X.InterfaceC1134090fVc
                public final void LJIILL() {
                    String curShowScene;
                    String strLJII;
                    IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                    if (iGoldBoosterServiceLIZ != null) {
                        iGoldBoosterServiceLIZ.jumpToTaskPage("icon_guide_bubble", null, null);
                    }
                    if (Intrinsics.areEqual(c1132960fTn.LIZJ(), "gold_pendant_allowance_guide_bubble")) {
                        Keva keva = C1127640fLD.LIZ;
                        InterfaceC1128920fNH interfaceC1128920fNH = (InterfaceC1128920fNH) this.a.query(InterfaceC1128920fNH.class);
                        String str = "";
                        if (interfaceC1128920fNH == null || (curShowScene = interfaceC1128920fNH.getCurShowScene()) == null) {
                            curShowScene = "";
                        }
                        String strLIZIZ = C1127640fLD.LIZIZ(curShowScene);
                        C1132930fTk c1132930fTkLJIIJJI = c1132960fTn.LJIIJJI();
                        if (c1132930fTkLJIIJJI != null && (strLJII = c1132930fTkLJIIJJI.LJII()) != null) {
                            str = strLJII;
                        }
                        C1128870fNC.LIZJ(strLIZIZ, str, "act_end");
                    }
                }
            });
        }
    }
}
