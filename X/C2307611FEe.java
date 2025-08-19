package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieScope;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieTask;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307611FEe {
    public static TabLottieTask LIZ(String tabId, String lottieId, List location, long j, boolean z, InterfaceC2307641FEh interfaceC2307641FEh, Function0 function0) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(lottieId, "lottieId");
        Intrinsics.checkNotNullParameter(location, "location");
        TabLottieTask tabLottieTask = new TabLottieTask(tabId, lottieId, location, j, z, interfaceC2307641FEh, function0);
        if (tabLottieTask.LIZ() instanceof C18FA) {
            tabLottieTask.LJII.set(C18FB.LIZ);
            Lazy lazy = TabLottieScope.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(lottieId);
            sb.append(" onInitialized");
            TabLottieScope.LIZ(StringBuilderCache.release(sb));
        }
        return tabLottieTask;
    }
}
