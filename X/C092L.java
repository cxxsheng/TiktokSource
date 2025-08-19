package X;

import Y.AObjectS144S0100000_4;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.092L, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092L extends LandscapeActivityBasePresenter {
    public static final /* synthetic */ int l = 0;
    public LandscapeFeedItem h;
    public boolean i;
    public final CompositeDisposable g = new CompositeDisposable();
    public final AObjectS144S0100000_4 j = new AObjectS144S0100000_4(this, BalanceExecutionNormalLow.ID);
    public final AObjectS144S0100000_4 k = new AObjectS144S0100000_4(this, 159);

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        V().B.removeObserver(this.k);
        V().B.observe(getQContext().lifecycleOwner(), this.k);
    }

    public final void b0() {
        this.i = false;
        V().G.postValue(new C092M(0));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        V().B.removeObserver(this.k);
        V().E.removeObserver(this.j);
        this.g.dispose();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0(com.ss.android.ugc.aweme.feed.model.Aweme r23, X.C2311308uq r24) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C092L.c0(com.ss.android.ugc.aweme.feed.model.Aweme, X.08uq):void");
    }
}
