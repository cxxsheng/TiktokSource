package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395360FVj {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfileKtExtKt_<clinit>_uiHandler");
        LIZ = transmitHandler;
    }

    public static final void LIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            action.invoke();
        } else {
            LIZ.post(new Runnable(action) { // from class: X.0FVk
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
        }
    }

    public static final CharSequence LIZIZ(CharSequence charSequence, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        try {
            int length = charSequence.length();
            int i2 = i - 1;
            if (i2 >= 0 && i2 < length) {
                z = true;
            } else {
                z = false;
            }
            if (!z || !Character.isHighSurrogate(charSequence.charAt(i2)) || i2 < 0) {
                i2 = i;
            }
            return charSequence.subSequence(0, i2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.uti.pro254", "subseqavoem", "java/lang/Throwable", ProfileManager.VERSION);
            return charSequence.subSequence(0, i);
        }
    }
}
