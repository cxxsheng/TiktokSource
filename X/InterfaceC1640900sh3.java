package X;

import android.view.Window;
import java.util.Map;

/* renamed from: X.0sh3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1640900sh3 extends InterfaceC926170a6G {
    double db1();

    double getCpuRate();

    int getCurrentMusicVolume();

    float getFps();

    float getFrameIntervalMillis();

    double getGpuUsed();

    int getMaxMusicVolume();

    float getTemperature();

    void monitorPerformance(String str);

    void onModuleStart(String str, Map<String, String> map);

    void onModuleStop(String str);

    float or0();

    void releaseFpsMonitor(String str);

    void startMonitorFps(String str, Window window);

    void stopMonitorFps(String str, InterfaceC935650aLY interfaceC935650aLY);
}
