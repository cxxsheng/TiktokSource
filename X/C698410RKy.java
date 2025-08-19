package X;

import Y.AObjectS25S0000000_16;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraRatio;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoOnlyMainShoot;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHd;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.CameraLogicComponentConfigure;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS51S0500000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698410RKy {
    public static final boolean LIZIZ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraRatio ratio;
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (ratio = feature.getRatio()) != null) {
            return Intrinsics.areEqual(ratio.getRememberLast(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean LIZJ(ShortVideoContext shortVideoContext) {
        Creation creation;
        if (((Boolean) ToolsRecordHDPhotoOnlyMainShoot.LIZ.getValue()).booleanValue() && ToolsRecordTakePhotoHd.LIZ()) {
            if (shortVideoContext != null) {
                creation = shortVideoContext.U6;
            } else {
                creation = null;
            }
            if (!C0RE4.LIZ(creation)) {
                return true;
            }
        }
        if (!ToolsRecordTakePhotoHd.LIZ()) {
            return false;
        }
        return true;
    }

    public static final void LIZ(ShortVideoContext shortVideoContext, CameraLogicComponentConfigure configure, ObjectContainer diContainer, AObjectS25S0000000_16 aObjectS25S0000000_16) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        configure.LJJJJ = new ALambdaS51S0500000_16(shortVideoContext, (ShortVideoContext) new C705310Reo(), (C705310Reo) configure, (CameraLogicComponentConfigure) aObjectS25S0000000_16, (Function0<? extends PreviewRatio>) diContainer, (ObjectContainer) 2);
    }
}
