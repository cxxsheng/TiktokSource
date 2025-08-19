package X;

import com.ss.android.ugc.aweme.property.EnablePresetClip12830Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarMultiC300Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarMultiC300ForceFeature;
import com.ss.android.ugc.aweme.property.EnableSlideBarMultiClip128Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarMultiClip128ForceFeature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicC300Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicC300ForceFeature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicClip128Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicClip128ForceFeature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoC300Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoC300ForceFeature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoClip128Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoClip128ForceFeature;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameCount;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameCountForMultiMaterials;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameCountForSingleImage;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameStrategy;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameStrategyForMultiMaterials;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameStrategyForSingleImage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875830yny {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        boolean zS = CreationReviewerExtKt.S(creationData);
        boolean zH = CreationReviewerExtKt.h(creationData);
        if (zS) {
            return EnableSlideBarSinglePicC300Feature.LIZ();
        }
        if (zH) {
            return EnableSlideBarMultiC300Feature.LIZ();
        }
        return EnableSlideBarSingleVideoC300Feature.LIZ();
    }

    public static int LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return LJFF(CreationReviewerExtKt.S(creationData), CreationReviewerExtKt.h(creationData));
    }

    public static int LJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return LJII(CreationReviewerExtKt.S(creationData), CreationReviewerExtKt.h(creationData));
    }

    public static boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        boolean zS = CreationReviewerExtKt.S(creationData);
        boolean zH = CreationReviewerExtKt.h(creationData);
        if (zS) {
            return ((Boolean) EnableSlideBarSinglePicC300ForceFeature.LIZ.getValue()).booleanValue();
        }
        if (zH) {
            return ((Boolean) EnableSlideBarMultiC300ForceFeature.LIZ.getValue()).booleanValue();
        }
        return ((Boolean) EnableSlideBarSingleVideoC300ForceFeature.LIZ.getValue()).booleanValue();
    }

    public static boolean LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (EnablePresetClip12830Feature.LIZ()) {
            return false;
        }
        boolean zS = CreationReviewerExtKt.S(creationData);
        boolean zH = CreationReviewerExtKt.h(creationData);
        if (zS) {
            return EnableSlideBarSinglePicClip128Feature.LIZ();
        }
        if (zH) {
            return EnableSlideBarMultiClip128Feature.LIZ();
        }
        return EnableSlideBarSingleVideoClip128Feature.LIZ();
    }

    public static boolean LIZLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (EnablePresetClip12830Feature.LIZ()) {
            return false;
        }
        boolean zS = CreationReviewerExtKt.S(creationData);
        boolean zH = CreationReviewerExtKt.h(creationData);
        if (zS) {
            return ((Boolean) EnableSlideBarSinglePicClip128ForceFeature.LIZ.getValue()).booleanValue();
        }
        if (zH) {
            return ((Boolean) EnableSlideBarMultiClip128ForceFeature.LIZ.getValue()).booleanValue();
        }
        return ((Boolean) EnableSlideBarSingleVideoClip128ForceFeature.LIZ.getValue()).booleanValue();
    }

    public static boolean LJIIIIZZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationReviewerExtKt.S(creationData)) {
            if (((Number) ToolsGenericTemplateExtractFrameStrategyForSingleImage.LIZ.getValue()).intValue() != 1 && C0TRM.LJIJI()) {
                return false;
            }
        } else {
            if (CreationReviewerExtKt.h(creationData)) {
                if (((Number) ToolsGenericTemplateExtractFrameStrategyForMultiMaterials.LIZ.getValue()).intValue() == 1 || !C0TRM.LJIJI()) {
                    return true;
                }
                return false;
            }
            if (((Number) ToolsGenericTemplateExtractFrameStrategy.LIZ.getValue()).intValue() == 1 || !C0TRM.LJIJI()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static int LJFF(boolean z, boolean z2) {
        if (z) {
            Lazy lazy = ToolsGenericTemplateExtractFrameCountForSingleImage.LIZ;
            if (((Number) ToolsGenericTemplateExtractFrameStrategyForSingleImage.LIZ.getValue()).intValue() == 2 && C0TRM.LJIJI()) {
                return ((Number) ToolsGenericTemplateExtractFrameCountForSingleImage.LIZ.getValue()).intValue();
            }
            return 50;
        }
        if (z2) {
            Lazy lazy2 = ToolsGenericTemplateExtractFrameCountForMultiMaterials.LIZ;
            if (((Number) ToolsGenericTemplateExtractFrameStrategyForMultiMaterials.LIZ.getValue()).intValue() == 2 && C0TRM.LJIJI()) {
                return ((Number) ToolsGenericTemplateExtractFrameCountForMultiMaterials.LIZ.getValue()).intValue();
            }
            return 50;
        }
        Lazy lazy3 = ToolsGenericTemplateExtractFrameCount.LIZ;
        if (((Number) ToolsGenericTemplateExtractFrameStrategy.LIZ.getValue()).intValue() == 2 && C0TRM.LJIJI()) {
            return ((Number) ToolsGenericTemplateExtractFrameCount.LIZ.getValue()).intValue();
        }
        return 50;
    }

    public static int LJII(boolean z, boolean z2) {
        if (z) {
            Lazy lazy = ToolsGenericTemplateExtractFrameStrategyForSingleImage.LIZ;
            if (!C0TRM.LJIJI()) {
                return 1;
            }
            return ((Number) ToolsGenericTemplateExtractFrameStrategyForSingleImage.LIZ.getValue()).intValue();
        }
        if (z2) {
            Lazy lazy2 = ToolsGenericTemplateExtractFrameStrategyForMultiMaterials.LIZ;
            if (!C0TRM.LJIJI()) {
                return 1;
            }
            return ((Number) ToolsGenericTemplateExtractFrameStrategyForMultiMaterials.LIZ.getValue()).intValue();
        }
        Lazy lazy3 = ToolsGenericTemplateExtractFrameStrategy.LIZ;
        if (!C0TRM.LJIJI()) {
            return 1;
        }
        return ((Number) ToolsGenericTemplateExtractFrameStrategy.LIZ.getValue()).intValue();
    }
}
