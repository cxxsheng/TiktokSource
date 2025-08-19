package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.118G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C118G {

    @SerializedName("step_one_title")
    public String LIZ = "";

    @SerializedName("step_one_subtitle")
    public String LIZIZ = "";

    @SerializedName("step_two_title")
    public String LIZJ = "";

    @SerializedName("step_two_subtitle")
    public String LIZLLL = "";

    @SerializedName("close_friend_section_subtitle")
    public String LJ = "";

    @SerializedName("recommend_section_title")
    public String LJFF = "为你推荐";

    @SerializedName("list_footer_tips_text")
    public String LJI = "发送申请后，朋友将会收到申请通知";

    @SerializedName("step_one_action_button_title")
    public String LJII = "我知道了";

    @SerializedName("step_two_action_button_title")
    public String LJIIIIZZ = "发送朋友申请";

    public final void LJIIIZ() {
        this.LJI = "发送申请后，朋友将会收到申请通知";
    }

    public final void LJIILJJIL() {
        this.LIZJ = "添加朋友";
    }

    public final void LJIILL() {
        this.LJFF = "为你推荐";
    }

    public final void LJIILLIIL() {
        this.LJII = "我知道了";
    }

    public final String LIZ() {
        return BrandService.INSTANCE.getString(this.LJI);
    }

    public final String LIZIZ() {
        return BrandService.INSTANCE.getString(this.LIZIZ);
    }

    public final String LIZJ() {
        return BrandService.INSTANCE.getString(this.LIZ);
    }

    public final String LIZLLL() {
        return BrandService.INSTANCE.getString(this.LJ);
    }

    public final String LJ() {
        return BrandService.INSTANCE.getString(this.LIZLLL);
    }

    public final String LJFF() {
        return BrandService.INSTANCE.getString(this.LIZJ);
    }

    public final String LJI() {
        return BrandService.INSTANCE.getString(this.LJFF);
    }

    public final String LJII() {
        return BrandService.INSTANCE.getString(this.LJII);
    }

    public final String LJIIIIZZ() {
        return BrandService.INSTANCE.getString(this.LJIIIIZZ);
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void LJIIJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LJIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void LJIILIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }
}
