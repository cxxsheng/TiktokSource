package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R2S, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R2S {
    public final String LIZ;
    public final Effect LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public int LJFF;
    public int LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public C0R2S() {
        this(null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public C0R2S(String str, Effect effect, String str2, String str3, String str4, String themeName, String str5, int i) {
        str = (i & 1) != 0 ? null : str;
        effect = (i & 2) != 0 ? null : effect;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 16) != 0 ? null : str4;
        themeName = (i & 128) != 0 ? "" : themeName;
        str5 = (i & 256) != 0 ? "" : str5;
        Intrinsics.checkNotNullParameter(themeName, "themeName");
        this.LIZ = str;
        this.LIZIZ = effect;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = 0;
        this.LJI = 0;
        this.LJII = themeName;
        this.LJIIIIZZ = str5;
    }
}
