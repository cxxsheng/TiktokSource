package X;

import com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.194V, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C194V implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbsLynxAdButtonViewComponent a;
    public final /* synthetic */ C1556990qVi b;

    public C194V(AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent, C1556990qVi c1556990qVi) {
        this.a = absLynxAdButtonViewComponent;
        this.b = c1556990qVi;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        this.a.LJZI(this.b.LIZ);
    }
}
