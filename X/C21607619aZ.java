package X;

import Y.ARunnableS175S0200000_44;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import t.TimonTransmit;

/* renamed from: X.19aZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21607619aZ implements SingleObserver<String> {
    public final /* synthetic */ Exception a;
    public final /* synthetic */ C21607119aU b;

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        this.b.D.add(disposable);
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        C1278390jGM.LIZIZ("FeedDiggPresenter", th.getMessage(), th);
        TimonTransmit.android_view_View_postDelayed(this.b.b.LJIIJ(R.id.f6f).LJJIJIL(), new ARunnableS175S0200000_44(this, this.a, 27), 500L);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(String str) {
        String aid;
        Aweme aweme = this.b.h;
        if (aweme != null && aweme.getAwemeType() != 34) {
            C21607119aU c21607119aU = this.b;
            if (c21607119aU.h.getAid() == null) {
                aid = "";
            } else {
                aid = this.b.h.getAid();
            }
            c21607119aU.LJJLIL(aid, this.b.h, 1);
        }
    }

    public C21607619aZ(C21607119aU c21607119aU, Exception exc) {
        this.b = c21607119aU;
        this.a = exc;
    }
}
