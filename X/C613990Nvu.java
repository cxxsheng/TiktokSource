package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613990Nvu {

    @SerializedName("config_url")
    public final String LIZ;

    @SerializedName("prefetch_ab")
    public final String LIZIZ;

    @SerializedName("ab_key")
    public final String LIZJ;

    @SerializedName("setting")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C613990Nvu)) {
            return false;
        }
        C613990Nvu c613990Nvu = (C613990Nvu) obj;
        return Intrinsics.areEqual(this.LIZ, c613990Nvu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c613990Nvu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c613990Nvu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c613990Nvu.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchGeckoConfig(configUrl=");
        sb.append(this.LIZ);
        sb.append(", prefetchAB=");
        sb.append(this.LIZIZ);
        sb.append(", abKey=");
        sb.append(this.LIZJ);
        sb.append(", setting=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C613990Nvu(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
