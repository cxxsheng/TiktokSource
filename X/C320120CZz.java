package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320120CZz {

    @SerializedName("st")
    public int LIZ;

    @SerializedName("msg")
    public String LIZIZ;

    @SerializedName("data")
    public final C320130Ca0 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320120CZz)) {
            return false;
        }
        C320120CZz c320120CZz = (C320120CZz) obj;
        return this.LIZ == c320120CZz.LIZ && Intrinsics.areEqual(this.LIZIZ, c320120CZz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c320120CZz.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C320130Ca0 c320130Ca0 = this.LIZJ;
        return iHashCode + (c320130Ca0 != null ? c320130Ca0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreInfoResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C320130Ca0 LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C320120CZz() {
        this(0, "", null);
    }

    public C320120CZz(int i, String str, C320130Ca0 c320130Ca0) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c320130Ca0;
    }
}
