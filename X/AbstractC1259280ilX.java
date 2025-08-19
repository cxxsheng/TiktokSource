package X;

import com.bytedance.jarvis.base.monitor.SceneMonitorConfig;
import com.bytedance.jarvis.core.scene.SceneMonitor;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0ilX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1259280ilX<T extends SceneMonitorConfig> extends SceneMonitor {
    public final int g;
    public final SecureRandom h = new SecureRandom();

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final boolean LJI() {
        return true;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final int LIZLLL() {
        return this.g;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final List<String> LIZIZ() {
        return Collections.singletonList("cprf_jarvis_sampling");
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final void LJIIIZ() {
        SceneMonitorConfig sceneMonitorConfig = this.e;
        if (sceneMonitorConfig != null && this.h.nextDouble() < sceneMonitorConfig.getSamplingRate()) {
            super.LJIIIZ();
        }
    }

    public AbstractC1259280ilX(int i) {
        this.g = i;
        LJIILL();
    }
}
