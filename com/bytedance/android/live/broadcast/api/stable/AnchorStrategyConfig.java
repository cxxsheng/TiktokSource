package com.bytedance.android.live.broadcast.api.stable;

import X.InterfaceC1455860nsb;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorStrategyConfig {
    public final AnchorStrategy LIZ;
    public long LIZIZ;
    public final long LIZJ;
    public Function1<? super DataCenter, Boolean> LIZLLL;
    public Observable<Boolean> LJ;
    public Function2<? super DataCenter, ? super InterfaceC1455860nsb, Unit> LJFF;
    public final ArrayList<AbsAnchorFactor<? extends Object>> LJI;

    public AnchorStrategyConfig(AnchorStrategy name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = 15L;
        this.LIZJ = -1L;
        this.LIZLLL = AFLambdaS380S0000000_22.get$arr$(24);
        this.LJFF = AFLambdaS443S0000000_30.get$arr$(3);
        this.LJI = new ArrayList<>();
    }
}
