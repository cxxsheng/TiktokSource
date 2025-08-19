package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894650YwW {

    @SerializedName("data_template")
    public final String LIZ;

    @SerializedName("raw_data_template")
    public final String LIZIZ;

    @SerializedName("render_info_template")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C894650YwW)) {
            return false;
        }
        C894650YwW c894650YwW = (C894650YwW) obj;
        return Intrinsics.areEqual(this.LIZ, c894650YwW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c894650YwW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c894650YwW.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardTemplate(dataTemplate=");
        sb.append(this.LIZ);
        sb.append(", rawDataTemplate=");
        sb.append(this.LIZIZ);
        sb.append(", renderInfoTemplate=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C894650YwW(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
