package X;

import android.text.TextUtils;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVClimaxClip;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;

/* renamed from: X.1DWM, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWM implements Function<MusicModel, AVMusic> {
    public static final /* synthetic */ int a = 0;

    @Override // com.google.common.base.Function
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final AVMusic apply(MusicModel musicModel) {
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
        aVMusic.setChorus(musicModel.getChorus());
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
        aVMusic.maskCover = musicConvertToMusic.maskCover;
        if (musicConvertToMusic.getChallenge() != null) {
            aVMusic.challenge = new C1346820l2j().apply(musicConvertToMusic.getChallenge());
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
        return aVMusic;
    }
}
