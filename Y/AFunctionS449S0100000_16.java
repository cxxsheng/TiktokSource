package Y;

import X.C1339120kqJ;
import X.C1G59;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;

/* loaded from: classes9.dex */
public class AFunctionS449S0100000_16 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$10(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$11(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$12(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$13(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$14(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$2(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$3(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$4(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$5(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$6(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$7(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$8(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$9(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Function1) aFunctionS449S0100000_16.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            case 5:
                return apply$5(this, obj);
            case 6:
                return apply$6(this, obj);
            case 7:
                return apply$7(this, obj);
            case 8:
                return apply$8(this, obj);
            case 9:
                return apply$9(this, obj);
            case 10:
                return apply$10(this, obj);
            case 11:
                return apply$11(this, obj);
            case 12:
                return apply$12(this, obj);
            case 13:
                return apply$13(this, obj);
            case 14:
                return apply$14(this, obj);
            case 15:
                return apply$15(this, obj);
            case 16:
                return apply$16(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS449S0100000_16(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AFunctionS449S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object apply$16(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        return ((Observable) obj).flatMap(new AFunctionS449S0100000_16((ObservableOnSubscribe) aFunctionS449S0100000_16.l0, 15));
    }

    public static final Object apply$15(AFunctionS449S0100000_16 aFunctionS449S0100000_16, Object obj) {
        ObservableOnSubscribe observableOnSubscribe = (ObservableOnSubscribe) aFunctionS449S0100000_16.l0;
        Throwable th = (Throwable) obj;
        if (!(th instanceof TimeoutCancellationException) && !(th instanceof TimeoutException)) {
            return Observable.error(th);
        }
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "PhotoShoot", "shotScreenForExtractFrame single timeout retry");
        return Observable.create(observableOnSubscribe);
    }
}
