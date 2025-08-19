package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388680F5r implements InterfaceC387050Ezk {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    @Override // X.InterfaceC387050Ezk
    public final float LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC387050Ezk
    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return (((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaddingValues(start=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZ));
        sb.append(", top=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZIZ));
        sb.append(", end=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZJ));
        sb.append(", bottom=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC387050Ezk
    public final float LIZ(LayoutDirection layoutDirection) {
        if (layoutDirection == LayoutDirection.Ltr) {
            return this.LIZ;
        }
        return this.LIZJ;
    }

    @Override // X.InterfaceC387050Ezk
    public final float LIZIZ(LayoutDirection layoutDirection) {
        if (layoutDirection == LayoutDirection.Ltr) {
            return this.LIZJ;
        }
        return this.LIZ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C388680F5r)) {
            return false;
        }
        C388680F5r c388680F5r = (C388680F5r) obj;
        if (!C386750EzG.LIZIZ(this.LIZ, c388680F5r.LIZ) || !C386750EzG.LIZIZ(this.LIZIZ, c388680F5r.LIZIZ) || !C386750EzG.LIZIZ(this.LIZJ, c388680F5r.LIZJ) || !C386750EzG.LIZIZ(this.LIZLLL, c388680F5r.LIZLLL)) {
            return false;
        }
        return true;
    }

    public C388680F5r(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
