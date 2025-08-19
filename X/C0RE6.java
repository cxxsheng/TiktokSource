package X;

import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraFilter;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RE6, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RE6 {
    public static final String LIZIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (shortVideoContext.LJJIZ()) {
            return "theme_shoot";
        }
        String str = C687760Qrb.LIZ;
        return C687760Qrb.LIZIZ(shortVideoContext.x2);
    }

    public static final C0RIT LIZ(ShortVideoContext shortVideoContext) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraFilter filter;
        String panel;
        C0RE8 c0re8;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraFilter filter2;
        Boolean swipeSwitch;
        FeatureConfig featureConfig3;
        PageCamera pageCamera3;
        FeatureCamera feature3;
        FeatureCameraFilter filter3;
        String panel2;
        FeatureConfig featureConfig4;
        PageCamera pageCamera4;
        FeatureCamera feature4;
        FeatureCameraFilter filter4;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        EnableMode enable = null;
        Creation creation2 = shortVideoContext.U6;
        if (creation2 != null && (featureConfig4 = creation2.getFeatureConfig()) != null && (pageCamera4 = featureConfig4.getPageCamera()) != null && (feature4 = pageCamera4.getFeature()) != null && (filter4 = feature4.getFilter()) != null) {
            enable = filter4.getEnable();
        }
        if (enable == EnableMode.ENABLEMOEE_FORCE_OPEN && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (filter = feature.getFilter()) != null && (panel = filter.getPanel()) != null && !StringsKt__StringsKt.isBlank(panel)) {
            C0RIT c0ritLJLJLJ = C2268221DjV.LIZ().LJLJLJ();
            if ((c0ritLJLJLJ instanceof C0RE8) && (c0re8 = (C0RE8) c0ritLJLJLJ) != null) {
                Creation creation3 = shortVideoContext.U6;
                if (creation3 != null && (featureConfig3 = creation3.getFeatureConfig()) != null && (pageCamera3 = featureConfig3.getPageCamera()) != null && (feature3 = pageCamera3.getFeature()) != null && (filter3 = feature3.getFilter()) != null && (panel2 = filter3.getPanel()) != null) {
                    c0re8.LJIIIIZZ = panel2;
                }
                Creation creation4 = shortVideoContext.U6;
                if (creation4 != null && (featureConfig2 = creation4.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (filter2 = feature2.getFilter()) != null && (swipeSwitch = filter2.getSwipeSwitch()) != null) {
                    c0re8.LJIIIZ = swipeSwitch.booleanValue();
                }
            }
            return c0ritLJLJLJ;
        }
        return C2268221DjV.LIZ().LJJZZI();
    }
}
