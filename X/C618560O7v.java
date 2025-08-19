package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECPreloadClassOptAB;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0O7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618560O7v {
    public static boolean LIZ;
    public static boolean LIZIZ;

    @JvmStatic
    public static final synchronized void LIZ() {
        if (((Number) ECPreloadClassOptAB.LIZ.getValue()).intValue() == 3) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ShoppingClassPreloader_tryPreloadPluginClassOnScene");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0O7n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECSdk.INSTANCE.LIZLLL();
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
    }
}
