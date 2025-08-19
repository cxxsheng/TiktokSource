package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ITf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471240ITf implements InterfaceC471250ITg {
    public PthreadHandlerThreadV2 a;
    public TransmitHandler b;
    public volatile boolean c;

    @Override // X.InterfaceC471250ITg
    public final void LJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.c) {
            return;
        }
        TransmitHandler transmitHandler = null;
        if (this.b == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("C2ComposerImpl");
            sb.append(hashCode());
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
            this.a = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.a;
            if (pthreadHandlerThreadV22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("asyncThread");
                pthreadHandlerThreadV22 = null;
            }
            TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
            QmiHandler.setName2(transmitHandler2, "HandlerThreadAsyncTask_init_asyncHandler");
            this.b = transmitHandler2;
        }
        TransmitHandler transmitHandler3 = this.b;
        if (transmitHandler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asyncHandler");
        } else {
            transmitHandler = transmitHandler3;
        }
        transmitHandler.post(runnable);
    }
}
