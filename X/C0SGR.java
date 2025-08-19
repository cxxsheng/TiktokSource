package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.commerce.Anchor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SGR, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SGR {
    public static final /* synthetic */ int LIZ = 0;

    public static AVChooseMusicResult LIZIZ(ChooseMusicDResult input) {
        Intrinsics.checkNotNullParameter(input, "input");
        AVChooseMusicResult aVChooseMusicResult = new AVChooseMusicResult();
        if (input.getSelectMusic() == null) {
            aVChooseMusicResult.setCancelCurrentMusic(true);
            return aVChooseMusicResult;
        }
        int iIntValue = 0;
        aVChooseMusicResult.setCancelCurrentMusic(false);
        aVChooseMusicResult.setMusic(C1DWO.LIZ(input.getSelectMusic()));
        MusicBuzModel selectMusic = input.getSelectMusic();
        Intrinsics.checkNotNull(selectMusic);
        aVChooseMusicResult.setMusicLocalPath(selectMusic.getLocalPath());
        aVChooseMusicResult.setMusicStart(input.getStartTime());
        aVChooseMusicResult.setMusicPlayDuration(input.getMusicPlayDuration());
        aVChooseMusicResult.setFromCutMusic(true);
        aVChooseMusicResult.setLoopSwitchOn(input.isLoopSwitchOn());
        aVChooseMusicResult.setMusicOrigin(input.getMusicOrigin());
        aVChooseMusicResult.setSearchParams(input.getSearchParams());
        aVChooseMusicResult.setApplyWholeMusic(input.isApplyWholeMusic());
        Integer musicPlayInPoint = input.getMusicPlayInPoint();
        if (musicPlayInPoint != null) {
            iIntValue = musicPlayInPoint.intValue();
        }
        aVChooseMusicResult.setMusicPlayInPoint(iIntValue);
        return aVChooseMusicResult;
    }

    public static ChooseMusicRequest LIZ(AVChooseMusicRequest input) {
        MusicBuzModel musicBuzModelLIZIZ;
        int i;
        Intrinsics.checkNotNullParameter(input, "input");
        ChooseMusicRequest chooseMusicRequest = new ChooseMusicRequest();
        chooseMusicRequest.setTitle(input.LJJIIZ());
        chooseMusicRequest.setMusicChooseType(input.LJIILL());
        chooseMusicRequest.setPhotoMvMode(input.LJJJI());
        chooseMusicRequest.setCanCancel(input.LIZIZ());
        if (input.LIZLLL() != null) {
            chooseMusicRequest.setCancelToast(input.LIZLLL());
        }
        chooseMusicRequest.setShootMode(input.LJJIFFI());
        chooseMusicRequest.setPhotographAlbumType(input.LJIJ());
        chooseMusicRequest.setVeDuration(input.LJJIIZI());
        chooseMusicRequest.setCutLimit(input.LJII());
        chooseMusicRequest.setNotCutMusicId(input.LJIIZILJ());
        chooseMusicRequest.setCanCut(input.LIZJ());
        chooseMusicRequest.setRecommendMusicId(input.LJIJJLI());
        chooseMusicRequest.setRecommendMusicType(input.LJIL());
        chooseMusicRequest.setRecommendMusicExtra(input.LJIJJ());
        AVMusic aVMusicLJJ = input.LJJ();
        String id = null;
        if (aVMusicLJJ != null) {
            musicBuzModelLIZIZ = C1DWL.LIZIZ(aVMusicLJJ);
        } else {
            musicBuzModelLIZIZ = null;
        }
        chooseMusicRequest.setSelectMusic(musicBuzModelLIZIZ);
        chooseMusicRequest.setSelectMusicStart(input.LJJI());
        chooseMusicRequest.setShootWay(input.LJJII());
        chooseMusicRequest.setCreationId(input.LJI());
        chooseMusicRequest.setPhotoMode(input.LJJJ());
        chooseMusicRequest.setEnterFrom(input.LJIIJ());
        chooseMusicRequest.setPosition(input.LJIJI());
        chooseMusicRequest.setDraftId(input.LJIIIIZZ());
        chooseMusicRequest.setLabel(input.LJIILIIL());
        chooseMusicRequest.setContentSource(input.LJ());
        chooseMusicRequest.setContentType(input.LJFF());
        chooseMusicRequest.setMultiContent(input.LJJIZ());
        chooseMusicRequest.setCommercial(input.LJJIJIL());
        chooseMusicRequest.setSupportManuallySetMusicLoop(input.LJJIIJZLJL());
        chooseMusicRequest.setLoopSwitchOn(input.LJJIL());
        chooseMusicRequest.setAutoLoop(input.LJJIJIIJIL());
        chooseMusicRequest.setSupportApplyWholeMusicSwitchOn(input.LJJIIJ());
        chooseMusicRequest.setImageEditMode(input.LJJIJL());
        chooseMusicRequest.setImagesEnableCut(input.LJJIJLIJ());
        chooseMusicRequest.setImageDurationCutDuration(input.LJIIL());
        chooseMusicRequest.setReleasePlayer(input.LJJJIL());
        chooseMusicRequest.setApplyWholeMusic(input.LJJIJIIJI());
        chooseMusicRequest.setEnableLocalAudio(input.LJIIIZ());
        Anchor anchorLJIILLIIL = input.LJIILLIIL();
        if (anchorLJIILLIIL != null) {
            id = anchorLJIILLIIL.getId();
        }
        chooseMusicRequest.setPlaylistId(id);
        chooseMusicRequest.setHitVolumeFadeOut(input.LJIIJJI());
        chooseMusicRequest.setLastGroupId(input.LJIILJJIL());
        chooseMusicRequest.setZipUri(input.LJJIJ());
        if (input.LJII() == 0) {
            Bundle bundleLIZ = input.LIZ();
            if (bundleLIZ != null) {
                i = bundleLIZ.getInt("video_length", 0);
            } else {
                i = 0;
            }
            chooseMusicRequest.setCutLimit(i);
        }
        if (input.LIZIZ()) {
            Bundle bundleLIZ2 = input.LIZ();
            if (bundleLIZ2 != null && !bundleLIZ2.getBoolean("music_allow_clear", true)) {
                chooseMusicRequest.setCanCancel(false);
            }
            Bundle bundleLIZ3 = input.LIZ();
            if (bundleLIZ3 != null && !bundleLIZ3.getBoolean("music_can_cancel", true)) {
                chooseMusicRequest.setCanCancel(false);
            }
        }
        return chooseMusicRequest;
    }
}
