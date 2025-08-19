package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C389401Wn {

    @SerializedName("active_enter_froms")
    public final List<C389201Wl> LIZ;

    @SerializedName("search_bar_border_color")
    public final String LIZIZ;

    @SerializedName("search_button_left_color")
    public final String LIZJ;

    @SerializedName("search_button_right_color")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389401Wn)) {
            return false;
        }
        C389401Wn c389401Wn = (C389401Wn) obj;
        return Intrinsics.areEqual(this.LIZ, c389401Wn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c389401Wn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c389401Wn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c389401Wn.LIZLLL);
    }

    public final int hashCode() {
        List<C389201Wl> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchBarConfig(activeEnterFromList=");
        sb.append(this.LIZ);
        sb.append(", searchBarBorderColor=");
        sb.append(this.LIZIZ);
        sb.append(", buttonLeft=");
        sb.append(this.LIZJ);
        sb.append(", buttonRight=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C389201Wl> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C389401Wn() {
        this(null, null, null, null);
    }

    public C389401Wn(List<C389201Wl> list, String str, String str2, String str3) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
