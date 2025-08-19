package X;

import android.text.TextUtils;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVClimaxClip;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;

/* renamed from: X.1DWQ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWQ implements Function<MusicModel, AVMusic> {
    @Override // com.google.common.base.Function
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final AVMusic apply(MusicModel musicModel) {
        AVMusic aVMusic = new AVMusic();
        Music musicConvertToMusic = musicModel.convertToMusic();
        aVMusic.setCommerceMusic(musicModel.isCommerceMusic());
        aVMusic.setOriginalSound(musicModel.isOriginalSound());
        aVMusic.id = musicConvertToMusic.getId();
        aVMusic.mid = musicConvertToMusic.getMid();
        aVMusic.musicName = musicConvertToMusic.getMusicName();
        aVMusic.album = musicConvertToMusic.getAlbum();
        aVMusic.maskCover = musicConvertToMusic.maskCover;
        aVMusic.path = musicModel.getLocalPath();
        if (TextUtils.isEmpty(musicModel.getLocalPath())) {
            if (musicModel.isPlayUrlValid()) {
                aVMusic.path = musicModel.getUrl().getUrlList().get(0);
            }
        } else {
            aVMusic.path = musicModel.getLocalPath();
        }
        aVMusic.audioTrack = musicConvertToMusic.getAudioTrack();
        aVMusic.authorName = musicConvertToMusic.getAuthorName();
        aVMusic.playUrl = musicConvertToMusic.getPlayUrl();
        aVMusic.coverThumb = musicConvertToMusic.getCoverThumb();
        aVMusic.coverMedium = musicConvertToMusic.getCoverMedium();
        aVMusic.coverHd = musicConvertToMusic.getConverHd();
        aVMusic.coverLarge = musicConvertToMusic.getCoverLarge();
        aVMusic.duration = musicConvertToMusic.getDuration() * 1000;
        aVMusic.shootDuration = musicConvertToMusic.getShootDuration() * 1000;
        aVMusic.auditionDuration = musicConvertToMusic.getAuditionDuration() * 1000;
        aVMusic.musicType = musicModel.getMusicType().ordinal();
        aVMusic.offlineDesc = musicModel.getOfflineDesc();
        aVMusic.musicStatus = musicConvertToMusic.getMusicStatus();
        aVMusic.setPgc(musicConvertToMusic.isPgc());
        aVMusic.bindChallengeId = musicModel.getBindChallengeId();
        if (musicConvertToMusic.getChallenge() != null) {
            aVMusic.challenge = new C1346830l2k().apply(musicConvertToMusic.getChallenge());
        }
        aVMusic.strongBeatUrl = musicConvertToMusic.getStrongBeatUrl();
        aVMusic.setLrcUrl(musicConvertToMusic.getLrcUrl());
        aVMusic.setLrcType(musicConvertToMusic.getLrcType());
        aVMusic.setPreviewStartTime(musicConvertToMusic.getPreviewStartTime());
        aVMusic.setPreventDownload(musicModel.isPreventDownload());
        if (musicModel.getMusicWaveBean() != null) {
            aVMusic.setMusicWaveData(musicModel.getMusicWaveBean().getMusicWavePointArray());
        }
        aVMusic.setNeedSetCookie(musicModel.isNeedSetCookie());
        if (musicModel.getClimaxClip() != null) {
            AVClimaxClip aVClimaxClip = new AVClimaxClip();
            aVClimaxClip.setStartPoint(musicModel.getClimaxClip().getStartPoint());
            aVMusic.setClimaxClip(aVClimaxClip);
        }
        aVMusic.setCollected(musicConvertToMusic.isCollected());
        aVMusic.videoDuration = musicModel.getVideoDuration();
        aVMusic.extra = musicModel.getExtra();
        return aVMusic;
    }
}
