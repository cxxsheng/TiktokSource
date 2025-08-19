package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.network.SearchTagDataSource$doLoad$2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.145w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202517145w implements InterfaceC2386409Gp<C202515145u, FeedItemList> {
    public String LIZJ;
    public int LJFF;
    public Aweme LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public C202515145u LJIIL;
    public final Integer LIZ = 15;
    public String LIZIZ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJI = "";
    public String LJII = "";

    @Override // X.InterfaceC2386409Gp
    public final void LIZ() {
    }

    @Override // X.InterfaceC2386409Gp
    public final Object loadMore(Continuation<? super FeedItemList> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SearchTagDataSource$doLoad$2(this, null), continuation);
    }

    @Override // X.InterfaceC2386409Gp
    public final Object LIZIZ(C202515145u c202515145u, Continuation<? super FeedItemList> continuation) {
        C202515145u c202515145u2 = c202515145u;
        this.LIZIZ = c202515145u2.LIZ;
        this.LIZJ = c202515145u2.LIZIZ;
        this.LIZLLL = c202515145u2.LIZJ;
        this.LJ = c202515145u2.LIZLLL;
        this.LJFF = c202515145u2.LJ;
        this.LJI = c202515145u2.LJI;
        this.LJII = c202515145u2.LJII;
        this.LJIIIIZZ = c202515145u2.LJIIIIZZ;
        this.LJIIIZ = c202515145u2.LJIIJJI;
        this.LJIIJ = c202515145u2.LJIIL;
        this.LJIIJJI = c202515145u2.LJIILIIL;
        this.LJIIL = c202515145u2;
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SearchTagDataSource$doLoad$2(this, null), continuation);
    }
}
