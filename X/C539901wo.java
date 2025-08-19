package X;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C539901wo {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: X.01wn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TaskMainHandler_sHandler_delegate$lambda$0");
            return transmitHandler;
        }
    });

    @JvmStatic
    public static final void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
        } else {
            ((Handler) LIZ.getValue()).post(runnable);
        }
    }
}
