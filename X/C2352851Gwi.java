package X;

import android.app.ProgressDialog;
import android.os.Message;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Gwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352851Gwi implements WeakHandler.IHandler {
    public ProgressDialog a;
    public int b;
    public TextView c;
    public final WeakHandler d;
    public final RunnableC2352891Gwm e;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Gwm] */
    public C2352851Gwi() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "CustomProgressDialog_<init>_mHandler");
        this.d = weakHandler;
        this.e = new Runnable() { // from class: X.1Gwm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ProgressDialog progressDialog = this.a.a;
                if (progressDialog != null && progressDialog.isShowing()) {
                    this.a.a.dismiss();
                }
            }
        };
    }
}
