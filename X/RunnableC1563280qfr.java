package X;

import com.lynx.tasm.provider.AbsTemplateProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1563280qfr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbsTemplateProvider.Callback a;
    public final /* synthetic */ byte[] b;

    public RunnableC1563280qfr(AbsTemplateProvider.Callback callback, byte[] bArr) {
        this.a = callback;
        this.b = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onSuccess(this.b);
    }
}
