package X;

import com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.1AqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196111AqU extends BaseLunaLaunchLogParams {
    public String LIZLLL = null;
    public String LJ = null;
    public Integer LJFF = null;
    public final Long LJI;
    public final Long LJII;
    public final String LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LJ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final Integer LJFF() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LJI() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final HashMap<String, String> LJIIIIZZ() throws JSONException {
        HashMap<String, String> mapLJIIIIZZ = super.LJIIIIZZ();
        Long l = this.LJI;
        if (l != null) {
            mapLJIIIIZZ.put("collect_music_num", String.valueOf(l.longValue()));
        }
        Long l2 = this.LJII;
        if (l2 != null) {
            mapLJIIIIZZ.put("luna_music_num", String.valueOf(l2.longValue()));
        }
        String str = this.LJIIIIZZ;
        if (str != null) {
            mapLJIIIIZZ.put("music_collection_type", str);
        }
        return mapLJIIIIZZ;
    }

    public C2196111AqU(Long l, Long l2, String str) {
        this.LJI = l;
        this.LJII = l2;
        this.LJIIIIZZ = str;
    }
}
