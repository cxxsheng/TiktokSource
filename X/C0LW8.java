package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LW8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LW8 {
    public final float[] LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LW8)) {
            return false;
        }
        C0LW8 c0lw8 = (C0LW8) obj;
        return Intrinsics.areEqual(this.LIZ, c0lw8.LIZ) && this.LIZIZ == c0lw8.LIZIZ && this.LIZJ == c0lw8.LIZJ && this.LIZLLL == c0lw8.LIZLLL;
    }

    public final int hashCode() {
        return (((((Arrays.hashCode(this.LIZ) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioWavePointInfo(waveArray=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", startIndex=");
        sb.append(this.LIZIZ);
        sb.append(", endIndex=");
        sb.append(this.LIZJ);
        sb.append(", isFinished=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LW8(int i, int i2, boolean z, float[] waveArray) {
        Intrinsics.checkNotNullParameter(waveArray, "waveArray");
        this.LIZ = waveArray;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
    }
}
