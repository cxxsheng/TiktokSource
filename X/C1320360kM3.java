package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kM3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320360kM3 {
    public final String LIZ;
    public final String LIZIZ;
    public final HotSearchItem LIZJ;
    public final HashMap<String, String> LIZLLL;

    public C1320360kM3() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1320360kM3)) {
            return false;
        }
        C1320360kM3 c1320360kM3 = (C1320360kM3) obj;
        return Intrinsics.areEqual(this.LIZ, c1320360kM3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1320360kM3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1320360kM3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1320360kM3.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        HotSearchItem hotSearchItem = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (hotSearchItem == null ? 0 : hotSearchItem.hashCode())) * 31;
        HashMap<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotFopExtraValue(hotWord=");
        sb.append(this.LIZ);
        sb.append(", parentWord=");
        sb.append(this.LIZIZ);
        sb.append(", hotSpot=");
        sb.append(this.LIZJ);
        sb.append(", extraMap=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1320360kM3(String str, String str2, HotSearchItem hotSearchItem, int i) {
        str2 = (i & 2) != 0 ? null : str2;
        hotSearchItem = (i & 4) != 0 ? null : hotSearchItem;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = hotSearchItem;
        this.LIZLLL = null;
    }
}
