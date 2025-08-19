package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.GravityDef;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17Bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21029617Bb {
    public static C21030117Bg LIZ(C21029717Bc barLayouts, int i, int i2, int i3) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(barLayouts, "barLayouts");
        int i4 = barLayouts.LIZ;
        int i5 = 0;
        if (i4 != -100) {
            numValueOf = Integer.valueOf(i4);
        } else {
            numValueOf = Integer.valueOf(RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i2 - (barLayouts.LJFF * 2), 0), RangesKt___RangesKt.coerceAtLeast(i3 - (barLayouts.LJI * 2), 0)));
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            int i6 = barLayouts.LIZIZ;
            GravityDef gravityDef = GravityDef.CENTER_HORIZONTAL;
            if (barLayouts.LIZJ) {
                InterfaceC961560b1L interfaceC961560b1L = barLayouts.LJ;
                if (interfaceC961560b1L instanceof C961570b1M) {
                    C961570b1M c961570b1M = (C961570b1M) interfaceC961560b1L;
                    i5 = (int) ((i + c961570b1M.LIZJ) - ((c961570b1M.LIZ - c961570b1M.LIZIZ) / 2.0f));
                } else if (interfaceC961560b1L instanceof C961550b1K) {
                    i5 = i + ((C961550b1K) interfaceC961560b1L).LIZ;
                }
                return new C21030117Bg(iIntValue, i6, i5, 0, 0, gravityDef);
            }
            int i7 = barLayouts.LIZLLL.LIZIZ;
            return new C21030117Bg(iIntValue, i6, (int) ((i - i7) - ((r0.LIZ - i7) / 2.0f)), 0, 0, gravityDef);
        }
        return null;
    }
}
