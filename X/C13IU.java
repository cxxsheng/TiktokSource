package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13IU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13IU {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Map<String, Object> LJI;
    public boolean LJII;

    public C13IU() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiShelfPreloadInfo(poiId=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", spuId=");
        sb.append(this.LIZJ);
        sb.append(", bizCode=");
        sb.append(this.LIZLLL);
        sb.append(", containerId=");
        sb.append(this.LJ);
        sb.append(", poiEnterID=");
        sb.append(this.LJFF);
        sb.append(", logParams=");
        sb.append(this.LJI);
        sb.append(", isPreloaded=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final synchronized void LIZ() {
        this.LJII = true;
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls, C13IU.class)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.bridge.xbridge.PoiShelfPreloadInfo");
        C13IU c13iu = (C13IU) obj;
        if (Intrinsics.areEqual(this.LIZ, c13iu.LIZ) && Intrinsics.areEqual(this.LIZJ, c13iu.LIZJ)) {
            return true;
        }
        return false;
    }

    public C13IU(String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = map;
        this.LJII = false;
    }
}
