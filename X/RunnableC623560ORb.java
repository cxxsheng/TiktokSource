package X;

import android.view.View;
import com.bytedance.android.livesdk.livecommerce.iron.ui.atmosphere.ECAtmosphereView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ORb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC623560ORb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECAtmosphereView a;
    public final /* synthetic */ View b;

    public RunnableC623560ORb(ECAtmosphereView eCAtmosphereView, View view) {
        this.a = eCAtmosphereView;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZJ(this.b, false, null);
    }
}
