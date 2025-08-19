package X;

import com.ss.android.ugc.aweme.hotspot.share.longimage.LongImageShareDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15to, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20707715to {
    public final InterfaceC20708915u0 LIZ;
    public final InterfaceC20708115ts LIZIZ;
    public final RunnableC20707815tp LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15tp] */
    public C20707715to(InterfaceC20708915u0 params, LongImageShareDialog callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = params;
        this.LIZIZ = callback;
        this.LIZJ = new Runnable() { // from class: X.15tp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ.onError(new C963040b3j(6, null));
            }
        };
    }
}
