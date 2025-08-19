package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bOM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975830bOM {

    @SerializedName("is_storage_memory")
    public final boolean LIZ;

    @SerializedName("need_ts")
    public final boolean LIZIZ;

    @SerializedName("biz")
    public final String LIZJ;

    @SerializedName("key")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C975830bOM)) {
            return false;
        }
        C975830bOM c975830bOM = (C975830bOM) obj;
        return this.LIZ == c975830bOM.LIZ && this.LIZIZ == c975830bOM.LIZIZ && Intrinsics.areEqual(this.LIZJ, c975830bOM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c975830bOM.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveConfiguration(is_storage_memory=");
        sb.append(this.LIZ);
        sb.append(", needTs=");
        sb.append(this.LIZIZ);
        sb.append(", biz=");
        sb.append(this.LIZJ);
        sb.append(", key=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C975830bOM() {
        this(false, false, null, null);
    }

    public C975830bOM(boolean z, boolean z2, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
