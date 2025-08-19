package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781480UeN {

    @SerializedName("expression")
    public final List<C0CYS> LIZ;

    @SerializedName("if")
    public final C781450UeK LIZIZ;

    @SerializedName("else")
    public final C781450UeK LIZJ;

    @SerializedName("then")
    public final C781450UeK LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781480UeN)) {
            return false;
        }
        C781480UeN c781480UeN = (C781480UeN) obj;
        return Intrinsics.areEqual(this.LIZ, c781480UeN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781480UeN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781480UeN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c781480UeN.LIZLLL);
    }

    public final int hashCode() {
        List<C0CYS> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C781450UeK c781450UeK = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c781450UeK == null ? 0 : c781450UeK.hashCode())) * 31;
        C781450UeK c781450UeK2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c781450UeK2 == null ? 0 : c781450UeK2.hashCode())) * 31;
        C781450UeK c781450UeK3 = this.LIZLLL;
        return iHashCode3 + (c781450UeK3 != null ? c781450UeK3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighExec(expression=");
        sb.append(this.LIZ);
        sb.append(", ifBlock=");
        sb.append(this.LIZIZ);
        sb.append(", elseBlock=");
        sb.append(this.LIZJ);
        sb.append(", thenBlock=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C781450UeK LIZ() {
        return this.LIZJ;
    }

    public final List<C0CYS> LIZIZ() {
        return this.LIZ;
    }

    public final C781450UeK LIZJ() {
        return this.LIZIZ;
    }

    public final C781450UeK LIZLLL() {
        return this.LIZLLL;
    }

    public C781480UeN() {
        this(null, null, null, null);
    }

    public C781480UeN(List<C0CYS> list, C781450UeK c781450UeK, C781450UeK c781450UeK2, C781450UeK c781450UeK3) {
        this.LIZ = list;
        this.LIZIZ = c781450UeK;
        this.LIZJ = c781450UeK2;
        this.LIZLLL = c781450UeK3;
    }
}
