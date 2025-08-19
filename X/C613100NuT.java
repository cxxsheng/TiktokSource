package X;

import android.graphics.Bitmap;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0NuT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613100NuT {
    public Bitmap LIZIZ;
    public final Set<String> LIZ = new LinkedHashSet();
    public final RecyclerView.RecycledViewPool LIZJ = new RecyclerView.RecycledViewPool();
    public final RecyclerView.RecycledViewPool LIZLLL = new RecyclerView.RecycledViewPool();
    public final C613320Nup LJ = new C612600Ntf<ECVideoPlayer>() { // from class: X.0Nup
    };
    public final C613330Nuq LJFF = new C612600Ntf<TextView>() { // from class: X.0Nuq
    };

    public final void LIZ() {
        this.LIZJ.clear();
        this.LIZLLL.clear();
        C613320Nup c613320Nup = this.LJ;
        Iterator it = c613320Nup.LIZIZ.iterator();
        while (it.hasNext()) {
            ECVideoPlayer eCVideoPlayer = (ECVideoPlayer) it.next();
            eCVideoPlayer.LJIJ();
            eCVideoPlayer.LJIIL();
        }
        for (T t2 : c613320Nup.LIZJ) {
            t2.LJIJ();
            t2.LJIIL();
        }
        this.LIZIZ = null;
    }
}
