package X;

import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartSessionCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2281911EDi {
    public final String LIZ;
    public final boolean LIZIZ;
    public volatile String LIZJ;
    public final HashMap<String, MusicChartSessionCache> LIZLLL;
    public final Set<String> LJ;
    public HashMap<String, MusicChartSessionCache> LJFF;
    public LinkedHashMap<String, C1339190kqQ> LJI;

    public final synchronized LinkedHashMap<String, C1339190kqQ> LIZJ() {
        return this.LJI;
    }

    public final synchronized void LJ(LinkedHashMap<String, C1339190kqQ> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJI = list;
    }

    public final synchronized void LJFF(String ownerId) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        this.LJ.remove(ownerId);
    }

    public final synchronized MusicChartSessionCache LIZ(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        return this.LIZLLL.get(musicId);
    }

    public final synchronized MusicChartSessionCache LIZIZ(String awemeId) {
        MusicChartSessionCache musicChartSessionCache;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        HashMap<String, MusicChartSessionCache> map = this.LJFF;
        if (map != null) {
            musicChartSessionCache = map.get(awemeId);
        } else {
            musicChartSessionCache = null;
        }
        return musicChartSessionCache;
    }

    public final synchronized void LIZLLL(String ownerId) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        if (!this.LJ.contains(ownerId)) {
            this.LJ.add(ownerId);
        }
    }

    public C2281911EDi(String sessionId, boolean z, String str) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = sessionId;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = new HashMap<>();
        this.LJ = new LinkedHashSet();
    }
}
