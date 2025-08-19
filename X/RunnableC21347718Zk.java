package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.18Zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21347718Zk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Function1 g;

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect;
        if (this.a == null) {
            return;
        }
        Rect rect2 = new Rect();
        this.b.setEnabled(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.b, rect2);
        rect2.top -= this.c;
        rect2.bottom += this.d;
        rect2.left -= this.e;
        rect2.right += this.f;
        TouchDelegate touchDelegate = new TouchDelegate(rect2, this.b);
        View view = this.a;
        if (view instanceof View) {
            view.setTouchDelegate(touchDelegate);
        }
        if (C18WZ.LIZ().LJ().isDebug()) {
            Function1 function1 = this.g;
            View view2 = this.b;
            View view3 = this.a;
            int i = this.c;
            int i2 = this.d;
            int i3 = this.e;
            int i4 = this.f;
            if (!C18WZ.LIZ().LJ().isDebug()) {
                rect = null;
            } else {
                Rect rect3 = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view3, rect3);
                rect = new Rect();
                view2.getGlobalVisibleRect(rect);
                int i5 = rect.top - i;
                rect.top = i5;
                rect.bottom += i2;
                rect.left -= i3;
                rect.right += i4;
                rect.top = Math.max(rect3.top, i5);
                rect.left = Math.max(rect3.left, rect.left);
                rect.bottom = Math.min(rect3.bottom, rect.bottom);
                rect.right = Math.min(rect3.right, rect.right);
            }
            function1.invoke(rect);
        }
    }

    public RunnableC21347718Zk(View view, View view2, int i, int i2, int i3, int i4, Function1 function1) {
        this.a = view;
        this.b = view2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = function1;
    }
}
