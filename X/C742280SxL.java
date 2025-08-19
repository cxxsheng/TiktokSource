package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use PoiStickerStyleComposeComponent instead", replaceWith = @ReplaceWith(expression = "PoiStickerStyleComposeComponent", imports = {}))
/* renamed from: X.0SxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742280SxL {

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
        if (!(obj instanceof C742280SxL)) {
            return false;
        }
        C742280SxL c742280SxL = (C742280SxL) obj;
        return Intrinsics.areEqual(this.LIZ, c742280SxL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c742280SxL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c742280SxL.LIZJ);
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
        sb.append("EffectPoiStyleInfo(effectId=");
        sb.append(this.LIZ);
        sb.append(", shapeId=");
        sb.append(this.LIZIZ);
        sb.append(", wordId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C742280SxL() {
        this("1231970", "1231968", "1231966");
    }

    public C742280SxL(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
