package com.android.ttcjpaysdk.base.ktextension;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes6.dex */
public final class ViewExtension {
    public static final Companion LIZ = new Companion(0);
    public static boolean LIZIZ = true;
    public static final Runnable LIZJ = new Runnable() { // from class: com.android.ttcjpaysdk.base.ktextension.ViewExtension$Companion$ENABLE_AGAIN$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ViewExtension.LIZ.getClass();
            ViewExtension.LIZIZ = true;
        }
    };
    public static final TransmitHandler LIZLLL;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ViewExtension_<clinit>_debouncingHandler");
        LIZLLL = transmitHandler;
    }
}
