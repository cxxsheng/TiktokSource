package X;

import com.ss.android.ugc.aweme.live.alphaplayer.model.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Gzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354761Gzn {
    public final Rect LIZ;
    public final Rect LIZIZ;
    public final Rect LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2354761Gzn) {
            return CheckNpe.checkEqual(((C2354761Gzn) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RectMapping:%s,%s,%s", LIZIZ());
    }

    public final C2354761Gzn LIZJ(float f, float f2) {
        return new C2354761Gzn(this.LIZ.moved(f, f2), this.LIZIZ, this.LIZJ);
    }

    public final C2354761Gzn LIZLLL(float f, float f2) {
        return new C2354761Gzn(this.LIZ.scaled(f, f2), this.LIZIZ, this.LIZJ);
    }

    public C2354761Gzn(Rect rect, Rect rect2, Rect rect3) {
        this.LIZ = rect;
        this.LIZIZ = rect2;
        this.LIZJ = rect3;
    }

    public final C2354761Gzn LIZ(float f, float f2, float f3, float f4) {
        return new C2354761Gzn(this.LIZ.clipped(f, f2, f3, f4), this.LIZIZ.clipped(f, f2, f3, f4), this.LIZJ.clipped(f, f2, f3, f4));
    }
}
