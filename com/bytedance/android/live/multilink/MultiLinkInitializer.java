package com.bytedance.android.live.multilink;

import X.C1487070ogw;
import X.C1756106nU;
import com.bytedance.android.scope.ScopeManager;

/* loaded from: classes25.dex */
public final class MultiLinkInitializer {
    public static final MultiLinkInitializer INSTANCE = new MultiLinkInitializer();

    public final void ensureInitialized() {
    }

    static {
        C1487070ogw.LIZ("scope-modules");
        ScopeManager.LIZ.registerModule(C1756106nU.LIZ);
        C1487070ogw.LIZ("settings");
    }
}
