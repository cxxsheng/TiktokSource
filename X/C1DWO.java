package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.music.model.ClimaxClip;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.AVClimaxClip;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWO, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWO {
    public static AVMusic LIZ(MusicBuzModel musicBuzModel) {
        boolean z;
        String extra = null;
        if (musicBuzModel == null) {
            return null;
        }
        AVMusic aVMusic = new AVMusic();
        Music music = musicBuzModel.getMusic();
        aVMusic.id = music.getId();
        aVMusic.setCommerceMusic(music.isCommercialMusic());
        aVMusic.setOriginalSound(music.isOriginalSound());
        aVMusic.mid = music.getMid();
        aVMusic.musicName = music.getMusicName();
        aVMusic.album = music.getAlbum();
        aVMusic.localAlbumID = musicBuzModel.getLocalAlbumID();
        aVMusic.path = musicBuzModel.getLocalPath();
        aVMusic.audioTrack = music.getAudioTrack();
        aVMusic.authorName = music.getAuthorName();
        aVMusic.playUrl = music.getPlayUrl();
        aVMusic.coverThumb = music.getCoverThumb();
        aVMusic.coverMedium = music.getCoverMedium();
        aVMusic.coverHd = music.getConverHd();
        aVMusic.coverLarge = music.getCoverLarge();
        aVMusic.duration = musicBuzModel.getDuration();
        aVMusic.shootDuration = musicBuzModel.getPresenterDuration();
        aVMusic.videoDuration = music.getVideoDuration() * 1000;
        aVMusic.auditionDuration = music.getRealAuditionDuration() * 1000;
        MusicBuzModel.MusicType musicType = musicBuzModel.getMusicType();
        if (musicType == null) {
            musicType = MusicBuzModel.MusicType.ONLINE;
        }
        aVMusic.musicType = musicType.ordinal();
        aVMusic.offlineDesc = music.getOfflineDesc();
        aVMusic.musicStatus = music.getMusicStatus();
        aVMusic.bindChallengeId = music.getBindChallengeId();
        aVMusic.maskCover = music.maskCover;
        if (music.getChallenge() != null) {
            aVMusic.challenge = new C1346820l2j().apply(music.getChallenge());
        }
        aVMusic.strongBeatUrl = music.getStrongBeatUrl();
        aVMusic.setLrcUrl(music.getLrcUrl());
        aVMusic.setLrcType(music.getLrcType());
        aVMusic.setPreviewStartTime(music.getPreviewStartTime());
        aVMusic.setPreventDownload(music.isPreventDownload());
        if (musicBuzModel.getMusicWaveBean() != null) {
            AVMusicWaveBean musicWaveBean = musicBuzModel.getMusicWaveBean();
            Intrinsics.checkNotNull(musicWaveBean);
            aVMusic.setMusicWaveData(musicWaveBean.getMusicWavePointArray());
        }
        if (musicBuzModel.getCollectionType() == MusicBuzModel.CollectionType.COLLECTED) {
            z = true;
        } else {
            z = false;
        }
        aVMusic.setCollected(z);
        aVMusic.setPgc(music.isPgc());
        if (TextUtils.isEmpty(aVMusic.extra)) {
            Music music2 = musicBuzModel.getMusic();
            if (music2 != null) {
                extra = music2.getExtra();
            }
            aVMusic.extra = extra;
        }
        aVMusic.setNeedSetCookie(music.isNeedSetCookie());
        aVMusic.setForceUseDownloader(music.isForceUseDownloader());
        if (music.getClimaxClip() != null) {
            AVClimaxClip aVClimaxClip = new AVClimaxClip();
            ClimaxClip climaxClip = music.getClimaxClip();
            Intrinsics.checkNotNull(climaxClip);
            aVClimaxClip.setStartPoint(climaxClip.getStartPoint());
            aVMusic.setClimaxClip(aVClimaxClip);
        }
        aVMusic.matchedPGCSoundInfo = music.getMatchedPGCSoundInfo();
        aVMusic.setKtvMusic(music.getKtvMusic());
        aVMusic.setMusicTrimState(musicBuzModel.getMusicTrimState());
        return aVMusic;
    }
}
