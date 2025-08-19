package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.common.result.recycler.ECScrollViewController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212270hXi {
    public final String LIZ;
    public final String LIZIZ;
    public final KiwiStruct LIZJ;
    public final LogPbBean LIZLLL;
    public final InterfaceC1212260hXh LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1212270hXi)) {
            return false;
        }
        C1212270hXi c1212270hXi = (C1212270hXi) obj;
        return Intrinsics.areEqual(this.LIZ, c1212270hXi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1212270hXi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1212270hXi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1212270hXi.LIZLLL) && Intrinsics.areEqual(this.LJ, c1212270hXi.LJ) && Intrinsics.areEqual(this.LJFF, c1212270hXi.LJFF) && Intrinsics.areEqual(this.LJI, c1212270hXi.LJI) && this.LJII == c1212270hXi.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        KiwiStruct kiwiStruct = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (kiwiStruct == null ? 0 : kiwiStruct.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        InterfaceC1212260hXh interfaceC1212260hXh = this.LJ;
        int iHashCode5 = (iHashCode4 + (interfaceC1212260hXh == null ? 0 : interfaceC1212260hXh.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        return ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KiwiBindData(searchId=");
        sb.append(this.LIZ);
        sb.append(", labelName=");
        sb.append(this.LIZIZ);
        sb.append(", kiwiData=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(", kiwiScrollController=");
        sb.append(this.LJ);
        sb.append(", keyword=");
        sb.append(this.LJFF);
        sb.append(", enterFrom=");
        sb.append(this.LJI);
        sb.append(", theme=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1212270hXi(String str, String str2, KiwiStruct kiwiStruct, LogPbBean logPbBean, ECScrollViewController eCScrollViewController, String str3, String str4, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = kiwiStruct;
        this.LIZLLL = logPbBean;
        this.LJ = eCScrollViewController;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = i;
    }
}
