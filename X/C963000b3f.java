package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963000b3f {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("just_now_interval")
    public Integer LIZIZ;

    @SerializedName("action_area_compact")
    public Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963000b3f)) {
            return false;
        }
        C963000b3f c963000b3f = (C963000b3f) obj;
        return Intrinsics.areEqual(this.LIZ, c963000b3f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963000b3f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963000b3f.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", justNowInterval=");
        sb.append(this.LIZIZ);
        sb.append(", actionAreaCompact=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C963000b3f() {
        this(0, 5, 1);
    }

    public C963000b3f(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
