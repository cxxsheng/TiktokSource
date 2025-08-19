package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C366801Nv {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    @SerializedName("data")
    public final List<C382701Ty> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C366801Nv)) {
            return false;
        }
        C366801Nv c366801Nv = (C366801Nv) obj;
        return this.LIZ == c366801Nv.LIZ && Intrinsics.areEqual(this.LIZIZ, c366801Nv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c366801Nv.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<C382701Ty> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokenResponse(code=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<C382701Ty> LIZIZ() {
        return this.LIZJ;
    }

    public C366801Nv(int i, String str, List<C382701Ty> list) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
