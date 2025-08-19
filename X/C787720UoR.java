package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UoR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787720UoR implements C0F04 {
    public final float[] LIZ;
    public final float[] LIZIZ;

    public final int hashCode() {
        return (Arrays.hashCode(this.LIZ) * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(this)");
        sb.append(string2);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0F04
    public final float LIZ(float f) {
        return C787730UoS.LIZ(f, this.LIZ, this.LIZIZ);
    }

    @Override // X.C0F04
    public final float LIZIZ(float f) {
        return C787730UoS.LIZ(f, this.LIZIZ, this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C787720UoR)) {
            return false;
        }
        C787720UoR c787720UoR = (C787720UoR) obj;
        if (Arrays.equals(this.LIZ, c787720UoR.LIZ) && Arrays.equals(this.LIZIZ, c787720UoR.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C787720UoR(float[] fArr, float[] fArr2) {
        if (fArr.length == fArr2.length && fArr.length != 0) {
            this.LIZ = fArr;
            this.LIZIZ = fArr2;
        } else {
            "Array lengths must match and be nonzero".toString();
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
    }
}
