package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bC3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968200bC3 {

    @SerializedName("nickname")
    public final String LIZ;

    @SerializedName("avatar_thumb")
    public final C01QG LIZIZ;

    @SerializedName("uid")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968200bC3)) {
            return false;
        }
        C968200bC3 c968200bC3 = (C968200bC3) obj;
        return Intrinsics.areEqual(this.LIZ, c968200bC3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968200bC3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968200bC3.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C01QG c01qg = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c01qg == null ? 0 : c01qg.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserBasicInfo(nickname=");
        sb.append(this.LIZ);
        sb.append(", avatar=");
        sb.append(this.LIZIZ);
        sb.append(", uid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01QG LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C968200bC3() {
        this(null, null, null);
    }

    public C968200bC3(String str, C01QG c01qg, String str2) {
        this.LIZ = str;
        this.LIZIZ = c01qg;
        this.LIZJ = str2;
    }
}
