package X;

import Y.AActionS571S0100000_3;
import android.view.View;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS6S0300100_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07WN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07WN {
    @JvmStatic
    public static final Disposable LIZ(View showView, View hideView, Function2 onEndOrCancel, long j) {
        Intrinsics.checkNotNullParameter(showView, "showView");
        Intrinsics.checkNotNullParameter(hideView, "hideView");
        Intrinsics.checkNotNullParameter(onEndOrCancel, "onEndOrCancel");
        ALambdaS6S0300100_3 aLambdaS6S0300100_3 = new ALambdaS6S0300100_3(showView, hideView, onEndOrCancel, (Function2<Object, Object, Unit>) j, 0);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS6S0300100_3, C1610470rty.LIZ());
        controllerLIZIZ.LIZJ();
        Disposable disposableLIZ = Disposables.LIZ(new AActionS571S0100000_3(controllerLIZIZ, 4));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }
}
