package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hy0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1228570hy0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AsyncQuery a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.a.LIZ, rect);
        rect.top -= this.b;
        rect.bottom += this.c;
        rect.left -= this.d;
        rect.right += this.e;
        TouchDelegate touchDelegate = new TouchDelegate(rect, this.a.LIZ);
        if (View.class.isInstance(this.a.LIZ.getParent())) {
            Object parent = this.a.LIZ.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setTouchDelegate(touchDelegate);
        }
    }

    public RunnableC1228570hy0(AsyncQuery asyncQuery, int i, int i2, int i3, int i4) {
        this.a = asyncQuery;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
