package X;

import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.android.editor.components.base.model.MusicType;
import com.ss.ugc.android.editor.components.base.model.SelectedMusicInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SGV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SGV {
    @JvmStatic
    public static SelectedMusicInfo LIZ(AVChooseMusicResult avMusic) {
        String str;
        String musicId;
        Intrinsics.checkNotNullParameter(avMusic, "avMusic");
        AVMusic music = avMusic.getMusic();
        String str2 = "";
        if (music == null || (str = music.musicName) == null) {
            str = "";
        }
        String musicLocalPath = avMusic.getMusicLocalPath();
        if (musicLocalPath != null) {
            str2 = musicLocalPath;
        }
        AVMusic music2 = avMusic.getMusic();
        if (music2 != null) {
            musicId = music2.getMusicId();
        } else {
            musicId = null;
        }
        return new SelectedMusicInfo(str, str2, musicId, MusicType.SONG);
    }
}
