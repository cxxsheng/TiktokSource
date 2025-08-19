package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695330R9c {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final long LIZ(AVMusic music, String str) {
        Intrinsics.checkNotNullParameter(music, "music");
        return LIZIZ(music.getPresenterDuration(), str, music);
    }

    public static long LIZIZ(long j, String str, AVMusic aVMusic) {
        String musicId;
        long jLJJJJZI = C2317371Fga.LJII.LJJJJZI(aVMusic, str);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicDurationResolver realDuration=");
        sb.append(jLJJJJZI);
        sb.append(" presenterDuration=");
        sb.append(j);
        sb.append(" musicId=");
        if (aVMusic != null) {
            musicId = aVMusic.getMusicId();
        } else {
            musicId = null;
        }
        sb.append(musicId);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        if (j <= 0 || Math.abs(jLJJJJZI - j) < 1000) {
            return jLJJJJZI;
        }
        return j;
    }
}
