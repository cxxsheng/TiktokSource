package X;

import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1GXJ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXJ {
    public final void LIZIZ(LynxView lynxView, HybridEvent event) {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        Intrinsics.checkNotNullParameter(event, "event");
        if (lynxView == null) {
            lynxViewNavigationDataManager = LynxViewDataManager.k.getValue().d;
        } else {
            lynxViewNavigationDataManager = LIZ(lynxView, null).d;
        }
        if (lynxViewNavigationDataManager != null) {
            lynxViewNavigationDataManager.onEventPost(event);
        } else {
            MonitorLog.e("LynxViewDataManager", "Failed to get current navigation!", new Throwable());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager] */
    public final LynxViewDataManager LIZ(LynxView lynxView, String str) {
        C155R c155r;
        LynxViewDataManager lynxViewDataManager;
        LynxView lynxViewLIZJ;
        if (lynxView == null) {
            return LynxViewDataManager.k.getValue();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LynxViewDataManager lynxViewDataManager2 = LynxViewDataManager.l.get(lynxView);
        T t2 = lynxViewDataManager2;
        if (lynxViewDataManager2 == null) {
            t2 = LynxViewDataManager.f6993m.get(lynxView);
        }
        objectRef.element = t2;
        if (t2 == 0) {
            synchronized (this) {
                if (objectRef.element == 0) {
                    ?? lynxViewDataManager3 = new LynxViewDataManager(lynxView);
                    lynxViewDataManager3.h = str;
                    objectRef.element = lynxViewDataManager3;
                    C1554950qSQ c1554950qSQ = C2337811GWi.LIZIZ;
                    if (c1554950qSQ != null && (c155r = (C155R) c1554950qSQ.LIZ(C155R.class)) != null && c155r.LIZJ() && (lynxViewDataManager = (LynxViewDataManager) objectRef.element) != null && lynxViewDataManager.LIZLLL()) {
                        LynxViewNavigationDataManager lynxViewNavigationDataManager = lynxViewDataManager.d;
                        if (lynxViewNavigationDataManager != null) {
                            lynxViewNavigationDataManager.onDestroy();
                        }
                        lynxViewDataManager.d = new LynxViewNavigationDataManager(lynxViewDataManager);
                        lynxViewDataManager.e = true;
                        LynxView lynxViewLIZJ2 = lynxViewDataManager.LIZJ();
                        if (lynxViewLIZJ2 != null) {
                            lynxViewLIZJ2.addOnAttachStateChangeListener(lynxViewDataManager);
                        }
                        LynxViewNavigationDataManager lynxViewNavigationDataManager2 = lynxViewDataManager.d;
                        if (lynxViewNavigationDataManager2 != null && (lynxViewLIZJ = lynxViewNavigationDataManager2.LIZJ()) != null) {
                            ContainerDataCache.INSTANCE.getAttachedMonitorIdAsync(lynxViewLIZJ, lynxViewNavigationDataManager2);
                        }
                    }
                    LynxViewDataManager.f6993m.put(lynxView, objectRef.element);
                    if (str != null) {
                        LynxViewDataManager.n.put(str, objectRef.element);
                    }
                }
            }
        }
        LynxViewDataManager lynxViewDataManager4 = (LynxViewDataManager) objectRef.element;
        if (lynxViewDataManager4 == null) {
            return LynxViewDataManager.k.getValue();
        }
        return lynxViewDataManager4;
    }

    public final void LIZJ(LynxView lynxView, CommonEvent event, int i, String str) {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        Intrinsics.checkNotNullParameter(event, "event");
        if (lynxView == null) {
            lynxViewNavigationDataManager = LynxViewDataManager.k.getValue().d;
        } else {
            lynxViewNavigationDataManager = LIZ(lynxView, null).d;
        }
        if (lynxViewNavigationDataManager != null) {
            if (str == null) {
                str = "";
            }
            lynxViewNavigationDataManager.q.LIZJ(event, i, str);
        }
    }
}
