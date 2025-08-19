package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927940a97 implements InterfaceC20345714cW {
    @Override // X.InterfaceC20345714cW
    public final void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            ThreadPoolHelper.getDefaultExecutor().execute(runnable);
        } else {
            ((RunnableC20346014cZ) runnable).run();
        }
    }
}
