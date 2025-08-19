package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14HY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14HY {

    @SerializedName("gecko_channel")
    public final String LIZ;

    @SerializedName("left_light_path")
    public final String LIZIZ;

    @SerializedName("left_dark_path")
    public final String LIZJ;

    @SerializedName("right_light_path")
    public final String LIZLLL;

    @SerializedName("right_dark_path")
    public final String LJ;

    @SerializedName("background_light_path")
    public final String LJFF;

    @SerializedName("background_dark_path")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14HY)) {
            return false;
        }
        C14HY c14hy = (C14HY) obj;
        return Intrinsics.areEqual(this.LIZ, c14hy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14hy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14hy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14hy.LIZLLL) && Intrinsics.areEqual(this.LJ, c14hy.LJ) && Intrinsics.areEqual(this.LJFF, c14hy.LJFF) && Intrinsics.areEqual(this.LJI, c14hy.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkinResources(channel=");
        sb.append(this.LIZ);
        sb.append(", leftLightPath=");
        sb.append(this.LIZIZ);
        sb.append(", leftDarkPath=");
        sb.append(this.LIZJ);
        sb.append(", rightLightPath=");
        sb.append(this.LIZLLL);
        sb.append(", rightDarkPath=");
        sb.append(this.LJ);
        sb.append(", bgLightPath=");
        sb.append(this.LJFF);
        sb.append(", bgDarkPath=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public C14HY() {
        this(null, null, null, null, null, null, null);
    }

    public final boolean LJII() {
        boolean z = false;
        String[] strArr = {this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
        int i = 0;
        do {
            String str = strArr[i];
            if (str != null && str.length() != 0) {
                i++;
            } else {
                z = true;
                break;
            }
        } while (i < 7);
        return !z;
    }

    public C14HY(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
