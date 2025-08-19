package X;

import Y.AActionS579S0100000_15;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0PWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650560PWx extends C1627510sLS {
    public static final /* synthetic */ int e = 0;
    public InterfaceC650530PWu b;
    public InterfaceC651310PZu c;
    public final CompositeDisposable d;

    public C650560PWx() throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        Disposable disposableSubscribe = Yk1().subscribe(new AActionS579S0100000_15(this, 11));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
    }
}
