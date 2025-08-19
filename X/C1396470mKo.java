package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396470mKo {

    @SerializedName("left_background_color")
    public final String LIZ;

    @SerializedName("left_icon_color")
    public final String LIZIZ;

    @SerializedName("right_background_color")
    public final String LIZJ;

    @SerializedName("right_icon_color")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1396470mKo)) {
            return false;
        }
        C1396470mKo c1396470mKo = (C1396470mKo) obj;
        return Intrinsics.areEqual(this.LIZ, c1396470mKo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1396470mKo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1396470mKo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1396470mKo.LIZLLL);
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
        sb.append("ButtonColorConfig(leftBackground=");
        sb.append(this.LIZ);
        sb.append(", leftIcon=");
        sb.append(this.LIZIZ);
        sb.append(", rightBackground=");
        sb.append(this.LIZJ);
        sb.append(", rightIcon=");
        sb.append(this.LIZLLL);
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

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1396470mKo() {
        this("#B2444444", "#FFFFFF", "#B2444444", "#FFFFFF");
    }

    public C1396470mKo(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
