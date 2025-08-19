package X;

import com.bytedance.android.livesdk.link.model.IEffectInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21030017Bf {
    public Boolean LIZIZ;
    public Boolean LIZLLL;
    public Boolean LJ;
    public IEffectInfo LIZ = null;
    public IEffectInfo LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21030017Bf)) {
            return false;
        }
        C21030017Bf c21030017Bf = (C21030017Bf) obj;
        return Intrinsics.areEqual(this.LIZ, c21030017Bf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21030017Bf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21030017Bf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21030017Bf.LIZLLL) && Intrinsics.areEqual(this.LJ, c21030017Bf.LJ);
    }

    public final int hashCode() {
        IEffectInfo iEffectInfo = this.LIZ;
        int iHashCode = (iEffectInfo == null ? 0 : iEffectInfo.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        IEffectInfo iEffectInfo2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iEffectInfo2 == null ? 0 : iEffectInfo2.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPropCardData(leftEffectInfo=");
        sb.append(this.LIZ);
        sb.append(", leftPropCardShowing=");
        sb.append(this.LIZIZ);
        sb.append(", rightEffectInfo=");
        sb.append(this.LIZJ);
        sb.append(", rightPropCardShowing=");
        sb.append(this.LIZLLL);
        sb.append(", isSelf=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21030017Bf(Boolean bool, Boolean bool2, Boolean bool3) {
        this.LIZIZ = bool;
        this.LIZLLL = bool2;
        this.LJ = bool3;
    }
}
