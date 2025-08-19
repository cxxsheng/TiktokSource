package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12dS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19841912dS {
    public final TransmitHandler LIZ;
    public final int LIZIZ;
    public final Dialog LIZJ;
    public final RunnableC19842012dT LIZLLL;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.12dT] */
    public C19841912dS(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FakeToast_<init>_mHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        Dialog dialog = new Dialog(context, R.style.__res_0x7f120cb7);
        this.LIZJ = dialog;
        this.LIZLLL = new Runnable() { // from class: X.12dT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19841912dS c19841912dS = this.a;
                c19841912dS.getClass();
                try {
                    if (c19841912dS.LIZJ.isShowing()) {
                        c19841912dS.LIZJ.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.uic.toa.fak3", "hipoptoa", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 16);
            window.setLayout(-2, -2);
            window.setGravity(17);
        }
    }
}
