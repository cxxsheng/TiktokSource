package X;

import androidx.core.view.OneShotPreDrawListener;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0Yvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC894220Yvp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AnnieXLynxView a;
    public final /* synthetic */ C894170Yvk b;

    public RunnableC894220Yvp(AnnieXLynxView annieXLynxView, C894170Yvk c894170Yvk) {
        this.a = annieXLynxView;
        this.b = c894170Yvk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1186340grt.LIZIZ("ViewCanDraw");
        final AnnieXLynxView annieXLynxView = this.a;
        final C894170Yvk c894170Yvk = this.b;
        OneShotPreDrawListener.add(annieXLynxView, new Runnable() { // from class: X.0Yvq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1186340grt.LIZIZ("PostHydrate");
                AnnieXLynxView annieXLynxView2 = annieXLynxView;
                final C894170Yvk c894170Yvk2 = c894170Yvk;
                TimonTransmit.android_view_View_post(annieXLynxView2, new Runnable() { // from class: X.0Yvr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c894170Yvk2.LIZ();
                    }
                });
            }
        });
    }
}
