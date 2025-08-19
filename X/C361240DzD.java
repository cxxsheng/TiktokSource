package X;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0DzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361240DzD {
    public final View LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public final InterfaceC361280DzH LJ;
    public final ViewTreeObserverOnGlobalLayoutListenerC361270DzG LJFF;
    public final int LJI;

    public final void LIZ(Boolean bool) {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.LIZ, rect);
        int i = rect.bottom - rect.top;
        if (i != this.LIZIZ) {
            int height = this.LIZ.getRootView().getHeight();
            int i2 = height - i;
            if (i2 > height / 4) {
                if (bool.booleanValue()) {
                    this.LIZ.setPadding(0, 0, 0, Math.max(0, (this.LIZJ - ((height - i2) + this.LIZLLL)) - this.LJI));
                } else {
                    this.LIZ.setPadding(0, 0, 0, 0);
                }
                InterfaceC361280DzH interfaceC361280DzH = this.LJ;
                if (interfaceC361280DzH != null) {
                    interfaceC361280DzH.onKeyboardShow();
                }
            } else {
                this.LIZ.setPadding(0, 0, 0, 0);
                InterfaceC361280DzH interfaceC361280DzH2 = this.LJ;
                if (interfaceC361280DzH2 != null) {
                    interfaceC361280DzH2.onKeyboardHide();
                }
            }
            this.LIZ.requestLayout();
            this.LIZIZ = i;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0DzG] */
    public C361240DzD(Activity activity, C361250DzE c361250DzE, final Boolean bool) {
        try {
            this.LJI = 0;
            this.LJ = c361250DzE;
            this.LIZLLL = activity.getResources().getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(activity.getResources(), "status_bar_height", "dimen", "android"));
            View childAt = ((FrameLayout) activity.findViewById(R.id.content)).getChildAt(1);
            if (childAt instanceof ViewGroup) {
                this.LIZ = ((ViewGroup) childAt).getChildAt(0);
            }
            if (this.LIZ == null) {
                return;
            }
            this.LJFF = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0DzG
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    C361240DzD c361240DzD = this.a;
                    Boolean bool2 = bool;
                    c361240DzD.getClass();
                    try {
                        c361240DzD.LIZJ = c361240DzD.LIZ.getHeight();
                        c361240DzD.LIZ(bool2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.AndroidBug5497Workaround", "lam22", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            };
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.AndroidBug5497Workaround", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                ECExceptionMonitor.ensureNotReachHere(th);
                return;
            }
            throw th;
        }
    }
}
