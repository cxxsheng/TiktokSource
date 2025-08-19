package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Uhg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783530Uhg {
    public static C0V1P LIZ;
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SmartToastUtils_<clinit>_sMainHandler");
        LIZIZ = transmitHandler;
    }

    public static void LIZ(Context context, int i) {
        final String string;
        if (context != null) {
            if (i > 0) {
                string = context.getString(i);
            } else {
                string = "";
            }
            final Context applicationContext = context.getApplicationContext();
            final Drawable drawable = null;
            LIZIZ.post(new Runnable() { // from class: X.0V1O
                public CallbackRunnable _d_p;
                public final /* synthetic */ int c = 1500;

                /* JADX WARN: Type inference failed for: r4v1, types: [X.0V1P, android.widget.Toast] */
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C0V1P c0v1p = C783530Uhg.LIZ;
                        if (c0v1p != null) {
                            c0v1p.cancel();
                        }
                        Context context2 = applicationContext;
                        String str = string;
                        int i2 = this.c;
                        ?? r4 = new Toast(context2) { // from class: X.0V1P
                        };
                        View viewInflate = View.inflate(context2, R.layout.__res_0x7f0d3547, null);
                        viewInflate.setBackgroundResource(R.drawable.__res_0x7f085c04);
                        int i3 = 8;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ymn).setVisibility(8);
                        r4.setView(viewInflate);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ymo)).setText(str);
                        r4.setDuration(i2);
                        C783530Uhg.LIZ = r4;
                        Drawable drawable2 = drawable;
                        View viewCom_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView(r4);
                        if (viewCom_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView != null) {
                            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView, R.id.ymn);
                            if (imageView != null) {
                                imageView.setImageDrawable(drawable2);
                                if (drawable2 != null) {
                                    i3 = 0;
                                }
                                imageView.setVisibility(i3);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow(C783530Uhg.LIZ);
                            return;
                        }
                        throw new RuntimeException("This Toast was not created with Toast.makeText()");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.ut.SmartToastUtils$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }
}
