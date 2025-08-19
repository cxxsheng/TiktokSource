package X;

import android.webkit.WebResourceResponse;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537940q0z {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final WebResourceResponse LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1537940q0z)) {
            return false;
        }
        C1537940q0z c1537940q0z = (C1537940q0z) obj;
        return Intrinsics.areEqual(this.LIZ, c1537940q0z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1537940q0z.LIZIZ) && this.LIZJ == c1537940q0z.LIZJ && this.LIZLLL == c1537940q0z.LIZLLL && Intrinsics.areEqual(this.LJ, c1537940q0z.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        int i = this.LIZJ ? 1231 : 1237;
        long j = this.LIZLLL;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        WebResourceResponse webResourceResponse = this.LJ;
        return i2 + (webResourceResponse == null ? 0 : webResourceResponse.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebResourceResponseInfo(resFrom=");
        sb.append(this.LIZ);
        sb.append(", resOriginFrom=");
        sb.append(this.LIZIZ);
        sb.append(", useForest=");
        sb.append(this.LIZJ);
        sb.append(", geckoVersion=");
        sb.append(this.LIZLLL);
        sb.append(", response=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1537940q0z(String str, String str2, boolean z, WebResourceResponse webResourceResponse, int i) {
        this(str, str2, z, 0L, (i & 16) != 0 ? null : webResourceResponse);
    }

    public C1537940q0z(String resFrom, String resOriginFrom, boolean z, long j, WebResourceResponse webResourceResponse) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        Intrinsics.checkNotNullParameter(resOriginFrom, "resOriginFrom");
        this.LIZ = resFrom;
        this.LIZIZ = resOriginFrom;
        this.LIZJ = z;
        this.LIZLLL = j;
        this.LJ = webResourceResponse;
    }
}
