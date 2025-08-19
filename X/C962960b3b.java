package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962960b3b {

    @SerializedName("func")
    public final List<Integer> LIZ;

    @SerializedName("ddl")
    public final int LIZIZ;

    @SerializedName("save_max_size")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962960b3b)) {
            return false;
        }
        C962960b3b c962960b3b = (C962960b3b) obj;
        return Intrinsics.areEqual(this.LIZ, c962960b3b.LIZ) && this.LIZIZ == c962960b3b.LIZIZ && this.LIZJ == c962960b3b.LIZJ;
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        return ((((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScalpelRemoteDumpConfig(func=");
        sb.append(this.LIZ);
        sb.append(", ddl=");
        sb.append(this.LIZIZ);
        sb.append(", saveMaxSize=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C962960b3b() {
        this(null, 3, 5);
    }

    public C962960b3b(List<Integer> list, int i, int i2) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
