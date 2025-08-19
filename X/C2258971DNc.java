package X;

import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.network.bean.MusicCollectionFeedResponse;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2258971DNc {
    public boolean LIZ;
    public boolean LIZIZ = true;
    public int LIZJ;
    public ArrayList<C1DOG> LIZLLL;
    public final /* synthetic */ ChooseMusicDataModel LJ;

    public C2258971DNc(ChooseMusicDataModel chooseMusicDataModel) {
        this.LJ = chooseMusicDataModel;
    }

    public final void LIZ(MusicCollectionFeedResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ChooseMusicDataModel chooseMusicDataModel = this.LJ;
        List<C2259151DNu> listLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = new ArrayList<>();
        }
        for (C2259151DNu c2259151DNu : listLJJLIIIJLJLI) {
            C1DOG c1dog = new C1DOG();
            c1dog.LIZJ = c2259151DNu.LIZ();
            c1dog.LIZ = new LinkedList<>();
            List<Music> listLIZIZ = c2259151DNu.LIZIZ();
            if (listLIZIZ == null) {
                listLIZIZ = new ArrayList<>();
            }
            for (Music music : listLIZIZ) {
                LinkedList<MusicBuzModel> linkedList = c1dog.LIZ;
                Intrinsics.checkNotNull(linkedList);
                Intrinsics.checkNotNull(music);
                linkedList.add(chooseMusicDataModel.gl1(music));
            }
            ArrayList<C1DOG> arrayList = this.LIZLLL;
            Intrinsics.checkNotNull(arrayList);
            arrayList.add(c1dog);
        }
    }
}
