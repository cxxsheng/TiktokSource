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
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WHI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WHI {
    public final Dialog LIZ;
    public final ImageView LIZIZ;
    public final TextView LIZJ;
    public final View LIZLLL;
    public final TransmitHandler LJ;
    public final C0WHJ LJFF;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WHJ] */
    public C0WHI(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ToastWithIcon_<init>_mHandler");
        this.LJ = transmitHandler;
        this.LJFF = new Runnable() { // from class: X.0WHJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0WHI c0whi = this.a;
                c0whi.getClass();
                try {
                    if (c0whi.LIZ.isShowing()) {
                        c0whi.LIZ.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ut.toa1", "hipoptoa", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d229d, (ViewGroup) null);
        this.LIZLLL = viewInflate;
        this.LIZIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
        this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        Dialog dialog = new Dialog(context, R.style.__res_0x7f120a1e);
        this.LIZ = dialog;
        dialog.setContentView(viewInflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(dialog.getWindow(), 8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(dialog.getWindow(), 32);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(dialog.getWindow(), 16);
        dialog.getWindow().setLayout(-2, -2);
        dialog.getWindow().setGravity(17);
    }

    public final void LIZ(final View view, final int i, final int i2, final String str, final int i3, final int i4) {
        if (!UIUtils.isInUIThread()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ToastWithIcon_showToast");
            transmitHandler.post(new Runnable() { // from class: X.0WHK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.g.LIZ(view, i, i2, str, i3, i4);
                }
            });
            return;
        }
        if (i3 <= 0) {
            return;
        }
        boolean z = false;
        if (i > 0) {
            this.LIZIZ.setImageResource(i);
            this.LIZIZ.setVisibility(0);
            z = true;
        } else {
            this.LIZIZ.setVisibility(8);
        }
        if (i2 > 0) {
            this.LIZJ.setText(i2);
        } else if (!StringUtils.isEmpty(str)) {
            this.LIZJ.setText(str);
        } else if (!z) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
        try {
            if (this.LIZ.isShowing()) {
                this.LIZ.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ut.toa1", "hipoptoa", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            this.LIZ.getWindow().setGravity(i4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.LIZ);
            this.LJ.postDelayed(this.LJFF, i3);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.ut.toa1", "stoa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
