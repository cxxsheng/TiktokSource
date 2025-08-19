package X;

import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723090SHw {
    public final AVMusic LIZ;
    public final List<Float> LIZIZ;
    public final InfiniMusicPlayInfo LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C723090SHw) {
            return CheckNpe.checkEqual(((C723090SHw) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniMusicInfo:%s,%s,%s", LIZIZ());
    }

    public static C723090SHw LIZ(C723090SHw c723090SHw) {
        AVMusic music = c723090SHw.LIZ;
        List<Float> musicWaveBean = c723090SHw.LIZIZ;
        InfiniMusicPlayInfo playInfo = c723090SHw.LIZJ;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(musicWaveBean, "musicWaveBean");
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        return new C723090SHw(music, musicWaveBean, playInfo);
    }

    public C723090SHw(AVMusic music, List<Float> musicWaveBean, InfiniMusicPlayInfo playInfo) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(musicWaveBean, "musicWaveBean");
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        this.LIZ = music;
        this.LIZIZ = musicWaveBean;
        this.LIZJ = playInfo;
    }
}
