package X;

import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762120vqZ {
    public static final VEPreviewSettings LIZ(VEDisplaySettings displaySettings) {
        VEPreviewSettings.VEPreviewFitMode vEPreviewFitMode;
        VEPreviewSettings.VEPreviewEffect vEPreviewEffect;
        Intrinsics.checkNotNullParameter(displaySettings, "displaySettings");
        VEPreviewSettings.Builder builder = new VEPreviewSettings.Builder();
        VEDisplaySettings.VEDisplayFitMode fitMode = displaySettings.getFitMode();
        Intrinsics.checkNotNullExpressionValue(fitMode, "getFitMode(...)");
        int i = C1762210vqi.LIZ[fitMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        vEPreviewFitMode = VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_USER_DEF;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    vEPreviewFitMode = VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_FIT_FULL;
                }
            } else {
                vEPreviewFitMode = VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_CENTER_INSIDE;
            }
        } else {
            vEPreviewFitMode = VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_CENTER_CROP;
        }
        builder.setFitMode(vEPreviewFitMode);
        builder.LIZ.a = displaySettings.getTranslateX();
        builder.LIZ.b = displaySettings.getTranslateY();
        builder.LIZ.d = displaySettings.getRotation();
        builder.LIZ.g = displaySettings.getBackgroundColor();
        builder.LIZ.h = displaySettings.getDisplayRatio();
        builder.LIZ.i = displaySettings.getDisplayRatioMode();
        builder.LIZ.j = displaySettings.getRenderSize();
        VEDisplaySettings.VEDisPlayEffect displayEffect = displaySettings.getDisplayEffect();
        Intrinsics.checkNotNullExpressionValue(displayEffect, "getDisplayEffect(...)");
        int i2 = C1762210vqi.LIZIZ[displayEffect.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                vEPreviewEffect = VEPreviewSettings.VEPreviewEffect.GAUSSIAN_BLUR;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            vEPreviewEffect = VEPreviewSettings.VEPreviewEffect.NONE;
        }
        builder.LIZ.f14112t = vEPreviewEffect;
        builder.LIZ.u = displaySettings.getEffectIntensity();
        builder.LIZ.k = displaySettings.getLayoutSize();
        builder.LIZ.f14111m = displaySettings.getCamOutSize();
        builder.LIZ.e = displaySettings.getEffectRotation();
        builder.LIZ.f = displaySettings.getDisplayRotation();
        builder.LIZ.n = displaySettings.isForceAdaptSurfaceSize();
        builder.LIZ.l = displaySettings.getCanvasSize();
        builder.LIZ.o = displaySettings.getFlipX();
        builder.LIZ.p = displaySettings.getFlipY();
        VEPreviewSettings vEPreviewSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEPreviewSettingsBuild, "build(...)");
        return vEPreviewSettingsBuild;
    }

    public static final VEDisplaySettings LIZIZ(VEPreviewSettings previewSettings) {
        VEDisplaySettings.VEDisplayFitMode vEDisplayFitMode;
        VEDisplaySettings.VEDisPlayEffect vEDisPlayEffect;
        Intrinsics.checkNotNullParameter(previewSettings, "previewSettings");
        VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
        VEPreviewSettings.VEPreviewFitMode vEPreviewFitMode = previewSettings.c;
        Intrinsics.checkNotNullExpressionValue(vEPreviewFitMode, "getFitMode(...)");
        int i = C1762210vqi.LIZJ[vEPreviewFitMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        vEDisplayFitMode = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_USER_DEF;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    vEDisplayFitMode = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_FIT_FULL;
                }
            } else {
                vEDisplayFitMode = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_INSIDE;
            }
        } else {
            vEDisplayFitMode = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_CROP;
        }
        builder.setFitMode(vEDisplayFitMode);
        builder.setTranslateX(previewSettings.a);
        builder.setTranslateY(previewSettings.b);
        builder.setRotation(previewSettings.d);
        builder.setBackgroundColor(previewSettings.g);
        builder.setDisplayRatio(previewSettings.h);
        builder.setDisplayRatioMode(previewSettings.i);
        builder.setRenderSize(previewSettings.j);
        VEPreviewSettings.VEPreviewEffect vEPreviewEffect = previewSettings.f14112t;
        Intrinsics.checkNotNullExpressionValue(vEPreviewEffect, "getPreviewEffect(...)");
        int i2 = C1762210vqi.LIZLLL[vEPreviewEffect.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                vEDisPlayEffect = VEDisplaySettings.VEDisPlayEffect.GAUSSIAN_BLUR;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            vEDisPlayEffect = VEDisplaySettings.VEDisPlayEffect.NONE;
        }
        builder.setDisplayEffect(vEDisPlayEffect);
        builder.setDisplayEffectIntensity(previewSettings.u);
        builder.setDisplayLayoutSize(previewSettings.k);
        builder.setCamOutSize(previewSettings.f14111m);
        builder.setEffectRotation(previewSettings.e);
        builder.setDisplayRotation(previewSettings.f);
        builder.setForceAdaptSurfaceSize(previewSettings.n);
        builder.setCanvasSize(previewSettings.l);
        builder.setFlipX(previewSettings.o);
        builder.setFlipY(previewSettings.p);
        VEDisplaySettings vEDisplaySettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
        return vEDisplaySettingsBuild;
    }
}
