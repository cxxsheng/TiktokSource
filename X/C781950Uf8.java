package X;

import com.bytedance.alligator.tools.now.camera.enums.DualPosition;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.config.AbstractDualCameraConfigAcquirer;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.utils.UrlDescription;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781950Uf8 {
    public final Map<String, Pair<DualPosition, DualPosition>> LIZ;
    public final Map<String, Pair<Boolean, Boolean>> LIZIZ;
    public final Map<String, Map<UrlDescription, String>> LIZJ;
    public final AbstractDualCameraConfigAcquirer LIZLLL;

    public C781950Uf8() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781950Uf8)) {
            return false;
        }
        C781950Uf8 c781950Uf8 = (C781950Uf8) obj;
        return Intrinsics.areEqual(this.LIZ, c781950Uf8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781950Uf8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781950Uf8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c781950Uf8.LIZLLL);
    }

    public final int hashCode() {
        Map<String, Pair<DualPosition, DualPosition>> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Pair<Boolean, Boolean>> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Map<UrlDescription, String>> map3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        AbstractDualCameraConfigAcquirer abstractDualCameraConfigAcquirer = this.LIZLLL;
        return iHashCode3 + (abstractDualCameraConfigAcquirer != null ? abstractDualCameraConfigAcquirer.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DualCameraStore(position=");
        sb.append(this.LIZ);
        sb.append(", showFrontView=");
        sb.append(this.LIZIZ);
        sb.append(", urls=");
        sb.append(this.LIZJ);
        sb.append(", dualCameraConfigAcquirer=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781950Uf8(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        AbstractDualCameraConfigAcquirer abstractDualCameraConfigAcquirer = new AbstractDualCameraConfigAcquirer();
        this.LIZ = linkedHashMap;
        this.LIZIZ = linkedHashMap2;
        this.LIZJ = linkedHashMap3;
        this.LIZLLL = abstractDualCameraConfigAcquirer;
    }
}
