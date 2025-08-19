package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01S4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01S4<T> {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final T LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01S4)) {
            return false;
        }
        C01S4 c01s4 = (C01S4) obj;
        return this.LIZ == c01s4.LIZ && Intrinsics.areEqual(this.LIZIZ, c01s4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01s4.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        T t2 = this.LIZJ;
        return iHashCode + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralResponse(errorNumber=");
        sb.append(this.LIZ);
        sb.append(", errorTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final T LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C01S4() {
        this(-1, null, null);
    }

    public C01S4(int i, String str, T t2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = t2;
    }
}
