package X;

import Y.AFunctionS443S0100000_9;
import Y.AOSubscribeS762S0100000_9;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC413480G3b<RESP, V> extends AbstractC413570G3k<V> {
    public final Function0<C0GDR> LIZ;
    public final Function0<String> LIZIZ;

    @Override // X.C0G4Y
    public final Observable<V> LJFF() {
        Observable observableCreate = Observable.create(new AOSubscribeS762S0100000_9(this, 22));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable<V> map = observableCreate.map(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(this, (AbstractC413480G3b<Object, Object>) 1177), 25));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC413480G3b(Function0<? extends C0GDR> effectPlatform, Function0<String> panelSupplier) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panelSupplier, "panelSupplier");
        this.LIZ = effectPlatform;
        this.LIZIZ = panelSupplier;
    }
}
