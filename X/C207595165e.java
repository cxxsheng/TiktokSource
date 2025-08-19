package X;

import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207595165e {
    public int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final long LJFF;
    public final String LJI;
    public final String LJII;
    public boolean LJIIIIZZ;

    public C207595165e() {
        this(0, 0L, null, 0, 0, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public C207595165e(int i, long j, String url, int i2, int i3, String str, String str2, String str3, int i4) {
        i = (i4 & 1) != 0 ? 0 : i;
        url = (i4 & 2) != 0 ? "" : url;
        str = (i4 & 4) != 0 ? "" : str;
        i2 = (i4 & 8) != 0 ? 0 : i2;
        i3 = (i4 & 16) != 0 ? 0 : i3;
        j = (i4 & 32) != 0 ? 0L : j;
        str2 = (i4 & 64) != 0 ? "" : str2;
        str3 = (i4 & 128) != 0 ? "" : str3;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = i;
        this.LIZIZ = url;
        this.LIZJ = str;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = j;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = false;
    }
}
