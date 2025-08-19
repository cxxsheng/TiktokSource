package X;

import com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Aqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196401Aqx extends BaseLunaLaunchLogParams {
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final HashMap<String, String> LJIILIIL;

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final HashMap<String, String> LIZIZ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LIZJ() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LIZLLL() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LJ() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final Integer LJFF() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LJI() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final HashMap<String, String> LJIIIIZZ() throws JSONException {
        HashMap<String, String> mapLJIIIIZZ = super.LJIIIIZZ();
        mapLJIIIIZZ.put("music_id", this.LIZLLL);
        mapLJIIIIZZ.put("mv_id", this.LJFF);
        mapLJIIIIZZ.put("meta_song_id", this.LJ);
        String str = this.LJIIL;
        if (str != null) {
            mapLJIIIIZZ.put("rec_extra", str);
        }
        String str2 = this.LJIIJJI;
        if (str2 != null) {
            mapLJIIIIZZ.put("is_pgc_music_detail", str2);
        }
        return mapLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final void LJII(String str) {
        this.LJIIJ = str;
    }

    public C2196401Aqx(String musicId, String metaSongId, String mvId, String groupId, String str, String str2, int i) {
        str = (i & 256) != 0 ? null : str;
        str2 = (i & 512) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        this.LIZLLL = musicId;
        this.LJ = metaSongId;
        this.LJFF = mvId;
        this.LJI = groupId;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = str;
        this.LJIIL = str2;
        this.LJIILIIL = null;
    }
}
