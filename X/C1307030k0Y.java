package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.teen.TeenBlockItem;
import com.ss.android.ugc.aweme.teen.discovery.api.RecentWatchApi;
import com.ss.android.ugc.aweme.teen.discovery.model.RecentWatchResponse;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307030k0Y extends AbstractC1307110k0g {
    public final MutableLiveData<TeenBlockItem> e = new MutableLiveData<>();
    public boolean f = true;

    public final void Yk1() {
        RecentWatchApi.IRecentWatchApi iRecentWatchApi;
        this.a.setValue(Boolean.TRUE);
        if (this.f) {
            Object value = RecentWatchApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            iRecentWatchApi = (RecentWatchApi.IRecentWatchApi) value;
        } else {
            Object value2 = RecentWatchApi.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            iRecentWatchApi = (RecentWatchApi.IRecentWatchApi) value2;
        }
        this.f = false;
        iRecentWatchApi.getRecentWatch().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<RecentWatchResponse>() { // from class: X.0k0Z
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.a.setValue(Boolean.FALSE);
                this.a.c.setValue(-2);
            }

            @Override // io.reactivex.Observer
            public final void onNext(RecentWatchResponse recentWatchResponse) {
                RecentWatchResponse t2 = recentWatchResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                this.a.a.setValue(Boolean.FALSE);
                this.a.e.setValue(t2.getRecentWatch());
                this.a.c.setValue(0);
            }
        });
    }
}
