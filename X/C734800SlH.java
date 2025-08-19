package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SlH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734800SlH {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C734800SlH) {
            return CheckNpe.checkEqual(((C734800SlH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerGestureInterceptor$StickerGestureInterceptResult:%s,%s,%s,%s", LIZ());
    }

    public C734800SlH(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C734800SlH(float f, float f2, float f3, int i) {
        float f4;
        if ((i & 4) != 0) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        this(f, f2, f4, (i & 8) != 0 ? 0.0f : f3);
    }
}
