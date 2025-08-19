package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854340XWr {

    @SerializedName("module_type")
    public final String LIZ;

    @SerializedName("column")
    public final int LIZIZ;

    @SerializedName("items")
    public final List<C0XHQ> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C854340XWr)) {
            return false;
        }
        C854340XWr c854340XWr = (C854340XWr) obj;
        return Intrinsics.areEqual(this.LIZ, c854340XWr.LIZ) && this.LIZIZ == c854340XWr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c854340XWr.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        List<C0XHQ> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModuleBean(moduleType=");
        sb.append(this.LIZ);
        sb.append(", column=");
        sb.append(this.LIZIZ);
        sb.append(", items=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<C0XHQ> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C854340XWr() {
        this("", 1, null);
    }

    public C854340XWr(String moduleType, int i, List<C0XHQ> list) {
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        this.LIZ = moduleType;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
