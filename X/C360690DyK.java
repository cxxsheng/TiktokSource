package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0DyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360690DyK {
    public final View LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public final InterfaceC360710DyM LJ;
    public final ViewTreeObserverOnGlobalLayoutListenerC360700DyL LJFF;
    public final int LJI;
    public final View LJII;
    public final View LJIIIIZZ;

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
                InterfaceC360710DyM interfaceC360710DyM = this.LJ;
                if (interfaceC360710DyM != null) {
                    interfaceC360710DyM.onKeyboardShow();
                }
            } else {
                this.LIZ.setPadding(0, 0, 0, 0);
                InterfaceC360710DyM interfaceC360710DyM2 = this.LJ;
                if (interfaceC360710DyM2 != null) {
                    interfaceC360710DyM2.onKeyboardHide();
                }
            }
            this.LIZ.requestLayout();
            this.LIZIZ = i;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0DyL] */
    public C360690DyK(View view, C360670DyI c360670DyI, final Boolean bool, int i) {
        try {
            this.LJI = i;
            this.LJ = c360670DyI;
            this.LIZLLL = ScreenUtils.getStatusBarHeight();
            if (view instanceof ViewGroup) {
                this.LIZ = ((ViewGroup) view).getChildAt(0);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.izo);
                this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.izn);
                this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                ViewParent parent = view.getParent();
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null && (parent instanceof ViewGroup)) {
                    this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ViewGroup) parent, R.id.izo);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null && (parent instanceof ViewGroup)) {
                    this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ViewGroup) parent, R.id.izn);
                }
            } else if (view == null) {
                return;
            }
            this.LJFF = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0DyL
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    C360690DyK c360690DyK = this.a;
                    Boolean bool2 = bool;
                    c360690DyK.getClass();
                    try {
                        c360690DyK.LIZJ = c360690DyK.LIZ.getHeight();
                        View view2 = c360690DyK.LJIIIIZZ;
                        if (view2 == null || !view2.hasFocus()) {
                            View view3 = c360690DyK.LJII;
                            if (view3 != null && view3.hasFocus()) {
                                return;
                            }
                            c360690DyK.LIZ(bool2);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.man.KeyboardHandler", "lam22", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            };
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.man.KeyboardHandler", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                ECExceptionMonitor.ensureNotReachHere(th);
                return;
            }
            throw th;
        }
    }
}
