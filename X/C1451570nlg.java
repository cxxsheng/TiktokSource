package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0nlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451570nlg implements IActivityLifeObserver {
    public final TransmitHandler a;
    public RunnableC1451580nlh b;

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityPause(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onChange(Activity activity, Fragment fragment) {
    }

    public C1451570nlg() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FrontBackObserver_<init>_mHandler");
        this.a = transmitHandler;
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onFront(Activity activity) {
        if (C2083007z7.LIZ.getValue().LIZIZ()) {
            RunnableC1451580nlh runnableC1451580nlh = this.b;
            if (runnableC1451580nlh != null) {
                QmiHandler.removeCallbacks2(this.a, runnableC1451580nlh);
            } else {
                CoreLinkTrace.LJIIIZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_clear_screen", 1, "on front clear screen false");
                RxBus.LIZJ().LIZ(new C06KR(false, 256));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0nlh, java.lang.Runnable] */
    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onBackground(Activity activity) {
        C2070107x2 value = C2083007z7.LIZ.getValue();
        if (value.LIZIZ()) {
            if (value.LIZ() == 0) {
                CoreLinkTrace.LJIIIZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_clear_screen", 2, "on front clear screen true");
                RxBus.LIZJ().LIZ(new C06KR(true, 256));
            } else {
                if (value.LIZ() <= 0) {
                    return;
                }
                ?? r3 = new Runnable() { // from class: X.0nlh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CoreLinkTrace.LJIIIZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_clear_screen", 2, "on front clear screen true");
                        RxBus.LIZJ().LIZ(new C06KR(true, 256));
                        this.a.b = null;
                    }
                };
                this.b = r3;
                this.a.postDelayed(r3, value.LIZ());
            }
        }
    }
}
