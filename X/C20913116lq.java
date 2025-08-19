package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20913116lq {
    public final InterfaceC20913416lt LIZ;
    public final InterfaceC20900716jq LIZIZ;
    public final int LIZJ;

    public final void LIZ() {
        boolean z;
        int iLJIIIZ;
        C20901716k0 c20901716k0I2;
        boolean z2 = true;
        if (this.LIZ.LIZLLL() && this.LIZIZ.LLLZIL().LIZ(this.LIZIZ.getScene())) {
            z = true;
        } else {
            z = false;
        }
        C20913816lx c20913816lxLLLZIL = this.LIZIZ.LLLZIL();
        int scene = this.LIZIZ.getScene();
        InterfaceC20901816k1 interfaceC20901816k1 = c20913816lxLLLZIL.LIZ;
        UILayout uILayoutLIZIZ = null;
        if (interfaceC20901816k1 == null || (c20901716k0I2 = interfaceC20901816k1.I2()) == null || !c20901716k0I2.LIZ(scene)) {
            C20902216k5 c20902216k5LJ = c20913816lxLLLZIL.LJ();
            if (c20902216k5LJ != null) {
                uILayoutLIZIZ = c20902216k5LJ.LIZIZ();
            }
            if (uILayoutLIZIZ != UILayout.FULL) {
                C20902216k5 c20902216k5LJ2 = c20913816lxLLLZIL.LJ();
                if (c20902216k5LJ2 != null) {
                    iLJIIIZ = c20902216k5LJ2.LJIIIZ();
                } else {
                    iLJIIIZ = 0;
                }
                C20952016s7 c20952016s7 = C20952016s7.LIZ;
                c20952016s7.getClass();
                Integer[] numArr = (Integer[]) C20952016s7.LIZLLL.getValue(c20952016s7, C20952016s7.LIZIZ[1]);
                int length = numArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (numArr[i].intValue() == iLJIIIZ) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
            }
        }
        if (!z && !z2) {
            return;
        }
        boolean z3 = this.LIZIZ.getUiLayout().getValue() instanceof C20976116w0;
        if (z3 && this.LIZ.isSelf()) {
            C21198317qk.LIZ(R.string.__res_0x7f11ae9e, 0);
        }
        if (this.LIZ.isSelf()) {
            if (z3 || !z) {
                return;
            }
            InterfaceC20913016lp interfaceC20913016lpMj0 = this.LIZIZ.mj0();
            String uid = this.LIZ.getUid();
            String strLJ = this.LIZ.LJ();
            this.LIZ.LJFF();
            interfaceC20913016lpMj0.LJI(uid, strLJ);
            return;
        }
        if (C20898216jR.LIZ(this.LIZIZ)) {
            this.LIZIZ.mj0().LJ(this.LIZ.LJFF(), this.LIZ.getUid(), this.LIZ.LJ(), new AObjectS332S0100000_43(this, 533));
        } else {
            this.LIZIZ.mj0().LIZJ(this.LIZ.LJFF(), this.LIZJ, this.LIZ.getUid(), this.LIZ.LJ());
        }
    }

    public C20913116lq(InterfaceC20913416lt mic, InterfaceC20900716jq context, int i) {
        Intrinsics.checkNotNullParameter(mic, "mic");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = mic;
        this.LIZIZ = context;
        this.LIZJ = i;
    }
}
