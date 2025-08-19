package X;

import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorImagePreviewWindowSizeStrategy;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920960zyl {
    public static final boolean LIZ(CreationData creationData) {
        PageEditor pageEditor;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && pageEditor.getComponentLoadMode() == ComponentLoadMode.INCREASE && Intrinsics.areEqual(pageEditor.getForceUseIncreaseMode(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(CreationData creationData) {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorImagePreviewWindowSizeStrategy imagePreviewWindowSizeStrategy;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig == null || (pageEditor = featureConfig.getPageEditor()) == null || (feature = pageEditor.getFeature()) == null || (imagePreviewWindowSizeStrategy = feature.getImagePreviewWindowSizeStrategy()) == null || !imagePreviewWindowSizeStrategy.getUsage()) {
            return false;
        }
        return true;
    }
}
