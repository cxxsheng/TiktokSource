package X;

import com.ss.android.ugc.aweme.choosemusic.list.MusicListDataModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251861CyD {
    public boolean LIZ;
    public boolean LIZIZ = true;
    public int LIZJ;
    public List<? extends Music> LIZLLL;
    public ArrayList<MusicBuzModel> LJ;
    public final /* synthetic */ MusicListDataModel LJFF;

    public C2251861CyD(MusicListDataModel musicListDataModel) {
        this.LJFF = musicListDataModel;
    }

    public final void LIZ(List<? extends Music> list) {
        this.LIZLLL = list;
        this.LJ = new ArrayList<>();
        if (list != null) {
            MusicListDataModel musicListDataModel = this.LJFF;
            for (Music music : list) {
                ArrayList<MusicBuzModel> arrayList = this.LJ;
                Intrinsics.checkNotNull(arrayList);
                musicListDataModel.getClass();
                Intrinsics.checkNotNullParameter(music, "music");
                MusicBuzModel musicBuzModelLIZ = musicListDataModel.a.get(music.getId());
                if (musicBuzModelLIZ == null) {
                    MusicBuzModel.Companion.getClass();
                    musicBuzModelLIZ = C2259771DQe.LIZ(music);
                    musicListDataModel.a.put(music.getId(), musicBuzModelLIZ);
                } else {
                    MusicBuzModel.Companion.getClass();
                    C2259771DQe.LIZJ(musicBuzModelLIZ, music);
                }
                Intrinsics.checkNotNull(musicBuzModelLIZ);
                arrayList.add(musicBuzModelLIZ);
            }
        }
    }
}
