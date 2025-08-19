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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WHL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WHL {
    public final Dialog LIZ;
    public final ImageView LIZIZ;
    public final TextView LIZJ;
    public final View LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final TransmitHandler LJII;
    public final C0WHM LJIIIIZZ;

    public final void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow()), 5380);
    }

    public final void LIZ() {
        if (this.LJ) {
            return;
        }
        try {
            if (this.LIZ.isShowing()) {
                this.LIZ.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.sd.pop5", "hipoptoa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WHM] */
    public C0WHL(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PopupToast_<init>_mHandler");
        this.LJII = transmitHandler;
        this.LJIIIIZZ = new Runnable() { // from class: X.0WHM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Dialog dialog = new Dialog(context, R.style.__res_0x7f120a1e);
        this.LIZ = dialog;
        try {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d29e6, (ViewGroup) null);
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
            CatcherTrace.reportThrowable(th, "c.s.a.sd.pop5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(int i, String str, int i2, int i3) {
        if (!this.LJ && i2 > 0) {
            boolean z = false;
            if (i > 0) {
                this.LIZIZ.setImageResource(i);
                this.LIZIZ.setVisibility(0);
                z = true;
            } else {
                this.LIZIZ.setVisibility(8);
            }
            if (!StringUtils.isEmpty(str)) {
                this.LIZJ.setText(str);
            } else if (!z) {
                return;
            }
            QmiHandler.removeCallbacks2(this.LJII, this.LJIIIIZZ);
            LIZ();
            try {
                this.LIZ.getWindow().setGravity(i3);
                if (this.LJI) {
                    LIZIZ();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.LIZ);
                this.LJII.postDelayed(this.LJIIIIZZ, i2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.sd.pop5", "stoa", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
