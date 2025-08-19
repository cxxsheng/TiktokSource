package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0Cfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class CallableC323700Cfl<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        BaseMetricsEvent baseMetricsEvent = new BaseMetricsEvent() { // from class: X.0Cfn
            @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
            public final void buildParams() {
                InterfaceC330220CqH.LIZ.getClass();
                appendParam("base_verified_category", null, C330200CqF.LIZIZ);
            }
        };
        C335420Cyf.LIZIZ(baseMetricsEvent, null);
        baseMetricsEvent.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        baseMetricsEvent.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return baseMetricsEvent;
    }
}
