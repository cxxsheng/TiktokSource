package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779050UaS {

    @SerializedName("short_spacing")
    public final Integer LIZ;

    @SerializedName("long_short_ratio")
    public final Float LIZIZ;

    @SerializedName("long_content_ratio")
    public final Float LIZJ;

    @SerializedName("short_content_ratio")
    public final Float LIZLLL;

    @SerializedName("scan_bg_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779050UaS)) {
            return false;
        }
        C779050UaS c779050UaS = (C779050UaS) obj;
        return Intrinsics.areEqual(this.LIZ, c779050UaS.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c779050UaS.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c779050UaS.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c779050UaS.LIZLLL) && Intrinsics.areEqual(this.LJ, c779050UaS.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanBoxConfig(shortSpacing=");
        sb.append(this.LIZ);
        sb.append(", longShortRatio=");
        sb.append(this.LIZIZ);
        sb.append(", longContentRatio=");
        sb.append(this.LIZJ);
        sb.append(", shortContentRatio=");
        sb.append(this.LIZLLL);
        sb.append(", scanBgUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZJ;
    }

    public final Float LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Float LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public C779050UaS() {
        this(0, Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), null);
    }

    public C779050UaS(Integer num, Float f, Float f2, Float f3, String str) {
        this.LIZ = num;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = str;
    }
}
