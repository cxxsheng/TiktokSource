package X;

import com.ss.android.ugc.aweme.setting.services.DefaultSettingPageFlavorService;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1064503zE {
    public static final <T> void LIZ(CallScope<T> callScope, Runnable runnable) {
        Intrinsics.checkNotNullParameter(callScope, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (DefaultSettingPageFlavorService.LJIIJ().isCurrentAppCallOnAdapted()) {
            runnable.run();
            callScope.setHasMatched(true);
        }
    }

    public static final <T> void LIZIZ(CallScope<T> callScope, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(callScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (DefaultSettingPageFlavorService.LJIIJ().isCurrentAppCallOnAdapted()) {
            callScope.getCallResult().value = block.invoke();
            callScope.setHasMatched(true);
        }
    }
}
