package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewCloseIconStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewIconStyle;
import com.ss.android.ugc.aweme.api.popview.NativeDynamicPopViewStyle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243311CkQ {

    @SerializedName("dialog_style")
    public final int LIZ;

    @SerializedName("dialog_icon_type")
    public final int LIZIZ;

    @SerializedName("dialog_icon_url")
    public final String LIZJ;

    @SerializedName("dialog_title")
    public final String LIZLLL;

    @SerializedName("dialog_content")
    public final String LJ;

    @SerializedName("dialog_drag_dismiss")
    public final int LJFF;

    @SerializedName("dialog_disable_click_outside")
    public final int LJI;

    @SerializedName("dialog_close_icon_style")
    public final int LJII;

    @SerializedName("pause_feed_play")
    public final boolean LJIIIIZZ;

    @SerializedName("dialog_buttons")
    public final List<C12IG> LJIIIZ;
    public final Integer LJIIJ;
    public NativeDynamicPopViewStyle LJIIJJI;
    public DynamicPopViewIconStyle LJIIL;
    public DynamicPopViewCloseIconStyle LJIILIIL;
    public Boolean LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2243311CkQ)) {
            return false;
        }
        C2243311CkQ c2243311CkQ = (C2243311CkQ) obj;
        return this.LIZ == c2243311CkQ.LIZ && this.LIZIZ == c2243311CkQ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2243311CkQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2243311CkQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c2243311CkQ.LJ) && this.LJFF == c2243311CkQ.LJFF && this.LJI == c2243311CkQ.LJI && this.LJII == c2243311CkQ.LJII && this.LJIIIIZZ == c2243311CkQ.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c2243311CkQ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2243311CkQ.LJIIJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        List<C12IG> list = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LJIIJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "NativeDynamicPopViewConfig(dialogStyle=" + this.LIZ + ", dialogIconStyle=" + this.LIZIZ + ", dialogIcon=" + this.LIZJ + ", dialogTitle=" + this.LIZLLL + ", dialogContent=" + this.LJ + ", dialogDragDismiss=" + this.LJFF + ", disableClickOutSide=" + this.LJI + ", dialogCloseIconStyle=" + this.LJII + ", pauseFeedPlay=" + this.LJIIIIZZ + ", dialogButtons=" + this.LJIIIZ + ", dialogDrawableResId=" + this.LJIIJ + ')';
    }

    public final List<C12IG> LIZJ() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LIZLLL;
    }

    public final int LJIIJ() {
        return this.LJI;
    }

    public final boolean LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIL() {
        if (this.LIZJ != null && LJII() != DynamicPopViewIconStyle.NO_ICON) {
            return true;
        }
        return false;
    }

    public C2243311CkQ() {
        this(0, 0, "", "", "", 0, 0, 0, false, null, null);
    }

    public final NativeDynamicPopViewStyle LJIIIIZZ() {
        NativeDynamicPopViewStyle nativeDynamicPopViewStyle;
        if (this.LJIIJJI == null) {
            NativeDynamicPopViewStyle[] nativeDynamicPopViewStyleArrValues = NativeDynamicPopViewStyle.values();
            int length = nativeDynamicPopViewStyleArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    nativeDynamicPopViewStyle = nativeDynamicPopViewStyleArrValues[i];
                    if (nativeDynamicPopViewStyle.getValue() == this.LIZ) {
                        break;
                    }
                    i++;
                } else {
                    nativeDynamicPopViewStyle = null;
                    break;
                }
            }
            this.LJIIJJI = nativeDynamicPopViewStyle;
        }
        return this.LJIIJJI;
    }

    public final boolean LIZIZ() {
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = Boolean.FALSE;
            List<C12IG> list = this.LJIIIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((C12IG) it.next()).LIZJ() > 0) {
                        this.LJIILJJIL = Boolean.TRUE;
                    }
                }
            }
        }
        return Intrinsics.areEqual(this.LJIILJJIL, Boolean.TRUE);
    }

    public final DynamicPopViewCloseIconStyle LIZLLL() {
        DynamicPopViewCloseIconStyle dynamicPopViewCloseIconStyle;
        if (this.LJIILIIL == null) {
            DynamicPopViewCloseIconStyle[] dynamicPopViewCloseIconStyleArrValues = DynamicPopViewCloseIconStyle.values();
            int length = dynamicPopViewCloseIconStyleArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    dynamicPopViewCloseIconStyle = dynamicPopViewCloseIconStyleArrValues[i];
                    if (dynamicPopViewCloseIconStyle.getValue() == this.LJII) {
                        break;
                    }
                    i++;
                } else {
                    dynamicPopViewCloseIconStyle = null;
                    break;
                }
            }
            this.LJIILIIL = dynamicPopViewCloseIconStyle;
        }
        DynamicPopViewCloseIconStyle dynamicPopViewCloseIconStyle2 = this.LJIILIIL;
        if (dynamicPopViewCloseIconStyle2 == null) {
            return DynamicPopViewCloseIconStyle.NO_CLOSE_ICON;
        }
        return dynamicPopViewCloseIconStyle2;
    }

    public final DynamicPopViewIconStyle LJII() {
        DynamicPopViewIconStyle dynamicPopViewIconStyle;
        if (this.LJIIL == null) {
            DynamicPopViewIconStyle[] dynamicPopViewIconStyleArrValues = DynamicPopViewIconStyle.values();
            int length = dynamicPopViewIconStyleArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    dynamicPopViewIconStyle = dynamicPopViewIconStyleArrValues[i];
                    if (dynamicPopViewIconStyle.getValue() == this.LIZIZ) {
                        break;
                    }
                    i++;
                } else {
                    dynamicPopViewIconStyle = null;
                    break;
                }
            }
            this.LJIIL = dynamicPopViewIconStyle;
        }
        DynamicPopViewIconStyle dynamicPopViewIconStyle2 = this.LJIIL;
        if (dynamicPopViewIconStyle2 == null) {
            return DynamicPopViewIconStyle.NO_ICON;
        }
        return dynamicPopViewIconStyle2;
    }

    public final String LIZ() {
        if (!LJIILIIL()) {
            return "弹窗配置异常";
        }
        String str = this.LIZLLL;
        if (str != null && str.length() != 0 && this.LIZLLL.length() <= 12) {
            String str2 = this.LJ;
            if (str2 != null && str2.length() != 0 && this.LJ.length() <= 56) {
                List<C12IG> list = this.LJIIIZ;
                if (list != null) {
                    boolean z = false;
                    for (C12IG c12ig : list) {
                        String strLJ = c12ig.LJ();
                        if (strLJ != null && strLJ.length() > 6) {
                            return "按钮字数超过6个字";
                        }
                        if (c12ig.LIZJ() > 0) {
                            if (z) {
                                return "最多只支持一个按钮显示倒计时";
                            }
                            z = true;
                        }
                    }
                    return null;
                }
                return null;
            }
            return "内容长度超过56个字";
        }
        return "标题长度超过12个字";
    }

    public final boolean LJIILIIL() {
        String str;
        List<C12IG> list;
        String str2 = this.LIZLLL;
        if (str2 != null && str2.length() != 0 && (str = this.LJ) != null && str.length() != 0 && LJIIIIZZ() != null && (list = this.LJIIIZ) != null && !list.isEmpty() && this.LJIIIZ.size() <= 2) {
            Iterator<C12IG> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                if (!it.next().LJFF()) {
                }
            }
            if (this.LJIIIZ.size() == 2 && ((C12IG) CollectionsKt___CollectionsKt.first((List) this.LJIIIZ)).LIZ() == ((C12IG) CollectionsKt___CollectionsKt.last((List) this.LJIIIZ)).LIZ()) {
                return false;
            }
            return true;
        }
        return false;
    }

    public C2243311CkQ(int i, int i2, String str, String str2, String str3, int i3, int i4, int i5, boolean z, List<C12IG> list, Integer num) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = i5;
        this.LJIIIIZZ = z;
        this.LJIIIZ = list;
        this.LJIIJ = num;
    }
}
