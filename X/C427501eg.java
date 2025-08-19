package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C427501eg {

    @SerializedName("size")
    public final Integer LIZ;

    @SerializedName("cursor")
    public final String LIZIZ;

    @SerializedName("template_info_list")
    public List<C1325190kTq> LIZJ;

    @SerializedName("has_more")
    public boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427501eg)) {
            return false;
        }
        C427501eg c427501eg = (C427501eg) obj;
        return Intrinsics.areEqual(this.LIZ, c427501eg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c427501eg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c427501eg.LIZJ) && this.LIZLLL == c427501eg.LIZLLL;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<C1325190kTq> list = this.LIZJ;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LVTaskResponse(size=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", templateInfoList=");
        sb.append(this.LIZJ);
        sb.append(", hasMore=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C1325190kTq> LIZJ() {
        return this.LIZJ;
    }

    public final void LIZLLL(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJ(List<C1325190kTq> list) {
        this.LIZJ = list;
    }

    public C427501eg(Integer num, String str, List<C1325190kTq> list, boolean z) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = z;
    }
}
