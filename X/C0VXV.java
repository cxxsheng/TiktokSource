package X;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0VXV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VXV implements ViewTreeObserver.OnGlobalLayoutListener {
    public final View a;
    public final View b;
    public final Function0<Integer> c;
    public final int d;
    public boolean e;
    public C0URF f;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (!this.e) {
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.a, iArr);
        int height = iArr[1] + this.a.getHeight();
        C0URF c0urf = this.f;
        C0URF c0urf2 = null;
        if (c0urf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelLocation");
            c0urf = null;
        }
        int i = c0urf.LIZIZ - height;
        C0URF c0urf3 = this.f;
        if (c0urf3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelLocation");
            c0urf3 = null;
        }
        int i2 = c0urf3.LIZ - i;
        C0URF c0urf4 = this.f;
        if (c0urf4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelLocation");
        } else {
            c0urf2 = c0urf4;
        }
        Math.min(i2, c0urf2.LIZ);
        if (i < 0 && Math.abs(i) < this.d) {
            Math.abs(i);
        }
    }

    public C0VXV(View rootView, ConstraintLayout inputPanelContainer, Function0 fetchMinPanelHeight, int i) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(inputPanelContainer, "inputPanelContainer");
        Intrinsics.checkNotNullParameter(fetchMinPanelHeight, "fetchMinPanelHeight");
        this.a = rootView;
        this.b = inputPanelContainer;
        this.c = fetchMinPanelHeight;
        this.d = i;
        TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.0VXW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.a.b, iArr);
                C0VXV c0vxv = this.a;
                c0vxv.f = new C0URF(c0vxv.b.getHeight(), iArr[1] + this.a.b.getHeight());
                this.a.c.invoke().intValue();
                this.a.e = true;
            }
        });
    }
}
