package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C383501Ug<T> {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("payload")
    public final String LIZJ;

    @SerializedName("data")
    public final T LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C383501Ug)) {
            return false;
        }
        C383501Ug c383501Ug = (C383501Ug) obj;
        return this.LIZ == c383501Ug.LIZ && Intrinsics.areEqual(this.LIZIZ, c383501Ug.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c383501Ug.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c383501Ug.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        T t2 = this.LIZLLL;
        return iHashCode2 + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", payload=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final T LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C383501Ug() {
        this(0, "", "", null);
    }

    public C383501Ug(int i, String str, String str2, T t2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = t2;
    }
}
