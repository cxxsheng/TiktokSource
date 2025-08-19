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

/* renamed from: X.19Go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21553519Go implements InterfaceC21553119Gk {
    public final long LIZ;
    public final long LIZIZ;
    public final InterfaceC21553919Gs LIZJ;
    public final CompositeDisposable LIZLLL;
    public AbstractC535440KsV LJ;
    public final boolean LJFF;

    @Override // X.InterfaceC21553119Gk
    public final boolean onTriggerAnimation(long j) {
        return false;
    }

    @Override // X.InterfaceC21553119Gk
    public final AbstractC535440KsV LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC21553119Gk
    public final InterfaceC21553119Gk initialize() {
        this.LIZJ.setController(this);
        return this;
    }

    @Override // X.InterfaceC21553119Gk
    public final void stop() {
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC21553119Gk
    public final void start() {
        if (this.LIZLLL.size() == 0) {
            Disposable disposableSubscribe = Observable.interval(this.LIZ, this.LIZIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 155), 61));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LIZLLL.add(disposableSubscribe);
            System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC21553119Gk
    public final void LIZIZ(C535430KsU c535430KsU) {
        this.LJ = c535430KsU;
    }

    public C21553519Go(C939950aSU target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = 1L;
        this.LIZIZ = 10L;
        this.LIZJ = target;
        this.LIZLLL = new CompositeDisposable();
        this.LJFF = true;
    }
}
