package X;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259771DQe {
    @JvmStatic
    public static MusicBuzModel LIZ(Music music) {
        Intrinsics.checkNotNullParameter(music, "music");
        MusicBuzModel musicBuzModel = new MusicBuzModel();
        musicBuzModel.setMusicType(MusicBuzModel.MusicType.ONLINE);
        LIZJ(musicBuzModel, music);
        return musicBuzModel;
    }

    @Deprecated(message = "后面不要新建MusicModel了")
    @JvmStatic
    public static MusicBuzModel LIZIZ(MusicModel music) {
        Intrinsics.checkNotNullParameter(music, "music");
        Music musicConvertToMusic = music.convertToMusic();
        Intrinsics.checkNotNullExpressionValue(musicConvertToMusic, "convertToMusic(...)");
        return LIZ(musicConvertToMusic);
    }

    @JvmStatic
    public static ArrayList LIZLLL(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Music music = (Music) it.next();
            MusicBuzModel.Companion.getClass();
            arrayList.add(LIZ(music));
        }
        return arrayList;
    }

    @JvmStatic
    public static void LIZJ(MusicBuzModel musicBuzModel, Music music) {
        MusicBuzModel.CollectionType collectionType;
        Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
        Intrinsics.checkNotNullParameter(music, "music");
        musicBuzModel.setMusic(music);
        if (music.getCollectStatus() == 1) {
            collectionType = MusicBuzModel.CollectionType.COLLECTED;
        } else {
            collectionType = MusicBuzModel.CollectionType.NOT_COLLECTED;
        }
        musicBuzModel.setCollectionType(collectionType);
        if (StringExtKt.isNotNullOrEmpty(music.getPath())) {
            musicBuzModel.setLocalPath(music.getPath());
        }
    }
}
