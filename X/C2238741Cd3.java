package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238741Cd3 {
    public static void LIZ(View view, Function0 onDrawCallback) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onDrawCallback, "onDrawCallback");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(view.getViewTreeObserver(), new ViewTreeObserverOnDrawListenerC2238751Cd4(view, onDrawCallback));
    }
}
