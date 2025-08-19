package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.12x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC19963612x5 implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        if (this.a) {
            return;
        }
        this.a = true;
        C19963212x1.LIZ();
    }

    public RunnableC19963612x5(C967350bAg featureInfo) {
        Intrinsics.checkNotNullParameter(featureInfo, "featureInfo");
    }
}
