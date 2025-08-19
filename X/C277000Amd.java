package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.Map;

/* renamed from: X.0Amd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277000Amd implements InterfaceC18360070x, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18360070x
    public final float LIZ() {
        return DeviceScoreHelper.getScore(false);
    }

    @Override // X.InterfaceC18360070x
    public final void onEnterPlay() {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onEnterPlay();
        }
    }

    @Override // X.InterfaceC18360070x
    public final void onEnterRoom() {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onEnterRoom(null);
        }
    }

    @Override // X.InterfaceC18360070x
    public final void onExitRoom() {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onExitRoom();
        }
    }

    @Override // X.InterfaceC18360070x
    public final void forceStopLoadStallMonitor(long j) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.forceStopLoadStallMonitor(j);
        }
    }

    @Override // X.InterfaceC18360070x
    public final void onModuleStop(String str) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onModuleStop("live_replay");
        }
    }

    @Override // X.InterfaceC18360070x
    public final void release(int i) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.release(i);
        }
    }

    @Override // X.InterfaceC18360070x
    public final void setStreamType(int i) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.setStreamType(25);
        }
    }

    @Override // X.InterfaceC18360070x
    public final void startLoadStallMonitor(long j) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.startLoadStallMonitor(j);
        }
    }

    @Override // X.InterfaceC18360070x
    public final void startTimerMonitor(int i) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.startTimerMonitor(i);
        }
    }

    @Override // X.InterfaceC18360070x
    public final void stopTimerMonitor(int i) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.stopTimerMonitor(i);
        }
    }

    @Override // X.InterfaceC18360070x
    public final void onModuleStart(String str, Map<String, String> map) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onModuleStart("live_replay", null);
        }
    }
}
