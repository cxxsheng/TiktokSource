package X;

import com.bytedance.android.live.profit.dress.config.IPlayerDecoration;
import com.bytedance.android.live.profit.dress.config.IPropConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1C, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q1C extends C0PWU {
    public final Map<Long, IPropConfig> LIZ;
    public final Map<Long, IPlayerDecoration> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Q1C)) {
            return false;
        }
        C0Q1C c0q1c = (C0Q1C) obj;
        return Intrinsics.areEqual(this.LIZ, c0q1c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0q1c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0q1c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0q1c.LIZLLL) && Intrinsics.areEqual(this.LJ, c0q1c.LJ);
    }

    public final int hashCode() {
        Map<Long, IPropConfig> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<Long, IPlayerDecoration> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevenueDress(propConfigs=");
        sb.append(this.LIZ);
        sb.append(", teamPlayerProps=");
        sb.append(this.LIZIZ);
        sb.append(", mvpEmojiDecorationId=");
        sb.append(this.LIZJ);
        sb.append(", bloodBarStyleWebp=");
        sb.append(this.LIZLLL);
        sb.append(", mvpEmojiDecorationImg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Q1C(String str, String str2, String str3, Map map, Map map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
