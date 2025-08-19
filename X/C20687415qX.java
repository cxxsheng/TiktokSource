package X;

import com.bytedance.locallife.host.share.ImExtraParams;
import com.bytedance.locallife.host.share.QrCodeShareInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20687415qX {
    public final C20687215qV LIZ;
    public final QrCodeShareInfo LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final ImExtraParams LJFF;
    public final InterfaceC20687815qb LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20687415qX)) {
            return false;
        }
        C20687415qX c20687415qX = (C20687415qX) obj;
        return Intrinsics.areEqual(this.LIZ, c20687415qX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20687415qX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20687415qX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20687415qX.LIZLLL) && Intrinsics.areEqual(this.LJ, c20687415qX.LJ) && Intrinsics.areEqual(this.LJFF, c20687415qX.LJFF) && Intrinsics.areEqual(this.LJI, c20687415qX.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        QrCodeShareInfo qrCodeShareInfo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (qrCodeShareInfo == null ? 0 : qrCodeShareInfo.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ImExtraParams imExtraParams = this.LJFF;
        int iHashCode6 = (iHashCode5 + (imExtraParams == null ? 0 : imExtraParams.hashCode())) * 31;
        InterfaceC20687815qb interfaceC20687815qb = this.LJI;
        return iHashCode6 + (interfaceC20687815qb != null ? interfaceC20687815qb.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInfoWrapper(shareInfo=");
        sb.append(this.LIZ);
        sb.append(", qrCodeShareInfo=");
        sb.append(this.LIZIZ);
        sb.append(", aweType=");
        sb.append(this.LIZJ);
        sb.append(", reportUrl=");
        sb.append(this.LIZLLL);
        sb.append(", commandShareParams=");
        sb.append(this.LJ);
        sb.append(", imExtraParams=");
        sb.append(this.LJFF);
        sb.append(", listener=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20687415qX(C20687215qV shareInfo, QrCodeShareInfo qrCodeShareInfo, String str, String str2, String str3, ImExtraParams imExtraParams, InterfaceC20687815qb interfaceC20687815qb) {
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        this.LIZ = shareInfo;
        this.LIZIZ = qrCodeShareInfo;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = imExtraParams;
        this.LJI = interfaceC20687815qb;
    }
}
