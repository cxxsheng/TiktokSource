package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736210SnY {
    public final int LIZ;
    public final int LIZIZ;
    public final int[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C736210SnY)) {
            return false;
        }
        C736210SnY c736210SnY = (C736210SnY) obj;
        return this.LIZ == c736210SnY.LIZ && this.LIZIZ == c736210SnY.LIZIZ && Intrinsics.areEqual(this.LIZJ, c736210SnY.LIZJ);
    }

    public final int hashCode() {
        return (((this.LIZ * 31) + this.LIZIZ) * 31) + Arrays.hashCode(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerInfo(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", location=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C736210SnY(int i, int i2, int[] location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = location;
    }
}
