package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192310105h {
    public final UrlModel LIZ;
    public final String LIZIZ;
    public final float LIZJ = 1.0f;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192310105h)) {
            return false;
        }
        C192310105h c192310105h = (C192310105h) obj;
        return Intrinsics.areEqual(this.LIZ, c192310105h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c192310105h.LIZIZ) && Float.compare(this.LIZJ, c192310105h.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c192310105h.LIZLLL);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreDetectFaceAndCropImageParam(urlModel=");
        sb.append(this.LIZ);
        sb.append(", cacheKey=");
        sb.append(this.LIZIZ);
        sb.append(", radio=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C192310105h(UrlModel urlModel, String str, String str2) {
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZLLL = str2;
    }
}
