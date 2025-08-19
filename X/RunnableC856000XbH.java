package X;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorPizzaDataManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC856000XbH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Object a;
    public final /* synthetic */ Function1<View, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC856000XbH(Object obj, Function1<? super View, Unit> function1) {
        this.a = obj;
        this.b = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Object obj = this.a;
        if (obj instanceof Dialog) {
            Window window2 = ((Dialog) obj).getWindow();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                this.b.invoke(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2);
                return;
            }
            return;
        }
        if (obj instanceof DialogFragment) {
            Dialog dialog = ((DialogFragment) obj).getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
                return;
            }
            this.b.invoke(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            return;
        }
        if (!(obj instanceof InterfaceC856300Xbl)) {
            return;
        }
        try {
            final View rootView = ((InterfaceC856300Xbl) obj).getRootView();
            View viewLIZ = DialogMonitorPizzaDataManager.LIZ(rootView);
            if (viewLIZ != null && Intrinsics.areEqual(viewLIZ.getClass().getSimpleName(), "DecorView")) {
                if (viewLIZ == null) {
                    return;
                }
                this.b.invoke(viewLIZ);
            } else {
                if (rootView == null) {
                    return;
                }
                final Function1<View, Unit> function1 = this.b;
                TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.0XbG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Lazy lazy = DialogMonitorPizzaDataManager.LIZ;
                        View viewLIZ2 = DialogMonitorPizzaDataManager.LIZ(rootView);
                        if (viewLIZ2 != null) {
                            function1.invoke(viewLIZ2);
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.dia10.man.DialogMonitorPizzaDataManager$getDialogDecorView$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
