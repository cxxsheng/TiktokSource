package X;

import android.net.Uri;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526890pjA {
    public final Uri LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final RequestParams LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1526890pjA)) {
            return false;
        }
        C1526890pjA c1526890pjA = (C1526890pjA) obj;
        return Intrinsics.areEqual(this.LIZ, c1526890pjA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1526890pjA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1526890pjA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1526890pjA.LIZLLL) && this.LJ == c1526890pjA.LJ && Intrinsics.areEqual(this.LJFF, c1526890pjA.LJFF) && Intrinsics.areEqual(this.LJI, c1526890pjA.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31;
        String str2 = this.LJI;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForestRequestInfo(srcUri=");
        sb.append(this.LIZ);
        sb.append(", srcUrl=");
        sb.append(this.LIZIZ);
        sb.append(", cdnUrl=");
        sb.append(this.LIZJ);
        sb.append(", params=");
        sb.append(this.LIZLLL);
        sb.append(", isMainResource=");
        sb.append(this.LJ);
        sb.append(", bid=");
        sb.append(this.LJFF);
        sb.append(", containerId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(com.bytedance.forest.Forest r18) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1526890pjA.LIZ(com.bytedance.forest.Forest):java.lang.String");
    }

    public C1526890pjA(Uri srcUri, String srcUrl, String str, RequestParams params, boolean z, String bid, String str2) {
        Intrinsics.checkNotNullParameter(srcUri, "srcUri");
        Intrinsics.checkNotNullParameter(srcUrl, "srcUrl");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = srcUri;
        this.LIZIZ = srcUrl;
        this.LIZJ = str;
        this.LIZLLL = params;
        this.LJ = z;
        this.LJFF = bid;
        this.LJI = str2;
        LoaderUtils.INSTANCE.isNotNullOrEmpty(str);
    }
}
