package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0guJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187840guJ {
    public String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public SelectItemStatus LJFF;

    public C1187840guJ() {
        this(null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1187840guJ)) {
            return false;
        }
        C1187840guJ c1187840guJ = (C1187840guJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1187840guJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1187840guJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1187840guJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1187840guJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1187840guJ.LJ) && Intrinsics.areEqual(this.LJFF, c1187840guJ.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        SelectItemStatus selectItemStatus = this.LJFF;
        return iHashCode5 + (selectItemStatus != null ? selectItemStatus.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CityInfo(selectedCityCode=");
        sb.append(this.LIZ);
        sb.append(", selectedCityName=");
        sb.append(this.LIZIZ);
        sb.append(", l3SelectedName=");
        sb.append(this.LIZJ);
        sb.append(", l3SelectedCode=");
        sb.append(this.LIZLLL);
        sb.append(", l3SelectedType=");
        sb.append(this.LJ);
        sb.append(", citySelectedStatusInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1187840guJ(String str, String str2, String str3, String str4, String str5, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        str5 = (i & 16) != 0 ? null : str5;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = null;
    }
}
