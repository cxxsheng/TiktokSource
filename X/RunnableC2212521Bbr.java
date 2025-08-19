package X;

import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.source.ServiceInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.source.Experiment;
import org.json.JSONException;

/* renamed from: X.1Bbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class RunnableC2212521Bbr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Experiment.AppendBDLinkInfoListener a;
    public final /* synthetic */ ServiceInfo b;
    public final /* synthetic */ Experiment c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Experiment experiment = this.c;
        if (experiment.LIZIZ == null) {
            Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bbu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC2212521Bbr runnableC2212521Bbr = this.a;
                    runnableC2212521Bbr.a.onFailure(2, runnableC2212521Bbr.b);
                }
            });
            return;
        }
        for (int i : experiment.LIZ) {
            DeviceInfo sinkDeviceInfo = this.c.LIZIZ.getSinkDeviceInfo(this.b.ip, i);
            if (sinkDeviceInfo != null) {
                this.b.appendBdlinkDeviceInfo(sinkDeviceInfo);
                if (this.c.LIZLLL != null) {
                    ServiceInfo serviceInfoDeepCopy = this.b.deepCopy();
                    serviceInfoDeepCopy.port = i;
                    this.c.LIZLLL.onAppendBDLinkInfoSuccess(serviceInfoDeepCopy);
                }
                Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bbw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RunnableC2212521Bbr runnableC2212521Bbr = this.a;
                        runnableC2212521Bbr.a.onSuccess(runnableC2212521Bbr.b);
                    }
                });
                this.c.LJ.LIZIZ(true);
                return;
            }
        }
        Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bbv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC2212521Bbr runnableC2212521Bbr = this.a;
                runnableC2212521Bbr.a.onFailure(3, runnableC2212521Bbr.b);
            }
        });
        this.c.LJ.LIZIZ(false);
    }

    public RunnableC2212521Bbr(Experiment experiment, Experiment.AppendBDLinkInfoListener appendBDLinkInfoListener, ServiceInfo serviceInfo) {
        this.c = experiment;
        this.a = appendBDLinkInfoListener;
        this.b = serviceInfo;
    }
}
