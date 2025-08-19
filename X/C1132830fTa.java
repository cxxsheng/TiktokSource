package X;

import Y.ACListenerS0S0210000_2;
import android.view.View;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS42S2100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132830fTa {
    public static final C1133210fUC LJIIIIZZ(C1133030fTu c1133030fTu) {
        if (c1133030fTu.LJ()) {
            return new C1133210fUC(c1133030fTu.LIZLLL(), c1133030fTu.LIZJ());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1133220fUD LJII(X.C1132990fTq r4) {
        /*
            if (r4 == 0) goto L31
            boolean r1 = r4.LJIIIZ()
            r0 = 1
            if (r1 != r0) goto L31
        L9:
            r3 = 0
            if (r0 == 0) goto L33
            X.0fTo r0 = r4.LJFF()
            if (r0 == 0) goto L33
            X.0fUD r2 = new X.0fUD
            X.0fTs r0 = r0.LJI()
            if (r0 == 0) goto L2f
            X.0fTt r0 = r0.LJ()
            if (r0 == 0) goto L2f
            X.0fTu r0 = r0.LJFF()
            if (r0 == 0) goto L2f
            X.0fUC r1 = LJIIIIZZ(r0)
        L2a:
            r0 = 6
            r2.<init>(r1, r3, r0)
            return r2
        L2f:
            r1 = r3
            goto L2a
        L31:
            r0 = 0
            goto L9
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1132830fTa.LJII(X.0fTq):X.0fUD");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1133220fUD LIZLLL(X.C1132990fTq r4) {
        /*
            if (r4 == 0) goto L41
            boolean r1 = r4.LJIIIZ()
            r0 = 1
            if (r1 != r0) goto L41
        L9:
            r3 = 0
            if (r0 == 0) goto L43
            X.0fUD r2 = new X.0fUD
            X.0fTr r0 = r4.LJ()
            if (r0 == 0) goto L3f
            X.0fTt r0 = r0.LJFF()
            if (r0 == 0) goto L3f
            X.0fTu r0 = r0.LJFF()
            if (r0 == 0) goto L3f
            X.0fUC r1 = LJIIIIZZ(r0)
        L24:
            X.0fTr r0 = r4.LJ()
            if (r0 == 0) goto L3a
            X.0fU1 r0 = r0.LIZ()
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon r0 = r0.LIZJ()
            if (r0 == 0) goto L3a
            java.lang.String r3 = r0.LJFF()
        L3a:
            r0 = 2
            r2.<init>(r1, r3, r0)
            return r2
        L3f:
            r1 = r3
            goto L24
        L41:
            r0 = 0
            goto L9
        L43:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1132830fTa.LIZLLL(X.0fTq):X.0fUD");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C1132900fTh LIZJ(C1132930fTk c1132930fTk, boolean z) {
        String strLIZJ;
        C1126820fJt c1126820fJt;
        Integer numValueOf;
        C1126820fJt c1126820fJt2;
        Integer num;
        String strLJFF;
        List<C1132940fTl> listLJIIIIZZ = c1132930fTk.LJIIIIZZ();
        DylitePendantIcon dylitePendantIconLJFF = c1132930fTk.LJFF();
        Integer num2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (dylitePendantIconLJFF != null) {
            strLIZJ = dylitePendantIconLJFF.LIZJ();
        } else {
            strLIZJ = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(strLIZJ, DylitePendantIcon.IconGravity.START.getGravity());
        if (!C1133240fUF.LIZ(listLJIIIIZZ)) {
            return null;
        }
        DylitePendantIcon dylitePendantIconLJFF2 = c1132930fTk.LJFF();
        if (dylitePendantIconLJFF2 != null && (strLJFF = dylitePendantIconLJFF2.LJFF()) != null && strLJFF.length() != 0) {
            c1126820fJt = new C1126820fJt(dylitePendantIconLJFF2.LJFF(), objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, Integer.valueOf(dylitePendantIconLJFF2.LJI()), Integer.valueOf(dylitePendantIconLJFF2.LIZLLL()), 30);
        } else {
            c1126820fJt = null;
        }
        DylitePendantIcon dylitePendantIconLJFF3 = c1132930fTk.LJFF();
        if (dylitePendantIconLJFF3 != null) {
            numValueOf = Integer.valueOf(dylitePendantIconLJFF3.LJ());
        } else {
            numValueOf = null;
        }
        if (zAreEqual) {
            c1126820fJt2 = c1126820fJt;
            num = numValueOf;
            c1126820fJt = null;
        } else {
            c1126820fJt2 = null;
            num = null;
            num2 = numValueOf;
        }
        return new C1132900fTh(listLJIIIIZZ, c1126820fJt2, num, c1126820fJt, num2, z, c1132930fTk.LJI(), null, 128);
    }

    public static NormalizedExtendData LIZ(C1132990fTq c1132990fTq, String str, int i) {
        boolean z;
        C1132960fTn c1132960fTnLIZLLL;
        String str2;
        int iIntValue;
        C1132900fTh c1132900fThLIZJ;
        C1132900fTh c1132900fThLIZJ2;
        long jIntValue;
        Integer numLIZIZ;
        String extendType = str;
        if ((i & 4) != 0) {
            extendType = NormalizedExtendData.ExtendType.NORMAL.getType();
        }
        Intrinsics.checkNotNullParameter(extendType, "extendType");
        int iIntValue2 = 0;
        if (c1132990fTq != null && c1132990fTq.LJIIIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (c1132960fTnLIZLLL = c1132990fTq.LIZLLL()) != null) {
            String strLIZIZ = c1132960fTnLIZLLL.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                str2 = strLIZIZ;
            } else {
                str2 = "default";
            }
            Integer numLJIIIIZZ = c1132960fTnLIZLLL.LJIIIIZZ();
            if (numLJIIIIZZ != null) {
                iIntValue = numLJIIIIZZ.intValue();
            } else {
                iIntValue = 100;
            }
            C1132930fTk c1132930fTkLJIIJJI = c1132960fTnLIZLLL.LJIIJJI();
            if (c1132930fTkLJIIJJI != null) {
                c1132900fThLIZJ = LIZJ(c1132930fTkLJIIJJI, true);
            } else {
                c1132900fThLIZJ = null;
            }
            C1132930fTk c1132930fTkLJIIIZ = c1132960fTnLIZLLL.LJIIIZ();
            if (c1132930fTkLJIIIZ != null) {
                c1132900fThLIZJ2 = LIZJ(c1132930fTkLJIIIZ, true);
            } else {
                c1132900fThLIZJ2 = null;
            }
            C1126490fJM c1126490fJMLJFF = c1132960fTnLIZLLL.LJFF();
            if (c1126490fJMLJFF != null && (numLIZIZ = c1126490fJMLJFF.LIZIZ()) != null) {
                jIntValue = numLIZIZ.intValue();
            } else {
                jIntValue = PageSessionHandleDelay.DEFAULT;
            }
            if (c1132900fThLIZJ != null || c1132900fThLIZJ2 != null) {
                ALambdaS42S2100000_25 aLambdaS42S2100000_25 = new ALambdaS42S2100000_25(strLIZIZ, extendType, c1132960fTnLIZLLL, 5);
                Integer numLJIIJ = c1132960fTnLIZLLL.LJIIJ();
                if (numLJIIJ != null) {
                    iIntValue2 = numLJIIJ.intValue();
                }
                return new NormalizedExtendData(new C1133130fU4(c1132900fThLIZJ, c1132900fThLIZJ2, iIntValue2, 0, 0, new ACListenerS0S0210000_2(null, aLambdaS42S2100000_25, 24), new ACListenerS0S0210000_2(null, aLambdaS42S2100000_25, 25), 120), str2, jIntValue, iIntValue, extendType, c1132960fTnLIZLLL.LJI());
            }
        }
        return null;
    }

    public static final NormalizedExtendData LIZIZ(C1132990fTq c1132990fTq, View.OnClickListener onClickListener, boolean z) {
        boolean z2;
        C1132960fTn c1132960fTnLIZLLL;
        String str;
        int iIntValue;
        C1132900fTh c1132900fThLIZJ;
        C1132900fTh c1132900fThLIZJ2;
        long jIntValue;
        Integer numLIZIZ;
        int iIntValue2 = 0;
        if (c1132990fTq != null && c1132990fTq.LJIIIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (c1132960fTnLIZLLL = c1132990fTq.LIZLLL()) != null) {
            String strLIZIZ = c1132960fTnLIZLLL.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                str = strLIZIZ;
            } else {
                str = "default";
            }
            Integer numLJIIIIZZ = c1132960fTnLIZLLL.LJIIIIZZ();
            if (numLJIIIIZZ != null) {
                iIntValue = numLJIIIIZZ.intValue();
            } else {
                iIntValue = 100;
            }
            String type = NormalizedExtendData.ExtendType.BUBBLE.getType();
            C1132930fTk c1132930fTkLJIIJJI = c1132960fTnLIZLLL.LJIIJJI();
            if (c1132930fTkLJIIJJI != null) {
                c1132900fThLIZJ = LIZJ(c1132930fTkLJIIJJI, true);
            } else {
                c1132900fThLIZJ = null;
            }
            C1132930fTk c1132930fTkLJIIIZ = c1132960fTnLIZLLL.LJIIIZ();
            if (c1132930fTkLJIIIZ != null) {
                c1132900fThLIZJ2 = LIZJ(c1132930fTkLJIIIZ, true);
            } else {
                c1132900fThLIZJ2 = null;
            }
            C1126490fJM c1126490fJMLJFF = c1132960fTnLIZLLL.LJFF();
            if (c1126490fJMLJFF != null && (numLIZIZ = c1126490fJMLJFF.LIZIZ()) != null) {
                jIntValue = numLIZIZ.intValue();
            } else {
                jIntValue = PageSessionHandleDelay.DEFAULT;
            }
            if (c1132900fThLIZJ != null || c1132900fThLIZJ2 != null) {
                ALambdaS42S2100000_25 aLambdaS42S2100000_25 = new ALambdaS42S2100000_25(strLIZIZ, type, c1132960fTnLIZLLL, 3);
                Integer numLJIIJ = c1132960fTnLIZLLL.LJIIJ();
                if (numLJIIJ != null) {
                    iIntValue2 = numLJIIJ.intValue();
                }
                return new NormalizedExtendData(new C1133130fU4(c1132900fThLIZJ, c1132900fThLIZJ2, iIntValue2, 0, 0, new ACListenerS0S0210000_2(onClickListener, z, aLambdaS42S2100000_25, 19), new ACListenerS0S0210000_2(onClickListener, z, aLambdaS42S2100000_25, 20), 120), str, jIntValue, iIntValue, type, c1132960fTnLIZLLL.LJI());
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.normalize.NormalizedExtendData LJI(X.C1132990fTq r18, android.view.View.OnClickListener r19, boolean r20) {
        /*
            r1 = 1
            if (r18 == 0) goto L8f
            boolean r0 = r18.LJIIIZ()
            if (r0 != r1) goto L8f
            r0 = 1
        La:
            r12 = 0
            if (r0 == 0) goto L79
            X.0fTo r2 = r18.LJFF()
            if (r2 == 0) goto L79
            java.lang.String r4 = r2.LIZIZ()
            if (r4 == 0) goto L8c
            int r0 = r4.length()
            if (r0 == 0) goto L8c
            r14 = r4
        L20:
            java.lang.Integer r0 = r2.LJII()
            if (r0 == 0) goto L89
            int r17 = r0.intValue()
        L2a:
            X.0fTs r0 = r2.LJI()
            if (r0 == 0) goto L81
            java.lang.String r3 = r0.LIZIZ()
            if (r3 == 0) goto L82
            int r0 = r3.length()
            if (r0 == 0) goto L82
            r18 = r3
        L3e:
            X.0fTs r0 = r2.LJI()
            if (r0 == 0) goto L7f
            X.0fTk r0 = r0.LJII()
            if (r0 == 0) goto L7f
            X.0fTh r6 = LIZJ(r0, r1)
        L4e:
            X.0fTs r0 = r2.LJI()
            if (r0 == 0) goto L7d
            X.0fTk r0 = r0.LJFF()
            if (r0 == 0) goto L7d
            X.0fTh r7 = LIZJ(r0, r1)
        L5e:
            X.0fTs r0 = r2.LJI()
            if (r0 == 0) goto L7a
            X.0fJM r0 = r0.LIZLLL()
            if (r0 == 0) goto L7a
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L7a
            int r0 = r0.intValue()
            long r15 = (long) r0
        L75:
            if (r6 != 0) goto L92
            if (r7 != 0) goto L92
        L79:
            return r12
        L7a:
            r15 = 3000(0xbb8, double:1.482E-320)
            goto L75
        L7d:
            r7 = r12
            goto L5e
        L7f:
            r6 = r12
            goto L4e
        L81:
            r3 = r12
        L82:
            com.ss.android.ugc.aweme.normalize.NormalizedExtendData$ExtendType r0 = com.ss.android.ugc.aweme.normalize.NormalizedExtendData.ExtendType.NORMAL
            java.lang.String r18 = r0.getType()
            goto L3e
        L89:
            r17 = 100
            goto L2a
        L8c:
            java.lang.String r14 = "default"
            goto L20
        L8f:
            r0 = 0
            goto La
        L92:
            kotlin.jvm.internal.ALambdaS42S2100000_25 r1 = new kotlin.jvm.internal.ALambdaS42S2100000_25
            r0 = 4
            r1.<init>(r4, r3, r2, r0)
            X.0fU4 r5 = new X.0fU4
            r8 = 0
            Y.ACListenerS0S0210000_2 r11 = new Y.ACListenerS0S0210000_2
            r0 = 22
            r3 = r20
            r4 = r19
            r11.<init>(r4, r3, r1, r0)
            Y.ACListenerS0S0210000_2 r12 = new Y.ACListenerS0S0210000_2
            r0 = 23
            r12.<init>(r4, r3, r1, r0)
            r13 = 124(0x7c, float:1.74E-43)
            r9 = r8
            r10 = r8
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            java.util.Map r19 = r2.LIZLLL()
            com.ss.android.ugc.aweme.normalize.NormalizedExtendData r12 = new com.ss.android.ugc.aweme.normalize.NormalizedExtendData
            r13 = r5
            r12.<init>(r13, r14, r15, r17, r18, r19)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1132830fTa.LJI(X.0fTq, android.view.View$OnClickListener, boolean):com.ss.android.ugc.aweme.normalize.NormalizedExtendData");
    }

    public static final C1127330fKi LJ(C1132990fTq c1132990fTq, View.OnClickListener onClickListener, boolean z) {
        boolean z2;
        C1132980fTp c1132980fTpLIZJ;
        String str;
        int iIntValue;
        C1132900fTh c1132900fThLIZJ;
        C1135130fXI c1135130fXI;
        float fLJ;
        float f;
        ViewOnClickListenerC1127090fKK viewOnClickListenerC1127090fKKLJJLIIIJJIZ;
        C1132900fTh c1132900fThLIZJ2;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Integer numLIZJ;
        Integer numLIZ;
        Integer numLJI;
        C1132930fTk c1132930fTkLJII;
        C1133120fU3 c1133120fU3LIZLLL;
        Integer numLIZ2;
        C1132930fTk c1132930fTkLJIIIIZZ;
        List<C1132940fTl> listLJIIIIZZ;
        C1132940fTl c1132940fTl;
        String strLIZIZ;
        C1133150fU6 c1133150fU6LIZLLL;
        String strLIZIZ2;
        String strLIZIZ3;
        Float fLIZ;
        C1132930fTk c1132930fTkLJIIIIZZ2;
        if (c1132990fTq != null && c1132990fTq.LJIIIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1127330fKi c1127330fKi = null;
        C1126490fJM c1126490fJMLJFF = null;
        c1127330fKi = null;
        c1127330fKi = null;
        if (z2 && (c1132980fTpLIZJ = c1132990fTq.LIZJ()) != null) {
            String strLIZIZ4 = c1132980fTpLIZJ.LIZIZ();
            if (strLIZIZ4 != null && strLIZIZ4.length() != 0) {
                str = strLIZIZ4;
            } else {
                str = "default";
            }
            Integer numLJII = c1132980fTpLIZJ.LJII();
            if (numLJII != null) {
                iIntValue = numLJII.intValue();
            } else {
                iIntValue = 100;
            }
            C1132950fTm c1132950fTmLJI = c1132980fTpLIZJ.LJI();
            if (c1132950fTmLJI != null && (c1132930fTkLJIIIIZZ2 = c1132950fTmLJI.LJIIIIZZ()) != null) {
                c1132900fThLIZJ = LIZJ(c1132930fTkLJIIIIZZ2, false);
            } else {
                c1132900fThLIZJ = null;
            }
            C1133100fU1 c1133100fU1LIZ = c1132980fTpLIZJ.LIZ();
            if (c1133100fU1LIZ == null || (((strLIZIZ = c1133100fU1LIZ.LIZIZ()) == null || strLIZIZ.length() == 0) && ((c1133150fU6LIZLLL = c1133100fU1LIZ.LIZLLL()) == null || (strLIZIZ2 = c1133150fU6LIZLLL.LIZIZ()) == null || strLIZIZ2.length() == 0))) {
                c1135130fXI = C1135130fXI.LJII;
            } else {
                String strLIZIZ5 = c1133100fU1LIZ.LIZIZ();
                Float fLIZ2 = c1133100fU1LIZ.LIZ();
                C1133150fU6 c1133150fU6LIZLLL2 = c1133100fU1LIZ.LIZLLL();
                if (c1133150fU6LIZLLL2 != null) {
                    strLIZIZ3 = c1133150fU6LIZLLL2.LIZIZ();
                } else {
                    strLIZIZ3 = null;
                }
                C1133150fU6 c1133150fU6LIZLLL3 = c1133100fU1LIZ.LIZLLL();
                if (c1133150fU6LIZLLL3 != null) {
                    fLIZ = c1133150fU6LIZLLL3.LIZ();
                } else {
                    fLIZ = null;
                }
                c1135130fXI = new C1135130fXI(strLIZIZ5, fLIZ2, strLIZIZ3, fLIZ, Float.valueOf(0.5f), Float.valueOf(100.0f));
            }
            C1132950fTm c1132950fTmLJI2 = c1132980fTpLIZJ.LJI();
            if (c1132950fTmLJI2 != null && (c1132930fTkLJIIIIZZ = c1132950fTmLJI2.LJIIIIZZ()) != null && (listLJIIIIZZ = c1132930fTkLJIIIIZZ.LJIIIIZZ()) != null && (c1132940fTl = (C1132940fTl) CollectionsKt___CollectionsKt.getOrNull(listLJIIIIZZ, 0)) != null) {
                fLJ = c1132940fTl.LJ();
            } else {
                fLJ = 0.0f;
            }
            C1132950fTm c1132950fTmLJI3 = c1132980fTpLIZJ.LJI();
            if (c1132950fTmLJI3 != null && (numLIZ2 = c1132950fTmLJI3.LIZ()) != null && numLIZ2.intValue() > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (c1132900fThLIZJ != null) {
                InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
                if (interfaceC1132230fSc != null) {
                    C1132950fTm c1132950fTmLJI4 = c1132980fTpLIZJ.LJI();
                    if (c1132950fTmLJI4 != null) {
                        c1133120fU3LIZLLL = c1132950fTmLJI4.LIZLLL();
                    } else {
                        c1133120fU3LIZLLL = null;
                    }
                    viewOnClickListenerC1127090fKKLJJLIIIJJIZ = interfaceC1132230fSc.LJJLIIIJJIZ(strLIZIZ4, c1133120fU3LIZLLL, c1132980fTpLIZJ.LJ());
                } else {
                    viewOnClickListenerC1127090fKKLJJLIIIJJIZ = null;
                }
                ACListenerS0S0210000_2 aCListenerS0S0210000_2 = new ACListenerS0S0210000_2(onClickListener, z, viewOnClickListenerC1127090fKKLJJLIIIJJIZ, 21);
                C1132950fTm c1132950fTmLJI5 = c1132980fTpLIZJ.LJI();
                if (c1132950fTmLJI5 != null && (c1132930fTkLJII = c1132950fTmLJI5.LJII()) != null) {
                    c1132900fThLIZJ2 = LIZJ(c1132930fTkLJII, false);
                } else {
                    c1132900fThLIZJ2 = null;
                }
                C1132950fTm c1132950fTmLJI6 = c1132980fTpLIZJ.LJI();
                if (c1132950fTmLJI6 != null) {
                    c1126490fJMLJFF = c1132950fTmLJI6.LJFF();
                }
                C1126490fJM c1126490fJM = c1126490fJMLJFF;
                C1132950fTm c1132950fTmLJI7 = c1132980fTpLIZJ.LJI();
                if (c1132950fTmLJI7 != null && (numLJI = c1132950fTmLJI7.LJI()) != null) {
                    iIntValue2 = numLJI.intValue();
                } else {
                    iIntValue2 = 36;
                }
                C1132950fTm c1132950fTmLJI8 = c1132980fTpLIZJ.LJI();
                if (c1132950fTmLJI8 != null && (numLIZ = c1132950fTmLJI8.LIZ()) != null) {
                    iIntValue3 = numLIZ.intValue();
                } else {
                    iIntValue3 = -2;
                }
                C1132950fTm c1132950fTmLJI9 = c1132980fTpLIZJ.LJI();
                if (c1132950fTmLJI9 != null && (numLIZJ = c1132950fTmLJI9.LIZJ()) != null) {
                    iIntValue4 = numLIZJ.intValue();
                } else {
                    iIntValue4 = -2;
                }
                c1127330fKi = new C1127330fKi(new C1127350fKk(c1135130fXI, c1132900fThLIZJ, c1132900fThLIZJ2, c1126490fJM, iIntValue2, iIntValue4, iIntValue3, fLJ, f, f, 0, aCListenerS0S0210000_2, aCListenerS0S0210000_2, 3072), str, iIntValue, c1132980fTpLIZJ.LJ());
            }
        }
        return c1127330fKi;
    }
}
