package X;

import android.view.View;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiFruitBasicBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1227180hvl implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final long c;
    public final /* synthetic */ KiwiFruitBasicBehavior<V> d;

    @Override // java.lang.Runnable
    public final void run() {
        KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior = this.d;
        if (kiwiFruitBasicBehavior.H > this.c) {
            return;
        }
        ViewDragHelper viewDragHelper = kiwiFruitBasicBehavior.s;
        if (viewDragHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            viewDragHelper = null;
        }
        if (viewDragHelper.continueSettling(true)) {
            TimonTransmit.android_view_View_postOnAnimation(this.a, this);
        } else {
            KiwiFruitBasicBehavior.LJIIIIZZ(this.d, this.b);
        }
    }

    public RunnableC1227180hvl(KiwiFruitBasicBehavior kiwiFruitBasicBehavior, View view, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = kiwiFruitBasicBehavior;
        this.a = view;
        this.b = i;
        this.c = jCurrentTimeMillis;
    }
}
