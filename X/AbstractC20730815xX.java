package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15xX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20730815xX {
    public Aweme LIZ;
    public Activity LIZIZ;
    public AwemeProgressDialog LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public int LJIIIIZZ;
    public final TransmitHandler LJIIIZ;
    public final RunnableC20731015xZ LJIIJ;

    public final void LIZ() {
        AwemeProgressDialog awemeProgressDialog = this.LIZJ;
        if (awemeProgressDialog != null) {
            try {
                awemeProgressDialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.do.bas222", "disdi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZJ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15xZ] */
    public AbstractC20730815xX(Activity activity) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseDownloadShareHelper_<init>_mHandler");
        this.LJIIIZ = transmitHandler;
        this.LJIIJ = new Runnable() { // from class: X.15xZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC20730815xX abstractC20730815xX = this.a;
                AwemeProgressDialog awemeProgressDialog = abstractC20730815xX.LIZJ;
                if (awemeProgressDialog != null) {
                    int i = abstractC20730815xX.LJIIIIZZ;
                    if (i >= 100) {
                        i = 100;
                    }
                    awemeProgressDialog.setProgress(i);
                }
            }
        };
        this.LIZIZ = activity;
    }
}
