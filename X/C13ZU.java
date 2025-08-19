package X;

import android.text.TextUtils;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13ZU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZU {
    public static C13ZW LIZIZ(PlayRequest playRequest) {
        C20090813cV c20090813cV;
        C13ZW c13zw = new C13ZW();
        if (playRequest != null) {
            c13zw.LIZ = playRequest.LIZ;
            c13zw.LJJII = playRequest.LJII;
            c13zw.LJIILIIL = playRequest.LJIIIZ;
            c13zw.LIZIZ = playRequest.LJIILL;
            c13zw.LJJIL = playRequest.LJJJLIIL;
            c13zw.LJJIII = playRequest.LJJ;
            c13zw.LIZJ = playRequest.LJJIFFI;
            c13zw.LIZLLL = playRequest.LJJIJIIJIL;
            c13zw.LJ = playRequest.LJJIJIL;
            c13zw.LJFF = playRequest.LJJIJL;
            c13zw.LJI = playRequest.LJJIJLIJ;
            c13zw.LJII = playRequest.LJJIL;
            c13zw.LJIIIIZZ = playRequest.LJJJI;
            c13zw.LJIIIZ = playRequest.LJJJIL;
            c13zw.LJIIJJI = playRequest.LJJJJL;
            c13zw.LJIIL = playRequest.LJJJJLI;
            c13zw.LJIILJJIL = playRequest.LJJI;
            c13zw.LJIILL = playRequest.LJIIJ;
            C20090913cW c20090913cW = playRequest.LJJIII;
            if (c20090913cW == null) {
                c20090813cV = null;
            } else {
                c20090813cV = new C20090813cV(c20090913cW.LIZ, c20090913cW.LIZIZ);
            }
            c13zw.LJIJ = c20090813cV;
            c13zw.LJIJI = playRequest.LJIJJLI;
            c13zw.LJIJJ = playRequest.LJIJ;
            c13zw.LJIJJLI = playRequest.LJIIIIZZ;
            c13zw.LJJIIZ = playRequest.LJJIIJ;
            c13zw.LJJIIZI = playRequest.LJJIIJZLJL;
            c13zw.LJJIJ = playRequest.LJJIIZ;
            c13zw.LJJIJIIJIL = playRequest.LJJIIZI;
            c13zw.LJJIJIIJI = playRequest.LJJIJ;
            c13zw.LJJIJIL = playRequest.LJJIJIIJI;
            c13zw.LJIL = playRequest.LJIJI;
            c13zw.LJJIIJ = playRequest.LJIILJJIL;
            c13zw.LJJIIJZLJL = playRequest.LJ;
            c13zw.LJJIFFI = playRequest.LJIJJ;
            c13zw.LJJJJJ = playRequest.LJJJ;
            c13zw.LJJJJ = playRequest.LJJJLZIJ;
            c13zw.LJJJJI = playRequest.LJJL;
            c13zw.LJJJJIZL = playRequest.LJJLI;
            c13zw.LJJ = playRequest.LJIILLIIL;
            c13zw.LJJI = playRequest.LJIIZILJ;
            c13zw.LJJIJLIJ = playRequest.LJJJJJ;
        }
        return c13zw;
    }

    public static PlayRequest LJ(PlayRequest playRequest) {
        SimVideo simVideo = playRequest.LIZJ;
        if (simVideo == null) {
            return null;
        }
        simVideo.setPlayAddrBytevc1(null);
        List<SimBitRate> bitRate = simVideo.getBitRate();
        ArrayList arrayList = new ArrayList();
        if (bitRate != null) {
            for (SimBitRate simBitRate : bitRate) {
                if (simBitRate.isBytevc1() == 0) {
                    arrayList.add(simBitRate);
                }
            }
        }
        simVideo.setBitRate(arrayList);
        if (simVideo.getPlayAddrH264() != null && simVideo.getPlayAddrH264().getHitBitrate() != null && simVideo.getPlayAddrH264().getHitBitrate().isBytevc1() == 1) {
            simVideo.getPlayAddrH264().setHitBitrate(null);
            SessionManager sessionManager = SessionManager.LJJIIZ;
            String sourceId = simVideo.getPlayAddrH264().getSourceId();
            sessionManager.getClass();
            if (!TextUtils.isEmpty(sourceId)) {
                sessionManager.LIZLLL.remove(sourceId);
            }
        }
        if (simVideo.getPlayAddrH264() == null && (simVideo.getBitRate() == null || simVideo.getBitRate().size() == 0)) {
            return null;
        }
        playRequest.LIZJ = simVideo;
        return playRequest;
    }

    public static SimVideo LIZJ(InterfaceC20076613aD interfaceC20076613aD) {
        InterfaceC20079613ah interfaceC20079613ah;
        SimBitRate simBitRate;
        InterfaceC20079613ah interfaceC20079613ah2 = null;
        if (interfaceC20076613aD == null) {
            return null;
        }
        SimVideo simVideo = new SimVideo();
        simVideo.setRatio(interfaceC20076613aD.getRatio());
        simVideo.setMeta(interfaceC20076613aD.LJII());
        simVideo.setVideoThumbs(interfaceC20076613aD.LIZ());
        interfaceC20076613aD.LIZLLL();
        simVideo.setSilentPlay(false);
        ArrayList arrayList = new ArrayList();
        if (interfaceC20076613aD.LJI() != null) {
            for (InterfaceC20079613ah interfaceC20079613ah3 : interfaceC20076613aD.LJI()) {
                if (interfaceC20079613ah3 == null) {
                    simBitRate = null;
                } else {
                    simBitRate = new SimBitRate();
                    simBitRate.setBitRate(interfaceC20079613ah3.getBitRate());
                    simBitRate.setGearName(interfaceC20079613ah3.getGearName());
                    simBitRate.setQualityType(interfaceC20079613ah3.getQualityType());
                    simBitRate.setPlayAddr(LIZLLL(interfaceC20076613aD, interfaceC20079613ah3));
                    simBitRate.setCodecType(interfaceC20079613ah3.LIZ());
                }
                arrayList.add(simBitRate);
            }
            simVideo.setBitRate(arrayList);
        }
        if (interfaceC20076613aD.LIZ() != null) {
            simVideo.setVideoThumbs(interfaceC20076613aD.LIZ());
        }
        if (interfaceC20076613aD.LJIIIIZZ() != null) {
            interfaceC20079613ah = null;
            for (InterfaceC20079613ah interfaceC20079613ah4 : interfaceC20076613aD.LJIIIIZZ()) {
                if (interfaceC20079613ah4.LIZ() == 0) {
                    interfaceC20079613ah2 = interfaceC20079613ah4;
                } else if (interfaceC20079613ah4.LIZ() == 1) {
                    interfaceC20079613ah = interfaceC20079613ah4;
                }
            }
        } else {
            interfaceC20079613ah = null;
        }
        SimVideoUrlModel simVideoUrlModelLIZLLL = LIZLLL(interfaceC20076613aD, interfaceC20079613ah2);
        if (simVideoUrlModelLIZLLL != null) {
            simVideo.setPlayAddr(simVideoUrlModelLIZLLL);
            simVideo.setPlayAddrH264(simVideoUrlModelLIZLLL);
            simVideoUrlModelLIZLLL.setSourceId(interfaceC20076613aD.getKey());
            if (arrayList.size() > 0) {
                simVideoUrlModelLIZLLL.setBitRate(arrayList);
            }
        }
        SimVideoUrlModel simVideoUrlModelLIZLLL2 = LIZLLL(interfaceC20076613aD, interfaceC20079613ah);
        if (simVideoUrlModelLIZLLL2 != null) {
            simVideo.setPlayAddrBytevc1(simVideoUrlModelLIZLLL2);
            if (arrayList.size() > 0) {
                simVideoUrlModelLIZLLL2.setBitRate(arrayList);
            }
        }
        if (interfaceC20076613aD.getVideoModel() != null) {
            simVideo.setDashVideoInfo(interfaceC20076613aD.getVideoModel().LIZIZ());
            if (interfaceC20076613aD.getVideoModel().LIZ() != null) {
                simVideo.setVideoThumbs(interfaceC20076613aD.getVideoModel().LIZ());
            }
            simVideo.setDrmTokenAuth(interfaceC20076613aD.getVideoModel().LIZJ());
        }
        simVideo.setSourceId(interfaceC20076613aD.getKey());
        simVideo.cdnUrlExpired = interfaceC20076613aD.LIZJ();
        simVideo.setDuration(interfaceC20076613aD.getDuration());
        return simVideo;
    }

    public static SimVideoUrlModel LIZLLL(InterfaceC20076613aD interfaceC20076613aD, InterfaceC20079613ah interfaceC20079613ah) {
        String strLIZIZ;
        if (interfaceC20079613ah == null) {
            return null;
        }
        SimVideoUrlModel simVideoUrlModel = new SimVideoUrlModel();
        if (interfaceC20076613aD.LIZIZ() == null) {
            strLIZIZ = interfaceC20076613aD.getKey();
        } else {
            strLIZIZ = interfaceC20076613aD.LIZIZ();
        }
        simVideoUrlModel.setLogLabel(strLIZIZ);
        simVideoUrlModel.setRatio(interfaceC20076613aD.getRatio());
        interfaceC20079613ah.getUri();
        simVideoUrlModel.setUri(interfaceC20079613ah.LIZIZ());
        simVideoUrlModel.setUrlKey(interfaceC20079613ah.getKey());
        simVideoUrlModel.setSourceId(interfaceC20076613aD.getKey());
        simVideoUrlModel.setAid(interfaceC20076613aD.getAwemeId());
        simVideoUrlModel.setUrlList(interfaceC20079613ah.getUrls());
        simVideoUrlModel.setSize(interfaceC20079613ah.getSize());
        if (PlayerSettingCenter.getPlayItemAddWidthHeightOpt()) {
            simVideoUrlModel.setHeight(interfaceC20079613ah.getHeight());
            simVideoUrlModel.setWidth(interfaceC20079613ah.getWidth());
        }
        simVideoUrlModel.setDuration(interfaceC20076613aD.getDuration());
        interfaceC20076613aD.LIZLLL();
        simVideoUrlModel.setSilentPlay(false);
        if (interfaceC20079613ah.getKey() != null) {
            simVideoUrlModel.setHitBitrate(SessionManager.LJJIIZ.LJIILLIIL(interfaceC20076613aD.getKey()));
        }
        if (interfaceC20076613aD.LJ() != null && !TextUtils.isEmpty(interfaceC20076613aD.LJ().LJJIZ)) {
            simVideoUrlModel.setaK(interfaceC20076613aD.LJ().LJJIZ);
        }
        if (interfaceC20076613aD.LJ() != null && !TextUtils.isEmpty(interfaceC20076613aD.LJ().LJJJ)) {
            simVideoUrlModel.setDecryptionKey(interfaceC20076613aD.LJ().LJJJ);
        }
        simVideoUrlModel.setCdnUrlExpired(interfaceC20076613aD.LIZJ());
        simVideoUrlModel.setAspectRatio(interfaceC20076613aD.getAspectRatio());
        return simVideoUrlModel;
    }

    public static PlayRequest LIZ(InterfaceC20076613aD interfaceC20076613aD, Surface surface) {
        String strLIZIZ;
        String strLIZIZ2;
        C20090913cW c20090913cW;
        C13ZW c13zwLJ = interfaceC20076613aD.LJ();
        SimVideo simVideoLIZJ = LIZJ(interfaceC20076613aD);
        C20073313Zg c20073313Zg = new C20073313Zg();
        PlayRequest playRequest = c20073313Zg.LIZ;
        playRequest.LIZJ = simVideoLIZJ;
        playRequest.LJJLIIIJJI = 2;
        if (interfaceC20076613aD.LJFF() != null) {
            c20073313Zg.LIZ.LJJJJJL = interfaceC20076613aD.LJFF();
        }
        if (c13zwLJ != null) {
            if (TextUtils.isEmpty(interfaceC20076613aD.LIZIZ())) {
                strLIZIZ2 = interfaceC20076613aD.getKey();
            } else {
                strLIZIZ2 = interfaceC20076613aD.LIZIZ();
            }
            OnPreRenderListener onPreRenderListener = c13zwLJ.LIZ;
            PlayRequest playRequest2 = c20073313Zg.LIZ;
            playRequest2.LIZ = onPreRenderListener;
            playRequest2.LJJJJLL = c13zwLJ.LJJIJL;
            playRequest2.LJJJJZ = false;
            playRequest2.LJII = c13zwLJ.LJJII;
            c20073313Zg.LIZJ(strLIZIZ2);
            boolean z = c13zwLJ.LJIILIIL;
            PlayRequest playRequest3 = c20073313Zg.LIZ;
            playRequest3.LJIIIZ = z;
            playRequest3.setLoop(c13zwLJ.LIZIZ);
            int i = c13zwLJ.LJJIL;
            PlayRequest playRequest4 = c20073313Zg.LIZ;
            playRequest4.LJJJLIIL = i;
            playRequest4.LJIL = false;
            playRequest4.LJJ = c13zwLJ.LJJIII;
            playRequest4.LJJJJZI = c13zwLJ.LJJJI;
            playRequest4.LJJLIIIJJIZ = false;
            playRequest4.LJJIFFI = c13zwLJ.LIZJ;
            playRequest4.LJJII = true;
            playRequest4.LJJIJIIJIL = c13zwLJ.LIZLLL;
            playRequest4.LJJIJIL = c13zwLJ.LJ;
            playRequest4.LJJIJL = c13zwLJ.LJFF;
            playRequest4.LJJIJLIJ = c13zwLJ.LJI;
            playRequest4.LJJIL = c13zwLJ.LJII;
            playRequest4.LJJJI = c13zwLJ.LJIIIIZZ;
            playRequest4.LJJJIL = c13zwLJ.LJIIIZ;
            playRequest4.LJJJJL = c13zwLJ.LJIIJJI;
            playRequest4.setRequireSurface(c13zwLJ.LJIIL);
            boolean z2 = c13zwLJ.LJIILJJIL;
            PlayRequest playRequest5 = c20073313Zg.LIZ;
            playRequest5.LJJI = z2;
            playRequest5.setInitialStartTimeMs(c13zwLJ.LJIILL);
            int i2 = c13zwLJ.LJIIZILJ;
            PlayRequest playRequest6 = c20073313Zg.LIZ;
            playRequest6.LJJJJIZL = i2;
            playRequest6.LJIIL = i2;
            int i3 = c13zwLJ.LJIILLIIL;
            playRequest6.LJJJJI = i3;
            playRequest6.LJIIJJI = i3;
            C20090813cV c20090813cV = c13zwLJ.LJIJ;
            if (c20090813cV == null) {
                c20090913cW = null;
            } else {
                c20090913cW = new C20090913cW(c20090813cV.LIZ, c20090813cV.LIZIZ);
            }
            playRequest6.LJJIII = c20090913cW;
            playRequest6.setNeedCookie(c13zwLJ.LJIJI);
            boolean z3 = c13zwLJ.LJIJJ;
            PlayRequest playRequest7 = c20073313Zg.LIZ;
            playRequest7.LJIJ = z3;
            playRequest7.LJIIIIZZ = c13zwLJ.LJIJJLI;
            playRequest7.LJJIIJ = c13zwLJ.LJJIIZ;
            playRequest7.LJJIIJZLJL = c13zwLJ.LJJIIZI;
            playRequest7.LJJIIZ = c13zwLJ.LJJIJ;
            playRequest7.LJJIJ = c13zwLJ.LJJIJIIJI;
            playRequest7.LJJIIZI = c13zwLJ.LJJIJIIJIL;
            playRequest7.LJJIJIIJI = c13zwLJ.LJJIJIL;
            playRequest7.LJIJI = c13zwLJ.LJIL;
            playRequest7.LJIILJJIL = c13zwLJ.LJJIIJ;
            playRequest7.LJ = c13zwLJ.LJJIIJZLJL;
            playRequest7.LJIJJ = c13zwLJ.LJJIFFI;
            playRequest7.LJJJ = c13zwLJ.LJJJJJ;
            playRequest7.LJJJLZIJ = c13zwLJ.LJJJJ;
            playRequest7.LJJL = c13zwLJ.LJJJJI;
            playRequest7.LJJLI = c13zwLJ.LJJJJIZL;
            c20073313Zg.LJFF(c13zwLJ.LJJ);
            c20073313Zg.LJ(c13zwLJ.LJJI);
            PlayRequest playRequest8 = c20073313Zg.LIZ;
            playRequest8.LJJIJL = false;
            playRequest8.LJJJJJ = c13zwLJ.LJJIJLIJ;
            c20073313Zg.LIZLLL(c13zwLJ.LJJJIL);
        }
        if (surface != null) {
            c20073313Zg.LIZ.LJIILIIL = surface;
        }
        if (!TextUtils.isEmpty(interfaceC20076613aD.getSubTag())) {
            c20073313Zg.LJ(interfaceC20076613aD.getSubTag());
        }
        PlayRequest playRequestLIZ = c20073313Zg.LIZ();
        if (interfaceC20076613aD.LIZIZ() == null) {
            strLIZIZ = interfaceC20076613aD.getKey();
        } else {
            strLIZIZ = interfaceC20076613aD.LIZIZ();
        }
        playRequestLIZ.LJJLIIIJ = strLIZIZ;
        return playRequestLIZ;
    }
}
