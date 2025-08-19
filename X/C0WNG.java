package X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0WNG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WNG {
    public final Dialog LIZ;
    public final ImageView LIZIZ;
    public final TextView LIZJ;
    public final View LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final TransmitHandler LJI;
    public final C0WNI LJII;

    public final void LIZ() {
        if (this.LJ) {
            return;
        }
        try {
            if (this.LIZ.isShowing()) {
                this.LIZ.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.hu.t.pop5", "hipoptoa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WNI] */
    public C0WNG(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PopupToast_<init>_mHandler");
        this.LJI = transmitHandler;
        this.LJII = new Runnable() { // from class: X.0WNI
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d29e5, (ViewGroup) null);
            this.LIZLLL = viewInflate;
            this.LIZIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
            this.LIZJ = textView;
            textView.setMaxWidth((int) ((((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth() * 0.68d) - 80.0d));
            dialog.setContentView(viewInflate);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.Transparent)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(dialog.getWindow(), 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(dialog.getWindow(), 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(dialog.getWindow(), 16);
            dialog.getWindow().setLayout(-2, -2);
            dialog.getWindow().setGravity(17);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.hu.t.pop5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(int i, CharSequence charSequence, int i2) {
        boolean z;
        if (!this.LJ && i2 > 0) {
            if (i > 0) {
                this.LIZIZ.setImageResource(i);
                this.LIZIZ.setVisibility(0);
                z = true;
            } else {
                this.LIZIZ.setVisibility(8);
                z = false;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.LIZJ.setText(charSequence);
            } else if (!z) {
                return;
            }
            if ((charSequence instanceof SpannableStringBuilder) || (charSequence instanceof SpannableString)) {
                this.LIZJ.setHighlightColor(0);
                this.LIZJ.setMovementMethod(LinkMovementMethod.getInstance());
            }
            QmiHandler.removeCallbacks2(this.LJI, this.LJII);
            LIZ();
            try {
                this.LIZ.getWindow().setGravity(17);
                if (this.LJFF) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow()), 5380);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.LIZ);
                TimonTransmit.android_view_View_postDelayed(this.LIZJ, new Runnable() { // from class: X.0WNH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZJ.sendAccessibilityEvent(128);
                    }
                }, 1L);
                this.LJI.postDelayed(this.LJII, i2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.hu.t.pop5", "stoa", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
