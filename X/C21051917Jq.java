package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.core.log.ALogger;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS142S0101000_43;
import kotlin.jvm.internal.ALambdaS18S0001000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21051917Jq {
    public final C17LF LIZ;
    public Disposable LIZIZ;

    public final void LIZ() {
        if (this.LIZIZ != null) {
            ALogger.w("ttlive_anchor", "CountDownTimer startTimeDown already counting, abort");
        } else {
            this.LIZIZ = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(11).map(new AFunctionS475S0100000_43((Function1) new ALambdaS18S0001000_1(10, 0), 11)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS142S0101000_43(this, 10, 2), 71), new AConsumerS130S0100000_43((Function1) AFLambdaS380S0000000_22.get$arr$(25), 71));
        }
    }

    public C21051917Jq(C17LF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
    }
}
