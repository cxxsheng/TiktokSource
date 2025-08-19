package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C383001Ub<T> {

    @SerializedName("data")
    public final T LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C383001Ub)) {
            return false;
        }
        C383001Ub c383001Ub = (C383001Ub) obj;
        return Intrinsics.areEqual(this.LIZ, c383001Ub.LIZ) && Intrinsics.areEqual(this.LIZIZ, c383001Ub.LIZIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResponse(data=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final T LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C383001Ub() {
        this(null, null);
    }

    public final boolean LIZJ() {
        Integer num = this.LIZIZ;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public C383001Ub(T t2, Integer num) {
        this.LIZ = t2;
        this.LIZIZ = num;
    }
}
