package X;

import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.common.api.inflow.AnchorBenefitResponse;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342540DOf {
    public static Disposable LIZ;
    public static boolean LIZIZ;
    public static C341720DLb LIZJ;
    public static C0DOJ LIZLLL;

    public static void LIZ(Observable observable, C1028340cl3 observer) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZIZ = true;
        LIZ = observable.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(observer, (Observer<AnchorBenefitResponse>) 2), 0), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(observer, (Observer<AnchorBenefitResponse>) 3), 0));
    }
}
