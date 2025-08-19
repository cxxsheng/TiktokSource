package X;

import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0njR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450180njR implements IBroadcastLifecycleListener {
    public static final C1450180njR a = new C1450180njR();
    public static final IBroadcastLifecycleListener b;

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener
    public final void onBroadcastStarted() {
        IBroadcastLifecycleListener iBroadcastLifecycleListener = b;
        if (iBroadcastLifecycleListener != null) {
            iBroadcastLifecycleListener.onBroadcastStarted();
        }
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener
    public final void onBroadcastStopped() {
        IBroadcastLifecycleListener iBroadcastLifecycleListener = b;
        if (iBroadcastLifecycleListener != null) {
            iBroadcastLifecycleListener.onBroadcastStopped();
        }
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener
    public final void onRelease() {
        IBroadcastLifecycleListener iBroadcastLifecycleListener = b;
        if (iBroadcastLifecycleListener != null) {
            iBroadcastLifecycleListener.onRelease();
        }
    }

    static {
        IBroadcastLifecycleListener iBroadcastLifecycleListenerBroadcastLifecycleListener;
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService != null) {
            iBroadcastLifecycleListenerBroadcastLifecycleListener = iAiService.broadcastLifecycleListener();
        } else {
            iBroadcastLifecycleListenerBroadcastLifecycleListener = null;
        }
        b = iBroadcastLifecycleListenerBroadcastLifecycleListener;
    }
}
