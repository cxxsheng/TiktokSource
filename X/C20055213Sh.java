package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimPlayTokenAuth;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.BitrateAudioStruct;
import com.ss.ugc.aweme.BitrateMetaStruct;
import com.ss.ugc.aweme.BitrateUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13Sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20055213Sh {
    public static void LIZ() {
        SystemClock.elapsedRealtimeNanos();
    }

    public static SimPlayTokenAuth LJII(PlayTokenAuth playTokenAuth) {
        if (playTokenAuth == null) {
            return null;
        }
        SimPlayTokenAuth simPlayTokenAuth = new SimPlayTokenAuth();
        simPlayTokenAuth.origin = playTokenAuth;
        simPlayTokenAuth.setAuth(playTokenAuth.getAuth());
        simPlayTokenAuth.setVersion(playTokenAuth.getVersion());
        simPlayTokenAuth.setHostIndex(playTokenAuth.getHostIndex());
        simPlayTokenAuth.setHosts(playTokenAuth.getHosts());
        simPlayTokenAuth.setVid(playTokenAuth.getVid());
        simPlayTokenAuth.setToken(playTokenAuth.getToken());
        return simPlayTokenAuth;
    }

    public static BitrateAudioStruct LIZIZ(SimAudioBitrate simAudioBitrate) {
        BitrateMetaStruct bitrateMetaStruct = null;
        BitrateUrlStruct bitrateUrlStruct = null;
        if (simAudioBitrate == null) {
            return null;
        }
        BitrateAudioStruct bitrateAudioStruct = new BitrateAudioStruct();
        C13RI audioMeta = simAudioBitrate.getAudioMeta();
        if (audioMeta != null) {
            BitrateMetaStruct bitrateMetaStruct2 = new BitrateMetaStruct();
            C13RK c13rk = audioMeta.LIZ;
            if (c13rk != null) {
                bitrateUrlStruct = new BitrateUrlStruct();
                bitrateUrlStruct.mainUrl = c13rk.LIZ;
                bitrateUrlStruct.backupUrl = c13rk.LIZIZ;
                bitrateUrlStruct.fallbackUrl = c13rk.LIZJ;
            }
            bitrateMetaStruct2.urlList = bitrateUrlStruct;
            bitrateMetaStruct2.encodedType = audioMeta.LIZIZ;
            bitrateMetaStruct2.mediaType = audioMeta.LIZJ;
            bitrateMetaStruct2.logoType = audioMeta.LIZLLL;
            bitrateMetaStruct2.definition = audioMeta.LJ;
            bitrateMetaStruct2.quality = audioMeta.LJFF;
            bitrateMetaStruct2.qualityDesc = audioMeta.LJI;
            bitrateMetaStruct2.format = audioMeta.LJII;
            bitrateMetaStruct2.width = audioMeta.LJIIIIZZ;
            bitrateMetaStruct2.height = audioMeta.LJIIIZ;
            bitrateMetaStruct2.bitrate = audioMeta.LJIIJ;
            bitrateMetaStruct2.codecType = audioMeta.LJIIJJI;
            bitrateMetaStruct2.size = audioMeta.LJIIL;
            bitrateMetaStruct2.fps = audioMeta.LJIILIIL;
            bitrateMetaStruct2.fileId = audioMeta.LJIILJJIL;
            bitrateMetaStruct2.fileHash = audioMeta.LJIILL;
            bitrateMetaStruct2.subInfo = audioMeta.LJIILLIIL;
            bitrateMetaStruct = bitrateMetaStruct2;
        }
        bitrateAudioStruct.audioMeta = bitrateMetaStruct;
        bitrateAudioStruct.audioExtra = simAudioBitrate.getAudioExtra();
        bitrateAudioStruct.audioQuality = simAudioBitrate.getQualityType();
        return bitrateAudioStruct;
    }

    public static SimAudioBitrate LJ(BitrateAudioStruct bitrateAudioStruct) {
        C13RI c13ri = null;
        C13RK c13rk = null;
        if (bitrateAudioStruct == null) {
            return null;
        }
        SimAudioBitrate simAudioBitrate = new SimAudioBitrate();
        BitrateMetaStruct bitrateMetaStruct = bitrateAudioStruct.audioMeta;
        if (bitrateMetaStruct != null) {
            C13RI c13ri2 = new C13RI();
            BitrateUrlStruct bitrateUrlStruct = bitrateMetaStruct.urlList;
            if (bitrateUrlStruct != null) {
                c13rk = new C13RK();
                c13rk.LIZ = bitrateUrlStruct.mainUrl;
                c13rk.LIZIZ = bitrateUrlStruct.backupUrl;
                c13rk.LIZJ = bitrateUrlStruct.fallbackUrl;
            }
            c13ri2.LIZ = c13rk;
            c13ri2.LIZIZ = bitrateMetaStruct.encodedType;
            c13ri2.LIZJ = bitrateMetaStruct.mediaType;
            c13ri2.LIZLLL = bitrateMetaStruct.logoType;
            c13ri2.LJ = bitrateMetaStruct.definition;
            c13ri2.LJFF = bitrateMetaStruct.quality;
            c13ri2.LJI = bitrateMetaStruct.qualityDesc;
            c13ri2.LJII = bitrateMetaStruct.format;
            c13ri2.LJIIIIZZ = bitrateMetaStruct.width;
            c13ri2.LJIIIZ = bitrateMetaStruct.height;
            c13ri2.LJIIJ = bitrateMetaStruct.bitrate;
            c13ri2.LJIIJJI = bitrateMetaStruct.codecType;
            c13ri2.LJIIL = bitrateMetaStruct.size;
            c13ri2.LJIILIIL = bitrateMetaStruct.fps;
            c13ri2.LJIILJJIL = bitrateMetaStruct.fileId;
            c13ri2.LJIILL = bitrateMetaStruct.fileHash;
            c13ri2.LJIILLIIL = bitrateMetaStruct.subInfo;
            c13ri = c13ri2;
        }
        simAudioBitrate.setAudioMeta(c13ri);
        simAudioBitrate.setAudioExtra(bitrateAudioStruct.audioExtra);
        simAudioBitrate.setQualityType((int) bitrateAudioStruct.audioQuality);
        return simAudioBitrate;
    }

    public static SimUrlModel LJIIIIZZ(UrlModel urlModel) {
        String uri;
        if (urlModel == null) {
            return null;
        }
        SimUrlModel simUrlModel = new SimUrlModel();
        simUrlModel.origin = urlModel;
        simUrlModel.setFileHash(urlModel.getFileHash());
        simUrlModel.setHeight(urlModel.getHeight().intValue());
        simUrlModel.setWidth(urlModel.getWidth().intValue());
        simUrlModel.setSize(urlModel.getSize());
        if (urlModel instanceof VideoUrlModel) {
            uri = ((VideoUrlModel) urlModel).getOriginUri();
        } else {
            uri = urlModel.getUri();
        }
        simUrlModel.setUri(uri);
        simUrlModel.setUrlKey(urlModel.getUrlKey());
        simUrlModel.setUrlList(urlModel.getUrlList());
        simUrlModel.setaK(urlModel.getaK());
        simUrlModel.setFileCheckSum(urlModel.getFileCheckSum());
        return simUrlModel;
    }

    public static UrlModel LJIILIIL(SimUrlModel simUrlModel) {
        String uri;
        if (simUrlModel == null) {
            return null;
        }
        UrlModel urlModel = (UrlModel) simUrlModel.origin;
        if (urlModel == null) {
            urlModel = new UrlModel();
        }
        urlModel.setFileHash(simUrlModel.getFileHash());
        urlModel.setHeight(Integer.valueOf(simUrlModel.getHeight()));
        urlModel.setWidth(Integer.valueOf(simUrlModel.getWidth()));
        urlModel.setSize(simUrlModel.getSize());
        if (simUrlModel instanceof SimVideoUrlModel) {
            uri = ((SimVideoUrlModel) simUrlModel).getOriginUri();
        } else {
            uri = simUrlModel.getUri();
        }
        urlModel.setUri(uri);
        urlModel.setUrlKey(simUrlModel.getUrlKey());
        urlModel.setUrlList(simUrlModel.getUrlList());
        urlModel.setaK(simUrlModel.getaK());
        urlModel.setFileCheckSum(simUrlModel.getFileCheckSum());
        return urlModel;
    }

    public static BitRate LIZJ(SimBitRate simBitRate) {
        if (simBitRate == null) {
            return null;
        }
        BitRate bitRate = (BitRate) simBitRate.origin;
        if (bitRate == null) {
            bitRate = new BitRate();
        }
        bitRate.isBytevc1 = Integer.valueOf(simBitRate.isBytevc1());
        bitRate.playAddr265 = LJIILIIL(simBitRate.playAddrBytevc1);
        bitRate.playAddrBytevc1 = LJIILIIL(simBitRate.playAddrBytevc1);
        bitRate.setPlayAddr(LJIILIIL(simBitRate.getPlayAddr()));
        bitRate.setBitRate(simBitRate.getBitRate());
        bitRate.format = simBitRate.getBitrateFormat();
        bitRate.setGearName(simBitRate.getGearName());
        bitRate.setH265(simBitRate.isBytevc1());
        bitRate.setQualityType(simBitRate.getQualityType());
        bitRate.fps = Long.valueOf(simBitRate.getFps());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simBitRate.getHdrBit());
        sb.append("");
        bitRate.hdrBit = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(simBitRate.getHdrType());
        sb2.append("");
        bitRate.hdrType = StringBuilderCache.release(sb2);
        bitRate.videoExtra = simBitRate.getVideoExtra();
        return bitRate;
    }

    public static SimBitRate LJFF(BitRate bitRate) {
        int i;
        if (bitRate == null) {
            return null;
        }
        SimBitRate simBitRate = new SimBitRate();
        simBitRate.origin = bitRate;
        simBitRate.playAddrBytevc1 = LJIIIIZZ(bitRate.playAddr265);
        simBitRate.playAddrBytevc1 = LJIIIIZZ(bitRate.playAddrBytevc1);
        simBitRate.setPlayAddr(LJIIIIZZ(bitRate.getPlayAddr()));
        simBitRate.setBitRate(bitRate.getBitRate());
        simBitRate.setBitrateFormat(bitRate.format);
        simBitRate.setGearName(bitRate.getGearName());
        simBitRate.setCodecType(bitRate.isBytevc1());
        simBitRate.setQualityType(bitRate.getQualityType());
        int i2 = 0;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.vid7.sim22", "tsim1bit2rat", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(bitRate.hdrBit)) {
            i = Integer.parseInt(bitRate.hdrBit);
        } else {
            i = 0;
        }
        simBitRate.setHdrBit(i);
        try {
            if (!TextUtils.isEmpty(bitRate.hdrType)) {
                i2 = Integer.parseInt(bitRate.hdrType);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.pla3.vid7.sim22", "tsim1bit2rat", "java/lang/Throwable", ProfileManager.VERSION);
        }
        simBitRate.setHdrType(i2);
        simBitRate.setVideoExtra(bitRate.videoExtra);
        Long l = bitRate.fps;
        if (l != null) {
            simBitRate.setFps(l.longValue());
        }
        return simBitRate;
    }

    public static SimVideo LJIIIZ(Video video) {
        boolean z;
        LIZ();
        if (video == null) {
            return null;
        }
        SimVideo simVideo = (SimVideo) C20055413Sj.LIZ.get(video);
        if (C20055413Sj.LIZ(video, simVideo) && simVideo != null) {
            LIZ();
            if (video.getProperPlayAddr() != null) {
                video.getProperPlayAddr().getSourceId();
            }
            return simVideo;
        }
        SimVideo simVideo2 = new SimVideo();
        simVideo2.origin = video;
        simVideo2.cdnUrlExpired = video.cdnUrlExpired;
        simVideo2.isBytevc1 = video.isBytevc1;
        simVideo2.isLongVideo = video.isLongVideo;
        simVideo2.playAddrLowbr = LJIIIIZZ(video.playAddrLowbr);
        ArrayList arrayList = new ArrayList();
        if (video.getRawBitRate() != null) {
            Iterator it = new ArrayList(video.getRawBitRate()).iterator();
            while (it.hasNext()) {
                arrayList.add(LJFF((BitRate) it.next()));
            }
        }
        simVideo2.setBitRate(arrayList);
        ArrayList arrayList2 = new ArrayList();
        List<BitrateAudioStruct> list = video.bitRateAudio;
        if (list != null) {
            Iterator it2 = new ArrayList(list).iterator();
            while (it2.hasNext()) {
                arrayList2.add(LJ((BitrateAudioStruct) it2.next()));
            }
        }
        simVideo2.setAudioBitRate(arrayList2);
        simVideo2.setDrmTokenAuth(LJII(video.getDrmTokenAuth()));
        simVideo2.setDuration(video.getDuration());
        simVideo2.setEnableIntertrustDrm(video.enableIntertrustDrm());
        simVideo2.setWidth(video.getWidth());
        simVideo2.setHeight(video.getHeight());
        simVideo2.setNeedSetCookie(video.isNeedSetCookie());
        SimVideoUrlModel simVideoUrlModelLJIIJJI = LJIIJJI(video.getPlayAddr());
        if (simVideoUrlModelLJIIJJI != null) {
            simVideoUrlModelLJIIJJI.setMeta(video.getMeta());
            if (simVideoUrlModelLJIIJJI.getSourceId() != null) {
                simVideo2.setSourceId(simVideoUrlModelLJIIJJI.getSourceId());
            }
            if (video.longVideoRealDuration > 0) {
                z = true;
            } else {
                z = false;
            }
            simVideoUrlModelLJIIJJI.setCopyRightLongVideo(z);
        }
        simVideo2.setPlayAddr(simVideoUrlModelLJIIJJI);
        if (simVideoUrlModelLJIIJJI != null && simVideoUrlModelLJIIJJI.getSourceId() != null) {
            simVideo2.setSourceId(simVideoUrlModelLJIIJJI.getSourceId());
        }
        SimVideoUrlModel simVideoUrlModelLJIIJJI2 = LJIIJJI(video.getPlayAddrH265());
        if (simVideoUrlModelLJIIJJI2 != null) {
            simVideoUrlModelLJIIJJI2.setMeta(video.getMeta());
            if (simVideoUrlModelLJIIJJI2.getSourceId() != null) {
                simVideo2.setSourceId(simVideoUrlModelLJIIJJI2.getSourceId());
            }
        }
        simVideo2.setPlayAddrBytevc1(simVideoUrlModelLJIIJJI2);
        SimVideoUrlModel simVideoUrlModelLJIIJJI3 = LJIIJJI(video.getH264PlayAddr());
        if (simVideoUrlModelLJIIJJI3 != null) {
            simVideoUrlModelLJIIJJI3.setMeta(video.getMeta());
            if (simVideoUrlModelLJIIJJI3.getSourceId() != null) {
                simVideo2.setSourceId(simVideoUrlModelLJIIJJI3.getSourceId());
            }
        }
        simVideo2.setPlayAddrH264(simVideoUrlModelLJIIJJI3);
        simVideo2.setRatio(video.getRatio());
        simVideo2.setMeta(video.getMeta());
        simVideo2.setBitrateFormat(video.format);
        simVideo2.setVideoThumbs(video.getVideoThumbs());
        simVideo2.setVideoLength(video.getVideoLength());
        simVideo2.setVideoModelStr(video.getVideoModelStrDirectly());
        simVideo2.setWidth(video.getWidth());
        if (simVideoUrlModelLJIIJJI != null) {
            simVideoUrlModelLJIIJJI.getOriginUri();
        }
        simVideo2.setDashVideoInfo(LJI(video.getDashVideoInfo(), arrayList, arrayList2));
        if (PlayerSettingCenter.isEnableModelConvertCache().booleanValue()) {
            C20055413Sj.LIZ.put(video, simVideo2);
            C20055413Sj.LIZJ.put(simVideo2, video);
        }
        LIZ();
        if (video.getProperPlayAddr() != null) {
            video.getProperPlayAddr().getSourceId();
        }
        return simVideo2;
    }

    public static SimVideoUrlModel LJIIJJI(VideoUrlModel videoUrlModel) {
        LIZ();
        if (videoUrlModel == null) {
            return null;
        }
        SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) C20055413Sj.LIZIZ.get(videoUrlModel);
        if (C20055413Sj.LIZIZ(videoUrlModel, simVideoUrlModel) && simVideoUrlModel != null) {
            LIZ();
            return simVideoUrlModel;
        }
        SimVideoUrlModel simVideoUrlModel2 = new SimVideoUrlModel();
        simVideoUrlModel2.origin = videoUrlModel;
        ArrayList arrayList = new ArrayList();
        if (videoUrlModel.getRawBitRate() != null) {
            Iterator it = new ArrayList(videoUrlModel.getRawBitRate()).iterator();
            while (it.hasNext()) {
                arrayList.add(LJFF((BitRate) it.next()));
            }
        }
        simVideoUrlModel2.setBitRate(arrayList);
        ArrayList arrayList2 = new ArrayList();
        List<BitrateAudioStruct> audioBitrate = videoUrlModel.getAudioBitrate();
        if (audioBitrate != null) {
            Iterator it2 = new ArrayList(audioBitrate).iterator();
            while (it2.hasNext()) {
                arrayList2.add(LJ((BitrateAudioStruct) it2.next()));
            }
        }
        simVideoUrlModel2.setAudioBitRate(arrayList2);
        simVideoUrlModel2.setMeta(videoUrlModel.getMeta());
        simVideoUrlModel2.setBitrateFormat(videoUrlModel.getBitrateFormat());
        simVideoUrlModel2.setCdnUrlExpired(videoUrlModel.getCdnUrlExpired());
        simVideoUrlModel2.setAspectRatio(videoUrlModel.getAspectRatio());
        simVideoUrlModel2.setDashVideoId(videoUrlModel.getDashVideoId());
        simVideoUrlModel2.setDashVideoModelStr(videoUrlModel.getDashVideoModelStrDirectly());
        simVideoUrlModel2.setDashVideoId(videoUrlModel.getDashVideoId());
        simVideoUrlModel2.setFileCheckSum(videoUrlModel.getFileCheckSum());
        simVideoUrlModel2.setCodecType(videoUrlModel.getCodecType());
        simVideoUrlModel2.setHitBitrate(videoUrlModel.getHitBitrate());
        simVideoUrlModel2.setHitDashVideoBitrate(LJFF(videoUrlModel.getHitDashVideoBitrate()));
        simVideoUrlModel2.setHitDashAudioBitrate(LJ(videoUrlModel.getHitDashAudioBitrate()));
        simVideoUrlModel2.setRatio(videoUrlModel.getRatio());
        simVideoUrlModel2.setVr(videoUrlModel.isVr());
        simVideoUrlModel2.setSourceId(videoUrlModel.getSourceId());
        simVideoUrlModel2.setDuration(videoUrlModel.getDuration());
        simVideoUrlModel2.setFileHash(videoUrlModel.getFileHash());
        simVideoUrlModel2.setHeight(videoUrlModel.getHeight().intValue());
        simVideoUrlModel2.setWidth(videoUrlModel.getWidth().intValue());
        simVideoUrlModel2.setSize(videoUrlModel.getSize());
        simVideoUrlModel2.setUri(videoUrlModel.getOriginUri());
        simVideoUrlModel2.setUrlKey(videoUrlModel.getUrlKey());
        simVideoUrlModel2.setUrlList(videoUrlModel.getUrlList());
        simVideoUrlModel2.setaK(videoUrlModel.getaK());
        simVideoUrlModel2.setDashVideoInfo(LJI(videoUrlModel.getDashVideoInfo(), arrayList, arrayList2));
        if (PlayerSettingCenter.isEnableModelConvertCache().booleanValue()) {
            C20055413Sj.LIZIZ.put(videoUrlModel, simVideoUrlModel2);
            C20055413Sj.LIZLLL.put(simVideoUrlModel2, videoUrlModel);
        }
        LIZ();
        return simVideoUrlModel2;
    }

    public static VideoUrlModel LJIILJJIL(SimVideoUrlModel simVideoUrlModel) {
        LIZ();
        if (simVideoUrlModel == null) {
            return null;
        }
        VideoUrlModel videoUrlModel = (VideoUrlModel) C20055413Sj.LIZLLL.get(simVideoUrlModel);
        if (C20055413Sj.LIZIZ(videoUrlModel, simVideoUrlModel) && videoUrlModel != null) {
            LIZ();
            return videoUrlModel;
        }
        VideoUrlModel videoUrlModel2 = (VideoUrlModel) simVideoUrlModel.origin;
        if (videoUrlModel2 == null) {
            videoUrlModel2 = new VideoUrlModel();
        }
        ArrayList arrayList = new ArrayList();
        if (simVideoUrlModel.getRawBitRate() != null) {
            Iterator it = new ArrayList(simVideoUrlModel.getRawBitRate()).iterator();
            while (it.hasNext()) {
                arrayList.add(LIZJ((SimBitRate) it.next()));
            }
        }
        videoUrlModel2.setBitRate(arrayList);
        ArrayList arrayList2 = new ArrayList();
        List<SimAudioBitrate> audioBitrate = simVideoUrlModel.getAudioBitrate();
        if (audioBitrate != null) {
            Iterator it2 = new ArrayList(audioBitrate).iterator();
            while (it2.hasNext()) {
                arrayList2.add(LIZIZ((SimAudioBitrate) it2.next()));
            }
        }
        videoUrlModel2.setAudioBitrate(arrayList2);
        videoUrlModel2.setMeta(simVideoUrlModel.getMeta());
        videoUrlModel2.setBitrateFormat(simVideoUrlModel.getBitrateFormat());
        videoUrlModel2.setCdnUrlExpired(simVideoUrlModel.getCdnUrlExpired());
        videoUrlModel2.setAspectRatio(simVideoUrlModel.getAspectRatio());
        videoUrlModel2.setDashVideoId(simVideoUrlModel.getDashVideoId());
        videoUrlModel2.setDashVideoModelStr(simVideoUrlModel.getDashVideoModelStrDirectly());
        videoUrlModel2.setDashVideoId(simVideoUrlModel.getDashVideoId());
        videoUrlModel2.setFileCheckSum(simVideoUrlModel.getFileCheckSum());
        videoUrlModel2.setCodecType(simVideoUrlModel.getCodecType());
        videoUrlModel2.setHitBitrate(simVideoUrlModel.getHitBitrate());
        videoUrlModel2.setHitDashVideoBitrate(LIZJ(simVideoUrlModel.getHitDashVideoBitrate()));
        videoUrlModel2.setHitDashAudioBitrate(LIZIZ(simVideoUrlModel.getHitDashAudioBitrate()));
        videoUrlModel2.setRatio(simVideoUrlModel.getRatio());
        videoUrlModel2.setVr(simVideoUrlModel.isVr());
        videoUrlModel2.setSourceId(simVideoUrlModel.getSourceId());
        videoUrlModel2.setDuration(simVideoUrlModel.getDuration());
        videoUrlModel2.setAid(simVideoUrlModel.getAid());
        videoUrlModel2.setFileHash(simVideoUrlModel.getFileHash());
        videoUrlModel2.setHeight(Integer.valueOf(simVideoUrlModel.getHeight()));
        videoUrlModel2.setWidth(Integer.valueOf(simVideoUrlModel.getWidth()));
        videoUrlModel2.setSize(simVideoUrlModel.getSize());
        videoUrlModel2.setUri(simVideoUrlModel.getOriginUri());
        videoUrlModel2.setUrlKey(simVideoUrlModel.getUrlKey());
        videoUrlModel2.setUrlList(simVideoUrlModel.getUrlList());
        videoUrlModel2.setaK(simVideoUrlModel.getaK());
        videoUrlModel2.setDashVideoInfo(LIZLLL(simVideoUrlModel.getDashVideoInfo(), arrayList, arrayList2));
        if (PlayerSettingCenter.isEnableModelConvertCache().booleanValue()) {
            C20055413Sj.LIZLLL.put(simVideoUrlModel, videoUrlModel2);
            C20055413Sj.LIZIZ.put(videoUrlModel2, simVideoUrlModel);
        }
        LIZ();
        return videoUrlModel2;
    }

    public static SimVideo LJIIJ(String str, Video video) {
        if (video == null) {
            return null;
        }
        SimVideo simVideoLJIIIZ = LJIIIZ(video);
        simVideoLJIIIZ.setSourceId(str);
        return simVideoLJIIIZ;
    }

    public static SimVideoUrlModel LJIIL(String str, String str2) {
        SimVideoUrlModel simVideoUrlModel = new SimVideoUrlModel();
        simVideoUrlModel.setUrlKey(str2);
        simVideoUrlModel.setSourceId(str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        simVideoUrlModel.setUrlList(arrayList);
        if (str2 != null) {
            simVideoUrlModel.setHitBitrate(SessionManager.LJJIIZ.LJIILLIIL(str2));
        }
        return simVideoUrlModel;
    }

    public static DashVideoInfo LIZLLL(SimDashVideoInfo simDashVideoInfo, List<BitRate> list, List<BitrateAudioStruct> list2) {
        String videoModelStrDirectly;
        double duration;
        String meta;
        String format;
        List<BitrateAudioStruct> list3 = list2;
        List<BitRate> list4 = list;
        if (simDashVideoInfo != null && simDashVideoInfo.isValid()) {
            String videoId = "";
            if (TextUtils.isEmpty(simDashVideoInfo.getVideoModelStrDirectly())) {
                videoModelStrDirectly = "";
            } else {
                videoModelStrDirectly = simDashVideoInfo.getVideoModelStrDirectly();
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (simDashVideoInfo.hasDashBitrate()) {
                videoId = simDashVideoInfo.getVideoId();
                meta = simDashVideoInfo.getMeta();
                duration = simDashVideoInfo.getDuration();
                format = simDashVideoInfo.getFormat();
            } else {
                duration = 0.0d;
                list4 = arrayList;
                meta = "";
                format = "";
                list3 = arrayList2;
            }
            return new DashVideoInfo(videoModelStrDirectly, videoId, list4, list3, meta, duration, format);
        }
        return DashVideoInfo.invalidInfo();
    }

    public static SimDashVideoInfo LJI(DashVideoInfo dashVideoInfo, List<SimBitRate> list, List<SimAudioBitrate> list2) {
        String videoModelStrDirectly;
        double duration;
        String meta;
        String format;
        List<SimAudioBitrate> list3 = list2;
        List<SimBitRate> list4 = list;
        if (dashVideoInfo != null && dashVideoInfo.isValid()) {
            String videoId = "";
            if (TextUtils.isEmpty(dashVideoInfo.getVideoModelStrDirectly())) {
                videoModelStrDirectly = "";
            } else {
                videoModelStrDirectly = dashVideoInfo.getVideoModelStrDirectly();
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (dashVideoInfo.hasDashBitrate()) {
                videoId = dashVideoInfo.getVideoId();
                meta = dashVideoInfo.getMeta();
                duration = dashVideoInfo.getDuration();
                format = dashVideoInfo.getFormat();
            } else {
                duration = 0.0d;
                list4 = arrayList;
                meta = "";
                format = "";
                list3 = arrayList2;
            }
            return new SimDashVideoInfo(videoModelStrDirectly, videoId, list4, list3, meta, duration, format);
        }
        return SimDashVideoInfo.invalidInfo();
    }
}
