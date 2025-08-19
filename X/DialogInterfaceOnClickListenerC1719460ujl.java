package X;

import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0ujl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class DialogInterfaceOnClickListenerC1719460ujl implements DialogInterface.OnClickListener {
    public final /* synthetic */ InterfaceC1719440ujj a;
    public final /* synthetic */ Function0 b;

    public DialogInterfaceOnClickListenerC1719460ujl(InterfaceC1719440ujj interfaceC1719440ujj, Function0 function0) {
        this.a = interfaceC1719440ujj;
        this.b = function0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InputUtils$1_onClick_handler");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0ujm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.clear();
                Function0 function0 = this.a.b;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }, 500L);
    }
}
