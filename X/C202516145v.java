package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.network.SameAuthorDataSource$doLoad$2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.145v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202516145v implements InterfaceC2386409Gp<C202515145u, FeedItemList> {
    public int LIZJ;
    public String LIZLLL;
    public int LJI;
    public Aweme LJIIIZ;
    public int LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public C202515145u LJIILIIL;
    public final Integer LIZ = 15;
    public String LIZIZ = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJII = "";
    public String LJIIIIZZ = "";

    @Override // X.InterfaceC2386409Gp
    public final void LIZ() {
        C08EL.LIZ.clear();
    }

    @Override // X.InterfaceC2386409Gp
    public final Object loadMore(Continuation<? super FeedItemList> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SameAuthorDataSource$doLoad$2(this, false, null), continuation);
    }

    public C202516145v(int i) {
    }

    @Override // X.InterfaceC2386409Gp
    public final Object LIZIZ(C202515145u c202515145u, Continuation<? super FeedItemList> continuation) {
        C202515145u c202515145u2 = c202515145u;
        this.LIZIZ = c202515145u2.LIZ;
        this.LIZLLL = c202515145u2.LIZIZ;
        this.LIZJ = 0;
        this.LJ = c202515145u2.LIZJ;
        this.LJFF = c202515145u2.LIZLLL;
        this.LJI = c202515145u2.LJ;
        this.LJII = c202515145u2.LJI;
        this.LJIIIIZZ = c202515145u2.LJII;
        this.LJIIIZ = c202515145u2.LJIIIIZZ;
        this.LJIIJ = c202515145u2.LJIIJJI;
        this.LJIIJJI = c202515145u2.LJIIL;
        this.LJIIL = c202515145u2.LJIILIIL;
        this.LJIILIIL = c202515145u2;
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SameAuthorDataSource$doLoad$2(this, true, null), continuation);
    }
}
