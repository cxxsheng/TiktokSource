package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LE {

    @SerializedName("anti_addict_strategy")
    public final C01LD LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LE) && Intrinsics.areEqual(this.LIZ, ((C01LE) obj).LIZ);
    }

    public final int hashCode() {
        C01LD c01ld = this.LIZ;
        if (c01ld == null) {
            return 0;
        }
        return c01ld.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FastTimeManagerAntiAddictStrategy(antiAddictStrategy=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01LE() {
        this(null);
    }

    public C01LE(C01LD c01ld) {
        this.LIZ = c01ld;
    }
}
