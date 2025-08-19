package X;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.11PR, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11PR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ InterfaceC19536711Ow c;
    public final /* synthetic */ C11UM d;
    public final /* synthetic */ C19550511Ue e;

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        this.e.LIZIZ.LIZIZ(this.a, this.b, this.c, this.d);
    }

    public C11PR(C19550511Ue c19550511Ue, Context context, int i, InterfaceC19536711Ow interfaceC19536711Ow, C11UM c11um) {
        this.e = c19550511Ue;
        this.a = context;
        this.b = i;
        this.c = interfaceC19536711Ow;
        this.d = c11um;
    }
}
