package com.bytedance.alligator.tools.now.camera.recorder;

import X.AbstractC1765110vvO;
import X.C1766330vxM;
import X.C1768470w0o;
import X.InterfaceC1764740vun;
import X.InterfaceC1765880vwd;
import com.bytedance.creativex.litecam.constant.LITECAM_CAMERA_OPTION_FLAG;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeBitrateMode;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeProfile;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeStandard;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEMulticamMode;
import com.ss.android.vesdk.VESize;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NowCameraRecorder$init$recorderContext$1 extends AbstractC1765110vvO {
    public final C1766330vxM LIZ;
    public final Function0<Boolean> LIZJ;
    public final Pair<Integer, Integer> LIZLLL;
    public final C1768470w0o LIZIZ = new InterfaceC1764740vun() { // from class: X.0w0o
        public final LiteCamEncodeBitrateMode LIZ;
        public final float LIZIZ;
        public final boolean LIZJ;
        public final LiteCamEncodeProfile LIZLLL;
        public final LiteCamEncodeStandard LJ;

        @Override // X.InterfaceC1764740vun
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC1764740vun
        public final void LIZLLL() {
        }

        @Override // X.InterfaceC1764740vun
        public final void LJFF() {
        }

        @Override // X.InterfaceC1764740vun
        public final float LIZ() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC1764740vun
        public final LiteCamEncodeProfile LIZJ() {
            return this.LIZLLL;
        }

        @Override // X.InterfaceC1764740vun
        public final boolean LJ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC1764740vun
        public final LiteCamEncodeStandard LJI() {
            return this.LJ;
        }

        @Override // X.InterfaceC1764740vun
        public final LiteCamEncodeBitrateMode LJII() {
            return this.LIZ;
        }

        {
            LiteCamEncodeBitrateMode liteCamEncodeBitrateMode;
            LiteCamEncodeProfile liteCamEncodeProfile;
            LiteCamEncodeStandard liteCamEncodeStandard;
            int i = C00CH.LIZ;
            C1768520w0t c1768520w0t = LiteCamEncodeBitrateMode.Companion;
            int i2 = C00CH.LIZ;
            c1768520w0t.getClass();
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            liteCamEncodeBitrateMode = LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_ABR;
                        } else {
                            liteCamEncodeBitrateMode = LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_VBR;
                        }
                    } else {
                        liteCamEncodeBitrateMode = LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_QP;
                    }
                } else {
                    liteCamEncodeBitrateMode = LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_CRF;
                }
            } else {
                liteCamEncodeBitrateMode = LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_ABR;
            }
            this.LIZ = liteCamEncodeBitrateMode;
            this.LIZIZ = SettingsManager.getInstance().getFloatValue("now_video_bps", 2.6f);
            this.LIZJ = true;
            int i3 = C00CF.LIZ;
            C1768500w0r c1768500w0r = LiteCamEncodeProfile.Companion;
            int i4 = C00CF.LIZ;
            c1768500w0r.getClass();
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            liteCamEncodeProfile = LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_HIGH;
                        } else {
                            liteCamEncodeProfile = LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_HIGH;
                        }
                    } else {
                        liteCamEncodeProfile = LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_MAIN;
                    }
                } else {
                    liteCamEncodeProfile = LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_BASELINE;
                }
            } else {
                liteCamEncodeProfile = LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_UNKNOWN;
            }
            this.LIZLLL = liteCamEncodeProfile;
            int i5 = C00CG.LIZ;
            C1768510w0s c1768510w0s = LiteCamEncodeStandard.Companion;
            int i6 = C00CG.LIZ;
            c1768510w0s.getClass();
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        liteCamEncodeStandard = LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_H264;
                    } else {
                        liteCamEncodeStandard = LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_MPEG4;
                    }
                } else {
                    liteCamEncodeStandard = LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_ByteVC1;
                }
            } else {
                liteCamEncodeStandard = LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_H264;
            }
            this.LJ = liteCamEncodeStandard;
        }
    };
    public final boolean LJ = true;
    public final boolean LJFF = true;

    @Override // X.AbstractC1765110vvO, X.InterfaceC1764730vum
    public final boolean LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1764730vum
    public final boolean LJFF() {
        return this.LJ;
    }

    @Override // X.InterfaceC1764730vum
    public final InterfaceC1764740vun LJIIJJI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1764730vum
    public final Function0<Boolean> LJIIL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1764730vum
    public final InterfaceC1765880vwd getCameraContext() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1764730vum
    public final Pair<Integer, Integer> getOutputSize() {
        return this.LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0vxM] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0w0o] */
    public NowCameraRecorder$init$recorderContext$1(final NowCameraRecorder nowCameraRecorder, final int[] iArr, final VECameraSettings.CAMERA_MODE_TYPE camera_mode_type, final VECameraSettings.PREVIEW_SIZE_STRATEGY preview_size_strategy) {
        this.LIZ = new InterfaceC1765880vwd(nowCameraRecorder, iArr, camera_mode_type, preview_size_strategy) { // from class: X.0vxM
            public final int[] LIZ;
            public final int[] LIZIZ;
            public final VECameraSettings.CAMERA_MODE_TYPE LIZJ;
            public final VECameraSettings.PREVIEW_SIZE_STRATEGY LIZLLL;
            public final VEDisplaySettings LJ;
            public final int LJFF;
            public final int LJI;

            @Override // X.InterfaceC1765880vwd
            public final void LIZ() {
            }

            @Override // X.InterfaceC1765880vwd
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1765880vwd
            public final void LJI() {
            }

            @Override // X.InterfaceC1765880vwd
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1765880vwd
            public final int[] LIZJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1765880vwd
            public final VEDisplaySettings LJ() {
                return this.LJ;
            }

            @Override // X.InterfaceC1765880vwd
            public final int LJFF() {
                return this.LJI;
            }

            @Override // X.InterfaceC1765880vwd
            public final int LJII() {
                return this.LJFF;
            }

            @Override // X.InterfaceC1765880vwd
            public final VECameraSettings.PREVIEW_SIZE_STRATEGY LJIIIZ() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC1765880vwd
            public final VEMulticamMode LJIIJ() {
                return VEMulticamMode.NONE;
            }

            @Override // X.InterfaceC1765880vwd
            public final VECameraSettings.CAMERA_MODE_TYPE getCameraModeType() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1765880vwd
            public final int[] getCameraRenderSize() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1765880vwd
            public final VECameraSettings.CAMERA_FACING_ID getDefaultCameraFacing() {
                return VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
            }

            @Override // X.InterfaceC1765880vwd
            public final byte LIZIZ() {
                return LITECAM_CAMERA_OPTION_FLAG.LITECAM_OPTION_FLAG_PICTURE_SIZE.getOption();
            }

            {
                this.LIZ = nowCameraRecorder.LJIIJJI;
                this.LIZIZ = iArr;
                this.LIZJ = camera_mode_type;
                this.LIZLLL = preview_size_strategy;
                VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
                int[] iArr2 = nowCameraRecorder.LJIIJJI;
                builder.setRenderSize(new VESize(iArr2[0], iArr2[1]));
                builder.setFitMode(VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_CROP);
                VEDisplaySettings vEDisplaySettingsBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
                this.LJ = vEDisplaySettingsBuild;
                this.LJFF = SettingsManager.getInstance().getIntValue("now_open_camera_retry_count", 50);
                this.LJI = SettingsManager.getInstance().getIntValue("now_start_preview_retry_count", 10);
            }
        };
        this.LIZJ = new ALambdaS866S0100000_35(nowCameraRecorder, 51);
        this.LIZLLL = new Pair<>(Integer.valueOf(nowCameraRecorder.LJIIJJI[0]), Integer.valueOf(nowCameraRecorder.LJIIJJI[1]));
    }
}
