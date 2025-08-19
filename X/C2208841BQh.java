package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208841BQh {

    @SerializedName("tab_id")
    public String LIZ;

    @SerializedName("can_recycle")
    public Boolean LIZIZ;

    @SerializedName("is_in_black_list")
    public Boolean LIZJ;

    @SerializedName("tab_list")
    public final List<C2208841BQh> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2208841BQh)) {
            return false;
        }
        C2208841BQh c2208841BQh = (C2208841BQh) obj;
        return Intrinsics.areEqual(this.LIZ, c2208841BQh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2208841BQh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2208841BQh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2208841BQh.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return ((iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabStatus(tabId=");
        sb.append(this.LIZ);
        sb.append(", canRecycle=");
        sb.append(this.LIZIZ);
        sb.append(", isInBlackList=");
        sb.append(this.LIZJ);
        sb.append(", tabList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2208841BQh> LIZ() {
        return this.LIZLLL;
    }

    public C2208841BQh() {
        this(null, null, null, new ArrayList());
    }

    public final void LIZIZ(Boolean bool) {
        this.LIZIZ = bool;
    }

    public final void LIZJ(Boolean bool) {
        this.LIZJ = bool;
    }

    public C2208841BQh(String str, Boolean bool, Boolean bool2, List<C2208841BQh> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = tabList;
    }
}
