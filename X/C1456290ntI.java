package X;

import android.view.Window;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ntI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456290ntI implements InterfaceC1640900sh3, C07VH {
    public final IPerformanceManager a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1640900sh3
    public final double db1() {
        return this.a.getBatteryCurrent();
    }

    @Override // X.InterfaceC1640900sh3
    public final double getCpuRate() {
        return this.a.getCpuRate();
    }

    @Override // X.InterfaceC1640900sh3
    public final int getCurrentMusicVolume() {
        return this.a.getCurrentMusicVolume();
    }

    @Override // X.InterfaceC1640900sh3
    public final float getFps() {
        return this.a.getFps();
    }

    @Override // X.InterfaceC1640900sh3
    public final float getFrameIntervalMillis() {
        return this.a.getFrameIntervalMillis();
    }

    @Override // X.InterfaceC1640900sh3
    public final double getGpuUsed() {
        return this.a.getGpuUsed();
    }

    @Override // X.InterfaceC1640900sh3
    public final int getMaxMusicVolume() {
        return this.a.getMaxMusicVolume();
    }

    @Override // X.InterfaceC1640900sh3
    public final float getTemperature() {
        return this.a.getTemperature();
    }

    @Override // X.InterfaceC1640900sh3
    public final float or0() {
        return this.a.getUIStallRate();
    }

    public C1456290ntI() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        this.a = (IPerformanceManager) iServiceLJIIJ;
    }

    @Override // X.InterfaceC1640900sh3
    public final void releaseFpsMonitor(String str) {
        this.a.releaseFpsMonitor("open_gift_panel");
    }

    @Override // X.InterfaceC1640900sh3
    public final void monitorPerformance(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a.monitorPerformance(scene);
    }

    @Override // X.InterfaceC1640900sh3
    public final void onModuleStop(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a.onModuleStop(name);
    }

    @Override // X.InterfaceC1640900sh3
    public final void startMonitorFps(String str, Window window) {
        this.a.startMonitorFps("open_gift_panel", window);
    }

    @Override // X.InterfaceC1640900sh3
    public final void onModuleStart(String name, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.a.onModuleStart(name, extra);
    }

    @Override // X.InterfaceC1640900sh3
    public final void stopMonitorFps(String str, InterfaceC935650aLY callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a.stopMonitorFps("open_gift_panel", callback);
    }
}
