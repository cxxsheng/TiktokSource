package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Xec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC858070Xec implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Ref.ObjectRef a;
    public final /* synthetic */ CountDownLatch b;

    public RunnableC858070Xec(Ref.ObjectRef objectRef, CountDownLatch countDownLatch) {
        this.a = objectRef;
        this.b = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0WZS.LIZ(new Function2<Bitmap, Long, Unit>() { // from class: X.0Xed
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(Bitmap bitmap, Long l) {
                l.longValue();
                RunnableC858070Xec runnableC858070Xec = this.a;
                runnableC858070Xec.a.element = bitmap;
                runnableC858070Xec.b.countDown();
                return Unit.INSTANCE;
            }
        });
    }
}
