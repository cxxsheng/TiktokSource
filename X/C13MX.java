package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.BitrateCondition;
import com.ss.android.ugc.playerkit.exp.model.CommonCondition;
import com.ss.android.ugc.playerkit.exp.model.SpecialBitrateCondition;
import com.ss.android.ugc.playerkit.exp.model.VideoCondition;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimQualityEnhancement;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.jvm.internal.AFLambdaS454S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13MX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13MX extends C13MY {
    public C13MX(int i) {
        super(i);
    }

    @Override // X.C13MY
    public final C13MZ LIZIZ(C20038913Ma request, C13MZ result) {
        BitrateCondition bitrateCondition;
        int iIntValue;
        int srSharpenStrength;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        for (SimBitRate simBitRate : result.LIZIZ) {
            if (simBitRate != null) {
                SimQualityEnhancement videoQualityEnhancement = simBitRate.getVideoQualityEnhancement();
                int i = 0;
                if (videoQualityEnhancement == null || !Integer.valueOf(videoQualityEnhancement.getType()).equals(1)) {
                    SimQualityEnhancement videoQualityEnhancement2 = simBitRate.getVideoQualityEnhancement();
                    if (videoQualityEnhancement2 == null || !Integer.valueOf(videoQualityEnhancement2.getType()).equals(2)) {
                        SimVideoUrlModel simVideoUrlModel = request.LIZJ;
                        int iLIZ = C13NU.LIZ(simBitRate.getQualityType(), simBitRate.getVideoWidth(), simBitRate.getVideoHeight(), simBitRate.getGearName());
                        AFLambdaS454S0000000_40 aFLambdaS454S0000000_40 = AFLambdaS454S0000000_40.get$arr$(9);
                        int i2 = this.LIZ;
                        SpecialBitrateCondition specialBitrateCondition = null;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                bitrateCondition = null;
                            } else {
                                bitrateCondition = PlayerSettingCenter.getSharpenStrategyConfig().getBitrateCondition();
                            }
                        } else {
                            bitrateCondition = PlayerSettingCenter.getSrStrategyConfig().getBitrateCondition();
                        }
                        int i3 = this.LIZ;
                        if (i3 != 1) {
                            if (i3 == 2) {
                                specialBitrateCondition = PlayerSettingCenter.getSharpenStrategyConfig().getSpecialBitrateCondition();
                            }
                        } else {
                            specialBitrateCondition = PlayerSettingCenter.getSrStrategyConfig().getSpecialBitrateCondition();
                        }
                        if (iLIZ >= 1080 && (specialBitrateCondition instanceof SpecialBitrateCondition)) {
                            CommonCondition commonCondition = specialBitrateCondition.getCommonCondition();
                            VideoCondition videoCondition = specialBitrateCondition.getVideoCondition();
                            if ((commonCondition == null || (iIntValue = C13KI.LIZJ.LIZ().LIZ(commonCondition)) == 100) && (videoCondition == null || (iIntValue = C20039313Me.LIZIZ(videoCondition, simVideoUrlModel)) == 100)) {
                                iIntValue = ((Number) aFLambdaS454S0000000_40.invoke(simBitRate, specialBitrateCondition)).intValue();
                            }
                        } else {
                            iIntValue = ((Number) aFLambdaS454S0000000_40.invoke(simBitRate, bitrateCondition)).intValue();
                        }
                        SimQualityEnhancement videoQualityEnhancement3 = simBitRate.getVideoQualityEnhancement();
                        if (videoQualityEnhancement3 == null) {
                            videoQualityEnhancement3 = new SimQualityEnhancement(30);
                        }
                        int i4 = this.LIZ;
                        if (i4 != 1) {
                            if (i4 == 2) {
                                videoQualityEnhancement3.setSharpenCheckResult(iIntValue);
                            }
                        } else {
                            videoQualityEnhancement3.setSrCheckResult(iIntValue);
                        }
                        if (iIntValue == 100) {
                            int i5 = this.LIZ;
                            if (i5 != 1) {
                                if (i5 == 2) {
                                    i = 2;
                                }
                            } else {
                                i = 1;
                            }
                            videoQualityEnhancement3.setType(i);
                            SimVideoExtra simVideoExtra = simBitRate.getSimVideoExtra();
                            if (simVideoExtra != null) {
                                srSharpenStrength = simVideoExtra.getSrSharpenStrength();
                            } else {
                                srSharpenStrength = -1;
                            }
                            videoQualityEnhancement3.setSrSharpness(srSharpenStrength);
                        }
                        simBitRate.setVideoQualityEnhancement(videoQualityEnhancement3);
                    }
                }
            }
        }
        return result;
    }
}
