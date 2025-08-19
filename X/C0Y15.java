package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowVideoMobEvent;
import java.util.concurrent.Callable;

/* renamed from: X.0Y15, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y15 implements Callable<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewOnClickListenerC873870Y9u b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null) {
            iSearchCommonMobParamProviderLIZ.LIZ().getClass();
        }
        if (((Aweme) this.b.a).getDcmInfo() != null) {
            ((Aweme) this.b.a).getDcmInfo().getDcm();
        }
        ViewOnClickListenerC873870Y9u viewOnClickListenerC873870Y9u = this.b;
        SearchResultShowVideoMobEvent searchResultShowVideoMobEvent = new SearchResultShowVideoMobEvent((Aweme) viewOnClickListenerC873870Y9u.a, viewOnClickListenerC873870Y9u.E);
        searchResultShowVideoMobEvent.LJJIJIIJI(this.b.E.LJII);
        searchResultShowVideoMobEvent.LJJLIIIJL(this.b.E.LJIILLIIL);
        searchResultShowVideoMobEvent.LJJZ(this.b.E.LJFF);
        searchResultShowVideoMobEvent.LJJIJIL(C16EO.LIZIZ((Aweme) this.b.a));
        searchResultShowVideoMobEvent.LJJLIIJ(Integer.valueOf(this.a));
        searchResultShowVideoMobEvent.LJJIJ(((Aweme) this.b.a).getDcmInfo(), false);
        searchResultShowVideoMobEvent.LJ("btm_id", EventTrackingUtils.getBtmMobParam("c451763.d0", this.b.itemView), InterfaceC1992507kW.LIZ);
        searchResultShowVideoMobEvent.post();
        return null;
    }

    public C0Y15(ViewOnClickListenerC873870Y9u viewOnClickListenerC873870Y9u, int i) {
        this.b = viewOnClickListenerC873870Y9u;
        this.a = i;
    }
}
