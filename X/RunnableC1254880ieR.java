package X;

import android.content.Intent;
import android.net.Uri;
import com.ss.android.ugc.aweme.experiment.LivePreloadAdvanceExperiment;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.route_preload.PreloadScene;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0ieR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1254880ieR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Uri a;
    public final /* synthetic */ Intent b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!LivePreloadAdvanceExperiment.LIZ.compareAndSet(false, true)) {
            return;
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LJIIZILJ() != null) {
            List<InterfaceC1255000ied> list = C1254970iea.LIZ;
            C1254970iea.LIZ(iLiveOuterServiceLLLLLLIL.LJIIZILJ());
        }
        final String string = this.a.toString();
        InterfaceC1255020ief interfaceC1255020ief = new InterfaceC1255020ief() { // from class: X.0ieS
            @Override // X.InterfaceC1255020ief
            public final Object LIZ() {
                return null;
            }

            @Override // X.InterfaceC1255020ief
            public final String LIZIZ() {
                return string;
            }

            @Override // X.InterfaceC1255020ief
            public final PreloadScene getScene() {
                if (this.LIZIZ.b.getBooleanExtra("from_notification", false)) {
                    return PreloadScene.PUSH;
                }
                return PreloadScene.DEEPLINK_EXTERNAL;
            }
        };
        List<InterfaceC1255000ied> list2 = C1254970iea.LIZ;
        RouteMonitor.LJJJJLL().LJJIII(this.b, C1254970iea.LJ(interfaceC1255020ief));
    }

    public RunnableC1254880ieR(Uri uri, Intent intent) {
        this.a = uri;
        this.b = intent;
    }
}
