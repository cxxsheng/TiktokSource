package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.ugc.aweme.creative.MusicModel;
import com.ss.ugc.aweme.creative.VideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TO6, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TO6 implements InterfaceC749250TKm<MusicModel> {
    public final VideoPublishEditModel LIZ;
    public final VideoModel LIZIZ;

    @Override // X.InterfaceC749250TKm
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void LJ(MusicModel musicModel) {
        boolean zIsRecommendClip;
        if (musicModel == null) {
            return;
        }
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        EditMusicModel editMusicModel = videoPublishEditModel.getEditMusicModel();
        if (editMusicModel == null) {
            editMusicModel = new EditMusicModel();
        }
        editMusicModel.setSelectedFrom(musicModel.getSelectedFrom());
        editMusicModel.setFirstStickerMusicIds(musicModel.getFirstStickerMusicIds());
        editMusicModel.setUseMusicBeforeEdit(musicModel.getUseMusicBeforeEdit());
        editMusicModel.setEnableMusicLoop(musicModel.getEnableMusicLoop());
        editMusicModel.setUseWholeMusic(musicModel.getUseWholeMusic());
        editMusicModel.setEditMusicFrom(musicModel.getEditMusicFrom());
        editMusicModel.setUploadPath(musicModel.getUploadPath());
        editMusicModel.setCommerceMusic(musicModel.isCommerceMusic());
        editMusicModel.setVoiceVolumeDisable(musicModel.getVoiceVolumeDisable());
        VideoModel videoModel = this.LIZIZ;
        if (videoModel != null && videoModel.isRecommendClip()) {
            zIsRecommendClip = this.LIZIZ.isRecommendClip();
        } else {
            zIsRecommendClip = editMusicModel.isRecommendClip();
        }
        editMusicModel.setRecommendClip(zIsRecommendClip);
        editMusicModel.setDisableMusicModule(musicModel.getDisableMusicModule());
        editMusicModel.setImportMusicId(musicModel.getImportMusicId());
        editMusicModel.setPropPageMusic(musicModel.isPropPageMusic());
        editMusicModel.setHitAudioRangeChangeTestInImageAlbum(musicModel.getHitAudioRangeChangeTestInImageAlbum());
        editMusicModel.setHitVolumeChangeTestInImageAlbum(musicModel.getHitVolumeChangeTestInImageAlbum());
        editMusicModel.setSingleSongMusic(musicModel.getSingleSongMusic());
        editMusicModel.setSingleSongMergedMusic(musicModel.getSingleSongMergedMusic());
        editMusicModel.setSimilarMusicId(musicModel.getSimilarMusicId());
        videoPublishEditModel.setEditMusicModel(editMusicModel);
    }

    public C0TO6(VideoPublishEditModel model, VideoModel videoModel) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        this.LIZIZ = videoModel;
    }
}
