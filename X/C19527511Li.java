package X;

import android.content.Context;
import android.os.Handler;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19527511Li {
    public static final void LIZ(final Function0<String> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        PopViewManager.LIZ.getClass();
        Handler handler = PopViewManager.LIZIZ().LJI;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.11Lh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strInvoke = block.invoke();
                    PopViewManager.LIZ.getClass();
                    PopViewManager.LIZIZ().LIZLLL.invoke("PopViewManager", strInvoke);
                }
            });
        } else {
            PopViewManager.LIZIZ().LIZLLL.invoke("PopViewManager", block.invoke());
        }
    }

    public static final void LIZIZ(final Context context, final String msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, msg, 1));
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LoggerKt_pvToast");
        transmitHandler.post(new Runnable() { // from class: X.11Lj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19527511Li.LIZIZ(context, msg);
            }
        });
    }
}
