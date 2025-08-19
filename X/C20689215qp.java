package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20689215qp {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final UrlModel LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, Integer.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20689215qp) {
            return CheckNpe.checkEqual(((C20689215qp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiRankShareParams:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20689215qp(String shareUrl, String indoorUrl, UrlModel coverUrl, String shareTitle, String messageTitle, String desc, String cityCode, int i, String rankCode) {
        Intrinsics.checkNotNullParameter(shareUrl, "shareUrl");
        Intrinsics.checkNotNullParameter(indoorUrl, "indoorUrl");
        Intrinsics.checkNotNullParameter(shareTitle, "shareTitle");
        Intrinsics.checkNotNullParameter(messageTitle, "messageTitle");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(rankCode, "rankCode");
        this.LIZ = shareUrl;
        this.LIZIZ = indoorUrl;
        this.LIZJ = shareTitle;
        this.LIZLLL = messageTitle;
        this.LJ = desc;
        this.LJFF = coverUrl;
        this.LJI = cityCode;
        this.LJII = rankCode;
        this.LJIIIIZZ = i;
    }
}
