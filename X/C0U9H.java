package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9H, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U9H {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZLLL;
    public List<C0U9G> LIZJ = null;
    public boolean LJ = false;
    public int LJFF = 0;
    public int LJI = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U9H)) {
            return false;
        }
        C0U9H c0u9h = (C0U9H) obj;
        return Intrinsics.areEqual(this.LIZ, c0u9h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0u9h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0u9h.LIZJ) && this.LIZLLL == c0u9h.LIZLLL && this.LJ == c0u9h.LJ && this.LJFF == c0u9h.LJFF && this.LJI == c0u9h.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C0U9G> list = this.LIZJ;
        return ((((((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateTab(tabId=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(", tabIndex=");
        sb.append(this.LIZLLL);
        sb.append(", select=");
        sb.append(this.LJ);
        sb.append(", rvOffset=");
        sb.append(this.LJFF);
        sb.append(", rvPosition=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0U9H(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZLLL = i;
    }
}
