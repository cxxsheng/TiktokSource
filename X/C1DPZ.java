package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DPZ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DPZ {
    public static final MusicBuzModel LIZIZ(C532600Knv c532600Knv) {
        String str;
        Intrinsics.checkNotNullParameter(c532600Knv, "<this>");
        Music music = new Music();
        String str2 = c532600Knv.LJ;
        String str3 = c532600Knv.LIZLLL;
        String str4 = c532600Knv.LIZIZ;
        long j = c532600Knv.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(j);
        music.setLocalMusicId(StringBuilderCache.release(sb).hashCode());
        music.setMusicName(c532600Knv.LIZ);
        music.setMusicStatus(1);
        music.setAlbum(c532600Knv.LIZIZ);
        if (Intrinsics.areEqual("<unknown>", c532600Knv.LIZLLL)) {
            str = "unknown";
        } else {
            str = c532600Knv.LIZLLL;
        }
        music.setAuthorName(str);
        music.setPlayUrl(new UrlModel());
        music.setCollectStatus(0);
        music.setDuration(((int) c532600Knv.LJFF) / 1000);
        MusicBuzModel.Companion.getClass();
        MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(music);
        musicBuzModelLIZ.setLocalPath(c532600Knv.LJII);
        musicBuzModelLIZ.setMusicType(MusicBuzModel.MusicType.LOCAL);
        musicBuzModelLIZ.setLocalAlbumID(c532600Knv.LIZJ);
        musicBuzModelLIZ.setFrom(c532600Knv.LJIIIIZZ);
        return musicBuzModelLIZ;
    }

    public static final void LIZ(C532600Knv c532600Knv, C703610Rc4 c703610Rc4) {
        Intrinsics.checkNotNullParameter(c532600Knv, "<this>");
        if (c703610Rc4 == null) {
            return;
        }
        c532600Knv.LIZ = c703610Rc4.LIZ;
        c532600Knv.LIZJ = c703610Rc4.LIZJ;
        c532600Knv.LIZIZ = c703610Rc4.LIZIZ;
        c532600Knv.LIZLLL = c703610Rc4.LIZLLL;
        c532600Knv.LJ = c703610Rc4.LJ;
        c532600Knv.LJFF = c703610Rc4.LJFF;
        c532600Knv.LJI = c703610Rc4.LJI;
        c532600Knv.LJII = c703610Rc4.LJII;
    }
}
