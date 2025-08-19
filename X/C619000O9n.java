package X;

import com.GlobalProxyLancet;
import com.bytedance.android.uicomponent.popover.PopOver;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619000O9n extends PopOver {
    @Override // com.bytedance.android.uicomponent.popover.PopOver, android.widget.PopupWindow
    public final void dismiss() {
        if (getContentView() != null && getContentView().getVisibility() == 8) {
            C07WV c07wv = this.LJIJJLI;
            if (c07wv != null) {
                c07wv.bubbleDismiss();
            }
            LJFF();
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C619000O9n(PopOver.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LJIL = new Runnable() { // from class: X.0O9p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
            }
        };
    }
}
