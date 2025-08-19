package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.154H, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C154H {

    @SerializedName("f2")
    public final String LIZ;

    @SerializedName("fp")
    public final int LIZIZ;

    @SerializedName("fe_data")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C154H)) {
            return false;
        }
        C154H c154h = (C154H) obj;
        return Intrinsics.areEqual(this.LIZ, c154h.LIZ) && this.LIZIZ == c154h.LIZIZ && Intrinsics.areEqual(this.LIZJ, c154h.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalPopupStageData(f2=");
        sb.append(this.LIZ);
        sb.append(", fp=");
        sb.append(this.LIZIZ);
        sb.append(", feData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C154H() {
        this(null, 0, null);
    }

    public C154H(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
