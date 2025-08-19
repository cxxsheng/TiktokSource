package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZL, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZL {
    public final UrlModel LIZ;
    public final Integer LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public boolean LJFF;
    public final boolean LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlModelRefWrapper(urlModel=");
        sb.append(this.LIZ);
        sb.append(", resID=");
        sb.append(this.LIZIZ);
        sb.append(", isPic=");
        sb.append(this.LIZJ);
        sb.append(", isGif=");
        sb.append(this.LIZLLL);
        sb.append(", authorId=");
        sb.append(this.LJ);
        sb.append(", needBlur=");
        sb.append(this.LJFF);
        sb.append(", isLivePhoto=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int i;
        int iHashCode = super.hashCode();
        if (this.LJFF) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iHashCode + i;
    }

    public final boolean equals(Object obj) {
        C0MZL c0mzl;
        if (obj instanceof C0MZL) {
            c0mzl = (C0MZL) obj;
        } else {
            c0mzl = null;
        }
        if (c0mzl == null || !Intrinsics.areEqual(this.LIZ, c0mzl.LIZ) || this.LIZJ != c0mzl.LIZJ || !Intrinsics.areEqual(this.LJ, c0mzl.LJ) || this.LJFF != c0mzl.LJFF) {
            return false;
        }
        return true;
    }

    public C0MZL(UrlModel urlModel, Integer num, boolean z, boolean z2, String str, int i) {
        num = (i & 2) != 0 ? -1 : num;
        z2 = (i & 8) != 0 ? false : z2;
        this.LIZ = urlModel;
        this.LIZIZ = num;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str;
        this.LJFF = false;
        this.LJI = false;
    }
}
