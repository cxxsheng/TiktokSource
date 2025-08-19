package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319800CYt {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("force_exit")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319800CYt)) {
            return false;
        }
        C319800CYt c319800CYt = (C319800CYt) obj;
        return Intrinsics.areEqual(this.LIZ, c319800CYt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319800CYt.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExitConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", forceExit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C319800CYt() {
        this(0, 0);
    }

    public C319800CYt(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
