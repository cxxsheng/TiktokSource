package X;

import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.response.ECBlockTagsDTO;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.PromotionBenefitType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0OOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622860OOj {

    @SerializedName("benefit_type")
    public PromotionBenefitType LIZ;

    @SerializedName("elastic_title")
    public C622580ONh LIZIZ;

    @SerializedName("tag")
    public List<ECRitTag> LIZJ;

    @SerializedName("benefit_label")
    public List<PromotionBenefitLabel> LIZLLL;

    @SerializedName("progress_bar")
    public C622960OOt LJ;

    @SerializedName("custom_tag")
    public List<ECRitTag> LJFF;

    @SerializedName("block_tags")
    public ECBlockTagsDTO LJI;

    public final List<PromotionBenefitLabel> LIZ() {
        return this.LIZLLL;
    }

    public final PromotionBenefitType LIZIZ() {
        return this.LIZ;
    }

    public final ECBlockTagsDTO LIZJ() {
        return this.LJI;
    }

    public final List<ECRitTag> LIZLLL() {
        return this.LJFF;
    }

    public final C622580ONh LJ() {
        return this.LIZIZ;
    }

    public final C622960OOt LJFF() {
        return this.LJ;
    }

    public final List<ECRitTag> LJI() {
        return this.LIZJ;
    }
}
