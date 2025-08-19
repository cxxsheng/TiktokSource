package X;

import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17BN, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BN {
    public final C17B9 LIZ = new C17DS() { // from class: X.17B9
        public final C21029817Bd LIZ = new C21029817Bd();
        public final float LIZIZ;
        public final float LIZJ;

        @Override // X.C17DS
        public final boolean LIZIZ() {
            return false;
        }

        {
            C671140QEb c671140QEb = C671140QEb.LIZ;
            this.LIZIZ = c671140QEb.LIZ();
            c671140QEb.getClass();
            this.LIZJ = ((Number) C671140QEb.LJI.getValue(c671140QEb, C671140QEb.LIZIZ[4])).floatValue();
        }

        @Override // X.C17DS
        public final C17B7 LIZ(C17B8 param, boolean z, Boolean bool, boolean z2) {
            float f;
            int iLIZ;
            int i;
            C21042017Fv c21042017Fv;
            C21042217Fx canvas;
            Intrinsics.checkNotNullParameter(param, "param");
            if (z && Intrinsics.areEqual(bool, Boolean.FALSE) && param.LIZ > param.LIZIZ) {
                this.LIZ.getClass();
                return C21029817Bd.LIZ(param);
            }
            int iLIZIZ = param.LIZ;
            Integer numLIZ = C21033817Cr.LIZ(iLIZIZ, param.LIZ());
            if (numLIZ == null) {
                return null;
            }
            int iIntValue = numLIZ.intValue();
            if (param.LJIIIZ) {
                f = this.LIZJ;
            } else {
                f = this.LIZIZ;
            }
            float f2 = iLIZIZ;
            int iLIZ2 = ((int) (f * ((int) (f2 / 0.5625f)))) + C17CP.LIZ(param.LJI, param.LIZJ);
            C21031617Bv c21031617Bv = param.LJII;
            int i2 = 0;
            if (c21031617Bv != null) {
                iLIZ = C21031217Br.LIZ(c21031617Bv);
            } else {
                iLIZ = 0;
            }
            int i3 = iLIZ2 + iLIZ;
            if (param.LJIIIIZZ == UILayout.FULL.ordinal()) {
                iIntValue = param.LIZIZ;
                C171D c171d = param.LJ;
                if (c171d != null && (c21042017Fv = c171d.LIZIZ) != null && (canvas = c21042017Fv.getCanvas()) != null) {
                    iLIZIZ = (canvas.LIZIZ() * iIntValue) / canvas.LIZ();
                }
                i = param.LIZ - iLIZIZ;
                if (z2 && iLIZIZ < C1621630sBy.LJJI()) {
                    iLIZIZ = param.LIZ;
                    Integer numLIZ2 = C21033817Cr.LIZ(iLIZIZ, param.LIZ());
                    if (numLIZ2 != null) {
                        iIntValue = numLIZ2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    i3 = (param.LIZIZ - iIntValue) / 2;
                }
                return new C17B7(iLIZIZ, iIntValue, i2, i);
            }
            if (param.LJIIIIZZ == UILayout.FULL_RECORD.ordinal()) {
                Float fLIZ = param.LIZ();
                if (fLIZ == null) {
                    return null;
                }
                iIntValue = (int) (f2 / fLIZ.floatValue());
            }
            i = 0;
            i2 = i3;
            return new C17B7(iLIZIZ, iIntValue, i2, i);
        }
    };
    public final C17BA LIZIZ = new C17DS() { // from class: X.17BA
        public final C21029817Bd LIZ = new C21029817Bd();
        public final float LIZIZ = C671140QEb.LIZ.LIZ();

        @Override // X.C17DS
        public final boolean LIZIZ() {
            return false;
        }

        @Override // X.C17DS
        public final C17B7 LIZ(C17B8 param, boolean z, Boolean bool, boolean z2) {
            int iLIZJ;
            C21042017Fv c21042017Fv;
            C21041717Fs c21041717FsLJ;
            Intrinsics.checkNotNullParameter(param, "param");
            if (z && Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Integer numLIZIZ = C21033817Cr.LIZIZ(param.LIZIZ, param.LIZ());
                if (numLIZIZ == null) {
                    return null;
                }
                if (numLIZIZ.intValue() < param.LIZ) {
                    this.LIZ.getClass();
                    return C21029817Bd.LIZ(param);
                }
            }
            int i = (int) ((param.LIZIZ * 9.0f) / 16.0f);
            Integer numLIZ = C21033817Cr.LIZ(i, param.LIZ());
            if (numLIZ == null) {
                return null;
            }
            int iIntValue = numLIZ.intValue();
            C171D c171d = param.LJ;
            int iLIZ = 0;
            if (c171d != null && (c21042017Fv = c171d.LIZIZ) != null && (c21041717FsLJ = c21042017Fv.LJ()) != null) {
                iLIZJ = c21041717FsLJ.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (!((InterfaceC2424509Vg) C0QE0.LIZIZ.getValue(null, C0QE0.LIZ[0])).getEnablePkMultiFoldFix() || iLIZJ != UILayout.FULL.ordinal()) {
                int iLIZ2 = ((int) (this.LIZIZ * ((int) (i / 0.5625f)))) + C17CP.LIZ(param.LJI, param.LIZJ);
                C21031617Bv c21031617Bv = param.LJII;
                if (c21031617Bv != null) {
                    iLIZ = C21031217Br.LIZ(c21031617Bv);
                }
                iLIZ += iLIZ2;
            }
            return new C17B7(i, iIntValue, iLIZ, (int) ((param.LIZ - i) / 2.0f));
        }
    };
    public final C17BB LIZJ = new C17DS() { // from class: X.17BB
        public final C21029817Bd LIZ = new C21029817Bd();
        public final int LIZIZ = C17FL.LIZIZ(134);

        @Override // X.C17DS
        public final boolean LIZIZ() {
            return false;
        }

        @Override // X.C17DS
        public final C17B7 LIZ(C17B8 param, boolean z, Boolean bool, boolean z2) {
            int iLIZ;
            int i;
            C21042017Fv c21042017Fv;
            C21042217Fx canvas;
            Intrinsics.checkNotNullParameter(param, "param");
            if (z && Intrinsics.areEqual(bool, Boolean.FALSE) && param.LIZ > param.LIZIZ) {
                this.LIZ.getClass();
                return C21029817Bd.LIZ(param);
            }
            int iLIZIZ = param.LIZ;
            Integer numLIZ = C21033817Cr.LIZ(iLIZIZ, param.LIZ());
            if (numLIZ != null) {
                int iIntValue = numLIZ.intValue();
                int iLIZ2 = this.LIZIZ + C17CP.LIZ(param.LJI, param.LIZJ);
                C21031617Bv c21031617Bv = param.LJII;
                int i2 = 0;
                if (c21031617Bv != null) {
                    iLIZ = C21031217Br.LIZ(c21031617Bv);
                } else {
                    iLIZ = 0;
                }
                int i3 = iLIZ2 + iLIZ;
                if (param.LJIIIIZZ == UILayout.FULL.ordinal()) {
                    iIntValue = C1621630sBy.LJIL();
                    C171D c171d = param.LJ;
                    if (c171d != null && (c21042017Fv = c171d.LIZIZ) != null && (canvas = c21042017Fv.getCanvas()) != null) {
                        iLIZIZ = (canvas.LIZIZ() * iIntValue) / canvas.LIZ();
                    }
                    i = (param.LIZ - iLIZIZ) / 2;
                } else {
                    i = 0;
                    i2 = i3;
                }
                return new C17B7(iLIZIZ, iIntValue, i2, i);
            }
            return null;
        }
    };
    public final C17BC LIZLLL = new C17DS() { // from class: X.17BC
        public final C21029817Bd LIZ = new C21029817Bd();

        @Override // X.C17DS
        public final boolean LIZIZ() {
            return true;
        }

        @Override // X.C17DS
        public final C17B7 LIZ(C17B8 param, boolean z, Boolean bool, boolean z2) {
            int iLIZ;
            C21042017Fv c21042017Fv;
            C21042217Fx canvas;
            Intrinsics.checkNotNullParameter(param, "param");
            if (z && Intrinsics.areEqual(bool, Boolean.FALSE) && param.LIZ < param.LIZIZ) {
                this.LIZ.getClass();
                return C21029817Bd.LIZ(param);
            }
            int iLJIL = param.LIZIZ;
            Integer numLIZIZ = C21033817Cr.LIZIZ(iLJIL, param.LIZ());
            if (numLIZIZ != null) {
                int iIntValue = numLIZIZ.intValue();
                int iLIZ2 = C17CP.LIZ(param.LJI, param.LIZJ);
                C21031617Bv c21031617Bv = param.LJII;
                int i = 0;
                if (c21031617Bv != null) {
                    iLIZ = C21031217Br.LIZ(c21031617Bv);
                } else {
                    iLIZ = 0;
                }
                int i2 = iLIZ2 + iLIZ;
                int i3 = (int) ((param.LIZ - iIntValue) / 2.0f);
                if (param.LJIIIIZZ == UILayout.FULL.ordinal()) {
                    iLJIL = C1621630sBy.LJIL();
                    C171D c171d = param.LJ;
                    if (c171d != null && (c21042017Fv = c171d.LIZIZ) != null && (canvas = c21042017Fv.getCanvas()) != null) {
                        iIntValue = (canvas.LIZIZ() * iLJIL) / canvas.LIZ();
                    }
                    i3 = (param.LIZ - iIntValue) / 2;
                } else {
                    i = i2;
                }
                return new C17B7(iIntValue, iLJIL, i, i3);
            }
            return null;
        }
    };

    public final C17DS LIZ(C17NH liveMode, boolean z) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        DeviceType deviceTypeLIZ = C17CL.LIZ();
        if (!C21032417Cd.LIZ(C21032517Ce.LIZ(liveMode), deviceTypeLIZ)) {
            return null;
        }
        if (deviceTypeLIZ == DeviceType.NORMAL_MOBILE) {
            return this.LIZ;
        }
        if (deviceTypeLIZ == DeviceType.FOLD_FULL) {
            return this.LIZIZ;
        }
        if (deviceTypeLIZ == DeviceType.PAD_V) {
            return this.LIZJ;
        }
        if (deviceTypeLIZ != DeviceType.PAD_H) {
            return null;
        }
        return this.LIZLLL;
    }
}
