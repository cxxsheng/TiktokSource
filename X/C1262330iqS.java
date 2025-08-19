package X;

import com.bytedance.jarvis.experience.metric.ResourceMetricCollector;
import com.bytedance.jarvis.experiencemap.config.impl.LightMemoryConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: X.0iqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262330iqS extends AbstractC1261460ip3<C1262340iqT, LightMemoryConfig> {
    public static final C1262330iqS LJ = new C1262330iqS();
    public final long[] LIZLLL = new long[4];

    @Override // X.AbstractC1261460ip3
    public final void LJFF() {
    }

    @Override // X.AbstractC1261460ip3
    public final List<String> LIZLLL() {
        return Arrays.asList("TimedOccasion");
    }

    @Override // X.InterfaceC1094870eUM
    public final List<Long> getIdList() {
        return Arrays.asList(Long.valueOf(C1282220jMX.LJ));
    }

    @Override // X.AbstractC1261460ip3
    public final C1261580ipF LIZ(AbstractC1261590ipG abstractC1261590ipG) {
        return new C1261580ipF(C1282220jMX.LJ, abstractC1261590ipG.LIZ, abstractC1261590ipG, (Map<String, String>) null);
    }

    @Override // X.AbstractC1261460ip3
    public final AbstractC1261590ipG LJ(long j) {
        C1262340iqT c1262340iqT = new C1262340iqT();
        c1262340iqT.LIZ = j;
        Runtime runtime = Runtime.getRuntime();
        c1262340iqT.LIZIZ = runtime.totalMemory();
        c1262340iqT.LIZJ = runtime.freeMemory();
        c1262340iqT.LIZLLL = runtime.maxMemory();
        ResourceMetricCollector.getMallocInfo(this.LIZLLL);
        long[] jArr = this.LIZLLL;
        c1262340iqT.LJ = jArr[0];
        c1262340iqT.LJFF = jArr[1];
        c1262340iqT.LJI = jArr[2];
        c1262340iqT.LJII = jArr[3];
        return c1262340iqT;
    }
}
