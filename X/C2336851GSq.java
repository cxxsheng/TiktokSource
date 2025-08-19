package X;

import android.os.Looper;
import android.os.MessageQueue;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2336851GSq extends AbstractC2336811GSm {
    public final InterfaceC2336721GSd LIZIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1GSv] */
    @Override // X.AbstractC2336811GSm
    public final void LIZ() {
        final ?? r1 = new MessageQueue.IdleHandler() { // from class: X.1GSv
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                C2336731GSe.LIZ(this.LIZ.LIZIZ);
                return false;
            }
        };
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0ISP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Looper.myQueue().addIdleHandler(r1);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2336851GSq(InterfaceC2336721GSd target) {
        super(target);
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZIZ = target;
    }
}
