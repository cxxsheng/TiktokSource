package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.performance.event.EventType;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0Ajz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275360Ajz {
    public int LIZ;
    public final C275610AkO LIZIZ = C274440AiV.LIZ.getValue();

    public final void LIZ(int i) {
        IMiddlewareHostAction iMiddlewareHostAction;
        IMiddlewareHostAction iMiddlewareHostAction2;
        if (i == this.LIZ) {
            return;
        }
        if (i == 1) {
            ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap = C18CU.LIZ;
            C18CU.LIZ(C18CG.LIZLLL, Boolean.TRUE);
        } else if (i == 0) {
            ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap2 = C18CU.LIZ;
            C18CU.LIZ(C18CG.LIZLLL, Boolean.FALSE);
        }
        if (this.LIZIZ.LIZ() && this.LIZIZ.LIZIZ() == 2) {
            if (i == 1) {
                boolean z = C18CQ.LIZ;
                if (C18CQ.LIZ && (iMiddlewareHostAction2 = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)) != null) {
                    iMiddlewareHostAction2.startBlockGc("live_scene_scroll");
                }
            } else if (i == 0) {
                boolean z2 = C18CQ.LIZ;
                if (C18CQ.LIZ && (iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)) != null) {
                    iMiddlewareHostAction.stopBlockGc("live_scene_scroll");
                }
            }
            this.LIZ = i;
        }
    }
}
