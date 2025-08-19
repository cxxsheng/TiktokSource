package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BPP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BPP {

    @SerializedName("one_sort_button_title")
    public final String LIZ;

    @SerializedName("one_sort_button_toast")
    public final String LIZIZ;

    @SerializedName("homepage_top_tab_order_change_toast_content")
    public final String LIZJ;

    @SerializedName("unmoveable_toast_content")
    public final String LIZLLL;

    @SerializedName("confirm_button_content")
    public final String LJ;

    @SerializedName("edit_panel_title")
    public final String LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BPP) {
            return CheckNpe.checkEqual(((C1BPP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomepageEditPanelConfigSettings$Config:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1BPP() {
        this("推荐排序", "当前已是推荐位序", "调整成功", "该频道不支持排序", "确定", "拖动调整频道顺序");
    }

    public C1BPP(String oneSortBtnTitle, String oneSortBtnToast, String successToastContent, String unmoveableToastContent, String confirmButtonContent, String edit_panel_title) {
        Intrinsics.checkNotNullParameter(oneSortBtnTitle, "oneSortBtnTitle");
        Intrinsics.checkNotNullParameter(oneSortBtnToast, "oneSortBtnToast");
        Intrinsics.checkNotNullParameter(successToastContent, "successToastContent");
        Intrinsics.checkNotNullParameter(unmoveableToastContent, "unmoveableToastContent");
        Intrinsics.checkNotNullParameter(confirmButtonContent, "confirmButtonContent");
        Intrinsics.checkNotNullParameter(edit_panel_title, "edit_panel_title");
        this.LIZ = oneSortBtnTitle;
        this.LIZIZ = oneSortBtnToast;
        this.LIZJ = successToastContent;
        this.LIZLLL = unmoveableToastContent;
        this.LJ = confirmButtonContent;
        this.LJFF = edit_panel_title;
    }
}
