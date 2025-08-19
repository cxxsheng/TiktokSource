package X;

import Y.ACallableS392S0100000_4;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CG, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CG {
    public static final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            block.invoke();
        } else {
            Task.call(new ACallableS392S0100000_4(block, 36), Task.UI_THREAD_EXECUTOR);
        }
    }
}
