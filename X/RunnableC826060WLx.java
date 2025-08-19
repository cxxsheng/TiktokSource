package X;

import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.TuringLiveDetectActivity;
import com.bytedance.bdturing.livedetect.view.LiveDetectView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.0WLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC826060WLx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ Exception b;
    public final /* synthetic */ LiveDetectView c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        if (this.c.d.get() != 3) {
            C0WMA c0wma = this.c.f;
            int i = this.a;
            String message = this.b.getMessage();
            C0WM9 c0wm9 = (C0WM9) c0wma;
            if (40001 == i) {
                final TuringLiveDetectActivity turingLiveDetectActivity = c0wm9.LIZ;
                int i2 = turingLiveDetectActivity.u;
                if (i2 < 2) {
                    int i3 = i2 + 1;
                    turingLiveDetectActivity.u = i3;
                    turingLiveDetectActivity.e.postDelayed(new Runnable() { // from class: X.0WLz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TuringLiveDetectActivity turingLiveDetectActivity2 = turingLiveDetectActivity;
                            if (!turingLiveDetectActivity2.d) {
                                try {
                                    turingLiveDetectActivity2.h4("");
                                    turingLiveDetectActivity2.r = true;
                                    turingLiveDetectActivity2.f.LJIIIIZZ();
                                    turingLiveDetectActivity.j4();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.TuringLiveDetectActivity$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }
                    }, i3 * 500);
                } else {
                    turingLiveDetectActivity.Z3(new Runnable() { // from class: X.0WJk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TuringLiveDetectActivity turingLiveDetectActivity2 = turingLiveDetectActivity;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(turingLiveDetectActivity2, turingLiveDetectActivity2.getString(R.string.__res_0x7f11b403), 1));
                        }
                    });
                }
            }
            EventReport.LJIILL(i, c0wm9.LIZ.v, message);
        }
    }

    public RunnableC826060WLx(LiveDetectView liveDetectView, int i, Exception exc) {
        this.c = liveDetectView;
        this.a = i;
        this.b = exc;
    }
}
