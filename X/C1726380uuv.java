package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uuv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726380uuv {

    @SerializedName("menu_item_id")
    public String LIZ;

    @SerializedName("item_type")
    public Integer LIZIZ;

    @SerializedName("menu_audit_info")
    public C1726370uuu LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("sub_title")
    public String LJ;

    @SerializedName("sub_menu_item_list")
    public List<C1726380uuv> LJFF;

    @SerializedName("reply")
    public C0UYQ LJI;

    @SerializedName("jump")
    public C1724010ur6 LJII;
    public Integer LJIIIIZZ;
    public int LJIIIZ = -1;
    public int LJIIJ = -1;
    public boolean LJIIJJI = true;
    public int LJIIL;
    public int LJIILIIL;

    public final C1726370uuu LIZ() {
        return this.LIZJ;
    }

    public final C1724010ur6 LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final List<C1726380uuv> LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode;
        int iIntValue;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        String str = this.LIZ;
        int iIntValue2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Integer num = this.LIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i2 = (i + iIntValue) * 31;
        C1726370uuu c1726370uuu = this.LIZJ;
        if (c1726370uuu != null) {
            iHashCode2 = c1726370uuu.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        String str2 = this.LIZLLL;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (i3 + iHashCode3) * 31;
        String str3 = this.LJ;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i5 = (i4 + iHashCode4) * 31;
        List<C1726380uuv> list = this.LJFF;
        if (list != null) {
            iHashCode5 = list.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i6 = (i5 + iHashCode5) * 31;
        C0UYQ c0uyq = this.LJI;
        if (c0uyq != null) {
            iHashCode6 = c0uyq.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (i6 + iHashCode6) * 31;
        C1724010ur6 c1724010ur6 = this.LJII;
        if (c1724010ur6 != null) {
            iHashCode7 = c1724010ur6.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i8 = (i7 + iHashCode7) * 31;
        Integer num2 = this.LJIIIIZZ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        return i8 + iIntValue2;
    }

    public final void LJII(List<C1726380uuv> list) {
        this.LJFF = list;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        Integer num;
        List<C1726380uuv> list;
        C0UYQ c0uyq;
        if (obj != null && !(obj instanceof C1726380uuv)) {
            return false;
        }
        C1726380uuv c1726380uuv = (C1726380uuv) obj;
        C1724010ur6 c1724010ur6 = null;
        if (c1726380uuv != null) {
            str = c1726380uuv.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, this.LIZLLL)) {
            if (c1726380uuv != null) {
                str2 = c1726380uuv.LJ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, this.LJ)) {
                if (c1726380uuv != null) {
                    num = c1726380uuv.LIZIZ;
                } else {
                    num = null;
                }
                if (Intrinsics.areEqual(num, this.LIZIZ)) {
                    if (c1726380uuv != null) {
                        list = c1726380uuv.LJFF;
                    } else {
                        list = null;
                    }
                    if (Intrinsics.areEqual(list, this.LJFF)) {
                        if (c1726380uuv != null) {
                            c0uyq = c1726380uuv.LJI;
                        } else {
                            c0uyq = null;
                        }
                        if (Intrinsics.areEqual(c0uyq, this.LJI)) {
                            if (c1726380uuv != null) {
                                c1724010ur6 = c1726380uuv.LJII;
                            }
                            if (Intrinsics.areEqual(c1724010ur6, this.LJII)) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
