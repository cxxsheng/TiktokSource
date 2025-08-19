package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994760bst {
    public Map<String, Object> LIZ;
    public final String LIZIZ;
    public Boolean LIZJ;
    public C994720bsp LIZLLL;
    public Integer LJ;
    public Integer LJFF;

    public C994760bst() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994760bst)) {
            return false;
        }
        C994760bst c994760bst = (C994760bst) obj;
        return Intrinsics.areEqual(this.LIZ, c994760bst.LIZ) && Intrinsics.areEqual(this.LIZIZ, c994760bst.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c994760bst.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c994760bst.LIZLLL) && Intrinsics.areEqual(this.LJ, c994760bst.LJ) && Intrinsics.areEqual(this.LJFF, c994760bst.LJFF);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        C994720bsp c994720bsp = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c994720bsp == null ? 0 : c994720bsp.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimplePopupDataInfo(trackParams=");
        sb.append(this.LIZ);
        sb.append(", transCouponData=");
        sb.append(this.LIZIZ);
        sb.append(", ignoreSendCoupon=");
        sb.append(this.LIZJ);
        sb.append(", couponInfo=");
        sb.append(this.LIZLLL);
        sb.append(", popupCouponType=");
        sb.append(this.LJ);
        sb.append(", bottomBarCouponType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C994760bst(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
