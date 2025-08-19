package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01i5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C448601i5<T> {

    @SerializedName("code")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final T LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C448601i5)) {
            return false;
        }
        C448601i5 c448601i5 = (C448601i5) obj;
        return Intrinsics.areEqual(this.LIZ, c448601i5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c448601i5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c448601i5.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t2 = this.LIZJ;
        return iHashCode2 + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final T LIZIZ() {
        return this.LIZJ;
    }

    public C448601i5() {
        this(null, null, null);
    }

    public C448601i5(Integer num, String str, T t2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = t2;
    }
}
