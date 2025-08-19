package X;

import android.os.Process;
import com.bytedance.jarvis.experiencemap.config.impl.LightCpuConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: X.0ip4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261470ip4 extends AbstractC1261460ip3<C1261480ip5, LightCpuConfig> {
    public static final C1261470ip4 LIZLLL = new C1261470ip4();

    @Override // X.AbstractC1261460ip3
    public final void LJFF() {
    }

    @Override // X.AbstractC1261460ip3
    public final List<String> LIZLLL() {
        return Arrays.asList("TimedOccasion");
    }

    @Override // X.InterfaceC1094870eUM
    public final List<Long> getIdList() {
        return Arrays.asList(Long.valueOf(C1282220jMX.LIZJ));
    }

    @Override // X.AbstractC1261460ip3
    public final C1261580ipF LIZ(AbstractC1261590ipG abstractC1261590ipG) {
        return new C1261580ipF(C1282220jMX.LIZJ, abstractC1261590ipG.LIZ, abstractC1261590ipG, (Map<String, String>) null);
    }

    @Override // X.AbstractC1261460ip3
    public final AbstractC1261590ipG LJ(long j) {
        C1261480ip5 c1261480ip5 = new C1261480ip5();
        c1261480ip5.LIZ = j;
        c1261480ip5.LIZJ = Process.getElapsedCpuTime();
        if (this.LIZ != 0) {
            if (j > this.LIZIZ) {
                c1261480ip5.LIZIZ = ((r6 - ((C1261480ip5) r1).LIZJ) * 1.0d) / (j - r4);
            }
        }
        return c1261480ip5;
    }
}
