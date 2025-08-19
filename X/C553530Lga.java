package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553530Lga {
    public final String LIZ;
    public final UrlModel LIZIZ;
    public final boolean LIZJ;
    public final C558620Lon LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C553530Lga)) {
            return false;
        }
        C553530Lga c553530Lga = (C553530Lga) obj;
        return Intrinsics.areEqual(this.LIZ, c553530Lga.LIZ) && Intrinsics.areEqual(this.LIZIZ, c553530Lga.LIZIZ) && this.LIZJ == c553530Lga.LIZJ && Intrinsics.areEqual(this.LIZLLL, c553530Lga.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C558620Lon c558620Lon = this.LIZLLL;
        return iHashCode2 + (c558620Lon != null ? c558620Lon.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadThemeBgResult(originPath=");
        sb.append(this.LIZ);
        sb.append(", urlModel=");
        sb.append(this.LIZIZ);
        sb.append(", fromNet=");
        sb.append(this.LIZJ);
        sb.append(", error=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C553530Lga(String str, UrlModel urlModel, boolean z, C558620Lon c558620Lon) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
        this.LIZJ = z;
        this.LIZLLL = c558620Lon;
    }
}
