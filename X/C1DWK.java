package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.music.model.ClimaxClip;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.new_model.StickPointMusicAlg;
import com.ss.android.ugc.aweme.shortvideo.AVClimaxClip;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.ChorusStructV3;
import com.ss.ugc.aweme.SongStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWK, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWK {
    public static final MusicBuzModel LIZIZ(AVMusic aVMusic) {
        MusicBuzModel.CollectionType collectionType;
        Intrinsics.checkNotNullParameter(aVMusic, "<this>");
        MusicBuzModel musicBuzModel = new MusicBuzModel();
        musicBuzModel.setMusic(new Music());
        musicBuzModel.getMusic().setMid(aVMusic.getMusicId());
        musicBuzModel.getMusic().setId(aVMusic.getId());
        musicBuzModel.getMusic().setAlbum(aVMusic.getAlbum());
        musicBuzModel.setLocalAlbumID(aVMusic.getLocalAlbumID());
        musicBuzModel.getMusic().setMusicName(aVMusic.getMusicName());
        musicBuzModel.getMusic().setCoverMedium(aVMusic.getCoverMedium());
        musicBuzModel.getMusic().setCoverThumb(aVMusic.getCoverThumb());
        musicBuzModel.setLocalPath(aVMusic.getPath());
        musicBuzModel.getMusic().setAuthorName(aVMusic.getSinger());
        musicBuzModel.getMusic().setPlayUrl(aVMusic.getPlayUrl());
        musicBuzModel.getMusic().setDuration(aVMusic.duration / 1000);
        musicBuzModel.getMusic().setShootDuration(Integer.valueOf(aVMusic.shootDuration / 1000));
        musicBuzModel.getMusic().setAuditionDuration(Integer.valueOf(aVMusic.auditionDuration / 1000));
        musicBuzModel.getMusic().setOfflineDesc(aVMusic.getOfflineDesc());
        musicBuzModel.getMusic().setMusicStatus(aVMusic.getMusicStatus());
        musicBuzModel.getMusic().setStrongBeatUrl(aVMusic.getStrongBeatUrl());
        musicBuzModel.getMusic().setLrcUrl(aVMusic.getLrcUrl());
        musicBuzModel.getMusic().setLrcType(aVMusic.getLrcType());
        musicBuzModel.getMusic().setPreviewStartTime(aVMusic.getPreviewStartTime());
        musicBuzModel.getMusic().setExtra(aVMusic.extra);
        if (aVMusic.isCollected()) {
            collectionType = MusicBuzModel.CollectionType.COLLECTED;
        } else {
            collectionType = MusicBuzModel.CollectionType.NOT_COLLECTED;
        }
        musicBuzModel.setCollectionType(collectionType);
        musicBuzModel.getMusic().setNeedSetCookie(aVMusic.isNeedSetCookie());
        musicBuzModel.getMusic().setIsForceUseDownloader(aVMusic.isForceUseDownloader());
        int i = aVMusic.musicType;
        MusicBuzModel.MusicType musicType = MusicBuzModel.MusicType.ONLINE;
        if (i != musicType.ordinal()) {
            musicType = MusicBuzModel.MusicType.LOCAL;
            if (i != musicType.ordinal()) {
                musicType = MusicBuzModel.MusicType.BAIDU;
            }
        }
        musicBuzModel.setMusicType(musicType);
        if (aVMusic.getClimaxClip() != null) {
            ClimaxClip climaxClip = new ClimaxClip();
            climaxClip.setStartPoint(aVMusic.getClimaxClip().getStartPoint());
            musicBuzModel.getMusic().setClimaxClip(climaxClip);
        }
        musicBuzModel.setMvThemeMusic(aVMusic.isMvThemeMusic());
        StickPointMusicAlg stickPointMusicAlg = new StickPointMusicAlg();
        com.ss.android.ugc.aweme.shortvideo.StickPointMusicAlg stickPointMusicAlg2 = aVMusic.getStickPointMusicAlg();
        if (stickPointMusicAlg2 != null) {
            stickPointMusicAlg.setAlgType(stickPointMusicAlg2.getAlgType());
            stickPointMusicAlg.setDefaultLocalPath(stickPointMusicAlg2.getDefaultLocalPath());
            stickPointMusicAlg.setDefaultLocalUrl(stickPointMusicAlg2.getDefaultLocalUrl());
            stickPointMusicAlg.setDownBeatsPath(stickPointMusicAlg2.getDownBeatsPath());
            stickPointMusicAlg.setDownBeatsUrl(stickPointMusicAlg2.getDownBeatsUrl());
            stickPointMusicAlg.setManModeBeatsPath(stickPointMusicAlg2.getManModeBeatsPath());
            stickPointMusicAlg.setManModeBeatsUrl(stickPointMusicAlg2.getManModeBeatsUrl());
            stickPointMusicAlg.setMaxSeg(stickPointMusicAlg2.getMaxSeg());
            stickPointMusicAlg.setMinSeg(stickPointMusicAlg2.getMinSeg());
            stickPointMusicAlg.setMusicId(stickPointMusicAlg2.getMusicId());
            stickPointMusicAlg.setNoStrengthBeatsPath(stickPointMusicAlg2.getNoStrengthBeatsPath());
            stickPointMusicAlg.setNoStrengthBeatsUrl(stickPointMusicAlg2.getNoStrengthBeatsUrl());
            stickPointMusicAlg.setVeBeatsPath(stickPointMusicAlg2.getVeBeatsPath());
            stickPointMusicAlg.setVeBeatsUrl(stickPointMusicAlg2.getVeBeatsUrl());
        }
        musicBuzModel.setStickPointMusicAlg(stickPointMusicAlg);
        musicBuzModel.setMusicTrimState(aVMusic.getMusicTrimState());
        musicBuzModel.setGenericTemplateMusic(aVMusic.isTemplateMusic);
        musicBuzModel.setAdvEditorMusic(aVMusic.isAdvEditorMusic);
        return musicBuzModel;
    }

    public static final AVMusic LIZ(MusicBuzModel musicBuzModel) {
        List<ChorusStructV3> list;
        String imprId;
        boolean z;
        float[] musicWavePointArray;
        Intrinsics.checkNotNullParameter(musicBuzModel, "<this>");
        AVMusic aVMusic = new AVMusic();
        aVMusic.id = musicBuzModel.getMusic().getId();
        aVMusic.setCommerceMusic(musicBuzModel.getMusic().isCommercialMusic());
        aVMusic.setOriginalSound(musicBuzModel.getMusic().isOriginalSound());
        aVMusic.mid = musicBuzModel.getMusic().getMid();
        aVMusic.musicName = musicBuzModel.getMusic().getMusicName();
        aVMusic.album = musicBuzModel.getMusic().getAlbum();
        aVMusic.localAlbumID = musicBuzModel.getLocalAlbumID();
        SongStruct songStruct = musicBuzModel.getMusic().song;
        String extra = null;
        if (songStruct != null) {
            list = songStruct.chorusV3;
        } else {
            list = null;
        }
        aVMusic.setChorus(list);
        aVMusic.path = musicBuzModel.getLocalPath();
        aVMusic.audioTrack = musicBuzModel.getMusic().getAudioTrack();
        aVMusic.authorName = musicBuzModel.getMusic().getAuthorName();
        aVMusic.playUrl = musicBuzModel.getMusic().getPlayUrl();
        aVMusic.coverThumb = musicBuzModel.getMusic().getCoverThumb();
        aVMusic.coverMedium = musicBuzModel.getMusic().getCoverMedium();
        aVMusic.coverHd = musicBuzModel.getMusic().getConverHd();
        aVMusic.coverLarge = musicBuzModel.getMusic().getCoverLarge();
        aVMusic.duration = musicBuzModel.getMusic().getDuration() * 1000;
        aVMusic.shootDuration = musicBuzModel.getMusic().getShootDuration() * 1000;
        aVMusic.auditionDuration = musicBuzModel.getMusic().getAuditionDuration() * 1000;
        MusicBuzModel.MusicType musicType = musicBuzModel.getMusicType();
        if (musicType == null) {
            musicType = MusicBuzModel.MusicType.ONLINE;
        }
        aVMusic.musicType = musicType.ordinal();
        aVMusic.offlineDesc = musicBuzModel.getMusic().getOfflineDesc();
        aVMusic.musicStatus = musicBuzModel.getMusic().getMusicStatus();
        aVMusic.bindChallengeId = musicBuzModel.getMusic().getBindChallengeId();
        if (musicBuzModel.getMusic().getChallenge() != null) {
            aVMusic.challenge = C1346850l2m.a.apply(musicBuzModel.getMusic().getChallenge());
        }
        aVMusic.strongBeatUrl = musicBuzModel.getMusic().getStrongBeatUrl();
        aVMusic.setLrcUrl(musicBuzModel.getMusic().getLrcUrl());
        aVMusic.setLrcType(musicBuzModel.getMusic().getLrcType());
        aVMusic.setPreviewStartTime(musicBuzModel.getMusic().getPreviewStartTime());
        aVMusic.setPreventDownload(musicBuzModel.getMusic().isPreventDownload());
        if (musicBuzModel.getMusicWaveBean() != null) {
            AVMusicWaveBean musicWaveBean = musicBuzModel.getMusicWaveBean();
            if (musicWaveBean != null) {
                musicWavePointArray = musicWaveBean.getMusicWavePointArray();
            } else {
                musicWavePointArray = null;
            }
            aVMusic.setMusicWaveData(musicWavePointArray);
        }
        aVMusic.setMvThemeMusic(musicBuzModel.isMvThemeMusic());
        LogPbBean logPbBean = new LogPbBean();
        com.ss.android.ugc.aweme.feed.model.LogPbBean logPb = musicBuzModel.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        logPbBean.setImprId(imprId);
        aVMusic.setLogPb(logPbBean);
        aVMusic.setComeFromForMod(musicBuzModel.getComeFrom());
        aVMusic.setCategoryID(musicBuzModel.getCategoryID());
        aVMusic.setRedirect(musicBuzModel.getMusic().isRedirect());
        aVMusic.setSearchKeyWords(musicBuzModel.getSearchKeyWords());
        aVMusic.extra = musicBuzModel.getMusic().getExtra();
        aVMusic.setDmvAutoShow(musicBuzModel.getMusic().getDmvAutoShow());
        if (musicBuzModel.getCollectionType() == MusicBuzModel.CollectionType.COLLECTED) {
            z = true;
        } else {
            z = false;
        }
        aVMusic.setCollected(z);
        aVMusic.setPgc(musicBuzModel.getMusic().isPgc());
        if (TextUtils.isEmpty(aVMusic.extra)) {
            Music music = musicBuzModel.getMusic();
            if (music != null) {
                extra = music.getExtra();
            }
            aVMusic.extra = extra;
        }
        aVMusic.setNeedSetCookie(musicBuzModel.getMusic().isNeedSetCookie());
        aVMusic.setForceUseDownloader(musicBuzModel.getMusic().isForceUseDownloader());
        if (musicBuzModel.getMusic().getClimaxClip() != null) {
            AVClimaxClip aVClimaxClip = new AVClimaxClip();
            ClimaxClip climaxClip = musicBuzModel.getMusic().getClimaxClip();
            Intrinsics.checkNotNull(climaxClip);
            aVClimaxClip.setStartPoint(climaxClip.getStartPoint());
            aVMusic.setClimaxClip(aVClimaxClip);
        }
        com.ss.android.ugc.aweme.shortvideo.StickPointMusicAlg stickPointMusicAlg = new com.ss.android.ugc.aweme.shortvideo.StickPointMusicAlg();
        StickPointMusicAlg stickPointMusicAlg2 = musicBuzModel.getStickPointMusicAlg();
        if (stickPointMusicAlg2 != null) {
            stickPointMusicAlg.setAlgType(stickPointMusicAlg2.getAlgType());
            stickPointMusicAlg.setDefaultLocalPath(stickPointMusicAlg2.getDefaultLocalPath());
            stickPointMusicAlg.setDefaultLocalUrl(stickPointMusicAlg2.getDefaultLocalUrl());
            stickPointMusicAlg.setDownBeatsPath(stickPointMusicAlg2.getDownBeatsPath());
            stickPointMusicAlg.setDownBeatsUrl(stickPointMusicAlg2.getDownBeatsUrl());
            stickPointMusicAlg.setManModeBeatsPath(stickPointMusicAlg2.getManModeBeatsPath());
            stickPointMusicAlg.setManModeBeatsUrl(stickPointMusicAlg2.getManModeBeatsUrl());
            stickPointMusicAlg.setMaxSeg(stickPointMusicAlg2.getMaxSeg());
            stickPointMusicAlg.setMinSeg(stickPointMusicAlg2.getMinSeg());
            stickPointMusicAlg.setMusicId(stickPointMusicAlg2.getMusicId());
            stickPointMusicAlg.setNoStrengthBeatsPath(stickPointMusicAlg2.getNoStrengthBeatsPath());
            stickPointMusicAlg.setNoStrengthBeatsUrl(stickPointMusicAlg2.getNoStrengthBeatsUrl());
            stickPointMusicAlg.setVeBeatsPath(stickPointMusicAlg2.getVeBeatsPath());
            stickPointMusicAlg.setVeBeatsUrl(stickPointMusicAlg2.getVeBeatsUrl());
        }
        aVMusic.setStickPointMusicAlg(stickPointMusicAlg);
        aVMusic.setMusicTrimState(musicBuzModel.getMusicTrimState());
        aVMusic.isTemplateMusic = musicBuzModel.isGenericTemplateMusic();
        aVMusic.isAdvEditorMusic = musicBuzModel.isAdvEditorMusic();
        return aVMusic;
    }
}
