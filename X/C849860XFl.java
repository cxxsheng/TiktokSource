package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849860XFl {
    public final Fragment LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;
    public final boolean LJFF;
    public Map<List<String>, Map<String, Object>> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C849860XFl)) {
            return false;
        }
        C849860XFl c849860XFl = (C849860XFl) obj;
        return Intrinsics.areEqual(this.LIZ, c849860XFl.LIZ) && this.LIZIZ == c849860XFl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c849860XFl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c849860XFl.LIZLLL) && Intrinsics.areEqual(this.LJ, c849860XFl.LJ) && this.LJFF == c849860XFl.LJFF && Intrinsics.areEqual(this.LJI, c849860XFl.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Map<List<String>, Map<String, Object>> map = this.LJI;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarCellContext(fragment=");
        sb.append(this.LIZ);
        sb.append(", isDarkMode=");
        sb.append(this.LIZIZ);
        sb.append(", businessId=");
        sb.append(this.LIZJ);
        sb.append(", businessType=");
        sb.append(this.LIZLLL);
        sb.append(", data=");
        sb.append(this.LJ);
        sb.append(", isHomeSideBar=");
        sb.append(this.LJFF);
        sb.append(", diffData=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LJ;
    }

    public /* synthetic */ C849860XFl(Fragment fragment, boolean z, String str, String str2, Map map, int i) {
        this(fragment, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str, str2, (i & 16) != 0 ? new LinkedHashMap() : map, (i & 32) != 0, null);
    }

    public C849860XFl(Fragment fragment, boolean z, String businessId, String businessType, Map<String, Object> data, boolean z2, Map<List<String>, Map<String, Object>> map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = fragment;
        this.LIZIZ = z;
        this.LIZJ = businessId;
        this.LIZLLL = businessType;
        this.LJ = data;
        this.LJFF = z2;
        this.LJI = map;
    }
}
