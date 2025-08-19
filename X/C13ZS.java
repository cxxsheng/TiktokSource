package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoBusiness;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.meta.VidToken;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ZS, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZS {
    public final IVideoBusiness LIZ;
    public final C13ZV LIZIZ;
    public SimDashVideoInfo LIZJ;
    public List<? extends SimBitRate> LIZLLL;
    public List<? extends SimAudioBitrate> LJ;
    public ManualResolution LJFF = ManualResolution.Manual_Auto;
    public SimVideoUrlModel LJI;
    public SimVideoUrlModel LJII;
    public SimVideoUrlModel LJIIIIZZ;

    public final SimVideoUrlModel LIZLLL() {
        String ratio;
        InterfaceC20078013aR playVideo;
        LIZ();
        SimVideoUrlModel simVideoUrlModel = this.LJIIIIZZ;
        if (simVideoUrlModel != null) {
            Intrinsics.checkNotNull(simVideoUrlModel);
            simVideoUrlModel.setCodecType(1);
            SimVideoUrlModel simVideoUrlModel2 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(simVideoUrlModel2);
            IVideoBusiness iVideoBusiness = this.LIZ;
            if (iVideoBusiness != null && (playVideo = iVideoBusiness.getPlayVideo()) != null) {
                ratio = playVideo.getRatio();
            } else {
                ratio = null;
            }
            simVideoUrlModel2.setRatio(ratio);
        }
        return this.LJIIIIZZ;
    }

    public final SimVideoUrlModel LJ() {
        String ratio;
        InterfaceC20078013aR playVideo;
        LIZ();
        SimVideoUrlModel simVideoUrlModel = this.LJI;
        if (simVideoUrlModel != null) {
            Intrinsics.checkNotNull(simVideoUrlModel);
            simVideoUrlModel.setCodecType(0);
            SimVideoUrlModel simVideoUrlModel2 = this.LJI;
            Intrinsics.checkNotNull(simVideoUrlModel2);
            IVideoBusiness iVideoBusiness = this.LIZ;
            if (iVideoBusiness != null && (playVideo = iVideoBusiness.getPlayVideo()) != null) {
                ratio = playVideo.getRatio();
            } else {
                ratio = null;
            }
            simVideoUrlModel2.setRatio(ratio);
        }
        return this.LJI;
    }

    public final MetaInfo LIZIZ() {
        MetaInfo metaInfoFrom;
        C13ZV c13zv = this.LIZIZ;
        if (c13zv == null || (metaInfoFrom = c13zv.LJJIJLIJ) == null) {
            IVideoBusiness iVideoBusiness = this.LIZ;
            if (iVideoBusiness == null) {
                metaInfoFrom = MetaInfo.from(null);
                Intrinsics.checkNotNullExpressionValue(metaInfoFrom, "from(...)");
            } else if (TextUtils.isEmpty(iVideoBusiness.getPlayVideo().getMeta())) {
                metaInfoFrom = MetaInfo.from(null);
                Intrinsics.checkNotNullExpressionValue(metaInfoFrom, "from(...)");
            } else {
                metaInfoFrom = MetaInfo.from(iVideoBusiness.getPlayVideo().getMeta());
                Intrinsics.checkNotNullExpressionValue(metaInfoFrom, "from(...)");
            }
            C13ZV c13zv2 = this.LIZIZ;
            if (c13zv2 != null) {
                c13zv2.LJJIJLIJ = metaInfoFrom;
            }
        }
        return metaInfoFrom;
    }

    public final String LJFF() {
        InterfaceC20078013aR playVideo;
        MetaInfo metaInfoFrom;
        IVideoBusiness iVideoBusiness = this.LIZ;
        InterfaceC20078013aR playVideo2 = null;
        if (iVideoBusiness == null || (playVideo = iVideoBusiness.getPlayVideo()) == null) {
            return null;
        }
        IVideoBusiness iVideoBusiness2 = this.LIZ;
        if (iVideoBusiness2 != null) {
            playVideo2 = iVideoBusiness2.getPlayVideo();
        }
        Intrinsics.checkNotNull(playVideo2);
        String videoId = playVideo2.getVideoId();
        if (videoId == null) {
            C13ZV c13zv = this.LIZIZ;
            if (c13zv == null || (metaInfoFrom = c13zv.LJJIJLIJ) == null) {
                metaInfoFrom = MetaInfo.from(playVideo.getMeta());
                C13ZV c13zv2 = this.LIZIZ;
                if (c13zv2 != null) {
                    c13zv2.LJJIJLIJ = metaInfoFrom;
                }
            }
            Intrinsics.checkNotNull(metaInfoFrom);
            VidToken vidToken = metaInfoFrom.getVidToken();
            if (vidToken != null && vidToken.isValid()) {
                VidToken vidToken2 = metaInfoFrom.getVidToken();
                Intrinsics.checkNotNull(vidToken2);
                return vidToken2.getVid();
            }
            return videoId;
        }
        return videoId;
    }

    public final SimVideoUrlModel LIZJ() {
        List<String> urlList;
        InterfaceC20078013aR playVideo;
        String ratio;
        InterfaceC20078013aR playVideo2;
        LIZ();
        SimVideoUrlModel simVideoUrlModel = this.LJIIIIZZ;
        String ratio2 = null;
        if (simVideoUrlModel != null) {
            Intrinsics.checkNotNull(simVideoUrlModel);
            simVideoUrlModel.setCodecType(1);
            SimVideoUrlModel simVideoUrlModel2 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(simVideoUrlModel2);
            IVideoBusiness iVideoBusiness = this.LIZ;
            if (iVideoBusiness != null && (playVideo2 = iVideoBusiness.getPlayVideo()) != null) {
                ratio = playVideo2.getRatio();
            } else {
                ratio = null;
            }
            simVideoUrlModel2.setRatio(ratio);
        }
        SimVideoUrlModel simVideoUrlModel3 = this.LJI;
        if (simVideoUrlModel3 != null) {
            Intrinsics.checkNotNull(simVideoUrlModel3);
            simVideoUrlModel3.setCodecType(0);
            SimVideoUrlModel simVideoUrlModel4 = this.LJI;
            Intrinsics.checkNotNull(simVideoUrlModel4);
            IVideoBusiness iVideoBusiness2 = this.LIZ;
            if (iVideoBusiness2 != null && (playVideo = iVideoBusiness2.getPlayVideo()) != null) {
                ratio2 = playVideo.getRatio();
            }
            simVideoUrlModel4.setRatio(ratio2);
        }
        SimVideoUrlModel simVideoUrlModel5 = this.LJIIIIZZ;
        if (simVideoUrlModel5 != null && (urlList = simVideoUrlModel5.getUrlList()) != null && !urlList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (String str : urlList) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
            simVideoUrlModel5.setUrlList(arrayList);
            if (!urlList.isEmpty() && !TextUtils.isEmpty(simVideoUrlModel5.getUri())) {
                return this.LJIIIIZZ;
            }
        }
        return this.LJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        String meta;
        String format;
        InterfaceC20078013aR playVideo;
        InterfaceC20078013aR playVideo2;
        InterfaceC20078013aR playVideo3;
        String meta2;
        String format2;
        InterfaceC20078013aR playVideo4;
        InterfaceC20078013aR playVideo5;
        InterfaceC20078013aR playVideo6;
        SimVideoUrlModel simVideoUrlModel = this.LJIIIIZZ;
        if (simVideoUrlModel != null) {
            Intrinsics.checkNotNull(simVideoUrlModel);
            if (!Intrinsics.areEqual(simVideoUrlModel.getBitRate(), this.LIZLLL)) {
                SimVideoUrlModel simVideoUrlModel2 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(simVideoUrlModel2);
                simVideoUrlModel2.setBitRate(this.LIZLLL);
                SimVideoUrlModel simVideoUrlModel3 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(simVideoUrlModel3);
                simVideoUrlModel3.setAudioBitRate(this.LJ);
                IVideoBusiness iVideoBusiness = this.LIZ;
                if (iVideoBusiness != null && (playVideo6 = iVideoBusiness.getPlayVideo()) != null) {
                    int duration = playVideo6.getDuration();
                    SimVideoUrlModel simVideoUrlModel4 = this.LJIIIIZZ;
                    Intrinsics.checkNotNull(simVideoUrlModel4);
                    simVideoUrlModel4.setDuration(duration);
                }
                SimVideoUrlModel simVideoUrlModel5 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(simVideoUrlModel5);
                simVideoUrlModel5.setCodecType(1);
                SimVideoUrlModel simVideoUrlModel6 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(simVideoUrlModel6);
                IVideoBusiness iVideoBusiness2 = this.LIZ;
                if (iVideoBusiness2 != null && (playVideo5 = iVideoBusiness2.getPlayVideo()) != null) {
                    meta2 = playVideo5.getMeta();
                } else {
                    meta2 = null;
                }
                simVideoUrlModel6.setMeta(meta2);
                SimVideoUrlModel simVideoUrlModel7 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(simVideoUrlModel7);
                IVideoBusiness iVideoBusiness3 = this.LIZ;
                if (iVideoBusiness3 != null && (playVideo4 = iVideoBusiness3.getPlayVideo()) != null) {
                    format2 = playVideo4.getFormat();
                } else {
                    format2 = null;
                }
                simVideoUrlModel7.setBitrateFormat(format2);
                SimVideoUrlModel simVideoUrlModel8 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(simVideoUrlModel8);
                simVideoUrlModel8.setDashVideoModelStr(null);
                SimVideoUrlModel simVideoUrlModel9 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(simVideoUrlModel9);
                simVideoUrlModel9.setDashVideoInfo(this.LIZJ);
            }
        }
        SimVideoUrlModel simVideoUrlModel10 = this.LJI;
        if (simVideoUrlModel10 != null) {
            Intrinsics.checkNotNull(simVideoUrlModel10);
            if (!Intrinsics.areEqual(simVideoUrlModel10.getBitRate(), this.LIZLLL)) {
                SimVideoUrlModel simVideoUrlModel11 = this.LJI;
                Intrinsics.checkNotNull(simVideoUrlModel11);
                simVideoUrlModel11.setBitRate(this.LIZLLL);
                SimVideoUrlModel simVideoUrlModel12 = this.LJI;
                Intrinsics.checkNotNull(simVideoUrlModel12);
                simVideoUrlModel12.setAudioBitRate(this.LJ);
                IVideoBusiness iVideoBusiness4 = this.LIZ;
                if (iVideoBusiness4 != null && (playVideo3 = iVideoBusiness4.getPlayVideo()) != null) {
                    int duration2 = playVideo3.getDuration();
                    SimVideoUrlModel simVideoUrlModel13 = this.LJI;
                    Intrinsics.checkNotNull(simVideoUrlModel13);
                    simVideoUrlModel13.setDuration(duration2);
                }
                SimVideoUrlModel simVideoUrlModel14 = this.LJI;
                Intrinsics.checkNotNull(simVideoUrlModel14);
                simVideoUrlModel14.setCodecType(0);
                SimVideoUrlModel simVideoUrlModel15 = this.LJI;
                Intrinsics.checkNotNull(simVideoUrlModel15);
                IVideoBusiness iVideoBusiness5 = this.LIZ;
                if (iVideoBusiness5 != null && (playVideo2 = iVideoBusiness5.getPlayVideo()) != null) {
                    meta = playVideo2.getMeta();
                } else {
                    meta = null;
                }
                simVideoUrlModel15.setMeta(meta);
                SimVideoUrlModel simVideoUrlModel16 = this.LJI;
                Intrinsics.checkNotNull(simVideoUrlModel16);
                IVideoBusiness iVideoBusiness6 = this.LIZ;
                if (iVideoBusiness6 != null && (playVideo = iVideoBusiness6.getPlayVideo()) != null) {
                    format = playVideo.getFormat();
                } else {
                    format = null;
                }
                simVideoUrlModel16.setBitrateFormat(format);
                SimVideoUrlModel simVideoUrlModel17 = this.LJI;
                Intrinsics.checkNotNull(simVideoUrlModel17);
                simVideoUrlModel17.setDashVideoModelStr(null);
                SimVideoUrlModel simVideoUrlModel18 = this.LJI;
                Intrinsics.checkNotNull(simVideoUrlModel18);
                simVideoUrlModel18.setDashVideoInfo(this.LIZJ);
            }
        }
    }

    public final void LJI(String aid) {
        InterfaceC20078013aR playVideo;
        String ratio;
        InterfaceC20078013aR playVideo2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        SimVideoUrlModel simVideoUrlModel = this.LJIIIIZZ;
        String ratio2 = null;
        if (simVideoUrlModel != null) {
            Intrinsics.checkNotNull(simVideoUrlModel);
            IVideoBusiness iVideoBusiness = this.LIZ;
            if (iVideoBusiness != null && (playVideo2 = iVideoBusiness.getPlayVideo()) != null) {
                ratio = playVideo2.getRatio();
            } else {
                ratio = null;
            }
            simVideoUrlModel.setRatio(ratio);
            SimVideoUrlModel simVideoUrlModel2 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(simVideoUrlModel2);
            simVideoUrlModel2.setSourceId(aid);
            SimVideoUrlModel simVideoUrlModel3 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(simVideoUrlModel3);
            simVideoUrlModel3.setCodecType(1);
        }
        SimVideoUrlModel simVideoUrlModel4 = this.LJI;
        if (simVideoUrlModel4 != null) {
            Intrinsics.checkNotNull(simVideoUrlModel4);
            IVideoBusiness iVideoBusiness2 = this.LIZ;
            if (iVideoBusiness2 != null && (playVideo = iVideoBusiness2.getPlayVideo()) != null) {
                ratio2 = playVideo.getRatio();
            }
            simVideoUrlModel4.setRatio(ratio2);
            SimVideoUrlModel simVideoUrlModel5 = this.LJI;
            Intrinsics.checkNotNull(simVideoUrlModel5);
            simVideoUrlModel5.setSourceId(aid);
            SimVideoUrlModel simVideoUrlModel6 = this.LJI;
            Intrinsics.checkNotNull(simVideoUrlModel6);
            simVideoUrlModel6.setCodecType(0);
        }
    }

    public C13ZS(IVideoBusiness iVideoBusiness, C13ZV c13zv) {
        this.LIZ = iVideoBusiness;
        this.LIZIZ = c13zv;
    }
}
