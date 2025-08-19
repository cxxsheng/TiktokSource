package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2PrefetchType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973600bKl {
    public final RefreshScene LIZ;
    public final RefreshType LIZIZ;
    public final Object LIZJ;
    public final String LIZLLL;
    public Integer LJ;
    public final String LJFF;
    public final boolean LJI;
    public final NearbyC2PrefetchType LJII;
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973600bKl)) {
            return false;
        }
        C973600bKl c973600bKl = (C973600bKl) obj;
        return this.LIZ == c973600bKl.LIZ && this.LIZIZ == c973600bKl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c973600bKl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c973600bKl.LIZLLL) && Intrinsics.areEqual(this.LJ, c973600bKl.LJ) && Intrinsics.areEqual(this.LJFF, c973600bKl.LJFF) && this.LJI == c973600bKl.LJI && this.LJII == c973600bKl.LJII && this.LJIIIIZZ == c973600bKl.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Object obj = this.LIZJ;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        NearbyC2PrefetchType nearbyC2PrefetchType = this.LJII;
        return ((iHashCode5 + (nearbyC2PrefetchType != null ? nearbyC2PrefetchType.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshEvent(scene=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", payload=");
        sb.append(this.LIZJ);
        sb.append(", returnFrom=");
        sb.append(this.LIZLLL);
        sb.append(", tabId=");
        sb.append(this.LJ);
        sb.append(", aiRefreshScene=");
        sb.append(this.LJFF);
        sb.append(", needForceHideRefreshLayout=");
        sb.append(this.LJI);
        sb.append(", c2PrefetchType=");
        sb.append(this.LJII);
        sb.append(", searchWordPrefetchType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C973600bKl(RefreshScene scene, RefreshType type, Object obj, String str, Integer num, String str2, boolean z, NearbyC2PrefetchType nearbyC2PrefetchType, int i, int i2) {
        obj = (i2 & 4) != 0 ? null : obj;
        str = (i2 & 8) != 0 ? null : str;
        num = (i2 & 16) != 0 ? null : num;
        str2 = (i2 & 32) != 0 ? null : str2;
        z = (i2 & 64) != 0 ? false : z;
        nearbyC2PrefetchType = (i2 & 128) != 0 ? NearbyC2PrefetchType.DIRECT : nearbyC2PrefetchType;
        i = (i2 & 256) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = scene;
        this.LIZIZ = type;
        this.LIZJ = obj;
        this.LIZLLL = str;
        this.LJ = num;
        this.LJFF = str2;
        this.LJI = z;
        this.LJII = nearbyC2PrefetchType;
        this.LJIIIIZZ = i;
    }
}
