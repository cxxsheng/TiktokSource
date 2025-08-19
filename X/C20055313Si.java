package X;

import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimPlayTokenAuth;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.ugc.aweme.BitrateAudioStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13Si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20055313Si {
    public static SimDashVideoInfo LIZ(DashVideoInfo dashVideoInfo) {
        if (dashVideoInfo != null && dashVideoInfo.isValid()) {
            ArrayList arrayList = new ArrayList();
            if (dashVideoInfo.getVideoBitrates() != null) {
                Iterator it = new ArrayList(dashVideoInfo.getVideoBitrates()).iterator();
                while (it.hasNext()) {
                    arrayList.add(C20055213Sh.LJFF((BitRate) it.next()));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            List<BitrateAudioStruct> audioBitrates = dashVideoInfo.getAudioBitrates();
            if (audioBitrates != null) {
                Iterator it2 = new ArrayList(audioBitrates).iterator();
                while (it2.hasNext()) {
                    arrayList2.add(C20055213Sh.LJ((BitrateAudioStruct) it2.next()));
                }
            }
            return new SimDashVideoInfo(dashVideoInfo.getVideoModelStrDirectly(), dashVideoInfo.getVideoId(), arrayList, arrayList2, dashVideoInfo.getMeta(), dashVideoInfo.getDuration(), dashVideoInfo.getFormat());
        }
        return SimDashVideoInfo.invalidInfo();
    }

    public static Video LIZIZ(SimVideo simVideo) {
        C20055213Sh.LIZ();
        PlayTokenAuth playTokenAuth = null;
        if (simVideo == null) {
            return null;
        }
        Video video = (Video) C20055413Sj.LIZJ.get(simVideo);
        if (C20055413Sj.LIZ(video, simVideo) && video != null) {
            C20055213Sh.LIZ();
            if (simVideo.getProperPlayAddr() != null) {
                simVideo.getProperPlayAddr().getSourceId();
            }
        } else {
            video = (Video) simVideo.origin;
            video.cdnUrlExpired = simVideo.cdnUrlExpired;
            Integer num = simVideo.isBytevc1;
            video.isBytevc1 = num;
            video.isH265 = num;
            video.playAddrBytevc1 = C20055213Sh.LJIILIIL(simVideo.getPlayAddrBytevc1());
            video.isLongVideo = simVideo.isLongVideo;
            video.playAddrLowbr = C20055213Sh.LJIILIIL(simVideo.playAddrLowbr);
            ArrayList arrayList = new ArrayList();
            if (simVideo.getRawBitrate() != null) {
                Iterator it = new ArrayList(simVideo.getRawBitrate()).iterator();
                while (it.hasNext()) {
                    arrayList.add(C20055213Sh.LIZJ((SimBitRate) it.next()));
                }
            }
            video.setBitRate(arrayList);
            ArrayList arrayList2 = new ArrayList();
            List<SimAudioBitrate> audioBitRate = simVideo.getAudioBitRate();
            if (audioBitRate != null) {
                Iterator it2 = new ArrayList(audioBitRate).iterator();
                while (it2.hasNext()) {
                    arrayList2.add(C20055213Sh.LIZIZ((SimAudioBitrate) it2.next()));
                }
            }
            video.bitRateAudio = arrayList2;
            SimPlayTokenAuth drmTokenAuth = simVideo.getDrmTokenAuth();
            if (drmTokenAuth != null) {
                playTokenAuth = (PlayTokenAuth) drmTokenAuth.origin;
                playTokenAuth.setAuth(drmTokenAuth.getAuth());
                playTokenAuth.setVersion(drmTokenAuth.getVersion());
                playTokenAuth.setHostIndex(drmTokenAuth.getHostIndex());
                playTokenAuth.setHosts(drmTokenAuth.getHosts());
                playTokenAuth.setVid(drmTokenAuth.getVid());
                playTokenAuth.setToken(drmTokenAuth.getToken());
            }
            video.setDrmTokenAuth(playTokenAuth);
            video.setDuration(simVideo.getDuration());
            video.setEnableIntertrustDrm(simVideo.enableIntertrustDrm());
            video.setHeight(simVideo.getHeight());
            video.setNeedSetCookie(simVideo.isNeedSetCookie());
            video.setPlayAddr(C20055213Sh.LJIILJJIL(simVideo.getPlayAddr()));
            video.setPlayAddrH265(C20055213Sh.LJIILJJIL(simVideo.getPlayAddrBytevc1()));
            video.setRatio(simVideo.getRatio());
            video.setMeta(simVideo.getMeta());
            video.format = simVideo.getBitrateFormat();
            video.setVideoThumbs(simVideo.getVideoThumbs());
            video.setVideoLength(simVideo.getVideoLength());
            video.setVideoModelStr(simVideo.getVideoModelStrDirectly());
            video.setWidth(simVideo.getWidth());
            if (video.getPlayAddr() != null) {
                video.getPlayAddr().getOriginUri();
            }
            video.setDashVideoInfo(C20055213Sh.LIZLLL(simVideo.getDashVideoInfo(), arrayList, arrayList2));
            if (PlayerSettingCenter.isEnableModelConvertCache().booleanValue()) {
                C20055413Sj.LIZJ.put(simVideo, video);
                C20055413Sj.LIZ.put(video, simVideo);
            }
            C20055213Sh.LIZ();
            if (simVideo.getProperPlayAddr() != null) {
                simVideo.getProperPlayAddr().getSourceId();
                return video;
            }
        }
        return video;
    }
}
