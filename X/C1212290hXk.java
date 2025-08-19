package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212290hXk {
    public final String LIZ;
    public final String LIZIZ;
    public final KiwiStruct LIZJ;
    public final LogPbBean LIZLLL;
    public final InterfaceC1212370hXs LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1212290hXk)) {
            return false;
        }
        C1212290hXk c1212290hXk = (C1212290hXk) obj;
        return Intrinsics.areEqual(this.LIZ, c1212290hXk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1212290hXk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1212290hXk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1212290hXk.LIZLLL) && Intrinsics.areEqual(this.LJ, c1212290hXk.LJ) && Intrinsics.areEqual(this.LJFF, c1212290hXk.LJFF) && Intrinsics.areEqual(this.LJI, c1212290hXk.LJI) && this.LJII == c1212290hXk.LJII;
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
        InterfaceC1212370hXs interfaceC1212370hXs = this.LJ;
        int iHashCode5 = (iHashCode4 + (interfaceC1212370hXs == null ? 0 : interfaceC1212370hXs.hashCode())) * 31;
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
        sb.append(", kiwiScrollCallback=");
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

    public C1212290hXk(String str, String str2, KiwiStruct kiwiStruct, LogPbBean logPbBean, InterfaceC1212370hXs interfaceC1212370hXs, String str3, String str4, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = kiwiStruct;
        this.LIZLLL = logPbBean;
        this.LJ = interfaceC1212370hXs;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = i;
    }
}
