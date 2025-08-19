package X;

import com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Alp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193221Alp extends BaseLunaLaunchLogParams {
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public String LJIIIZ;
    public final String LJIIJ;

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
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final Integer LJFF() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final String LJI() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final HashMap<String, String> LJIIIIZZ() throws JSONException {
        HashMap<String, String> mapLJIIIIZZ = super.LJIIIIZZ();
        mapLJIIIIZZ.put("music_id", this.LJFF);
        mapLJIIIIZZ.put("playlist_id", this.LIZLLL);
        mapLJIIIIZZ.put("is_from_shoot_guide", this.LJIIJ);
        return mapLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
    public final void LJII(String str) {
        this.LJIIIZ = str;
    }

    public C2193221Alp(String playListId, Integer num, String groupId, String musicId, String str, String str2, String isShootGuide, int i) {
        musicId = (i & 4) != 0 ? "" : musicId;
        str = (i & 8) != 0 ? null : str;
        str2 = (i & 16) != 0 ? null : str2;
        num = (i & 32) != 0 ? null : num;
        isShootGuide = (i & 128) != 0 ? "0" : isShootGuide;
        Intrinsics.checkNotNullParameter(playListId, "playListId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(isShootGuide, "isShootGuide");
        this.LIZLLL = playListId;
        this.LJ = groupId;
        this.LJFF = musicId;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = num;
        this.LJIIIZ = null;
        this.LJIIJ = isShootGuide;
    }
}
