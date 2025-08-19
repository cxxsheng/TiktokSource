package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972810bJU {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("result")
    public final int LIZIZ;

    @SerializedName("block_desc")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C972810bJU)) {
            return false;
        }
        C972810bJU c972810bJU = (C972810bJU) obj;
        return Intrinsics.areEqual(this.LIZ, c972810bJU.LIZ) && this.LIZIZ == c972810bJU.LIZIZ && Intrinsics.areEqual(this.LIZJ, c972810bJU.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentVerifyResult(id=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(", blockDesc=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C972810bJU(String id, int i, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
