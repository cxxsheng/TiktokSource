package X;

import com.ss.android.ugc.aweme.goldbooster_api.GoldConstants$PendantBizType;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.business_priority.PendantBusinessType;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132440fSx extends AbstractC1133610fUq implements InterfaceC1130140fPF {
    public C1132990fTq c;
    public C1132190fSY d;

    @Override // X.InterfaceC1130140fPF
    public final C1132990fTq LJJJLL() {
        return this.c;
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJJIL() {
        LJJLJ("syncViewState");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132440fSx(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        C1132190fSY c1132190fSYLIZ;
        C1134430fWA.LIZ.getClass();
        C1132990fTq c1132990fTqLJIILIIL = null;
        if (!C1134430fWA.LJIILLIIL.get()) {
            if (c1133640fUt != null) {
                c1132190fSYLIZ = c1133640fUt.LIZ();
            } else {
                c1132190fSYLIZ = null;
            }
            this.d = c1132190fSYLIZ;
        }
        if (c1133640fUt != null) {
            c1132990fTqLJIILIIL = c1133640fUt.LJIILIIL();
        }
        this.c = c1132990fTqLJIILIIL;
        LJJLJ("default");
    }

    public final void LJJLJ(String str) {
        String strLIZIZ;
        C1133000fTr c1133000fTrLJ;
        C1133100fU1 c1133100fU1LIZ;
        DylitePendantIcon dylitePendantIconLIZJ;
        InterfaceC1132130fSS interfaceC1132130fSS;
        C1133000fTr c1133000fTrLJ2;
        String strLIZ;
        C960970b0O c960970b0OLJII;
        InterfaceC1132550fT8 interfaceC1132550fT8 = (InterfaceC1132550fT8) this.a.LJJ(InterfaceC1132550fT8.class);
        String strLJFF = null;
        if (interfaceC1132550fT8 != null) {
            C1132990fTq c1132990fTq = this.c;
            if (c1132990fTq != null && (c960970b0OLJII = c1132990fTq.LJII()) != null) {
                strLIZ = c960970b0OLJII.LIZ();
            } else {
                strLIZ = null;
            }
            interfaceC1132550fT8.setProgressColor(strLIZ);
        }
        C1132490fT2 c1132490fT2 = PendantBusinessType.Companion;
        int i = C1132200fSZ.c;
        PendantBusinessType pendantBusinessTypeLIZ = C1132450fSy.LIZ();
        c1132490fT2.getClass();
        if (C1132490fT2.LIZ(pendantBusinessTypeLIZ) && FloatViewActiveStatusManager.a.LJJIJL()) {
            C1132990fTq c1132990fTq2 = this.c;
            if (c1132990fTq2 != null && (c1133000fTrLJ2 = c1132990fTq2.LJ()) != null) {
                strLIZIZ = c1133000fTrLJ2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!Intrinsics.areEqual(strLIZIZ, GoldConstants$PendantBizType.UN_ACTIVATE.getType())) {
                C1132190fSY c1132190fSY = this.d;
                if (c1132190fSY == null || !Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE)) {
                    if (Intrinsics.areEqual(str, "syncViewState") && (interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class)) != null && interfaceC1132130fSS.LLIIIZ() && EnhanceVideoInfoManager.LJFF()) {
                        C1134430fWA.LIZ.getClass();
                        if (!C1134430fWA.LJI) {
                            return;
                        }
                    }
                    InterfaceC1133260fUH interfaceC1133260fUH = (InterfaceC1133260fUH) this.a.LJJ(InterfaceC1133260fUH.class);
                    if (interfaceC1133260fUH != null) {
                        C1132990fTq c1132990fTq3 = this.c;
                        if (c1132990fTq3 != null && (c1133000fTrLJ = c1132990fTq3.LJ()) != null && (c1133100fU1LIZ = c1133000fTrLJ.LIZ()) != null && (dylitePendantIconLIZJ = c1133100fU1LIZ.LIZJ()) != null) {
                            strLJFF = dylitePendantIconLIZJ.LJFF();
                        }
                        interfaceC1133260fUH.LLLLLZ(strLJFF);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    @Override // X.AbstractC1133610fUq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIII(X.C1133650fUu r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 == 0) goto L9a
            X.0fSY r0 = r4.LIZ()
        L7:
            r3.d = r0
            if (r4 == 0) goto L98
            int r1 = r4.LJIJJLI()
            r0 = 2
            if (r1 == r0) goto L8c
            X.0fTq r0 = r4.LJIJI()
            if (r0 == 0) goto L98
            java.lang.String r1 = r0.LJIIIIZZ()
        L1c:
            java.lang.String r0 = "newbie_long_node_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8f
            X.0fVd r0 = r4.LJJIIZI()
            if (r0 == 0) goto L91
            X.0fTq r0 = r0.LIZLLL()
            if (r0 == 0) goto L91
            X.0fVd r0 = r4.LJJIIZI()
            if (r0 == 0) goto L96
            X.0fTq r0 = r0.LIZLLL()
        L3a:
            r3.c = r0
            java.lang.String r0 = "default"
            r3.LJJLJ(r0)
            com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager r0 = com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager.a
            boolean r0 = r0.LJJIJL()
            if (r0 != 0) goto L8c
            X.0fTq r0 = r3.c
            if (r0 == 0) goto L8d
            X.0fTr r0 = r0.LJ()
            if (r0 == 0) goto L8d
            java.lang.String r1 = r0.LIZIZ()
        L57:
            com.ss.android.ugc.aweme.goldbooster_api.GoldConstants$PendantBizType r0 = com.ss.android.ugc.aweme.goldbooster_api.GoldConstants$PendantBizType.UN_ACTIVATE
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8c
            X.0fJ2 r1 = r3.a
            java.lang.Class<X.0fP8> r0 = X.InterfaceC1130070fP8.class
            X.0fUV r1 = r1.LJJ(r0)
            X.0fP8 r1 = (X.InterfaceC1130070fP8) r1
            if (r1 == 0) goto L8c
            X.0fTq r0 = r3.c
            if (r0 == 0) goto L89
            X.0fTr r0 = r0.LJ()
            if (r0 == 0) goto L89
            X.0fU1 r0 = r0.LIZ()
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon r0 = r0.LIZJ()
            if (r0 == 0) goto L89
            java.lang.String r2 = r0.LJFF()
        L89:
            r1.LJLILLLLZI(r2)
        L8c:
            return
        L8d:
            r1 = r2
            goto L57
        L8f:
            if (r4 == 0) goto L96
        L91:
            X.0fTq r0 = r4.LJIJI()
            goto L3a
        L96:
            r0 = r2
            goto L3a
        L98:
            r1 = r2
            goto L1c
        L9a:
            r0 = r2
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1132440fSx.LLJJIII(X.0fUu):void");
    }
}
