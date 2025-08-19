package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.music.model.ClimaxClip;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVClimaxClip;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1DWN, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWN {
    @JvmStatic
    public static MusicModel LIZ(AVMusic aVMusic) {
        MusicModel.CollectionType collectionType;
        String str;
        String str2;
        MusicModel musicModel = new MusicModel();
        if (aVMusic != null) {
            musicModel.setMusicId(aVMusic.getMusicId());
            musicModel.setId(aVMusic.getId());
            musicModel.setAlbum(aVMusic.getAlbum());
            musicModel.setName(aVMusic.getMusicName());
            musicModel.setLocalAlbumID(aVMusic.getLocalAlbumID());
            String str3 = "";
            if (aVMusic.getCoverMedium() != null && !CollectionUtils.isEmpty(aVMusic.getCoverMedium().getUrlList())) {
                List<String> urlList = aVMusic.getCoverMedium().getUrlList();
                if (urlList == null || (str2 = urlList.get(0)) == null) {
                    str2 = "";
                }
                musicModel.setPicPremium(str2);
            }
            if (aVMusic.getCoverThumb() != null && !CollectionUtils.isEmpty(aVMusic.getCoverThumb().getUrlList())) {
                List<String> urlList2 = aVMusic.getCoverThumb().getUrlList();
                if (urlList2 != null && (str = urlList2.get(0)) != null) {
                    str3 = str;
                }
                musicModel.setPicSmall(str3);
            }
            musicModel.setLocalPath(aVMusic.getPath());
            musicModel.setSinger(aVMusic.getSinger());
            MusicModel.MusicType musicType = MusicModel.MusicType.ONLINE;
            musicModel.setMusicType(musicType);
            int musicType2 = aVMusic.getMusicType();
            MusicModel.MusicType musicType3 = MusicModel.MusicType.BAIDU;
            if (musicType2 == musicType3.ordinal()) {
                musicModel.setMusicType(musicType3);
            }
            int musicType4 = aVMusic.getMusicType();
            MusicModel.MusicType musicType5 = MusicModel.MusicType.LOCAL;
            if (musicType4 == musicType5.ordinal()) {
                musicModel.setMusicType(musicType5);
            }
            if (aVMusic.getMusicType() == musicType.ordinal()) {
                musicModel.setMusicType(musicType);
            }
            musicModel.setUrl(aVMusic.getPlayUrl());
            musicModel.setDuration(aVMusic.duration);
            musicModel.setShootDuration(Integer.valueOf(aVMusic.shootDuration));
            musicModel.setAuditionDuration(Integer.valueOf(aVMusic.auditionDuration));
            musicModel.setVideoDuration(aVMusic.videoDuration);
            musicModel.setOfflineDesc(aVMusic.getOfflineDesc());
            musicModel.setMusicStatus(aVMusic.getMusicStatus());
            musicModel.setStrongBeatUrl(aVMusic.getStrongBeatUrl());
            musicModel.setLrcUrl(aVMusic.getLrcUrl());
            musicModel.setLrcType(aVMusic.getLrcType());
            musicModel.setPreviewStartTime(aVMusic.getPreviewStartTime());
            musicModel.setExtra(aVMusic.extra);
            if (aVMusic.isCollected()) {
                collectionType = MusicModel.CollectionType.COLLECTED;
            } else {
                collectionType = MusicModel.CollectionType.NOT_COLLECTED;
            }
            musicModel.setCollectionType(collectionType);
            musicModel.setNeedSetCookie(aVMusic.isNeedSetCookie());
            musicModel.setForceUseDownloader(aVMusic.isForceUseDownloader());
            if (aVMusic.getClimaxClip() != null) {
                ClimaxClip climaxClip = new ClimaxClip();
                climaxClip.setStartPoint(aVMusic.getClimaxClip().getStartPoint());
                musicModel.setClimaxClip(climaxClip);
            }
            musicModel.setMvThemeMusic(aVMusic.isMvThemeMusic());
            musicModel.setKtvMusic(aVMusic.getKtvMusic());
            musicModel.setChorus(aVMusic.getChorus());
        }
        return musicModel;
    }

    @JvmStatic
    public static AVMusic LIZIZ(MusicModel musicModel) {
        String imprId;
        boolean z;
        String extra = null;
        if (musicModel == null) {
            return null;
        }
        AVMusic aVMusic = new AVMusic();
        Music musicConvertToMusic = musicModel.convertToMusic();
        aVMusic.id = musicConvertToMusic.getId();
        aVMusic.setCommerceMusic(musicConvertToMusic.isCommercialMusic());
        aVMusic.setOriginalSound(musicConvertToMusic.isOriginalSound());
        aVMusic.mid = musicConvertToMusic.getMid();
        aVMusic.musicName = musicConvertToMusic.getMusicName();
        aVMusic.album = musicConvertToMusic.getAlbum();
        aVMusic.localAlbumID = musicModel.getLocalAlbumID();
        aVMusic.path = musicModel.getLocalPath();
        aVMusic.audioTrack = musicConvertToMusic.getAudioTrack();
        aVMusic.authorName = musicConvertToMusic.getAuthorName();
        aVMusic.playUrl = musicConvertToMusic.getPlayUrl();
        aVMusic.coverThumb = musicConvertToMusic.getCoverThumb();
        aVMusic.coverMedium = musicConvertToMusic.getCoverMedium();
        aVMusic.coverHd = musicConvertToMusic.getConverHd();
        aVMusic.coverLarge = musicConvertToMusic.getCoverLarge();
        aVMusic.duration = musicConvertToMusic.getDuration() * 1000;
        aVMusic.shootDuration = musicConvertToMusic.getShootDuration() * 1000;
        aVMusic.videoDuration = musicConvertToMusic.getVideoDuration() * 1000;
        aVMusic.auditionDuration = musicConvertToMusic.getAuditionDuration() * 1000;
        MusicModel.MusicType musicType = musicModel.getMusicType();
        if (musicType == null) {
            musicType = MusicModel.MusicType.ONLINE;
        }
        aVMusic.musicType = musicType.ordinal();
        aVMusic.offlineDesc = musicModel.getOfflineDesc();
        aVMusic.musicStatus = musicConvertToMusic.getMusicStatus();
        aVMusic.bindChallengeId = musicModel.getBindChallengeId();
        if (musicConvertToMusic.getChallenge() != null) {
            aVMusic.challenge = C1346840l2l.a.apply(musicConvertToMusic.getChallenge());
        }
        aVMusic.strongBeatUrl = musicConvertToMusic.getStrongBeatUrl();
        aVMusic.setLrcUrl(musicConvertToMusic.getLrcUrl());
        aVMusic.setLrcType(musicConvertToMusic.getLrcType());
        aVMusic.setPreviewStartTime(musicConvertToMusic.getPreviewStartTime());
        aVMusic.setPreventDownload(musicModel.isPreventDownload());
        if (musicModel.getMusicWaveBean() != null) {
            aVMusic.setMusicWaveData(musicModel.getMusicWaveBean().getMusicWavePointArray());
        }
        aVMusic.setMvThemeMusic(musicModel.isMvThemeMusic());
        LogPbBean logPbBean = new LogPbBean();
        com.ss.android.ugc.aweme.feed.model.LogPbBean logPb = musicModel.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        logPbBean.setImprId(imprId);
        aVMusic.setLogPb(logPbBean);
        aVMusic.setComeFromForMod(musicModel.getComeFromForMod());
        aVMusic.setCategoryID(musicModel.getCategoryID());
        aVMusic.setRedirect(musicModel.isRedirect());
        aVMusic.setSearchKeyWords(musicModel.getSearchKeyWords());
        aVMusic.setSongId(musicModel.getSongId());
        aVMusic.extra = musicModel.getExtra();
        aVMusic.setDmvAutoShow(musicModel.getDmvAutoShow());
        if (musicModel.getCollectionType() == MusicModel.CollectionType.COLLECTED) {
            z = true;
        } else {
            z = false;
        }
        aVMusic.setCollected(z);
        aVMusic.setPgc(musicModel.isPgc());
        if (TextUtils.isEmpty(aVMusic.extra)) {
            Music music = musicModel.getMusic();
            if (music != null) {
                extra = music.getExtra();
            }
            aVMusic.extra = extra;
        }
        aVMusic.setNeedSetCookie(musicModel.isNeedSetCookie());
        aVMusic.setForceUseDownloader(musicModel.isForceUseDownloader());
        if (musicModel.getClimaxClip() != null) {
            AVClimaxClip aVClimaxClip = new AVClimaxClip();
            aVClimaxClip.setStartPoint(musicModel.getClimaxClip().getStartPoint());
            aVMusic.setClimaxClip(aVClimaxClip);
        }
        aVMusic.matchedPGCSoundInfo = musicModel.getMatchedPGCSoundInfo();
        aVMusic.setKtvMusic(musicModel.getKtvMusic());
        aVMusic.setChorus(musicModel.getChorus());
        return aVMusic;
    }
}
