package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GTR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GTR {

    @SerializedName("tools_ai_creation_lora_optimize_local_check_effect_id")
    public final String LIZ;

    @SerializedName("tools_ai_creation_lora_optimize_example_image")
    public final ArrayList<String> LIZIZ;

    @SerializedName("tools_ai_creation_lora_optimize_loading_image")
    public final String LIZJ;

    @SerializedName("tools_ai_creation_lora_icon")
    public final String LIZLLL;

    @SerializedName("tools_ai_creation_lora_bgImg")
    public final String LJ;

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GTR) {
            return CheckNpe.checkEqual(((C0GTR) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationCreateProcessOptConfig:%s,%s,%s,%s,%s", LJFF());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C0GTR() {
        this("99458422", CollectionsKt__CollectionsKt.arrayListOf("https://lf3-static.bytednsdoc.com/obj/eden-cn/azlieh7uhbenuhog/aigc_icon/normal.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/azlieh7uhbenuhog/aigc_icon/cover.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/azlieh7uhbenuhog/aigc_icon/blur.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/lbfvhpenuvpe/creative_tools/aigc/small.png"), "https://lf3-static.bytednsdoc.com/obj/eden-cn/lbfvhpenuvpe/creative_tools/aigc/ai_create_process_opt_loading_image.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/lbfvhpenuvpe/creative_tools/aigc/av_bg_add_ai_creation_panel_avatar.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/lbfvhpenuvpe/creative_tools/aigc/av_bg_add_ai_creation_panel_layer.png");
    }

    public C0GTR(String effectId, ArrayList<String> imagesConfig, String loadingImage, String createPortraitPanelAvatar, String createPortraitPanelBg) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(imagesConfig, "imagesConfig");
        Intrinsics.checkNotNullParameter(loadingImage, "loadingImage");
        Intrinsics.checkNotNullParameter(createPortraitPanelAvatar, "createPortraitPanelAvatar");
        Intrinsics.checkNotNullParameter(createPortraitPanelBg, "createPortraitPanelBg");
        this.LIZ = effectId;
        this.LIZIZ = imagesConfig;
        this.LIZJ = loadingImage;
        this.LIZLLL = createPortraitPanelAvatar;
        this.LJ = createPortraitPanelBg;
    }
}
