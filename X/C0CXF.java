package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXF, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXF {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("change_direction_mode")
    public final int LIZIZ;

    @SerializedName("direction_status")
    public final List<String> LIZJ;

    @SerializedName("safety_status")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXF)) {
            return false;
        }
        C0CXF c0cxf = (C0CXF) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxf.LIZ) && this.LIZIZ == c0cxf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0cxf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cxf.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        List<String> list = this.LIZJ;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetLayoutBean(name=");
        sb.append(this.LIZ);
        sb.append(", changeDirectionMode=");
        sb.append(this.LIZIZ);
        sb.append(", directionStatus=");
        sb.append(this.LIZJ);
        sb.append(", safetyStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public C0CXF(String name, int i, List<String> list, List<String> safetyStatus) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(safetyStatus, "safetyStatus");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = safetyStatus;
    }
}
