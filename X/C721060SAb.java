package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0SAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721060SAb {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(AVMusic aVMusic, String str) {
        if (str == null) {
            return 0;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) && aVMusic != null && Integer.valueOf(aVMusic.duration) != null) {
            return aVMusic.duration;
        }
        int[] iArr = new int[10];
        int audioFileInfo = VEUtils.getAudioFileInfo(str, iArr);
        if (audioFileInfo == 0) {
            return iArr[3];
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicUtil#getMusicDuration#VEUtils.getAudioFileInfo(path, audioInfo) ret is ");
        sb.append(audioFileInfo);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            return -1;
        }
        return FileMetaInfoQueryManager.LJIIJ(17, str);
    }

    @JvmStatic
    public static final int LIZIZ(String str, Music music) {
        if (str == null) {
            return 0;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) && music != null && Integer.valueOf(music.getDuration()) != null) {
            return music.getDuration() * 1000;
        }
        int[] iArr = new int[10];
        int audioFileInfo = VEUtils.getAudioFileInfo(str, iArr);
        if (audioFileInfo == 0) {
            return iArr[3];
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicUtil#getMusicDuration#VEUtils.getAudioFileInfo(path, audioInfo) ret is ");
        sb.append(audioFileInfo);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            return -1;
        }
        return FileMetaInfoQueryManager.LJIIJ(17, str);
    }
}
