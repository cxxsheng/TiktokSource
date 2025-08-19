package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import java.util.Comparator;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0red, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600960red implements Comparator<Integer> {
    public int a;
    public int b;
    public final float c = UtilityKotlinExtentionsKt.LJIIIZ(6);
    public final /* synthetic */ C1600860reT d;
    public final /* synthetic */ InterfaceC1601490rfU e;

    public C1600960red(C1600860reT c1600860reT, InterfaceC1601490rfU interfaceC1601490rfU) {
        this.d = c1600860reT;
        this.e = interfaceC1601490rfU;
    }

    @Override // java.util.Comparator
    public final int compare(Integer num, Integer num2) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        float fLIZIZ = this.d.LIZIZ.LIZIZ(iIntValue);
        float fLIZIZ2 = this.d.LIZIZ.LIZIZ(iIntValue2);
        float f = this.a - this.c;
        if (fLIZIZ < f) {
            fLIZIZ = 0.0f;
        }
        if (fLIZIZ2 < f) {
            fLIZIZ2 = 0.0f;
        }
        if (fLIZIZ == fLIZIZ2) {
            int iLIZ = this.e.LIZ(iIntValue, this.b);
            int iLIZ2 = this.e.LIZ(iIntValue2, this.b);
            if (iLIZ == iLIZ2) {
                return MathKt__MathJVMKt.getSign(iIntValue - iIntValue2);
            }
            return MathKt__MathJVMKt.getSign(iLIZ2 - iLIZ);
        }
        return MathKt__MathJVMKt.getSign((int) (fLIZIZ - fLIZIZ2));
    }
}
