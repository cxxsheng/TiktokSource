package X;

import android.view.View;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15IS, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15IS extends PopupWindow {
    public Function0<Unit> LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15IS(ConstraintLayout contentView) {
        super(contentView, -1, -1);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
    }

    public final void LIZ(boolean z) {
        if (z) {
            Function0<Unit> function0 = this.LIZ;
            if (function0 != null) {
                function0.invoke();
            }
            View contentView = getContentView();
            if (contentView != null) {
                TimonTransmit.android_view_View_postDelayed(contentView, new Runnable() { // from class: X.15IT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
                    }
                }, 50L);
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
    }
}
