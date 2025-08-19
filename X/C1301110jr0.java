package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301110jr0 {
    public final Activity LIZ;
    public final TransmitHandler LIZIZ;
    public final RunnableC1301100jqz LIZJ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0jqz] */
    public C1301110jr0(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BroadcastActivityTransparentHelp_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new Runnable() { // from class: X.0jqz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                C707760Ril.LIZ(this.a.LIZ);
                Window window = this.a.LIZ.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                }
                ALogger.i("LiveBroadcastFunctionBridge", "final recover:convertActivityFromTranslucent");
            }
        };
    }
}
