package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rNZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590380rNZ extends AbstractC1590530rNo {
    public long LJIILLIIL;
    public long LJIIZILJ;

    @Override // X.AbstractC1590530rNo
    public final void LJ() {
        super.LJ();
        this.LJIILLIIL = 0L;
        this.LJIIZILJ = 0L;
    }

    @Override // X.AbstractC1590530rNo
    public final void LIZIZ(Map<String, String> statMap) {
        Intrinsics.checkNotNullParameter(statMap, "statMap");
        long j = this.LJIIZILJ;
        if (j > 0) {
            statMap.put("chat_align_delay_time", String.valueOf(this.LJIILLIIL / j));
        }
    }
}
