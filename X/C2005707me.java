package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2005707me {
    public static void LIZ(long j, boolean z, final Function0 action, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(action, "action");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TrayUtilsKt_runOnUIThread_uiHandler");
        if (j <= 0) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && !z) {
                action.invoke();
                return;
            } else {
                transmitHandler.post(new Runnable(action) { // from class: X.07mf
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(action, "function");
                        this.a = action;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                });
                return;
            }
        }
        transmitHandler.postDelayed(new Runnable(action) { // from class: X.07mf
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(action, "function");
                this.a = action;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        }, j);
    }
}
