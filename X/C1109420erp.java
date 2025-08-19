package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0erp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109420erp {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("short_label")
    public String LIZIZ;

    @SerializedName("long_label")
    public String LIZJ;

    @SerializedName("rank")
    public final int LIZLLL;

    @SerializedName("icon_url")
    public final String LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("is_emphasized")
    public final boolean LJI;

    @SerializedName("is_bold")
    public final boolean LJII;
    public Bitmap LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1109420erp)) {
            return false;
        }
        C1109420erp c1109420erp = (C1109420erp) obj;
        return Intrinsics.areEqual(this.LIZ, c1109420erp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1109420erp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1109420erp.LIZJ) && this.LIZLLL == c1109420erp.LIZLLL && Intrinsics.areEqual(this.LJ, c1109420erp.LJ) && Intrinsics.areEqual(this.LJFF, c1109420erp.LJFF) && this.LJI == c1109420erp.LJI && this.LJII == c1109420erp.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1109420erp.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Bitmap bitmap = this.LJIIIIZZ;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicShortcutsInfo(id=");
        sb.append(this.LIZ);
        sb.append(", shortLabel=");
        sb.append(this.LIZIZ);
        sb.append(", longLabel=");
        sb.append(this.LIZJ);
        sb.append(", rank=");
        sb.append(this.LIZLLL);
        sb.append(", iconUrl=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(", isEmphasized=");
        sb.append(this.LJI);
        sb.append(", isBold=");
        sb.append(this.LJII);
        sb.append(", bitmap=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void LJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public C1109420erp(String id, String shortLabel, String longLabel, int i, String iconUrl, String schema, boolean z, boolean z2, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(shortLabel, "shortLabel");
        Intrinsics.checkNotNullParameter(longLabel, "longLabel");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = id;
        this.LIZIZ = shortLabel;
        this.LIZJ = longLabel;
        this.LIZLLL = i;
        this.LJ = iconUrl;
        this.LJFF = schema;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = bitmap;
    }
}
