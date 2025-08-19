package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793370UxY {
    public final Scene LIZ;
    public final Step LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final C778530UZc LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C793370UxY)) {
            return false;
        }
        C793370UxY c793370UxY = (C793370UxY) obj;
        return this.LIZ == c793370UxY.LIZ && this.LIZIZ == c793370UxY.LIZIZ && Intrinsics.areEqual(this.LIZJ, c793370UxY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c793370UxY.LIZLLL) && Intrinsics.areEqual(this.LJ, c793370UxY.LJ) && this.LJFF == c793370UxY.LJFF && Intrinsics.areEqual(this.LJI, c793370UxY.LJI) && Intrinsics.areEqual(this.LJII, c793370UxY.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C778530UZc c778530UZc = this.LJI;
        int iHashCode4 = (iHashCode3 + (c778530UZc == null ? 0 : c778530UZc.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(scene=");
        sb.append(this.LIZ);
        sb.append(", step=");
        sb.append(this.LIZIZ);
        sb.append(", secUid=");
        sb.append(this.LIZJ);
        sb.append(", mobile=");
        sb.append(this.LIZLLL);
        sb.append(", mobileCard=");
        sb.append(this.LJ);
        sb.append(", fromRelation=");
        sb.append(this.LJFF);
        sb.append(", integratedLoginPhoneOneKeyParam=");
        sb.append(this.LJI);
        sb.append(", accountShareInfoDTicket=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C793370UxY(Scene scene, Step step, String secUid, String str, String str2, boolean z, C778530UZc c778530UZc, String str3) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ = scene;
        this.LIZIZ = step;
        this.LIZJ = secUid;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = z;
        this.LJI = c778530UZc;
        this.LJII = str3;
    }
}
