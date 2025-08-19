package X;

import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicExtraInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DNX, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DNX {
    public static final /* synthetic */ int LIZ = 0;

    public static SearchChooseMusicExtraInfo LIZ(ChooseMusicGeneralViewHolder.StyleConfig styleConfig, ChooseMusicRequest chooseMusicRequest, ChooseMusicLyricRequest chooseMusicLyricRequest) {
        int iIntValue;
        Music music;
        int iIntValue2;
        Music music2;
        Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo = new SearchChooseMusicExtraInfo();
        styleConfig.isHot();
        searchChooseMusicExtraInfo.j = styleConfig.getHasTag();
        searchChooseMusicExtraInfo.k = styleConfig.getHasUseNumber();
        searchChooseMusicExtraInfo.l = styleConfig.getHasLyric();
        searchChooseMusicExtraInfo.f12141m = styleConfig.getDisableNoLyric();
        searchChooseMusicExtraInfo.n = styleConfig.getHasCut();
        searchChooseMusicExtraInfo.o = styleConfig.isDarkModel();
        int iIntValue3 = 0;
        String str = "";
        if (chooseMusicRequest != null) {
            searchChooseMusicExtraInfo.o = false;
            searchChooseMusicExtraInfo.a = false;
            searchChooseMusicExtraInfo.c = true;
            String creationId = chooseMusicRequest.getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            searchChooseMusicExtraInfo.d = creationId;
            String enterFrom = chooseMusicRequest.getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            searchChooseMusicExtraInfo.b = enterFrom;
            String strLIZIZ = C1344740kzN.LIZIZ(Integer.valueOf(chooseMusicRequest.getShootMode()));
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            searchChooseMusicExtraInfo.e = strLIZIZ;
            searchChooseMusicExtraInfo.f = chooseMusicRequest.getVeDuration();
            Integer numLIZLLL = C1344740kzN.LIZLLL(Integer.valueOf(chooseMusicRequest.getShootMode()));
            if (numLIZLLL != null) {
                iIntValue2 = numLIZLLL.intValue();
            } else {
                iIntValue2 = 0;
            }
            searchChooseMusicExtraInfo.g = iIntValue2;
            String strLIZJ = C1344740kzN.LIZJ(Integer.valueOf(chooseMusicRequest.getShootMode()));
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            searchChooseMusicExtraInfo.h = str;
            Integer photographAlbumType = chooseMusicRequest.getPhotographAlbumType();
            if (photographAlbumType != null) {
                iIntValue3 = photographAlbumType.intValue();
            }
            searchChooseMusicExtraInfo.i = iIntValue3;
            MusicBuzModel selectMusic = chooseMusicRequest.getSelectMusic();
            if (selectMusic != null && (music2 = selectMusic.getMusic()) != null) {
                music2.getMid();
            }
            chooseMusicRequest.getSelectMusicStart();
            chooseMusicRequest.getCanCancel();
            searchChooseMusicExtraInfo.p = chooseMusicRequest.getCanCut();
            searchChooseMusicExtraInfo.q = chooseMusicRequest.getNotCutMusicId();
            searchChooseMusicExtraInfo.r = chooseMusicRequest.getCutLimit();
            searchChooseMusicExtraInfo.s = chooseMusicRequest.getSupportManuallySetMusicLoop();
            chooseMusicRequest.isAutoLoop();
            chooseMusicRequest.isLoopSwitchOn();
            searchChooseMusicExtraInfo.f12142t = chooseMusicRequest.getLastGroupId();
        } else if (chooseMusicLyricRequest != null) {
            searchChooseMusicExtraInfo.o = true;
            searchChooseMusicExtraInfo.a = true;
            searchChooseMusicExtraInfo.c = false;
            String creationId2 = chooseMusicLyricRequest.getCreationId();
            if (creationId2 == null) {
                creationId2 = "";
            }
            searchChooseMusicExtraInfo.d = creationId2;
            String enterFrom2 = chooseMusicLyricRequest.getEnterFrom();
            if (enterFrom2 == null) {
                enterFrom2 = "";
            }
            searchChooseMusicExtraInfo.b = enterFrom2;
            String strLIZIZ2 = C1344740kzN.LIZIZ(Integer.valueOf(chooseMusicLyricRequest.getShootMode()));
            if (strLIZIZ2 == null) {
                strLIZIZ2 = "";
            }
            searchChooseMusicExtraInfo.e = strLIZIZ2;
            searchChooseMusicExtraInfo.f = chooseMusicLyricRequest.getVeDuration();
            Integer numLIZLLL2 = C1344740kzN.LIZLLL(Integer.valueOf(chooseMusicLyricRequest.getShootMode()));
            if (numLIZLLL2 != null) {
                iIntValue = numLIZLLL2.intValue();
            } else {
                iIntValue = 0;
            }
            searchChooseMusicExtraInfo.g = iIntValue;
            String strLIZJ2 = C1344740kzN.LIZJ(Integer.valueOf(chooseMusicLyricRequest.getShootMode()));
            if (strLIZJ2 != null) {
                str = strLIZJ2;
            }
            searchChooseMusicExtraInfo.h = str;
            Integer photographAlbumType2 = chooseMusicLyricRequest.getPhotographAlbumType();
            if (photographAlbumType2 != null) {
                iIntValue3 = photographAlbumType2.intValue();
            }
            searchChooseMusicExtraInfo.i = iIntValue3;
            MusicBuzModel selectMusic2 = chooseMusicLyricRequest.getSelectMusic();
            if (selectMusic2 != null && (music = selectMusic2.getMusic()) != null) {
                music.getMid();
            }
            chooseMusicLyricRequest.getSelectMusicStart();
            chooseMusicLyricRequest.getCanCancel();
            searchChooseMusicExtraInfo.p = true;
            searchChooseMusicExtraInfo.q = null;
            searchChooseMusicExtraInfo.r = chooseMusicLyricRequest.getCutLimit();
            searchChooseMusicExtraInfo.s = chooseMusicLyricRequest.getSupportManuallySetMusicLoop();
            chooseMusicLyricRequest.isAutoLoop();
            chooseMusicLyricRequest.isLoopSwitchOn();
            return searchChooseMusicExtraInfo;
        }
        return searchChooseMusicExtraInfo;
    }
}
