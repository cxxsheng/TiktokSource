package X;

import X.AbstractC381960ErX;
import Y.AConsumerS96S0100000_8;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode;
import com.ss.android.ugc.aweme.socialrelation.read.query.LocalQueryImpl;
import com.ss.android.ugc.aweme.socialrelation.read.query.NetworkQueryImpl;
import io.reactivex.Observable;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0EtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C383100EtN<P extends AbstractC381960ErX, T> implements InterfaceC383160EtT<P, T>, InterfaceC383150EtS<P, T>, InterfaceC383140EtR<P, T> {
    public final /* synthetic */ InterfaceC383150EtS<P, T> LIZ;
    public final /* synthetic */ InterfaceC383140EtR<P, T> LIZIZ;
    public final InterfaceC383120EtP<P, T> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC383140EtR
    public final InterfaceC383090EtM<C382600EsZ<T>> LIZ(P params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZIZ.LIZ(params);
    }

    @Override // X.InterfaceC383150EtS
    public final C382600EsZ LIZIZ(C381860ErN params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LIZIZ(params);
    }

    @Override // X.InterfaceC383150EtS
    public final InterfaceC383090EtM LIZLLL(C381860ErN params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LIZLLL(params);
    }

    @Override // X.InterfaceC383150EtS
    public final C382600EsZ LJ(C381860ErN params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LJ(params);
    }

    public C383100EtN(InterfaceC383120EtP<P, T> dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        LocalQueryImpl localQueryImpl = new LocalQueryImpl(dataProvider, true);
        NetworkQueryImpl networkQueryImpl = new NetworkQueryImpl(dataProvider, true);
        this.LIZ = localQueryImpl;
        this.LIZIZ = networkQueryImpl;
        this.LIZJ = dataProvider;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (C383100EtN<AbstractC381960ErX, Object>) 397));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (C383100EtN<AbstractC381960ErX, Object>) 398));
    }

    @Override // X.InterfaceC383160EtT
    public final C382940Et7 LIZJ(final AbstractC381960ErX params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Observable<C382600EsZ<T>> observableLIZ = ((LocalQueryImpl) this.LIZLLL.getValue()).LIZ(params);
        Observable<T> observableDoOnSubscribe = Observable.defer(new Callable(this) { // from class: X.0EtO
            public final /* synthetic */ C383100EtN<AbstractC381960ErX, Object> a;

            {
                this.a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return observableLIZ.concatWith(((C383130EtQ) ((NetworkQueryImpl) this.a.LJ.getValue()).LIZ(params)).LIZ);
            }
        }).doOnNext(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(objectRef, (Ref.ObjectRef<PointerHoverIconModifierNode>) 369), 35)).doOnSubscribe(new AConsumerS96S0100000_8(new ALambdaS231S0300000_8(objectRef, (Ref.ObjectRef<C194804113f>) this, (C383100EtN<AbstractC381960ErX, Object>) params, (AbstractC381960ErX) 36), 35));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        return new C382940Et7(observableDoOnSubscribe);
    }
}
