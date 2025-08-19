package X;

import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694100R4j {
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if ((creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && Intrinsics.areEqual(feature.getNeedRestoreFromCrash(), Boolean.FALSE)) || shortVideoContext.LJJIJ()) {
            return false;
        }
        return true;
    }
}
