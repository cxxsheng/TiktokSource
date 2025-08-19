package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0May, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575530May {

    @SerializedName("title_color")
    public final String LIZ;

    @SerializedName("desc_color")
    public final String LIZIZ;

    @SerializedName("title_color_night")
    public final String LIZJ;

    @SerializedName("desc_color_night")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C575530May)) {
            return false;
        }
        C575530May c575530May = (C575530May) obj;
        return Intrinsics.areEqual(this.LIZ, c575530May.LIZ) && Intrinsics.areEqual(this.LIZIZ, c575530May.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c575530May.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c575530May.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIExtraConfig(titleColor=");
        sb.append(this.LIZ);
        sb.append(", descColor=");
        sb.append(this.LIZIZ);
        sb.append(", titleColorNight=");
        sb.append(this.LIZJ);
        sb.append(", descColorNight=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C575530May() {
        this(null, null, null, null);
    }

    public C575530May(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
