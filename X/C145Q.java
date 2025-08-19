package X;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import java.util.ArrayList;

/* renamed from: X.145Q, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C145Q {
    public boolean LIZIZ;
    public long LIZJ;
    public ArrayList<AwemeRawAd> LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public long LJIIJJI;
    public boolean LJIIL;
    public final ISimPlayer LIZ = ISimPlayerService.Companion.get().createPlayer();
    public String LIZLLL = "";

    public final AwemeRawAd LIZ() {
        ArrayList<AwemeRawAd> arrayList = this.LJ;
        if (arrayList != null) {
            return arrayList.get(this.LJIIJ);
        }
        return null;
    }

    public final void LIZJ() {
        this.LIZIZ = false;
        this.LIZ.stop();
        this.LIZJ = 0L;
    }

    public final int LIZIZ() {
        long jCurrentTimeMillis = 0;
        if (this.LIZJ > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        }
        return (int) jCurrentTimeMillis;
    }
}
