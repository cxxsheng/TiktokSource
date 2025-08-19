package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0Ien, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC475980Ien implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List a;

    @Override // java.lang.Runnable
    public final void run() {
        C483820IrR.LIZIZ().updateFavoriteSet(this.a);
    }

    public RunnableC475980Ien(List list) {
        this.a = list;
    }
}
