package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class ViewTreeObserverOnDrawListenerC2238751Cd4 implements ViewTreeObserver.OnDrawListener {
    public static final /* synthetic */ int d = 0;
    public final View a;
    public final Function0<Unit> b;
    public boolean c;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.invoke();
        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.1Cd5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.a.getViewTreeObserver().isAlive()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(this.a.a.getViewTreeObserver(), this.a);
                }
            }
        });
    }

    public ViewTreeObserverOnDrawListenerC2238751Cd4(View view, Function0<Unit> onDrawCallback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onDrawCallback, "onDrawCallback");
        this.a = view;
        this.b = onDrawCallback;
    }
}
