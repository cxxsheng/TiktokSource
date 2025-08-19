package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527540Kfl implements InterfaceC527890KgK {

    @SerializedName("material_id")
    public final long LIZ;

    @SerializedName("probability")
    public final int LIZIZ;

    @SerializedName("front_material_for_android")
    public final String LIZJ;

    @SerializedName("front_material_aspect_ratio")
    public final float LIZLLL;

    @SerializedName("front_material_type_for_android")
    public final int LJ;

    @SerializedName("front_material_url_for_android")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527540Kfl)) {
            return false;
        }
        C527540Kfl c527540Kfl = (C527540Kfl) obj;
        return this.LIZ == c527540Kfl.LIZ && this.LIZIZ == c527540Kfl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c527540Kfl.LIZJ) && Float.compare(this.LIZLLL, c527540Kfl.LIZLLL) == 0 && this.LJ == c527540Kfl.LJ && Intrinsics.areEqual(this.LJFF, c527540Kfl.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuStickerMaterial(id=");
        sb.append(this.LIZ);
        sb.append(", weight=");
        sb.append(this.LIZIZ);
        sb.append(", leftStickerPath=");
        sb.append(this.LIZJ);
        sb.append(", leftStickerWHRatio=");
        sb.append(this.LIZLLL);
        sb.append(", leftStickerType=");
        sb.append(this.LJ);
        sb.append(", leftStickerUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final float LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC527890KgK
    public final int getWeight() {
        return this.LIZIZ;
    }

    public C527540Kfl() {
        this(0L, 1, null, 1.0f, 1, null);
    }

    public C527540Kfl(long j, int i, String str, float f, int i2, String str2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = f;
        this.LJ = i2;
        this.LJFF = str2;
    }
}
