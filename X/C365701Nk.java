package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C365701Nk {

    @SerializedName("code")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("district_options")
    public final List<Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C365701Nk)) {
            return false;
        }
        C365701Nk c365701Nk = (C365701Nk) obj;
        return Intrinsics.areEqual(this.LIZ, c365701Nk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c365701Nk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c365701Nk.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        List<Object> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRankCityOptionStruct(code=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", districtOptions=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C365701Nk() {
        this("", "", null);
    }

    public C365701Nk(String code, String name, List<Object> list) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = code;
        this.LIZIZ = name;
        this.LIZJ = list;
    }
}
