package X;

import Y.ARunnableS175S0200000_44;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import t.TimonTransmit;

/* renamed from: X.19ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21607919ac implements SingleObserver<String> {
    public final /* synthetic */ Exception a;
    public final /* synthetic */ C21606819aR b;

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        this.b.G.add(disposable);
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        CrashlyticsWrapper.logException(th);
        DiggAnimationView diggAnimationView = this.b.r;
        if (diggAnimationView != null) {
            TimonTransmit.android_view_View_postDelayed(diggAnimationView, new ARunnableS175S0200000_44(this, this.a, 29), 500L);
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(String str) {
        Aweme aweme = this.b.d;
        if (aweme != null && aweme.getAwemeType() != 34) {
            C21606819aR c21606819aR = this.b;
            c21606819aR.LJIL(c21606819aR.d.getAid(), this.b.d, 1);
        }
    }

    public C21607919ac(C21606819aR c21606819aR, Exception exc) {
        this.b = c21606819aR;
        this.a = exc;
    }
}
