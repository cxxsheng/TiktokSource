package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "using for ppx")
/* renamed from: X.0mq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415880mq7 extends BaseStatefulMethod<C1415890mq8, Unit> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1415890mq8 c1415890mq8, CallContext context) {
        String strLIZ;
        String strLIZJ;
        C1415890mq8 params = c1415890mq8;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0 && (strLIZ = params.LIZ()) != null && strLIZ.length() != 0 && (strLIZJ = params.LIZJ()) != null && strLIZJ.length() != 0) {
            this.a = RxBus.LIZJ().LIZIZ(C346001Fv.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 763), 332), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 764), 332));
            RxBus.LIZJ().LIZ(params);
        } else {
            finishWithFailure();
        }
    }
}
