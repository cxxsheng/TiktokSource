package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965510b7i {

    @SerializedName("show_event")
    public final String LIZ;

    @SerializedName("show_params")
    public final Map<String, String> LIZIZ;

    @SerializedName("click_event")
    public final String LIZJ;

    @SerializedName("click_params")
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965510b7i)) {
            return false;
        }
        C965510b7i c965510b7i = (C965510b7i) obj;
        return Intrinsics.areEqual(this.LIZ, c965510b7i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965510b7i.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965510b7i.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c965510b7i.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map2 = this.LIZLLL;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnackBarBuriedInfo(showEvent=");
        sb.append(this.LIZ);
        sb.append(", showParams=");
        sb.append(this.LIZIZ);
        sb.append(", clickEvent=");
        sb.append(this.LIZJ);
        sb.append(", clickParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZIZ;
    }

    public C965510b7i() {
        this(null, null, null, null);
    }

    public C965510b7i(String str, Map<String, String> map, String str2, Map<String, String> map2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = str2;
        this.LIZLLL = map2;
    }
}
