package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20718815vb {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Aweme LIZ;
    public final PoiBundle LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20718815vb)) {
            return false;
        }
        C20718815vb c20718815vb = (C20718815vb) obj;
        return Intrinsics.areEqual(this.LIZ, c20718815vb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20718815vb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20718815vb.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiShelfModalViewParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", poiBundle=");
        sb.append(this.LIZIZ);
        sb.append(", anchorItemId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20718815vb(Aweme aweme, PoiBundle poiBundle, String str) {
        Intrinsics.checkNotNullParameter(poiBundle, "poiBundle");
        this.LIZ = aweme;
        this.LIZIZ = poiBundle;
        this.LIZJ = str;
    }
}
