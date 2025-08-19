package X;

import com.ss.android.ugc.aweme.music.model.KtvMusic;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260211DRw {
    public static final int LIZ(Music music) {
        Intrinsics.checkNotNullParameter(music, "<this>");
        if (music.getKtvMusic() != null) {
            KtvMusic ktvMusic = music.getKtvMusic();
            Intrinsics.checkNotNull(ktvMusic);
            if (ktvMusic.getDuration() > 0) {
                KtvMusic ktvMusic2 = music.getKtvMusic();
                Intrinsics.checkNotNull(ktvMusic2);
                return Math.min(ktvMusic2.getDuration(), music.getShootDuration() * 1000);
            }
        }
        return music.getShootDuration() * 1000;
    }

    public static final boolean LIZIZ(Music music) {
        Intrinsics.checkNotNullParameter(music, "<this>");
        if (music.getKtvMusic() != null) {
            KtvMusic ktvMusic = music.getKtvMusic();
            Intrinsics.checkNotNull(ktvMusic);
            if (ktvMusic.isFull() && music.getShootDuration() >= music.getDuration()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
