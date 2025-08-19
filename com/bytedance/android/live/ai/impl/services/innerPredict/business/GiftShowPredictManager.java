package com.bytedance.android.live.ai.impl.services.innerPredict.business;

import X.C599802Fl;
import X.C911840Zj9;
import X.InterfaceC910970Zhk;
import X.InterfaceC911610Zim;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.innerPredict.InnerPredictResultStrategy;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class GiftShowPredictManager implements InterfaceC911610Zim {
    public static final GiftShowPredictManager a = new GiftShowPredictManager();
    public static final Map<Long, WeakReference<InterfaceC910970Zhk>> b = new LinkedHashMap();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(143));

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
        long startPredictTimestamp;
        InterfaceC910970Zhk interfaceC910970Zhk;
        Map<String, Object> resultMap;
        if (inferResponse.LIZ && (inferResponse instanceof C911840Zj9)) {
            C911840Zj9 c911840Zj9 = (C911840Zj9) inferResponse;
            InnerPredictResultStrategy innerPredictResultStrategy = c911840Zj9.LJFF;
            if (innerPredictResultStrategy != null) {
                startPredictTimestamp = innerPredictResultStrategy.getStartPredictTimestamp();
            } else {
                startPredictTimestamp = 0;
            }
            Map<Long, WeakReference<InterfaceC910970Zhk>> map = b;
            Reference reference = (Reference) ((LinkedHashMap) map).get(Long.valueOf(startPredictTimestamp));
            if (reference != null && (interfaceC910970Zhk = (InterfaceC910970Zhk) reference.get()) != null) {
                InnerPredictResultStrategy innerPredictResultStrategy2 = c911840Zj9.LJFF;
                if (innerPredictResultStrategy2 != null) {
                    resultMap = innerPredictResultStrategy2.getResultMap();
                } else {
                    resultMap = null;
                }
                interfaceC910970Zhk.LIZ(C599802Fl.LIZIZ(resultMap));
            }
            map.remove(Long.valueOf(startPredictTimestamp));
        }
    }
}
