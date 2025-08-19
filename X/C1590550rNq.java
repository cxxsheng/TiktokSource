package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590550rNq extends AbstractC1590530rNo {
    public final String LJIILLIIL;

    public C1590550rNq(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.LJIILLIIL = prefix;
    }

    @Override // X.AbstractC1590530rNo
    public final void LIZIZ(Map<String, String> statMap) {
        Intrinsics.checkNotNullParameter(statMap, "statMap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILLIIL);
        sb.append(this.LJIIIZ);
        statMap.put(StringBuilderCache.release(sb), String.valueOf(this.LIZJ));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJIILLIIL);
        sb2.append(this.LJIILJJIL);
        statMap.put(StringBuilderCache.release(sb2), String.valueOf(LIZJ(this.LJFF, this.LIZJ)));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LJIILLIIL);
        sb3.append(this.LJIIJ);
        statMap.put(StringBuilderCache.release(sb3), String.valueOf(LIZJ(this.LJI, this.LIZJ)));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.LJIILLIIL);
        sb4.append(this.LJIIJJI);
        statMap.put(StringBuilderCache.release(sb4), String.valueOf(LIZJ(this.LJII, this.LIZJ)));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.LJIILLIIL);
        sb5.append(this.LJIIL);
        statMap.put(StringBuilderCache.release(sb5), String.valueOf(this.LIZLLL));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(this.LJIILLIIL);
        sb6.append(this.LJIILIIL);
        statMap.put(StringBuilderCache.release(sb6), String.valueOf(this.LJ));
    }
}
