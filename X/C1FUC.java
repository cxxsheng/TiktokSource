package X;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollConfig;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FUC, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FUC implements C1FY7, Runnable {
    public static final int f = ((ProfileNestedScrollConfig) ProfileNestedScrollOptExp.LIZIZ.getValue()).getRecoveryMaxMs();
    public static final DecelerateInterpolator g = new DecelerateInterpolator();
    public CallbackRunnable _d_p;
    public final int a;
    public final Function1<Integer, Unit> b;
    public boolean c;
    public long d;
    public final WeakReference<View> e;

    @Override // X.C1FY7
    public final boolean isRunning() {
        return this.c;
    }

    @Override // X.C1FY7
    public final void cancel() {
        this.c = false;
        this.d = -1L;
        View view = this.e.get();
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.d;
        int i = f;
        if (jCurrentTimeMillis > i) {
            z = true;
        } else {
            z = false;
        }
        if (this.c && !z) {
            this.b.invoke(Integer.valueOf((int) (this.a * g.getInterpolation(1 - ((r3 - r5) / i)))));
            View view = this.e.get();
            if (view != null) {
                TimonTransmit.android_view_View_postOnAnimation(view, this);
                return;
            }
            return;
        }
        this.b.invoke(0);
        cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1FUC(View view, int i, Function1<? super Integer, Unit> callBack) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.a = i;
        this.b = callBack;
        this.d = -1L;
        this.e = new WeakReference<>(view);
    }
}
