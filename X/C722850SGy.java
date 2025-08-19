package X;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722850SGy {
    public static final Set<Music> LIZ = new LinkedHashSet();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();

    public static void LIZ(Music music) {
        Intrinsics.checkNotNullParameter(music, "music");
        LIZ.add(music);
    }

    public static void LIZIZ(AVMusic avMusic) {
        Music musicConvertToMusic;
        Intrinsics.checkNotNullParameter(avMusic, "avMusic");
        MusicModel musicModelLJIIL = C2268221DjV.LIZ().LJLJLLL().LJIIL(avMusic);
        if (musicModelLJIIL != null && (musicConvertToMusic = musicModelLJIIL.convertToMusic()) != null) {
            LIZ.add(musicConvertToMusic);
        }
    }

    public static List LIZJ(List musicIds) {
        Intrinsics.checkNotNullParameter(musicIds, "musicIds");
        if (!LIZ.isEmpty() && !musicIds.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : musicIds) {
                Iterator<Music> it = LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Music next = it.next();
                        if (Intrinsics.areEqual(next.getMid(), obj)) {
                            if (next != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }
}
