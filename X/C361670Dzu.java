package X;

import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dzu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361670Dzu {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public OrderListParams LJ;
    public C0E26 LJFF;
    public C0E00 LJI;
    public String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public DownLinkDataResponse LJIIL;
    public boolean LJIILIIL;
    public final Map<String, IECJsEventSubscriber> LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public final String LJIIZILJ;

    public C361670Dzu() {
        this(null, null, null, 262143);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361670Dzu)) {
            return false;
        }
        C361670Dzu c361670Dzu = (C361670Dzu) obj;
        return this.LIZ == c361670Dzu.LIZ && Intrinsics.areEqual(this.LIZIZ, c361670Dzu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c361670Dzu.LIZJ) && this.LIZLLL == c361670Dzu.LIZLLL && Intrinsics.areEqual(this.LJ, c361670Dzu.LJ) && Intrinsics.areEqual(this.LJFF, c361670Dzu.LJFF) && Intrinsics.areEqual(this.LJI, c361670Dzu.LJI) && Intrinsics.areEqual(this.LJII, c361670Dzu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c361670Dzu.LJIIIIZZ) && this.LJIIIZ == c361670Dzu.LJIIIZ && this.LJIIJ == c361670Dzu.LJIIJ && this.LJIIJJI == c361670Dzu.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c361670Dzu.LJIIL) && this.LJIILIIL == c361670Dzu.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c361670Dzu.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c361670Dzu.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c361670Dzu.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c361670Dzu.LJIIZILJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        OrderListParams orderListParams = this.LJ;
        int iHashCode3 = (iHashCode2 + (orderListParams == null ? 0 : orderListParams.hashCode())) * 31;
        C0E26 c0e26 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c0e26 == null ? 0 : c0e26.hashCode())) * 31;
        C0E00 c0e00 = this.LJI;
        int iHashCode5 = (iHashCode4 + (c0e00 == null ? 0 : c0e00.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode7 = (((((((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        DownLinkDataResponse downLinkDataResponse = this.LJIIL;
        int iHashCode8 = (((((iHashCode7 + (downLinkDataResponse == null ? 0 : downLinkDataResponse.hashCode())) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL.hashCode()) * 31;
        String str5 = this.LJIILL;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILLIIL;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIZILJ;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "OrderListStaticState(isActivityReload=" + this.LIZ + ", sessionId=" + this.LIZIZ + ", logId=" + this.LIZJ + ", isHasNewerCoupon=" + this.LIZLLL + ", orderListParams=" + this.LJ + ", selectedTabInfo=" + this.LJFF + ", queryCacheInfo=" + this.LJI + ", btm=" + this.LJII + ", appTheme=" + this.LJIIIIZZ + ", hasSkinInfo=" + this.LJIIIZ + ", isChunkRequest=" + this.LJIIJ + ", isChunkOngoing=" + this.LJIIJJI + ", secondChunkResponse=" + this.LJIIL + ", hasSecondChunkLoaded=" + this.LJIILIIL + ", selfRegisterJsSubscriber=" + this.LJIILJJIL + ", sliceVersion=" + this.LJIILL + ", geckoVersion=" + this.LJIILLIIL + ", yataVersion=" + this.LJIIZILJ + ')';
    }

    public C361670Dzu(String str, OrderListParams orderListParams, String str2, int i) {
        LinkedHashMap selfRegisterJsSubscriber;
        String str3;
        str = (i & 2) != 0 ? null : str;
        orderListParams = (i & 16) != 0 ? null : orderListParams;
        str2 = (i & 128) != 0 ? null : str2;
        if ((i & 16384) != 0) {
            selfRegisterJsSubscriber = new LinkedHashMap();
        } else {
            selfRegisterJsSubscriber = null;
        }
        if ((i & 131072) != 0) {
            str3 = "1.21.0";
        } else {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(selfRegisterJsSubscriber, "selfRegisterJsSubscriber");
        this.LIZ = false;
        this.LIZIZ = str;
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = orderListParams;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = str2;
        this.LJIIIIZZ = null;
        this.LJIIIZ = false;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LJIIL = null;
        this.LJIILIIL = false;
        this.LJIILJJIL = selfRegisterJsSubscriber;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = str3;
    }
}
