package X;

import com.ss.android.ugc.aweme.api.tab.ITabSwitcher;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BL7, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BL7 {
    public static boolean LIZ(ITabSwitcher iTabSwitcher, int i, TabRouteConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return iTabSwitcher.switchToTab(i, C1BXN.LIZIZ.O7(config));
    }

    public static boolean LIZIZ(ITabSwitcher iTabSwitcher, String tabId, TabRouteConfig config) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(config, "config");
        return iTabSwitcher.switchToTab(tabId, C1BXN.LIZIZ.O7(config));
    }
}
