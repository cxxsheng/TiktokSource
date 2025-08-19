package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13NQ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NQ {
    public static C13O1 LIZJ(SimVideoUrlModel simVideoUrlModel, C13O1 c13o1, boolean z, boolean z2) {
        InterfaceC20040613Mr superResolutionStrategy;
        if (simVideoUrlModel != null && z && c13o1 != null && ((!simVideoUrlModel.isColdBoot() || !PlayerSettingCenter.isColdBootDisableSrCheck().booleanValue()) && (superResolutionStrategy = C01VX.LIZ().getConfig().getCommonConfig().getSuperResolutionStrategy()) != null)) {
            superResolutionStrategy.LIZIZ(simVideoUrlModel, c13o1, z2);
        }
        return c13o1;
    }

    public static C13O1 LIZ(SimVideoUrlModel simVideoUrlModel, C13O1 c13o1, boolean z, boolean z2) {
        C13O1 c13o12;
        int fps;
        C13NR sharpenStrategy = C01VX.LIZ().getConfig().getCommonConfig().getSharpenStrategy();
        if (c13o1 != null && c13o1.a != null) {
            c13o12 = c13o1;
        } else {
            c13o12 = null;
        }
        Session sessionLIZJ = SessionManager.LJJIIZ.LIZJ(simVideoUrlModel.getUri());
        if (z && sharpenStrategy != null) {
            if (c13o12 != null) {
                C13NO c13no = c13o12.a;
                boolean z3 = false;
                if (c13no instanceof SimBitRate) {
                    ((SimBitRate) c13no).getCodecType();
                    fps = (int) c13o12.a.getFps();
                } else {
                    simVideoUrlModel.getCodecType();
                    fps = 0;
                }
                int iLIZ = sharpenStrategy.LIZ(simVideoUrlModel.getSourceId(), z2, (long) simVideoUrlModel.getDuration(), c13o12.getQualityType(), c13o12.getGearName(), simVideoUrlModel.getAspectRatio(), fps, c13o12.getVideoWidth(), c13o12.getVideoHeight());
                if (sessionLIZJ != null) {
                    if (iLIZ == 100) {
                        z3 = true;
                    }
                    sessionLIZJ.isSharpen = z3;
                    sessionLIZJ.preSharpen = iLIZ;
                }
                if (iLIZ == 100 && c13o1 != null && c13o1.a != null) {
                    c13o1.j = true;
                }
                c13o12.f4087m = iLIZ;
            } else if (sessionLIZJ != null) {
                sessionLIZJ.preSharpen = 10;
                return c13o12;
            }
        } else if (sessionLIZJ != null) {
            sessionLIZJ.preSharpen = 11;
            return c13o12;
        }
        return c13o12;
    }

    public static C13O1 LIZIZ(SimVideoUrlModel simVideoUrlModel, C13O1 c13o1, boolean z, boolean z2) {
        C13O1 c13o12;
        Integer numValueOf;
        Integer numValueOf2;
        int codecType;
        int fps;
        int srSharpenStrength;
        int i;
        int i2;
        int i3;
        boolean z3;
        if (simVideoUrlModel != null && simVideoUrlModel.isColdBoot() && PlayerSettingCenter.isColdBootDisableSrCheck().booleanValue()) {
            return c13o1;
        }
        InterfaceC20040613Mr superResolutionStrategy = C01VX.LIZ().getConfig().getCommonConfig().getSuperResolutionStrategy();
        if (c13o1 != null && c13o1.a != null) {
            c13o12 = c13o1;
        } else {
            c13o12 = null;
        }
        Session sessionLIZJ = SessionManager.LJJIIZ.LIZJ(simVideoUrlModel.getUri());
        if (z && superResolutionStrategy != null) {
            if (c13o12 != null) {
                C13NO c13no = c13o12.a;
                if (c13no instanceof SimBitRate) {
                    codecType = ((SimBitRate) c13no).getCodecType();
                    fps = (int) ((SimBitRate) c13o12.a).getFps();
                    SimVideoExtra simVideoExtra = ((SimBitRate) c13o12.a).getSimVideoExtra();
                    if (simVideoExtra != null) {
                        srSharpenStrength = simVideoExtra.getSrSharpenStrength();
                    } else {
                        srSharpenStrength = -1;
                    }
                } else {
                    codecType = simVideoUrlModel.getCodecType();
                    fps = 0;
                    srSharpenStrength = -1;
                }
                boolean enableBmfMultiSharpenSr = PlayerSettingCenter.getEnableBmfMultiSharpenSr();
                C20041113Mw c20041113MwLIZJ = superResolutionStrategy.LIZJ(simVideoUrlModel.getSourceId(), simVideoUrlModel, z2, (long) simVideoUrlModel.getDuration(), c13o12.getQualityType(), c13o12.getGearName(), simVideoUrlModel.getAspectRatio(), codecType, fps, c13o12.getVideoWidth(), c13o12.getVideoHeight());
                if (c20041113MwLIZJ != null) {
                    i = c20041113MwLIZJ.LIZ;
                    i2 = c20041113MwLIZJ.LIZIZ;
                    i3 = c20041113MwLIZJ.LIZJ;
                    enableBmfMultiSharpenSr = c20041113MwLIZJ.LIZLLL;
                    if (enableBmfMultiSharpenSr && i2 >= 0) {
                        srSharpenStrength = c20041113MwLIZJ.LJ;
                    }
                } else {
                    i = 1;
                    i2 = -1;
                    i3 = -1;
                }
                if (sessionLIZJ != null) {
                    if (i == 100) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    sessionLIZJ.isOpenSuperResolution = z3;
                    sessionLIZJ.preSuperResolution = i;
                }
                if (i == 100 && c13o1 != null && c13o1.a != null) {
                    c13o12.g = true;
                    c13o1.h = srSharpenStrength;
                    c13o1.n = i2;
                    c13o1.o = i3;
                    c13o1.p = enableBmfMultiSharpenSr;
                }
                c13o12.i = i;
            } else if (sessionLIZJ != null) {
                sessionLIZJ.preSuperResolution = 10;
            }
        } else if (sessionLIZJ != null) {
            sessionLIZJ.preSuperResolution = 9;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkSR, res = ");
        sb.append(c13o12);
        sb.append(", session.preSuperResolution = ");
        if (sessionLIZJ != null) {
            numValueOf = Integer.valueOf(sessionLIZJ.preSuperResolution);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", res.preResolution = ");
        if (c13o12 != null) {
            numValueOf2 = Integer.valueOf(c13o12.i);
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        StringBuilderCache.release(sb);
        if (c13o12 == null || !c13o12.g) {
            return LIZ(simVideoUrlModel, c13o1, z, z2);
        }
        return c13o12;
    }
}
