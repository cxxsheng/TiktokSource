package X;

import android.content.Context;
import android.os.Build;
import android.os.Vibrator;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0kKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1319530kKi implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Ref.ObjectRef<Disposable> a;
    public final /* synthetic */ C1319820kLB b;
    public final /* synthetic */ HotSearchItem c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ C1319910kLK e;

    public RunnableC1319530kKi(HotSearchItem hotSearchItem, C1319820kLB c1319820kLB, C1319910kLK c1319910kLK, Ref.ObjectRef objectRef, boolean z) {
        this.a = objectRef;
        this.b = c1319820kLB;
        this.c = hotSearchItem;
        this.d = z;
        this.e = c1319910kLK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        long j;
        this.a.element = null;
        this.b.i.f.setValue(this.c);
        this.b.h.Zk1(true);
        if (this.d && (context = this.e.getQContext().context()) != null) {
            Object systemService = context.getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            Vibrator vibrator = (Vibrator) systemService;
            if (Build.VERSION.SDK_INT < 26) {
                j = 30;
            } else {
                j = 15;
            }
            vibrator.vibrate(j);
        }
    }
}
