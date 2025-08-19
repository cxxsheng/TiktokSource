package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusic;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.SimpleMusic;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGI, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RGI {
    public final RecommendMusic LIZ;
    public final SimpleMusic LIZIZ;
    public int LIZJ = -1;
    public int LIZLLL = -1;
    public boolean LJ = true;
    public MusicModel LJFF;
    public Music LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RGI)) {
            return false;
        }
        C0RGI c0rgi = (C0RGI) obj;
        return Intrinsics.areEqual(this.LIZ, c0rgi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rgi.LIZIZ);
    }

    public final int hashCode() {
        RecommendMusic recommendMusic = this.LIZ;
        int iHashCode = (recommendMusic == null ? 0 : recommendMusic.hashCode()) * 31;
        SimpleMusic simpleMusic = this.LIZIZ;
        return iHashCode + (simpleMusic != null ? simpleMusic.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendMusicData(recommendMusic=");
        sb.append(this.LIZ);
        sb.append(", softBindMusic=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Music LIZ() {
        Music music;
        Music musicInfo;
        ArrayList<Music> musicList;
        RecommendMusic recommendMusic = this.LIZ;
        if (recommendMusic == null || (musicList = recommendMusic.getMusicList()) == null || (music = (Music) CollectionsKt___CollectionsKt.firstOrNull((List) musicList)) == null) {
            music = null;
        }
        SimpleMusic simpleMusic = this.LIZIZ;
        if (simpleMusic != null && (musicInfo = simpleMusic.getMusicInfo()) != null) {
            return musicInfo;
        }
        return music;
    }

    public final MusicModel LIZIZ() {
        MusicModel musicModelConvertToMusicModel;
        if (this.LJFF == null) {
            Music musicLIZ = LIZ();
            if (musicLIZ != null) {
                musicModelConvertToMusicModel = musicLIZ.convertToMusicModel();
            } else {
                musicModelConvertToMusicModel = null;
            }
            this.LJFF = musicModelConvertToMusicModel;
        }
        return this.LJFF;
    }

    public final ArrayList<Music> LIZJ() {
        Music musicInfo;
        ArrayList<Music> musicList;
        Music music;
        ArrayList<Music> arrayList = new ArrayList<>();
        SimpleMusic simpleMusic = this.LIZIZ;
        if (simpleMusic != null && (musicInfo = simpleMusic.getMusicInfo()) != null) {
            arrayList.add(musicInfo);
        } else {
            musicInfo = null;
        }
        RecommendMusic recommendMusic = this.LIZ;
        if (recommendMusic == null || (musicList = recommendMusic.getMusicList()) == null || (music = (Music) CollectionsKt___CollectionsKt.firstOrNull((List) musicList)) == null || (musicInfo != null && musicInfo.getId() == music.getId())) {
            return arrayList;
        }
        arrayList.add(music);
        return arrayList;
    }

    public C0RGI(RecommendMusic recommendMusic, SimpleMusic simpleMusic) {
        this.LIZ = recommendMusic;
        this.LIZIZ = simpleMusic;
    }
}
