package X;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826620WOb {
    public final Dialog LIZ;
    public final ImageView LIZIZ;
    public final TextView LIZJ;
    public final View LIZLLL;
    public final TransmitHandler LJ;
    public final RunnableC826630WOc LJFF;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WOc] */
    public C826620WOb(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PopupToast_<init>_mHandler");
        this.LJ = transmitHandler;
        this.LJFF = new Runnable() { // from class: X.0WOc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C826620WOb c826620WOb = this.a;
                c826620WOb.getClass();
                try {
                    if (c826620WOb.LIZ.isShowing()) {
                        c826620WOb.LIZ.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.uik.toa.pop5", "hipoptoa", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Dialog dialog = new Dialog(context, R.style.__res_0x7f120a1e);
        this.LIZ = dialog;
        try {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d22a6, (ViewGroup) null);
            this.LIZLLL = viewInflate;
            this.LIZIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
            this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
            dialog.setContentView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(dialog.getWindow(), 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(dialog.getWindow(), 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(dialog.getWindow(), 16);
            dialog.getWindow().setLayout(-2, -2);
            dialog.getWindow().setGravity(17);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.uik.toa.pop5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
