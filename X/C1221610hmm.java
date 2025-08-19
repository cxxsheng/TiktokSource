package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0hmm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221610hmm {
    public final View LIZ;
    public final FrameLayout.LayoutParams LIZIZ;
    public final Window LIZJ;

    public static void LIZ(Context context) throws Resources.NotFoundException {
        try {
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "status_bar_height", "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier) >= context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier)) {
                    return;
                }
                context.getResources().getDisplayMetrics();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fee63.ut.GlobalLayoutUtil", "gstabarhe", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
        }
    }

    public C1221610hmm(Window window, View view) throws Resources.NotFoundException {
        LIZ(view.getContext());
        this.LIZ = view;
        this.LIZJ = window;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0hmn
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws Resources.NotFoundException {
                Window window2;
                C1221610hmm c1221610hmm = this.a;
                if ((c1221610hmm.LIZ.getContext() instanceof Activity) && (window2 = c1221610hmm.LIZJ) != null && (window2.getAttributes().flags & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(c1221610hmm.LIZ, rect);
                    int i = rect.bottom - rect.top;
                    int height = c1221610hmm.LIZ.getRootView().getHeight();
                    C1221610hmm.LIZ(c1221610hmm.LIZ.getContext());
                    if (height - i > height / 4) {
                        c1221610hmm.LIZIZ.height = i;
                    } else {
                        c1221610hmm.LIZIZ.height = -1;
                    }
                    c1221610hmm.LIZ.requestLayout();
                }
            }
        });
        this.LIZIZ = (FrameLayout.LayoutParams) view.getLayoutParams();
    }
}
