package X;

import android.net.Uri;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H57, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H57 implements Runnable {
    public CallbackRunnable _d_p;
    public final Function1<Uri, Unit> a;
    public Uri b;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.invoke(this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0H57(Function1<? super Uri, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        this.a = onChange;
    }
}
