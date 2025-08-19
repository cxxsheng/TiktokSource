package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yqI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877270yqI {
    public final int[] LIZ;
    public final float[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1877270yqI)) {
            return false;
        }
        C1877270yqI c1877270yqI = (C1877270yqI) obj;
        return Intrinsics.areEqual(this.LIZ, c1877270yqI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1877270yqI.LIZIZ);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.LIZ) * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorRingShaderConfig(colors=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", positions=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1877270yqI() {
        this(new int[]{-65536}, new float[]{0.0f});
    }

    public C1877270yqI(int[] colors, float[] positions) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(positions, "positions");
        this.LIZ = colors;
        this.LIZIZ = positions;
    }
}
