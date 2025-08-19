package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19243410Ab {

    @SerializedName("section_padding")
    public final C19243710Ae LIZ;

    @SerializedName("content_padding")
    public final C10AI LIZIZ;

    @SerializedName("header_padding")
    public final C19243610Ad LIZJ;

    @SerializedName("line_padding")
    public final int LIZLLL;

    @SerializedName("row_padding")
    public final int LJ;

    @SerializedName("section_name")
    public final String LJFF;

    @SerializedName("max_lines")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19243410Ab)) {
            return false;
        }
        C19243410Ab c19243410Ab = (C19243410Ab) obj;
        return Intrinsics.areEqual(this.LIZ, c19243410Ab.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19243410Ab.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19243410Ab.LIZJ) && this.LIZLLL == c19243410Ab.LIZLLL && this.LJ == c19243410Ab.LJ && Intrinsics.areEqual(this.LJFF, c19243410Ab.LJFF) && Intrinsics.areEqual(this.LJI, c19243410Ab.LJI);
    }

    public final int hashCode() {
        C19243710Ae c19243710Ae = this.LIZ;
        int iHashCode = (c19243710Ae == null ? 0 : c19243710Ae.hashCode()) * 31;
        C10AI c10ai = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c10ai == null ? 0 : c10ai.hashCode())) * 31;
        C19243610Ad c19243610Ad = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (c19243610Ad == null ? 0 : c19243610Ad.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJI;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SectionConfig(sectionPadding=");
        sb.append(this.LIZ);
        sb.append(", contentPadding=");
        sb.append(this.LIZIZ);
        sb.append(", headerPadding=");
        sb.append(this.LIZJ);
        sb.append(", linePadding=");
        sb.append(this.LIZLLL);
        sb.append(", rowPadding=");
        sb.append(this.LJ);
        sb.append(", sectionName=");
        sb.append(this.LJFF);
        sb.append(", maxLines=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C10AI LIZ() {
        return this.LIZIZ;
    }

    public final C19243610Ad LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final C19243710Ae LIZLLL() {
        return this.LIZ;
    }

    public C19243410Ab() {
        this(null, null, null, 0, 0, null, null);
    }

    public C19243410Ab(C19243710Ae c19243710Ae, C10AI c10ai, C19243610Ad c19243610Ad, int i, int i2, String str, Integer num) {
        this.LIZ = c19243710Ae;
        this.LIZIZ = c10ai;
        this.LIZJ = c19243610Ad;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = str;
        this.LJI = num;
    }
}
