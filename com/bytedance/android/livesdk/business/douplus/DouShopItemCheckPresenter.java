package com.bytedance.android.livesdk.business.douplus;

import X.C0EYQ;
import X.C372510EcI;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class DouShopItemCheckPresenter {
    public final MutableStateFlow<C0EYQ> LIZ = StateFlowKt.MutableStateFlow(new C0EYQ() { // from class: X.0EYR
    });
    public CoroutineScope LIZIZ = LIZ();

    public static CoroutineScope LIZ() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C372510EcI(CoroutineExceptionHandler.Key)));
    }

    public final void LIZIZ(String str) {
        if (!CoroutineScopeKt.isActive(this.LIZIZ)) {
            this.LIZIZ = LIZ();
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new DouShopItemCheckPresenter$makeRequest$1(str, this, null), 3, null);
    }
}
