package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CY9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CY9 {

    @SerializedName("tab_id")
    public String LIZ;

    @SerializedName("type")
    public String LIZIZ;

    @SerializedName("common_snackbar")
    public C0CY8 LIZJ;

    @SerializedName("custom_snackbar")
    public List<C0CY6> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CY9)) {
            return false;
        }
        C0CY9 c0cy9 = (C0CY9) obj;
        return Intrinsics.areEqual(this.LIZ, c0cy9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cy9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cy9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cy9.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0CY8 c0cy8 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0cy8 == null ? 0 : c0cy8.hashCode())) * 31;
        List<C0CY6> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabConfigLegacy(tabId=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", commonSnackbar=");
        sb.append(this.LIZJ);
        sb.append(", customSnackbar=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0CY8 LIZ() {
        return this.LIZJ;
    }

    public final List<C0CY6> LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0CY9() {
        this(null, null, null, null);
    }

    public C0CY9(String str, String str2, C0CY8 c0cy8, List<C0CY6> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c0cy8;
        this.LIZLLL = list;
    }
}
