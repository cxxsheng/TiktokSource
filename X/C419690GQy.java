package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419690GQy {

    @SerializedName("short_word")
    public final String LIZ;

    @SerializedName("full_word")
    public final String LIZIZ;

    @SerializedName("short_word_with_emoji")
    public final String LIZJ;

    @SerializedName("is_exist")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419690GQy)) {
            return false;
        }
        C419690GQy c419690GQy = (C419690GQy) obj;
        return Intrinsics.areEqual(this.LIZ, c419690GQy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c419690GQy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c419690GQy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c419690GQy.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiRecommendWordStruct(shortWord=");
        sb.append(this.LIZ);
        sb.append(", fullWord=");
        sb.append(this.LIZIZ);
        sb.append(", shortWordWithEmoji=");
        sb.append(this.LIZJ);
        sb.append(", isFromClient=");
        sb.append(this.LIZLLL);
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

    public C419690GQy(String str, String str2, String str3, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
    }
}
