package X;

import Y.AConsumerS131S0100000_44;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19HB, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19HB implements InterfaceC21553819Gr {
    public static final /* synthetic */ int LIZLLL = 0;
    public final long LIZ;
    public final C19HD LIZIZ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();

    @Override // X.InterfaceC21553819Gr
    public final void release() {
        this.LIZJ.clear();
    }

    @Override // X.InterfaceC21553819Gr
    public final void stop() {
        this.LIZJ.clear();
    }

    @Override // X.InterfaceC21553819Gr
    public final void start() {
        if (this.LIZJ.size() == 0) {
            Disposable disposableSubscribe = Observable.timer(this.LIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 148), 59));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LIZJ.add(disposableSubscribe);
        }
    }

    public C19HB(long j, C19HD c19hd) {
        this.LIZ = j;
        this.LIZIZ = c19hd;
    }
}
