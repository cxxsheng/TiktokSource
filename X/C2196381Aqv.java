package X;

import com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Aqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196381Aqv extends BaseLunaLaunchLogParams {
    public final String LIZLLL;
    public final String LJ;
    public String LJFF;
    public String LJI;
    public Integer LJII;
    public final String LJIIIIZZ;
    public String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final HashMap<String, String> LJIIL;

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final HashMap<String, String> LIZIZ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LIZJ() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LJ() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final Integer LJFF() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LJI() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final HashMap<String, String> LJIIIIZZ() throws JSONException {
        HashMap<String, String> mapLJIIIIZZ = super.LJIIIIZZ();
        mapLJIIIIZZ.put("music_id", this.LIZLLL);
        mapLJIIIIZZ.put("meta_song_id", this.LJIIIIZZ);
        String str = this.LJIIJJI;
        if (str != null) {
            mapLJIIIIZZ.put("rec_extra", str);
        }
        String str2 = this.LJIIJ;
        if (str2 != null) {
            mapLJIIIIZZ.put("is_pgc_music_detail", str2);
        }
        return mapLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final void LJII(String str) {
        this.LJIIIZ = str;
    }

    public C2196381Aqv(String musicId, String groupId, String str, String str2, Integer num, String metaSongId, String str3, String str4, String str5, HashMap map, int i) {
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        num = (i & 16) != 0 ? null : num;
        str3 = (i & 64) != 0 ? null : str3;
        str4 = (i & 128) != 0 ? null : str4;
        str5 = (i & 256) != 0 ? null : str5;
        map = (i & 512) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        this.LIZLLL = musicId;
        this.LJ = groupId;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = num;
        this.LJIIIIZZ = metaSongId;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = map;
    }
}
