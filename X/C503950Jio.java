package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503950Jio {

    @SerializedName("category")
    public final Integer LIZ;

    @SerializedName("duet_type")
    public final Integer LIZIZ;

    @SerializedName("duet_info")
    public final C359901Le LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C503950Jio)) {
            return false;
        }
        C503950Jio c503950Jio = (C503950Jio) obj;
        return Intrinsics.areEqual(this.LIZ, c503950Jio.LIZ) && Intrinsics.areEqual(this.LIZIZ, c503950Jio.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c503950Jio.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        C359901Le c359901Le = this.LIZJ;
        return iHashCode2 + (c359901Le != null ? c359901Le.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectExtraInfo(category=");
        sb.append(this.LIZ);
        sb.append(", duetType=");
        sb.append(this.LIZIZ);
        sb.append(", duetInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C503950Jio() {
        this(null, null, null);
    }

    public final boolean LIZ() {
        Integer num = this.LIZIZ;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public C503950Jio(Integer num, Integer num2, C359901Le c359901Le) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = c359901Le;
    }
}
