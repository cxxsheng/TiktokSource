package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16A3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16A3 implements AnonymousClass1688 {
    public static final C16A3 LJFF = new C16A3("", false, "", null, null);
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final UrlModel LIZLLL;
    public final C1013310cMo LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16A3)) {
            return false;
        }
        C16A3 c16a3 = (C16A3) obj;
        return Intrinsics.areEqual(this.LIZ, c16a3.LIZ) && this.LIZIZ == c16a3.LIZIZ && Intrinsics.areEqual(this.LIZJ, c16a3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16a3.LIZLLL) && Intrinsics.areEqual(this.LJ, c16a3.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        C1013310cMo c1013310cMo = this.LJ;
        return iHashCode2 + (c1013310cMo != null ? c1013310cMo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuffixViewState(aid=");
        sb.append(this.LIZ);
        sb.append(", isAvailable=");
        sb.append(this.LIZIZ);
        sb.append(", suffix=");
        sb.append(this.LIZJ);
        sb.append(", icon=");
        sb.append(this.LIZLLL);
        sb.append(", anchorStyle=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16A3(String aid, boolean z, String suffix, UrlModel urlModel, C1013310cMo c1013310cMo) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        this.LIZ = aid;
        this.LIZIZ = z;
        this.LIZJ = suffix;
        this.LIZLLL = urlModel;
        this.LJ = c1013310cMo;
    }
}
