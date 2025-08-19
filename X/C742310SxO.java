package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742310SxO {

    @SerializedName("effect_id")
    public final String LIZ;

    @SerializedName("shape_id")
    public final String LIZIZ;

    @SerializedName("word_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C742310SxO)) {
            return false;
        }
        C742310SxO c742310SxO = (C742310SxO) obj;
        return Intrinsics.areEqual(this.LIZ, c742310SxO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c742310SxO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c742310SxO.LIZJ);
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
        sb.append("PoiStickerStyleIdBundle(styleId=");
        sb.append(this.LIZ);
        sb.append(", shapeId=");
        sb.append(this.LIZIZ);
        sb.append(", wordId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C742310SxO() {
        this(null, null, null);
    }

    public C742310SxO(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
