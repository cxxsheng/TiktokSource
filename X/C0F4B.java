package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F4B, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F4B {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final C0FI8 LJ;
    public final InterfaceC387050Ezk LJFF;
    public final float LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F4B)) {
            return false;
        }
        C0F4B c0f4b = (C0F4B) obj;
        return C386750EzG.LIZIZ(this.LIZ, c0f4b.LIZ) && C386750EzG.LIZIZ(this.LIZIZ, c0f4b.LIZIZ) && C386750EzG.LIZIZ(this.LIZJ, c0f4b.LIZJ) && C386750EzG.LIZIZ(this.LIZLLL, c0f4b.LIZLLL) && Intrinsics.areEqual(this.LJ, c0f4b.LJ) && Intrinsics.areEqual(this.LJFF, c0f4b.LJFF) && C386750EzG.LIZIZ(this.LJI, c0f4b.LJI);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuxButtonSize(minWidthDp=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZ));
        sb.append(", minHeightDp=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZIZ));
        sb.append(", iconSizeDp=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZJ));
        sb.append(", loadingIconSizeDp=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZLLL));
        sb.append(", fontStyle=");
        sb.append(this.LJ);
        sb.append(", padding=");
        sb.append(this.LJFF);
        sb.append(", radius=");
        sb.append((Object) C386750EzG.LIZJ(this.LJI));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (((((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + Float.floatToIntBits(this.LJI);
    }

    public C0F4B(float f, float f2, float f3, float f4, C0FI8 fontStyle, InterfaceC387050Ezk padding, float f5) {
        Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = fontStyle;
        this.LJFF = padding;
        this.LJI = f5;
    }
}
