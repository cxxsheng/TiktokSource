package X;

import Y.AConsumerS122S0100000_35;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.ixigua.create.publish.video.coverpick.cut.OperationService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777160wEp {
    public final Activity LIZ;
    public final OperationService LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Function0<Unit> LJ;
    public final Disposable LJFF;

    public C1777160wEp(FragmentActivity fragmentActivity, OperationService operationService, int i, Lifecycle lifecycle, String str, Function0 dismissLoadingMethod) {
        Intrinsics.checkNotNullParameter(operationService, "operationService");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(dismissLoadingMethod, "dismissLoadingMethod");
        this.LIZ = fragmentActivity;
        this.LIZIZ = operationService;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = dismissLoadingMethod;
        Disposable disposableSubscribe = operationService.e.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 117), 12));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJFF = disposableSubscribe;
    }
}
