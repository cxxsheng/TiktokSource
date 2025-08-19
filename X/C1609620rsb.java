package X;

import com.ss.ugc.live.barrage.controller.ScrollBarrageController;
import java.util.Comparator;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0rsb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609620rsb implements Comparator<Integer> {
    public int a;
    public int b;
    public final /* synthetic */ ScrollBarrageController c;

    public C1609620rsb(ScrollBarrageController scrollBarrageController) {
        this.c = scrollBarrageController;
    }

    @Override // java.util.Comparator
    public final int compare(Integer num, Integer num2) {
        int iAbs;
        int iAbs2;
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        float fLJIJ = this.c.LJIJ(iIntValue);
        float fLJIJ2 = this.c.LJIJ(iIntValue2);
        if (fLJIJ < this.a - this.c.LJIJI()) {
            fLJIJ = 0.0f;
        }
        if (fLJIJ2 < this.a - this.c.LJIJI()) {
            fLJIJ2 = 0.0f;
        }
        if (fLJIJ != fLJIJ2) {
            return MathKt__MathJVMKt.getSign((int) (fLJIJ - fLJIJ2));
        }
        C1609730rsm c1609730rsm = this.c.LJIJI;
        int i = this.b;
        c1609730rsm.getClass();
        if (i >= 5) {
            iAbs = Math.abs(iIntValue - 2);
        } else if (i >= 3) {
            iAbs = Math.abs(iIntValue - 1);
        } else {
            iAbs = iIntValue;
        }
        int i2 = i - iAbs;
        C1609730rsm c1609730rsm2 = this.c.LJIJI;
        int i3 = this.b;
        c1609730rsm2.getClass();
        if (i3 >= 5) {
            iAbs2 = Math.abs(iIntValue2 - 2);
        } else if (i3 >= 3) {
            iAbs2 = Math.abs(iIntValue2 - 1);
        } else {
            iAbs2 = iIntValue2;
        }
        int i4 = i3 - iAbs2;
        if (i2 == i4) {
            return MathKt__MathJVMKt.getSign(iIntValue - iIntValue2);
        }
        return MathKt__MathJVMKt.getSign(i4 - i2);
    }
}
