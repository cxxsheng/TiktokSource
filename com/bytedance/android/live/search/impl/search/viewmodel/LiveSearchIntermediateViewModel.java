package com.bytedance.android.live.search.impl.search.viewmodel;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;

/* loaded from: classes52.dex */
public final class LiveSearchIntermediateViewModel extends ViewModel {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    public final NextLiveData<Integer> Yk1() {
        return (NextLiveData) this.b.getValue();
    }

    public LiveSearchIntermediateViewModel() {
        AFLambdaS302S0000000_6 aFLambdaS302S0000000_6 = AFLambdaS302S0000000_6.get$arr$(204);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) aFLambdaS302S0000000_6);
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS302S0000000_6.get$arr$(202));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS302S0000000_6.get$arr$(203));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS302S0000000_6.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS302S0000000_6.get$arr$(201));
    }
}
