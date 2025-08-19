package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C438701gU {

    @SerializedName("is_updated")
    public final Boolean LIZ;

    @SerializedName("current_model")
    public final String LIZIZ;

    @SerializedName("updated_at")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C438701gU)) {
            return false;
        }
        C438701gU c438701gU = (C438701gU) obj;
        return Intrinsics.areEqual(this.LIZ, c438701gU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c438701gU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c438701gU.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModelConfig(isUpdated=");
        sb.append(this.LIZ);
        sb.append(", model=");
        sb.append(this.LIZIZ);
        sb.append(", updateTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C438701gU() {
        this(null, null, null);
    }

    public C438701gU(Boolean bool, String str, String str2) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
