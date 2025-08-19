package X;

import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1899950zQs implements Runnable {
    public CallbackRunnable _d_p;
    public final long a;
    public final WeakReference<Object> b;

    @Override // java.lang.Runnable
    public final void run() {
        final Object obj = this.b.get();
        if (obj == null) {
            return;
        }
        final C1899970zQu c1899970zQu = C1899940zQr.LIZ;
        long j = this.a;
        c1899970zQu.getClass();
        LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable(obj) { // from class: X.0zQo
            public CallbackRunnable _d_p;
            public final WeakReference<Object> a;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj2 = this.a.get();
                if (obj2 == null) {
                    return;
                }
                this.b.LIZJ(obj2);
            }

            {
                this.a = new WeakReference<>(obj);
            }
        }, j);
    }

    public RunnableC1899950zQs(Object target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.a = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.b = new WeakReference<>(target);
    }
}
