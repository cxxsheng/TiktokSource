package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.deeplink.impl.config.DeeplinkConfigSettingKt;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.0iIK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241170iIK extends C1241250iIS {
    public final Map<String, C01XH> LJFF;
    public final C1241290iIW LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeeplinkConfig(version='");
        sb.append(this.LIZ);
        sb.append("', isLocalRes=");
        sb.append(this.LIZIZ);
        sb.append(", strictSets=");
        sb.append(this.LJFF.size());
        sb.append(", quickLink=");
        sb.append(((ArrayList) this.LJI.LIZIZ).size());
        sb.append(", toLazy=");
        sb.append(this.LIZJ);
        sb.append(", nurse=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1241170iIK(long j, boolean z, boolean z2, C1241160iIJ c1241160iIJ, Map<String, C01XH> map, C1241290iIW c1241290iIW) {
        super(j, c1241160iIJ, z, z2);
        this.LJFF = map;
        this.LJI = c1241290iIW;
        c1241160iIJ.LIZIZ = System.nanoTime();
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.0iIO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                C1241230iIQ c1241230iIQLIZ = DeeplinkConfigSettingKt.LIZ();
                if (c1241230iIQLIZ.LIZ() && C1241260iIT.LIZ(c1241230iIQLIZ.LIZJ())) {
                    Long lValueOf = Long.valueOf(this.LIZ);
                    C1241250iIS c1241250iIS = this;
                    String str2 = c1241250iIS.LJ;
                    if (c1241250iIS.LIZJ) {
                        str = "lazy_load";
                    } else {
                        str = "pre_load";
                    }
                    boolean z3 = c1241250iIS.LIZIZ;
                    C1241160iIJ c1241160iIJ2 = c1241250iIS.LIZLLL;
                    C1239060iEv c1239060iEv = new C1239060iEv(lValueOf, str2, str, Long.valueOf((c1241160iIJ2.LIZIZ - c1241160iIJ2.LIZ) / 1000), Long.valueOf(this.LIZLLL.LIZJ), Long.valueOf(this.LIZLLL.LIZLLL), Long.valueOf(this.LIZLLL.LJ), c1241160iIJ2.LJFF, z3 ? 1 : 0);
                    boolean z4 = C1236240iAN.LIZ;
                    C1236240iAN.LIZIZ(new JSONObject(C1242220iK1.LIZJ(c1239060iEv)), null, "roma_load_perf");
                }
            }
        });
    }
}
