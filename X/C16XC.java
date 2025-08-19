package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.anchor.common.model.EntranceNoticeInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16XC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XC {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final List<EntranceNoticeInfo> LJFF;
    public final C16XI LJI;
    public final C19517411Hl LJII;
    public final C1919200zvv LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16XC)) {
            return false;
        }
        C16XC c16xc = (C16XC) obj;
        return this.LIZ == c16xc.LIZ && Intrinsics.areEqual(this.LIZIZ, c16xc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16xc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16xc.LIZLLL) && Intrinsics.areEqual(this.LJ, c16xc.LJ) && Intrinsics.areEqual(this.LJFF, c16xc.LJFF) && Intrinsics.areEqual(this.LJI, c16xc.LJI) && Intrinsics.areEqual(this.LJII, c16xc.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c16xc.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<EntranceNoticeInfo> list = this.LJFF;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        C16XI c16xi = this.LJI;
        int iHashCode6 = (iHashCode5 + (c16xi == null ? 0 : c16xi.hashCode())) * 31;
        C19517411Hl c19517411Hl = this.LJII;
        int iHashCode7 = (iHashCode6 + (c19517411Hl == null ? 0 : c19517411Hl.hashCode())) * 31;
        C1919200zvv c1919200zvv = this.LJIIIIZZ;
        return iHashCode7 + (c1919200zvv != null ? c1919200zvv.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorEntranceInfo(hasEntrance=");
        sb.append(this.LIZ);
        sb.append(", entranceIconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", entranceTitle=");
        sb.append(this.LIZJ);
        sb.append(", entranceSubTitle=");
        sb.append(this.LIZLLL);
        sb.append(", entrancePageUrl=");
        sb.append(this.LJ);
        sb.append(", noticeInfo=");
        sb.append(this.LJFF);
        sb.append(", toastInfo=");
        sb.append(this.LJI);
        sb.append(", accountInfo=");
        sb.append(this.LJII);
        sb.append(", spuTabInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16XC() {
        this(false, "", "", "", "", null, null, null, null);
    }

    public C16XC(boolean z, String str, String str2, String str3, String str4, List<EntranceNoticeInfo> list, C16XI c16xi, C19517411Hl c19517411Hl, C1919200zvv c1919200zvv) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = list;
        this.LJI = c16xi;
        this.LJII = c19517411Hl;
        this.LJIIIIZZ = c1919200zvv;
    }
}
