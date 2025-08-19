package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qnv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC685480Qnv {
    public boolean LIZIZ = true;
    public final RunnableC685490Qnw LIZJ = new Runnable() { // from class: X.0Qnw
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZIZ = true;
        }
    };
    public final long LIZ = 300;

    public void LIZ(C685330Qng model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public abstract void LIZIZ(View view, C685330Qng c685330Qng);
}
