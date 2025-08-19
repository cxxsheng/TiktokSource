package X;

import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388130F3o implements InterfaceC387420F0v, C0F11 {
    public final LayoutDirection a;
    public final /* synthetic */ C0F11 b;

    @Override // X.InterfaceC371120Ea3
    public final long LJJII(long j) {
        return this.b.LJJII(j);
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return this.b.LJJIIZI(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final int LJJIJIIJIL(float f) {
        return this.b.LJJIJIIJIL(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJIJIL(long j) {
        return this.b.LJJIJIL(j);
    }

    @Override // X.InterfaceC371130Ea4
    public final float LJJJIL(long j) {
        return this.b.LJJJIL(j);
    }

    @Override // X.C0F11
    public final boolean LJJJJJ() {
        return this.b.LJJJJJ();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return this.b.LJJLIIIJJIZ(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return this.b.LJLJL(i);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return this.b.LJLJLJ(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.b.getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.b.getFontScale();
    }

    @Override // X.C0F11
    public final LayoutDirection getLayoutDirection() {
        return this.a;
    }

    public C388130F3o(C0F11 c0f11, LayoutDirection layoutDirection) {
        this.a = layoutDirection;
        this.b = c0f11;
    }

    @Override // X.InterfaceC387420F0v
    public final InterfaceC387300F0j LJJIL(int i, int i2, final Map<C0EZT, Integer> map, Function1<? super C0F45, Unit> function1) {
        final int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i, 0);
        final int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(i2, 0);
        if ((iCoerceAtLeast & ViewCompat.MEASURED_STATE_MASK) == 0 && ((-16777216) & iCoerceAtLeast2) == 0) {
            return new InterfaceC387300F0j() { // from class: X.0F3p
                @Override // X.InterfaceC387300F0j
                public final void LJFF() {
                }

                @Override // X.InterfaceC387300F0j
                public final Map<C0EZT, Integer> LIZLLL() {
                    return map;
                }

                @Override // X.InterfaceC387300F0j
                public final int getHeight() {
                    return iCoerceAtLeast2;
                }

                @Override // X.InterfaceC387300F0j
                public final int getWidth() {
                    return iCoerceAtLeast;
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Size(");
        sb.append(iCoerceAtLeast);
        sb.append(" x ");
        sb.append(iCoerceAtLeast2);
        sb.append(") is out of range. Each dimension must be between 0 and 16777215.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
