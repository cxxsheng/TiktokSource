package X;

import com.bytedance.android.goldboxentrance.api.TreasureTouchItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHN {
    public final String LIZ;
    public final List<TreasureTouchItem> LIZIZ;
    public final List<C2467809ez> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AHN)) {
            return false;
        }
        C0AHN c0ahn = (C0AHN) obj;
        return Intrinsics.areEqual(this.LIZ, c0ahn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ahn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ahn.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<TreasureTouchItem> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C2467809ez> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceData(entranceUrl=");
        sb.append(this.LIZ);
        sb.append(", items=");
        sb.append(this.LIZIZ);
        sb.append(", alienRules=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AHN(String str, List<TreasureTouchItem> list, List<C2467809ez> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
