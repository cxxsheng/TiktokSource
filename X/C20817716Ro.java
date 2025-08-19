package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20817716Ro {

    @SerializedName("close_button_url")
    public final String LIZ;

    @SerializedName("share_button_url")
    public final String LIZIZ;

    @SerializedName("collect_button_url")
    public final String LIZJ;

    @SerializedName("search_button_url")
    public final String LIZLLL;

    @SerializedName("background_color")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20817716Ro)) {
            return false;
        }
        C20817716Ro c20817716Ro = (C20817716Ro) obj;
        return Intrinsics.areEqual(this.LIZ, c20817716Ro.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20817716Ro.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20817716Ro.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20817716Ro.LIZLLL) && Intrinsics.areEqual(this.LJ, c20817716Ro.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsHeaderStateEntity(close_button_url=");
        sb.append(this.LIZ);
        sb.append(", share_button_url=");
        sb.append(this.LIZIZ);
        sb.append(", collect_button_url=");
        sb.append(this.LIZJ);
        sb.append(", search_button_url=");
        sb.append(this.LIZLLL);
        sb.append(", background_color=");
        sb.append(this.LJ);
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

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C20817716Ro() {
        this(null, null, null, null, null);
    }

    public C20817716Ro(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
