package X;

import com.bytedance.android.live.revlink.impl.model.BizType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20899416jd {
    public static final /* synthetic */ int LJIIL = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Long LJIIIZ;
    public final String LJIIJ;
    public final BizType LJIIJJI;

    public C20899416jd() {
        this(0, 0, 0, 0, null, 0, 0, null, null, null, null, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20899416jd)) {
            return false;
        }
        C20899416jd c20899416jd = (C20899416jd) obj;
        return this.LIZ == c20899416jd.LIZ && this.LIZIZ == c20899416jd.LIZIZ && this.LIZJ == c20899416jd.LIZJ && this.LIZLLL == c20899416jd.LIZLLL && Intrinsics.areEqual(this.LJ, c20899416jd.LJ) && this.LJFF == c20899416jd.LJFF && this.LJI == c20899416jd.LJI && Intrinsics.areEqual(this.LJII, c20899416jd.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20899416jd.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20899416jd.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20899416jd.LJIIJ) && this.LJIIJJI == c20899416jd.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        Long l = this.LJIIIZ;
        return ((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode();
    }

    public final String toString() {
        return "ApiCallParams(matchType=" + this.LIZ + ", inviteType=" + this.LIZIZ + ", inviteSource=" + this.LIZJ + ", reqScene=" + this.LIZLLL + ", reqSource=" + this.LJ + ", type=" + this.LJFF + ", mode=" + this.LJI + ", source=" + this.LJII + ", status=" + this.LJIIIIZZ + ", channelId=" + this.LJIIIZ + ", queryStr=" + this.LJIIJ + ", bizType=" + this.LJIIJJI + ')';
    }

    public C20899416jd(int i, int i2, int i3, int i4, String reqSource, int i5, int i6, String source, Long l, String str, BizType bizType, int i7) {
        String status;
        BizType bizType2 = bizType;
        i = (i7 & 1) != 0 ? 0 : i;
        i2 = (i7 & 2) != 0 ? 0 : i2;
        i3 = (i7 & 4) != 0 ? 0 : i3;
        i4 = (i7 & 8) != 0 ? 0 : i4;
        reqSource = (i7 & 16) != 0 ? "" : reqSource;
        i5 = (i7 & 32) != 0 ? 0 : i5;
        int i8 = (i7 & 64) == 0 ? i6 : 0;
        source = (i7 & 128) != 0 ? "" : source;
        if ((i7 & 256) != 0) {
            status = "";
        } else {
            status = null;
        }
        Long l2 = (i7 & 512) == 0 ? l : null;
        String queryStr = (i7 & 1024) == 0 ? str : "";
        bizType2 = (i7 & 2048) != 0 ? BizType.None : bizType2;
        Intrinsics.checkNotNullParameter(reqSource, "reqSource");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(queryStr, "queryStr");
        Intrinsics.checkNotNullParameter(bizType2, "bizType");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = reqSource;
        this.LJFF = i5;
        this.LJI = i8;
        this.LJII = source;
        this.LJIIIIZZ = status;
        this.LJIIIZ = l2;
        this.LJIIJ = queryStr;
        this.LJIIJJI = bizType2;
    }
}
