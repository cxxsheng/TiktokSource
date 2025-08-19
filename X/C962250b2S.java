package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962250b2S implements InterfaceC595170NFw {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final Map<String, Object> LJ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962250b2S) {
            return CheckNpe.checkEqual(((C962250b2S) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OHRPredictResultImpl:%s,%s,%s,%s", LIZJ());
    }

    @Override // X.InterfaceC595170NFw
    public final Map<String, Object> getExtra() {
        return this.LJ;
    }

    public final float LIZIZ() {
        float f = this.LIZ;
        float f2 = this.LIZIZ;
        if (f <= f2) {
            if (f < f2) {
                return f2;
            }
            return 0.0f;
        }
        return f;
    }

    @Override // X.InterfaceC595170NFw
    public final int LIZ() {
        float f = this.LIZ;
        float f2 = this.LIZIZ;
        if (f > f2) {
            return 1;
        }
        if (f < f2) {
            return 2;
        }
        return 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C962250b2S(C962240b2R result) {
        this(result.LIZIZ, result.LIZJ, result.LIZLLL, result.LJ);
        Intrinsics.checkNotNullParameter(result, "result");
        this.LJ.putAll(result.LIZ);
    }

    public C962250b2S(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = new LinkedHashMap();
    }
}
