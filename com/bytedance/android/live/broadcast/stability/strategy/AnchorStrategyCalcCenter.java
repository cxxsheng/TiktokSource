package com.bytedance.android.live.broadcast.stability.strategy;

import X.C1594080rTX;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1456030nss;
import X.InterfaceC1456040nst;
import X.InterfaceC1456050nsu;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategy;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategyConfig;
import com.bytedance.android.live.broadcast.api.stable.TaskLevel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorStrategyCalcCenter implements InterfaceC1456050nsu {
    public final DataCenter LIZ;
    public final CompositeDisposable LIZIZ;
    public InterfaceC1456030nss LIZJ;
    public InterfaceC1456040nst LIZLLL;
    public C1594080rTX LJ;
    public AnchorStrategy LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC1456050nsu
    public final void onClear() {
        this.LIZIZ.clear();
    }

    @Override // X.InterfaceC1456050nsu
    public final Integer getLastStatus() {
        int level;
        C1594080rTX c1594080rTX = this.LJ;
        if (c1594080rTX != null) {
            level = c1594080rTX.LIZIZ(TaskLevel.P_UNKNOWN.getLevel());
        } else {
            level = TaskLevel.P_UNKNOWN.getLevel();
        }
        return Integer.valueOf(level);
    }

    public AnchorStrategyCalcCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = new CompositeDisposable();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 222));
    }

    public final void LIZ(AnchorStrategyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJFF = config.LIZ;
        Observable<Long> observableInterval = Observable.interval(0L, config.LIZIZ, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(...)");
        long j = config.LIZJ;
        if (j > 0) {
            observableInterval = observableInterval.take(j);
            Intrinsics.checkNotNullExpressionValue(observableInterval, "take(...)");
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableInterval.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 253), 151)), this.LIZIZ);
    }
}
