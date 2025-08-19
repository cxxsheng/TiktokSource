package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391640FHb {
    public static C391640FHb LJII;
    public final LayoutDirection LIZ;
    public final C0FI8 LIZIZ;
    public final InterfaceC371120Ea3 LIZJ;
    public final InterfaceC376370EiW LIZLLL;
    public final C0FI8 LJ;
    public float LJFF = Float.NaN;
    public float LJI = Float.NaN;

    public final long LIZ(int i, long j) {
        int iLJIIIIZZ;
        float height = this.LJI;
        float height2 = this.LJFF;
        if (Float.isNaN(height) || Float.isNaN(height2)) {
            height = C391650FHc.LIZ(C391660FHd.LIZ, this.LJ, C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, UserPublishActiveness.INVALID_VALUE), this.LIZJ, this.LIZLLL, 1).getHeight();
            height2 = C391650FHc.LIZ(C391660FHd.LIZIZ, this.LJ, C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, UserPublishActiveness.INVALID_VALUE), this.LIZJ, this.LIZLLL, 2).getHeight() - height;
            this.LJI = height;
            this.LJFF = height2;
        }
        if (i != 1) {
            iLJIIIIZZ = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(height + (height2 * (i - 1))), 0), C0F43.LJI(j));
        } else {
            iLJIIIIZZ = C0F43.LJIIIIZZ(j);
        }
        return C0F42.LIZ(C0F43.LJIIIZ(j), C0F43.LJII(j), iLJIIIIZZ, C0F43.LJI(j));
    }

    public C391640FHb(LayoutDirection layoutDirection, C0FI8 c0fi8, InterfaceC371120Ea3 interfaceC371120Ea3, InterfaceC376370EiW interfaceC376370EiW) {
        this.LIZ = layoutDirection;
        this.LIZIZ = c0fi8;
        this.LIZJ = interfaceC371120Ea3;
        this.LIZLLL = interfaceC376370EiW;
        this.LJ = C0FI6.LIZ(c0fi8, layoutDirection);
    }
}
