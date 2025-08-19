package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0l2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346860l2n implements Function<NationalTask, VideoBindMaterial> {
    @Override // com.google.common.base.Function
    public final /* bridge */ /* synthetic */ VideoBindMaterial apply(NationalTask nationalTask) {
        return LIZ(nationalTask);
    }

    public static VideoBindMaterial LIZ(NationalTask nationalTask) {
        ArrayList arrayList = null;
        if (nationalTask == null) {
            return null;
        }
        VideoBindMaterial videoBindMaterial = new VideoBindMaterial();
        List<Music> connectMusic = nationalTask.getConnectMusic();
        if (connectMusic != null) {
            arrayList = new ArrayList();
            C1DR2 musicService = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMusicService();
            Iterator<Music> it = connectMusic.iterator();
            while (it.hasNext()) {
                AVMusic aVMusicLIZ = musicService.LIZ(it.next().convertToMusicModel());
                if (aVMusicLIZ != null) {
                    arrayList.add(aVMusicLIZ);
                }
            }
        }
        videoBindMaterial.setConnectMusic(arrayList);
        videoBindMaterial.setMusicIds(nationalTask.getMusicIds());
        videoBindMaterial.setStickerIds(nationalTask.getStickerIds());
        videoBindMaterial.setMvIds(nationalTask.getMvIds());
        videoBindMaterial.setMvType(nationalTask.getMvType());
        videoBindMaterial.setStickerText(nationalTask.getStickerText());
        videoBindMaterial.setChallengeNames(nationalTask.getChallengeNames());
        videoBindMaterial.setMentionedUsers(nationalTask.getMentionedUsers());
        videoBindMaterial.setOptionalMaterials(nationalTask.getOptionalMaterials());
        return videoBindMaterial;
    }
}
