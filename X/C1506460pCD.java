package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pCD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506460pCD {

    @SerializedName("task_list")
    public final List<C1522770pcW> LIZ;

    @SerializedName("activity_name")
    public final String LIZIZ;

    @SerializedName("func")
    public final String LIZJ;

    @SerializedName("permissionGroup")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1506460pCD)) {
            return false;
        }
        C1506460pCD c1506460pCD = (C1506460pCD) obj;
        return Intrinsics.areEqual(this.LIZ, c1506460pCD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1506460pCD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1506460pCD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1506460pCD.LIZLLL);
    }

    public final int hashCode() {
        List<C1522770pcW> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BargainTaskJSB(task_list=");
        sb.append(this.LIZ);
        sb.append(", activity_name=");
        sb.append(this.LIZIZ);
        sb.append(", func=");
        sb.append(this.LIZJ);
        sb.append(", permissionGroup=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<C1522770pcW> LIZIZ() {
        return this.LIZ;
    }

    public C1506460pCD(List<C1522770pcW> list, String str, String func, String permissionGroup) {
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(permissionGroup, "permissionGroup");
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = func;
        this.LIZLLL = permissionGroup;
    }
}
