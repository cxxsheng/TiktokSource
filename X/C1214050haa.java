package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0haa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214050haa {

    @SerializedName("ecom_text")
    public String LIZ;

    @SerializedName("wallpaper_text")
    public String LIZIZ;

    @SerializedName("avatar_text")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1214050haa)) {
            return false;
        }
        C1214050haa c1214050haa = (C1214050haa) obj;
        return Intrinsics.areEqual(this.LIZ, c1214050haa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1214050haa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1214050haa.LIZJ);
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
        sb.append("IntentTextContent(ecomText=");
        sb.append(this.LIZ);
        sb.append(", wallpaperText=");
        sb.append(this.LIZIZ);
        sb.append(", avatarText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1214050haa() {
        this(null, null, null);
    }

    public C1214050haa(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
