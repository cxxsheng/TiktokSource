package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134270fVu {

    @SerializedName("color")
    public final String LIZ;

    @SerializedName("colors")
    public final List<String> LIZIZ;

    @SerializedName("alpha")
    public final Float LIZJ;

    @SerializedName("stroke")
    public final C1133780fV7 LIZLLL;

    @SerializedName("pendant_icon")
    public final C1126860fJx LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134270fVu)) {
            return false;
        }
        C1134270fVu c1134270fVu = (C1134270fVu) obj;
        return Intrinsics.areEqual(this.LIZ, c1134270fVu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134270fVu.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1134270fVu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134270fVu.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134270fVu.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Float f = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        C1133780fV7 c1133780fV7 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1133780fV7 == null ? 0 : c1133780fV7.hashCode())) * 31;
        C1126860fJx c1126860fJx = this.LJ;
        return iHashCode4 + (c1126860fJx != null ? c1126860fJx.hashCode() : 0);
    }

    public final Float LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final C1126860fJx LIZLLL() {
        return this.LJ;
    }

    public final C1133780fV7 LJ() {
        return this.LIZLLL;
    }

    public C1134270fVu() {
        this(null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Background(color=");
        sb.append(this.LIZ);
        sb.append(", colorList=");
        sb.append(this.LIZIZ);
        sb.append(", alpha=");
        sb.append(this.LIZJ);
        sb.append(", stroke=");
        sb.append(this.LIZLLL);
        sb.append(", pendantIcon=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1134270fVu(String str, List<String> list, Float f, C1133780fV7 c1133780fV7, C1126860fJx c1126860fJx) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = f;
        this.LIZLLL = c1133780fV7;
        this.LJ = c1126860fJx;
    }
}
