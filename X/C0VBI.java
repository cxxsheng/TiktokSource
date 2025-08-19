package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VBI, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VBI implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC790530Usy a;
    public final String b;
    public final int c;
    public final View d;

    @Override // java.lang.Runnable
    public final void run() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.d.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0VBJ
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.d.getViewTreeObserver(), this);
                C0VBI c0vbi = this.a;
                c0vbi.a.LIZ(c0vbi.c, c0vbi.b);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
    }

    public C0VBI(InterfaceC790530Usy monitorManager, String businessId, int i, View view) {
        Intrinsics.checkNotNullParameter(monitorManager, "monitorManager");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = monitorManager;
        this.b = businessId;
        this.c = i;
        this.d = view;
    }
}
