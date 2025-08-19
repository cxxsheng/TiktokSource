package X;

import android.os.Build;
import com.bytedance.jarvis.base.monitor.SceneMonitorConfig;
import com.bytedance.jarvis.core.Jarvis;
import com.bytedance.jarvis.core.config.PackedMonitorConfig;
import com.bytedance.jarvis.core.scene.SceneMonitor;
import com.bytedance.jarvis.scene.GeneralMonitorConfig;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0ilZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259300ilZ extends SceneMonitor {
    public final int g;

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final int LJ() {
        return 5000;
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
    public final SceneMonitorConfig LJFF() {
        PackedMonitorConfig packedMonitorConfig = Jarvis.LIZLLL;
        if (packedMonitorConfig != null) {
            return packedMonitorConfig.getGeneralMonitorConfig();
        }
        return null;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final void LJIILIIL() {
        C1261570ipE.LJ(C1282220jMX.LJJJLIIL, System.currentTimeMillis(), String.valueOf(this.g), null);
        super.LJIILIIL();
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final void LJIILJJIL() {
        C1261570ipE.LJ(C1282220jMX.LJJJLL, System.currentTimeMillis(), String.valueOf(this.g), null);
        super.LJIILJJIL();
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final boolean LJIIL() {
        GeneralMonitorConfig generalMonitorConfig;
        if (Build.VERSION.SDK_INT < 24) {
            return true;
        }
        int i = this.g;
        PackedMonitorConfig packedMonitorConfig = Jarvis.LIZLLL;
        if (packedMonitorConfig == null || (generalMonitorConfig = packedMonitorConfig.getGeneralMonitorConfig()) == null) {
            return true;
        }
        Iterator<Integer> it = generalMonitorConfig.getBusinessIds().iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == i && generalMonitorConfig.isOpen()) {
                return false;
            }
        }
        return true;
    }

    public C1259300ilZ(int i) {
        this.g = i;
    }
}
