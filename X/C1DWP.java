package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.music.model.ClimaxClip;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWP, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWP {
    public static ArrayList LIZIZ(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(list, new C1DWM()));
            Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
            return arrayListNewArrayList;
        }
        return new ArrayList();
    }

    public static MusicModel LIZ(AVMusic avMusic) {
        MusicModel.CollectionType collectionType;
        String str;
        Intrinsics.checkNotNullParameter(avMusic, "avMusic");
        MusicModel musicModel = new MusicModel();
        musicModel.setMusicId(avMusic.getMusicId());
        musicModel.setId(avMusic.getId());
        musicModel.setAlbum(avMusic.getAlbum());
        musicModel.setLocalAlbumID(avMusic.getLocalAlbumID());
        musicModel.setName(avMusic.getMusicName());
        musicModel.setChorus(avMusic.getChorus());
        musicModel.setMaskCover(avMusic.getMaskCover());
        String str2 = null;
        if (avMusic.getCoverMedium() != null && !CollectionUtils.isEmpty(avMusic.getCoverMedium().getUrlList())) {
            List<String> urlList = avMusic.getCoverMedium().getUrlList();
            if (urlList != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            musicModel.setPicPremium(str);
        }
        if (avMusic.getCoverThumb() != null && !CollectionUtils.isEmpty(avMusic.getCoverThumb().getUrlList())) {
            List<String> urlList2 = avMusic.getCoverThumb().getUrlList();
            if (urlList2 != null) {
                str2 = urlList2.get(0);
            }
            musicModel.setPicSmall(str2);
        }
        musicModel.setLocalPath(avMusic.getPath());
        musicModel.setSinger(avMusic.getSinger());
        MusicModel.MusicType musicType = MusicModel.MusicType.ONLINE;
        musicModel.setMusicType(musicType);
        musicModel.setUrl(avMusic.getPlayUrl());
        musicModel.setDuration(avMusic.duration);
        musicModel.setShootDuration(Integer.valueOf(avMusic.shootDuration));
        musicModel.setAuditionDuration(Integer.valueOf(avMusic.auditionDuration));
        musicModel.setVideoDuration(avMusic.videoDuration);
        int musicType2 = avMusic.getMusicType();
        MusicModel.MusicType musicType3 = MusicModel.MusicType.BAIDU;
        if (musicType2 == musicType3.ordinal()) {
            musicModel.setMusicType(musicType3);
        }
        int musicType4 = avMusic.getMusicType();
        MusicModel.MusicType musicType5 = MusicModel.MusicType.LOCAL;
        if (musicType4 == musicType5.ordinal()) {
            musicModel.setMusicType(musicType5);
        }
        if (avMusic.getMusicType() == musicType.ordinal()) {
            musicModel.setMusicType(musicType);
        }
        musicModel.setOfflineDesc(avMusic.getOfflineDesc());
        musicModel.setMusicStatus(avMusic.getMusicStatus());
        musicModel.setStrongBeatUrl(avMusic.getStrongBeatUrl());
        musicModel.setLrcUrl(avMusic.getLrcUrl());
        musicModel.setLrcType(avMusic.getLrcType());
        musicModel.setPreviewStartTime(avMusic.getPreviewStartTime());
        musicModel.setExtra(avMusic.extra);
        if (avMusic.isCollected()) {
            collectionType = MusicModel.CollectionType.COLLECTED;
        } else {
            collectionType = MusicModel.CollectionType.NOT_COLLECTED;
        }
        musicModel.setCollectionType(collectionType);
        musicModel.setNeedSetCookie(avMusic.isNeedSetCookie());
        musicModel.setForceUseDownloader(avMusic.isForceUseDownloader());
        if (avMusic.getClimaxClip() != null) {
            ClimaxClip climaxClip = new ClimaxClip();
            climaxClip.setStartPoint(avMusic.getClimaxClip().getStartPoint());
            musicModel.setClimaxClip(climaxClip);
        }
        musicModel.setPgc(avMusic.isPgc());
        musicModel.setMvThemeMusic(avMusic.isMvThemeMusic());
        musicModel.setBindChallengeId(avMusic.bindChallengeId);
        musicModel.setKtvMusic(avMusic.getKtvMusic());
        return musicModel;
    }
}
