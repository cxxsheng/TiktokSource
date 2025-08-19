package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855830Xb0 {
    public static final /* synthetic */ int LJIIIZ = 0;

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("click_direct_switch_c2")
    public final int LIZIZ;

    @SerializedName("enable_setting_panel")
    public final int LIZJ;

    @SerializedName("setting_array")
    public final List<String> LIZLLL;

    @SerializedName("title_dict")
    public final Map<String, String> LJ;

    @SerializedName("bubble_id")
    public final String LJFF;

    @SerializedName("version")
    public final int LJI;

    @SerializedName("c2_hometab_show_icon")
    public final int LJII;

    @SerializedName("default_setting")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C855830Xb0)) {
            return false;
        }
        C855830Xb0 c855830Xb0 = (C855830Xb0) obj;
        return this.LIZ == c855830Xb0.LIZ && this.LIZIZ == c855830Xb0.LIZIZ && this.LIZJ == c855830Xb0.LIZJ && Intrinsics.areEqual(this.LIZLLL, c855830Xb0.LIZLLL) && Intrinsics.areEqual(this.LJ, c855830Xb0.LJ) && Intrinsics.areEqual(this.LJFF, c855830Xb0.LJFF) && this.LJI == c855830Xb0.LJI && this.LJII == c855830Xb0.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c855830Xb0.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJI) * 31) + this.LJII) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2HomePageLongPressConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", clickDirectSwitchC2=");
        sb.append(this.LIZIZ);
        sb.append(", enableSettingPanel=");
        sb.append(this.LIZJ);
        sb.append(", settingArray=");
        sb.append(this.LIZLLL);
        sb.append(", titleDict=");
        sb.append(this.LJ);
        sb.append(", bubbleId=");
        sb.append(this.LJFF);
        sb.append(", version=");
        sb.append(this.LJI);
        sb.append(", c2HometabShowIcon=");
        sb.append(this.LJII);
        sb.append(", defaultSetting=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final List<String> LJI() {
        return this.LIZLLL;
    }

    public final Map<String, String> LJII() {
        return this.LJ;
    }

    public final int LJIIIIZZ() {
        return this.LJI;
    }

    public C855830Xb0() {
        this(0, 0, 0, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("preview_mode", "展示视图预览"), TuplesKt.to("direct_switch_c2", "切换单双列"), TuplesKt.to("refresh", "刷新内容")), "", 0, 0, null);
    }

    public C855830Xb0(int i, int i2, int i3, List<String> list, Map<String, String> titleDict, String str, int i4, int i5, String str2) {
        Intrinsics.checkNotNullParameter(titleDict, "titleDict");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = list;
        this.LJ = titleDict;
        this.LJFF = str;
        this.LJI = i4;
        this.LJII = i5;
        this.LJIIIIZZ = str2;
    }
}
