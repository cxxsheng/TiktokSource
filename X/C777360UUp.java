package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777360UUp {

    @SerializedName("private_interval")
    public final Integer LIZ;

    @SerializedName("group_active_interval")
    public final Integer LIZIZ;

    @SerializedName("group_not_active_interval")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777360UUp)) {
            return false;
        }
        C777360UUp c777360UUp = (C777360UUp) obj;
        return Intrinsics.areEqual(this.LIZ, c777360UUp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777360UUp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777360UUp.LIZJ);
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
        sb.append("ActivePullConfig(privateInterval=");
        sb.append(this.LIZ);
        sb.append(", groupActiveInterval=");
        sb.append(this.LIZIZ);
        sb.append(", groupNotActiveInterval=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C777360UUp() {
        this(10, 0, 0);
    }

    public C777360UUp(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
