package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.138d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C200028138d implements C138X {
    public final /* synthetic */ C200034138j LIZ;
    public final /* synthetic */ long LIZIZ;

    public /* synthetic */ C200028138d(C200034138j c200034138j, long j, float[] fArr) {
        this.LIZ = c200034138j;
        this.LIZIZ = j;
    }

    public final void LIZ(boolean z, int i, Map map, Map map2, Map map3) {
        boolean z2;
        C200034138j c200034138j = this.LIZ;
        long j = this.LIZIZ;
        c200034138j.getClass();
        if (z && !map.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C200039138o.LIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService predictRun end2 runSuccess:");
            sb.append(z2);
            sb.append(" cost:");
            sb.append(jCurrentTimeMillis);
            sb.append(" success:");
            sb.append(z);
            sb.append(" errCode:");
            sb.append(i);
            sb.append(" outputs:");
            sb.append(map);
            StringBuilderCache.release(sb);
        }
        if (z2) {
            c200034138j.LIZ.LJIIIZ(z2, 0, map, map2, map3);
            c200034138j.LIZ.getClass();
        } else {
            c200034138j.LIZ.LJIIIZ(false, -3, null, null, null);
            c200034138j.LIZ.getClass();
        }
    }
}
