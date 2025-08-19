package X;

import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.api.mall.multitab.SourceType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593180N8f implements C039G {
    public final Map<String, Object> LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final RefreshType LIZLLL;
    public final Boolean LJ;
    public final SourceType LJFF;

    public C593180N8f() {
        this(null, null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C593180N8f)) {
            return false;
        }
        C593180N8f c593180N8f = (C593180N8f) obj;
        return Intrinsics.areEqual(this.LIZ, c593180N8f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c593180N8f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c593180N8f.LIZJ) && this.LIZLLL == c593180N8f.LIZLLL && Intrinsics.areEqual(this.LJ, c593180N8f.LJ) && this.LJFF == c593180N8f.LJFF;
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        RefreshType refreshType = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (refreshType == null ? 0 : refreshType.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        SourceType sourceType = this.LJFF;
        return iHashCode5 + (sourceType != null ? sourceType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiTabStateExtra(params=");
        sb.append(this.LIZ);
        sb.append(", isEntryBySchema=");
        sb.append(this.LIZIZ);
        sb.append(", landingTabId=");
        sb.append(this.LIZJ);
        sb.append(", refreshType=");
        sb.append(this.LIZLLL);
        sb.append(", visible=");
        sb.append(this.LJ);
        sb.append(", visibilityChangeType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C593180N8f(Map map, Boolean bool, String str, RefreshType refreshType, Boolean bool2, SourceType sourceType, int i) {
        map = (i & 1) != 0 ? null : map;
        bool = (i & 2) != 0 ? null : bool;
        str = (i & 4) != 0 ? null : str;
        refreshType = (i & 8) != 0 ? null : refreshType;
        bool2 = (i & 16) != 0 ? null : bool2;
        sourceType = (i & 32) != 0 ? null : sourceType;
        this.LIZ = map;
        this.LIZIZ = bool;
        this.LIZJ = str;
        this.LIZLLL = refreshType;
        this.LJ = bool2;
        this.LJFF = sourceType;
    }
}
