package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609860NpF {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("amount")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609860NpF)) {
            return false;
        }
        C609860NpF c609860NpF = (C609860NpF) obj;
        return Intrinsics.areEqual(this.LIZ, c609860NpF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609860NpF.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowFansInfoDTO(fansText=");
        sb.append(this.LIZ);
        sb.append(", fansAmount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C609860NpF() {
        this(null, null);
    }

    public C609860NpF(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
