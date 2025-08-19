package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0wK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780410wK4 {

    @SerializedName("crossover_action_type")
    public final int LIZ;

    @SerializedName("has_action")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1780410wK4) {
                C1780410wK4 c1780410wK4 = (C1780410wK4) obj;
                if (this.LIZ != c1780410wK4.LIZ || this.LIZIZ != c1780410wK4.LIZIZ) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int i = this.LIZ * 31;
        boolean z = this.LIZIZ;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return i + i2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("crossover_action_type: ");
        sb.append(this.LIZ);
        sb.append("  has_action: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1780410wK4(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
