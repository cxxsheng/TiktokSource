package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501750JfG {
    public static final void LIZ(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            task.invoke();
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Jaw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    task.invoke();
                }
            });
        }
    }
}
