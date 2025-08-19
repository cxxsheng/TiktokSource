package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ywE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880950ywE {

    @SerializedName("mime_type")
    public final String LIZ;

    @SerializedName("file_suffix")
    public final List<String> LIZIZ;

    @SerializedName("min_sdk_version")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1880950ywE)) {
            return false;
        }
        C1880950ywE c1880950ywE = (C1880950ywE) obj;
        return Intrinsics.areEqual(this.LIZ, c1880950ywE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1880950ywE.LIZIZ) && this.LIZJ == c1880950ywE.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SupportMediaModel(mimeType=");
        sb.append(this.LIZ);
        sb.append(", suffix=");
        sb.append(this.LIZIZ);
        sb.append(", minSdkVersion=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C1880950ywE() {
        this(null, null, -1);
    }

    public C1880950ywE(String str, List<String> list, int i) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = i;
    }
}
