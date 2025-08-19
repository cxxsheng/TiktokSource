package Y;

import X.C705402iP;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public class ACallableS430S0100000_43 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$0(ACallableS430S0100000_43 aCallableS430S0100000_43) {
        return ((Function0) aCallableS430S0100000_43.l0).invoke();
    }

    public static final /* synthetic */ Object call$1(ACallableS430S0100000_43 aCallableS430S0100000_43) {
        return ((Function0) aCallableS430S0100000_43.l0).invoke();
    }

    public static final /* synthetic */ Object call$3(ACallableS430S0100000_43 aCallableS430S0100000_43) {
        return ((Function0) aCallableS430S0100000_43.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS430S0100000_43 aCallableS430S0100000_43) {
        Single single = (Single) aCallableS430S0100000_43.l0;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        return Observable.concat(single.toObservable(), Observable.never()).doOnNext(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(objectRef, 65), 225)).doOnDispose(new AActionS602S0100000_43(objectRef, 16));
    }

    public ACallableS430S0100000_43(Single single, int i) {
        this.$t = i;
        this.l0 = single;
    }

    public ACallableS430S0100000_43(AObjectS511S0100000_32 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS430S0100000_43(C705402iP function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS430S0100000_43(AObjectS104S1100000_43 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
