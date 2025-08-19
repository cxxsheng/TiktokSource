package X;

import Y.ARunnableS379S0100000_43;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17eF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21120817eF {
    public static void LIZ(long j, boolean z, boolean z2, Function0 action, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(action, "action");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "KmpThreadUtils_androidKt_runOnUIThread_uiHandler");
        if (j <= 0) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && !z2) {
                action.invoke();
                return;
            } else if (z) {
                transmitHandler.postAtTime(new ARunnableS379S0100000_43(action, 12), 2L);
                return;
            } else {
                transmitHandler.post(new ARunnableS379S0100000_43(action, 13));
                return;
            }
        }
        transmitHandler.postDelayed(new ARunnableS379S0100000_43(action, 14), j);
    }
}
