package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.ArrayDeque;

/* renamed from: X.0o9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466580o9t implements InterfaceC1466410o9c {
    public final ArrayDeque<C1466610o9w> LIZ = new ArrayDeque<>();

    @Override // X.InterfaceC1466410o9c
    public final C267360ATb poll() {
        C1466610o9w c1466610o9wPoll = this.LIZ.poll();
        while (c1466610o9wPoll != null) {
            if (System.currentTimeMillis() - c1466610o9wPoll.LIZ <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return c1466610o9wPoll.LIZIZ;
            }
            c1466610o9wPoll = this.LIZ.poll();
        }
        return null;
    }
}
