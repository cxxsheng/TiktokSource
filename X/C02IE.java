package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02IE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02IE {

    @SerializedName("ak")
    public final String LIZ;

    @SerializedName("channel")
    public final String LIZIZ;

    @SerializedName("bundle")
    public final String LIZJ;

    @SerializedName("url")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02IE)) {
            return false;
        }
        C02IE c02ie = (C02IE) obj;
        return Intrinsics.areEqual(this.LIZ, c02ie.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02ie.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02ie.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c02ie.LIZLLL);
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
        sb.append("PreloadGeckoConfig(ak=");
        sb.append(this.LIZ);
        sb.append(", channel=");
        sb.append(this.LIZIZ);
        sb.append(", bundle=");
        sb.append(this.LIZJ);
        sb.append(", url=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02IE() {
        this(null, null, null, null);
    }

    public C02IE(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
