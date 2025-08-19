package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS139S1100000_14;

/* renamed from: X.0Msn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC586580Msn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C586550Msk a;
    public final /* synthetic */ Map<String, Object> b;
    public final /* synthetic */ String c;

    public RunnableC586580Msn(C586550Msk c586550Msk, Map<String, Object> map, String str) {
        this.a = c586550Msk;
        this.b = map;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C586550Msk c586550Msk = this.a;
        if (c586550Msk.LIZ.LJIIIIZZ(new C586530Msi(this.b, new ALambdaS139S1100000_14(c586550Msk, this.c, 7), true), null, null)) {
            this.a.LJFF = null;
        }
    }
}
