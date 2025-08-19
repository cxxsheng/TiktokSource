package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.QPerformanceOptAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086L, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086L {
    public static final C086L LIZ = new C086L();

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "PlayHelper_<clinit>_mHandler");
    }

    public static void LIZ(final Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (QPerformanceOptAB.LIZ()) {
            Task.call(new Callable() { // from class: X.086K
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    action.invoke();
                    return Unit.INSTANCE;
                }
            }, MobClickHelper.getExecutorService());
        } else {
            action.invoke();
        }
    }
}
