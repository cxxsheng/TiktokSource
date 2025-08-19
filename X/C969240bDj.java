package X;

import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategyType;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969240bDj implements InterfaceC969250bDk {
    public static final Map<String, WeakReference<InterfaceC969250bDk>> LIZ = new LinkedHashMap();

    @Override // X.InterfaceC969250bDk
    public final void LIZ(String tabId, TabLandGuideStrategyType tabLandGuideStrategyType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabLandGuideStrategyType, "tabLandGuideStrategyType");
        int i = C969260bDl.LIZ[tabLandGuideStrategyType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
