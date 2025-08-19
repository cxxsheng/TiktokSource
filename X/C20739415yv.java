package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSpu;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20739415yv {
    public final PoiSpu LIZ;
    public final PoiBundle LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20739415yv)) {
            return false;
        }
        C20739415yv c20739415yv = (C20739415yv) obj;
        return Intrinsics.areEqual(this.LIZ, c20739415yv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20739415yv.LIZIZ);
    }

    public final int hashCode() {
        PoiSpu poiSpu = this.LIZ;
        int iHashCode = (poiSpu == null ? 0 : poiSpu.hashCode()) * 31;
        PoiBundle poiBundle = this.LIZIZ;
        return iHashCode + (poiBundle != null ? poiBundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiH5OrMiniappParam(poiSpu=");
        sb.append(this.LIZ);
        sb.append(", poiBundle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20739415yv(PoiSpu poiSpu, PoiBundle poiBundle) {
        this.LIZ = poiSpu;
        this.LIZIZ = poiBundle;
    }
}
