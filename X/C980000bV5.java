package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bV5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980000bV5 {
    public final boolean LIZ;
    public final ICommonResourceAbility.DialogVoidType LIZIZ;
    public final String LIZJ;
    public final List<Integer> LIZLLL;
    public final C781310Ue6 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C980000bV5)) {
            return false;
        }
        C980000bV5 c980000bV5 = (C980000bV5) obj;
        return this.LIZ == c980000bV5.LIZ && this.LIZIZ == c980000bV5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c980000bV5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c980000bV5.LIZLLL) && Intrinsics.areEqual(this.LJ, c980000bV5.LJ);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        List<Integer> list = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C781310Ue6 c781310Ue6 = this.LJ;
        return iHashCode2 + (c781310Ue6 != null ? c781310Ue6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPopupShowStatus(show=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", curShowBannerExclusiveCards=");
        sb.append(this.LIZLLL);
        sb.append(", nearbyPopupInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C980000bV5(boolean z, ICommonResourceAbility.DialogVoidType dialogVoidType, C781310Ue6 c781310Ue6, int i) {
        String str;
        C781310Ue6 c781310Ue62 = c781310Ue6;
        if ((i & 4) != 0) {
            str = "dialog";
        } else {
            str = null;
        }
        this(z, dialogVoidType, str, null, (i & 16) != 0 ? null : c781310Ue62);
    }

    public C980000bV5(boolean z, ICommonResourceAbility.DialogVoidType type, String style, List<Integer> list, C781310Ue6 c781310Ue6) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = z;
        this.LIZIZ = type;
        this.LIZJ = style;
        this.LIZLLL = list;
        this.LJ = c781310Ue6;
    }
}
