package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20719115ve {
    public final Aweme LIZ;
    public final PoiBundle LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20719115ve)) {
            return false;
        }
        C20719115ve c20719115ve = (C20719115ve) obj;
        return Intrinsics.areEqual(this.LIZ, c20719115ve.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20719115ve.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20719115ve.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        PoiBundle poiBundle = this.LIZIZ;
        int iHashCode2 = (iHashCode + (poiBundle == null ? 0 : poiBundle.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCommonJumpParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", poiBundle=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20719115ve(Aweme aweme, PoiBundle poiBundle, String str) {
        this.LIZ = aweme;
        this.LIZIZ = poiBundle;
        this.LIZJ = str;
    }
}
