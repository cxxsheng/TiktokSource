package X;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0LTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC547710LTi implements Runnable {
    public CallbackRunnable _d_p;
    public final AbstractC2139508Jq a;
    public final TransmitHandler b;
    public final ViewStub d;
    public View e;
    public int f;
    public float g;
    public int h;
    public long i;
    public final DialogShowingManager j;
    public final AccelerateDecelerateInterpolator c = new AccelerateDecelerateInterpolator();
    public boolean k = false;
    public final RunnableC547720LTj l = new Runnable() { // from class: X.0LTj
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (ABManager.getInstance().getBooleanValue(true, "swipe_guide_style", 31744, false)) {
                return;
            }
            this.a.getClass();
            if (!C1700730uFY.LIZJ()) {
                return;
            }
            RunnableC547710LTi runnableC547710LTi = this.a;
            runnableC547710LTi.k = true;
            runnableC547710LTi.b.post(runnableC547710LTi);
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final float f1651m = 0.35f;

    public final void LIZ() {
        QmiHandler.removeCallbacksAndMessages2(this.b, null);
        this.g = 0.0f;
        this.h = 0;
        this.i = 0L;
        View view = this.e;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        if (this.a.LIZJ()) {
            try {
                this.a.LJ();
                if (this.k) {
                    C1700730uFY.LIZIZ();
                    this.k = false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.swi26", "sto", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f = 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getChildCount() <= 0) {
            return;
        }
        if (this.i == 0) {
            if (this.e == null) {
                this.e = this.d.inflate();
            }
            this.i = SystemClock.uptimeMillis();
            this.h = (int) (UIUtils.getScreenHeight(this.a.getContext()) * this.f1651m);
            this.a.LIZLLL();
            this.j.setSwipeUpGuideShowing(true);
            this.b.post(this);
            View view = this.e;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.i;
            if (jUptimeMillis < 800) {
                int i = this.h;
                if (this.a.LIZJ()) {
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    float f = this.g;
                    float interpolation = this.c.getInterpolation(((jUptimeMillis2 - r0) * 1.0f) / 800.0f) * i;
                    this.g = interpolation;
                    this.a.LIZIZ(f - interpolation);
                }
                this.b.post(this);
            } else if (jUptimeMillis < 1300) {
                this.b.post(this);
            } else {
                this.e.setVisibility(8);
                if (this.a.LIZJ()) {
                    this.a.LJ();
                }
                if (this.f < 1) {
                    this.g = 0.0f;
                    this.h = 0;
                    this.i = 0L;
                    View view2 = this.e;
                    if (view2 != null) {
                        view2.setAlpha(0.0f);
                    }
                    this.f++;
                    this.b.postDelayed(this, 2000L);
                } else if (this.k) {
                    C1700730uFY.LIZIZ();
                    this.j.setSwipeUpGuideShowing(false);
                    this.k = false;
                }
            }
        }
        long jUptimeMillis3 = SystemClock.uptimeMillis() - this.i;
        if (jUptimeMillis3 <= 300) {
            this.e.setAlpha((jUptimeMillis3 * 1.0f) / 300.0f);
        } else {
            if (jUptimeMillis3 < 1000 || jUptimeMillis3 > 1300) {
                return;
            }
            this.e.setAlpha(((1300 - jUptimeMillis3) * 1.0f) / 300.0f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0LTj] */
    public RunnableC547710LTi(VerticalViewPager verticalViewPager, ViewStub viewStub) {
        this.a = verticalViewPager;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SwipeUpGuide2Helper_<init>_mHandler");
        this.b = transmitHandler;
        this.d = viewStub;
        this.j = DialogShowingManager.getInstance(verticalViewPager.getContext());
    }
}
