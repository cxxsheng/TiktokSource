package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.skylight.SkyLightReq;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.141R, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C141R<T> {
    Observable<C141T> LIZ(C141A c141a);

    boolean LIZIZ();

    void LIZJ(Object obj, C141A c141a);

    void LIZLLL();

    C142A LJ(C142A c142a, C141Y c141y);

    C142F LJFF(C141Y c141y, boolean z);

    void LJI(C202396141f c202396141f);

    RecyclerView.ViewHolder LJII(ViewGroup viewGroup, int i, C143G c143g);

    boolean LJIIIIZZ(List<String> list);

    boolean LJIIIZ();

    List<SecType> LJIIJ();

    Observable<C141T> LJIIJJI(C141A c141a);

    void LJIIL(List<? extends C141Y> list);

    C141B LJIILIIL(SkyLightReq skyLightReq, Object obj, C141A c141a);

    void LJIILJJIL(C141Y c141y, C202424142h c202424142h, C142A c142a);

    SkyLightReq LJIILL();

    boolean LJIILLIIL();

    void LJIIZILJ(C141Y c141y, C202424142h c202424142h);

    boolean LJIJ();

    int LJIJI(C141Y c141y);

    List<C141Y> currentData();

    boolean hasMore();
}
