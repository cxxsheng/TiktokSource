package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590280rNP extends AbstractC1590530rNo {
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;

    @Override // X.AbstractC1590530rNo
    public final void LJ() {
        super.LJ();
        this.LJIILLIIL = 0;
        this.LJIIZILJ = 0;
        this.LJIJ = 0;
        this.LJIJI = 0;
        this.LJIJJ = 0;
        this.LJIJJLI = 0;
        this.LJIL = 0;
        this.LJJ = 0;
    }

    @Override // X.AbstractC1590530rNo
    public final void LIZIZ(Map<String, String> statMap) {
        Intrinsics.checkNotNullParameter(statMap, "statMap");
        statMap.put("high_priority_action_number", String.valueOf(this.LJIILLIIL));
        statMap.put("medium_priority_action_number", String.valueOf(this.LJIIZILJ));
        statMap.put("low_priority_action_number", String.valueOf(this.LJIJ));
        statMap.put("base_action_number", String.valueOf(this.LJIJI));
        statMap.put("comment_action_number", String.valueOf(this.LJIJJ));
        statMap.put("send_gift_action_number", String.valueOf(this.LJIJJLI));
        statMap.put("order_action_number", String.valueOf(this.LJIL));
        statMap.put("other_action_number", String.valueOf(this.LJJ));
    }
}
