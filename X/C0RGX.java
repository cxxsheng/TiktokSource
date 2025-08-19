package X;

import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VESize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGX, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RGX {
    public static final AbstractC696340RCz LIZ(int i, final PreviewSize previewSize, final VESize renderSize, final ICameraController cameraController, final IMediaController mediaController) {
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        Intrinsics.checkNotNullParameter(renderSize, "renderSize");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(mediaController, "mediaController");
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return new AbstractC696340RCz(previewSize, renderSize, cameraController, mediaController) { // from class: X.0RGb
                        @Override // X.AbstractC696340RCz
                        public final float LIZJ(int i2) {
                            return i2 == 270 ? 0.5625f : 0.75f;
                        }

                        public final String toString() {
                            return "16:9 handler";
                        }

                        @Override // X.AbstractC696340RCz
                        public final VESize LIZIZ(int i2) {
                            if (i2 == 270) {
                                return new VESize(this.LIZ.getWidth(), this.LIZ.getHeight());
                            }
                            return new VESize((int) (this.LIZ.getHeight() * 0.75f), this.LIZ.getHeight());
                        }

                        @Override // X.AbstractC696340RCz
                        public final VEDisplaySettings LIZ(int i2, boolean z) {
                            VESize vESize;
                            VEDisplaySettings.VEDisPlayEffect vEDisPlayEffect;
                            VESize vESizeLIZIZ = LIZIZ(i2);
                            if (i2 == 270) {
                                vESize = this.LIZIZ;
                            } else {
                                int i3 = vESizeLIZIZ.width;
                                vESize = new VESize(i3, (int) (i3 * 0.5625f));
                                if (vESize.height > this.LIZIZ.width) {
                                    VESize vESize2 = this.LIZIZ;
                                    vESize = new VESize(vESize2.height, vESize2.width);
                                }
                            }
                            VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
                            builder.setRenderSize(vESize);
                            if (!C0RD4.LIZJ().LIZIZ()) {
                                i2 = 0;
                            }
                            builder.setRotation(i2);
                            if (z) {
                                vEDisPlayEffect = VEDisplaySettings.VEDisPlayEffect.GAUSSIAN_BLUR;
                            } else {
                                vEDisPlayEffect = VEDisplaySettings.VEDisPlayEffect.NONE;
                            }
                            builder.setDisplayEffect(vEDisPlayEffect);
                            builder.setDisplayEffectIntensity(0.5f);
                            VEDisplaySettings vEDisplaySettingsBuild = builder.build();
                            Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
                            return vEDisplaySettingsBuild;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(previewSize, renderSize, cameraController, mediaController);
                            Intrinsics.checkNotNullParameter(previewSize, "previewSize");
                            Intrinsics.checkNotNullParameter(renderSize, "renderSize");
                            Intrinsics.checkNotNullParameter(cameraController, "cameraController");
                            Intrinsics.checkNotNullParameter(mediaController, "mediaController");
                        }
                    };
                }
                throw new IllegalArgumentException("Cur ratio don't support");
            }
            return new AbstractC696340RCz(previewSize, renderSize, cameraController, mediaController) { // from class: X.0RGc
                @Override // X.AbstractC696340RCz
                public final float LIZJ(int i2) {
                    return 0.75f;
                }

                public final String toString() {
                    return "1:1 handler";
                }

                @Override // X.AbstractC696340RCz
                public final VESize LIZIZ(int i2) {
                    return new VESize((int) (this.LIZ.getHeight() * 0.75f), this.LIZ.getHeight());
                }

                @Override // X.AbstractC696340RCz
                public final VEDisplaySettings LIZ(int i2, boolean z) {
                    VEDisplaySettings.VEDisPlayEffect vEDisPlayEffect;
                    int i3 = LIZIZ(i2).width;
                    VESize vESize = new VESize(i3, i3);
                    if (vESize.height > this.LIZIZ.height) {
                        int i4 = this.LIZIZ.height;
                        vESize = new VESize(i4, i4);
                    }
                    VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
                    builder.setRenderSize(vESize);
                    if (!C0RD4.LIZJ().LIZIZ()) {
                        i2 = 0;
                    }
                    builder.setRotation(i2);
                    if (z) {
                        vEDisPlayEffect = VEDisplaySettings.VEDisPlayEffect.GAUSSIAN_BLUR;
                    } else {
                        vEDisPlayEffect = VEDisplaySettings.VEDisPlayEffect.NONE;
                    }
                    builder.setDisplayEffect(vEDisPlayEffect);
                    builder.setDisplayEffectIntensity(0.5f);
                    VEDisplaySettings vEDisplaySettingsBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
                    return vEDisplaySettingsBuild;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(previewSize, renderSize, cameraController, mediaController);
                    Intrinsics.checkNotNullParameter(previewSize, "previewSize");
                    Intrinsics.checkNotNullParameter(renderSize, "renderSize");
                    Intrinsics.checkNotNullParameter(cameraController, "cameraController");
                    Intrinsics.checkNotNullParameter(mediaController, "mediaController");
                }
            };
        }
        return new AbstractC696340RCz(previewSize, renderSize, cameraController, mediaController) { // from class: X.0RGd
            @Override // X.AbstractC696340RCz
            public final float LIZJ(int i2) {
                return i2 == 270 ? 0.75f : 0.5625f;
            }

            public final String toString() {
                return "9:16 handler";
            }

            @Override // X.AbstractC696340RCz
            public final VESize LIZIZ(int i2) {
                if (i2 == 270) {
                    return new VESize((int) (this.LIZ.getHeight() / 0.5625f), this.LIZ.getHeight());
                }
                return new VESize(this.LIZ.getWidth(), this.LIZ.getHeight());
            }

            @Override // X.AbstractC696340RCz
            public final VEDisplaySettings LIZ(int i2, boolean z) {
                VESize vESize;
                VEDisplaySettings.VEDisPlayEffect vEDisPlayEffect;
                VESize vESizeLIZIZ = LIZIZ(i2);
                if (i2 == 270) {
                    int i3 = vESizeLIZIZ.width;
                    vESize = new VESize(i3, (int) (i3 * 0.75f));
                    if (vESize.height > this.LIZIZ.width) {
                        VESize vESize2 = this.LIZIZ;
                        vESize = new VESize(vESize2.height, vESize2.width);
                    }
                } else {
                    vESize = this.LIZIZ;
                }
                VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
                builder.setRenderSize(vESize);
                builder.setRotation(i2);
                if (z) {
                    vEDisPlayEffect = VEDisplaySettings.VEDisPlayEffect.GAUSSIAN_BLUR;
                } else {
                    vEDisPlayEffect = VEDisplaySettings.VEDisPlayEffect.NONE;
                }
                builder.setDisplayEffect(vEDisPlayEffect);
                builder.setDisplayEffectIntensity(0.5f);
                VEDisplaySettings vEDisplaySettingsBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
                return vEDisplaySettingsBuild;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(previewSize, renderSize, cameraController, mediaController);
                Intrinsics.checkNotNullParameter(previewSize, "previewSize");
                Intrinsics.checkNotNullParameter(renderSize, "renderSize");
                Intrinsics.checkNotNullParameter(cameraController, "cameraController");
                Intrinsics.checkNotNullParameter(mediaController, "mediaController");
            }
        };
    }
}
