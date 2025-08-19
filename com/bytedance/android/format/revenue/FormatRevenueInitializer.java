package com.bytedance.android.format.revenue;

import X.C1756406nX;
import X.C17SW;
import X.C21075817Sv;
import X.C21234017wV;
import com.bytedance.android.format.revenue.scope.FormatRevenueGlobalScope;
import com.bytedance.android.live.revenue.RevenueInitializer;
import com.bytedance.android.scope.ScopeManager;

/* loaded from: classes39.dex */
public final class FormatRevenueInitializer {
    public static final FormatRevenueInitializer INSTANCE = new FormatRevenueInitializer();
    public static volatile boolean initialized;

    public final void ensureInitialized() {
        if (initialized) {
            return;
        }
        synchronized (this) {
            if (initialized) {
                return;
            }
            RevenueInitializer.INSTANCE.ensureInitialized();
            C17SW.LIZ();
            ScopeManager.LIZ.registerModule(C1756406nX.LIZ);
            FormatRevenueGlobalScope.Companion.getClass();
            C21234017wV.LIZ(C21075817Sv.LIZIZ);
            initialized = true;
        }
    }
}
