package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C365401Nh {

    @SerializedName("code")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("second_backend_types")
    public final List<Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C365401Nh)) {
            return false;
        }
        C365401Nh c365401Nh = (C365401Nh) obj;
        return Intrinsics.areEqual(this.LIZ, c365401Nh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c365401Nh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c365401Nh.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        List<Object> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRankBackendTypeFirstOptionStruct(code=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", poiRankSecondList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C365401Nh() {
        this("", "", null);
    }

    public C365401Nh(String code, String name, List<Object> list) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = code;
        this.LIZIZ = name;
        this.LIZJ = list;
    }
}
