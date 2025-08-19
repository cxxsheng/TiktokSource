package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.197G, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C197G {
    public final C197J LIZ;
    public final C197F LIZIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.197F] */
    public C197G(long j, C197D listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = new CountDownTimer(j, 1000L) { // from class: X.197F
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    this.LIZ.onFinish();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
                this.LIZ.onTick(j2);
            }
        };
    }
}
