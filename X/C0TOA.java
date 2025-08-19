package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.creative.MusicModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TOA {
    public static MusicModel LIZ(MusicModel musicModel, AwemeDraft awemeDraft) {
        List<Float> arrayList;
        List list;
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        Music musicConvertToMusic = null;
        if (musicModel == null) {
            return null;
        }
        AVMusic aVMusicLJJZ = awemeDraft.LJJZ();
        if (aVMusicLJJZ != null) {
            com.ss.android.ugc.aweme.shortvideo.model.MusicModel musicModelLJIIL = C2268221DjV.LIZ().LJLJLLL().LJIIL(aVMusicLJJZ);
            if (musicModelLJIIL != null) {
                musicConvertToMusic = musicModelLJIIL.convertToMusic();
            }
            musicModel.setMusic(musicConvertToMusic);
            Music music = musicModel.getMusic();
            if (music != null) {
                music.setMid(aVMusicLJJZ.getMusicId());
            }
            musicModel.setStickPointMusicAlg(aVMusicLJJZ.getStickPointMusicAlg());
            musicModel.setMusicType(aVMusicLJJZ.musicType);
            float[] musicWaveData = aVMusicLJJZ.getMusicWaveData();
            if (musicWaveData == null || (list = ArraysKt___ArraysKt.toList(musicWaveData)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                arrayList = new ArrayList<>();
            }
            musicModel.setMusicWaveData(arrayList);
            musicModel.setMvThemeMusic(aVMusicLJJZ.isMvThemeMusic());
            musicModel.setLogPb(aVMusicLJJZ.getLogPb());
            musicModel.setComeFromForMod(aVMusicLJJZ.getComeFromForMod());
            musicModel.setCategoryId(aVMusicLJJZ.getCategoryID());
            musicModel.setSongId(aVMusicLJJZ.getSongId());
            musicModel.setOriginalSound(aVMusicLJJZ.isOriginalSound());
            musicModel.setMusicPriority(aVMusicLJJZ.getMusicPriority());
            musicModel.setForceUseDownloader(aVMusicLJJZ.isForceUseDownloader());
        }
        return musicModel;
    }
}
