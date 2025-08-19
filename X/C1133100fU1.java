package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133100fU1 {

    @SerializedName("color")
    public final String LIZ;

    @SerializedName("alpha")
    public final Float LIZIZ;

    @SerializedName("stroke")
    public final C1133150fU6 LIZJ;

    @SerializedName("pendant_icon")
    public final DylitePendantIcon LIZLLL;

    @SerializedName("pendant_animate")
    public final C1133020fTt LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133100fU1)) {
            return false;
        }
        C1133100fU1 c1133100fU1 = (C1133100fU1) obj;
        return Intrinsics.areEqual(this.LIZ, c1133100fU1.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1133100fU1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133100fU1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133100fU1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133100fU1.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        C1133150fU6 c1133150fU6 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1133150fU6 == null ? 0 : c1133150fU6.hashCode())) * 31;
        DylitePendantIcon dylitePendantIcon = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (dylitePendantIcon == null ? 0 : dylitePendantIcon.hashCode())) * 31;
        C1133020fTt c1133020fTt = this.LJ;
        return iHashCode4 + (c1133020fTt != null ? c1133020fTt.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Background(color=");
        sb.append(this.LIZ);
        sb.append(", alpha=");
        sb.append(this.LIZIZ);
        sb.append(", stroke=");
        sb.append(this.LIZJ);
        sb.append(", pendantIcon=");
        sb.append(this.LIZLLL);
        sb.append(", pendantAnimate=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final DylitePendantIcon LIZJ() {
        return this.LIZLLL;
    }

    public final C1133150fU6 LIZLLL() {
        return this.LIZJ;
    }

    public C1133100fU1() {
        this(null, null, null, null, null);
    }

    public C1133100fU1(String str, Float f, C1133150fU6 c1133150fU6, DylitePendantIcon dylitePendantIcon, C1133020fTt c1133020fTt) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = c1133150fU6;
        this.LIZLLL = dylitePendantIcon;
        this.LJ = c1133020fTt;
    }
}
