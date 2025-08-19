package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.gesture.NearbyC2GestureView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: X.0bht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC987940bht implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NearbyC2GestureView a;

    public RunnableC987940bht(NearbyC2GestureView nearbyC2GestureView) {
        this.a = nearbyC2GestureView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NearbyC2GestureView nearbyC2GestureView = this.a;
        if (nearbyC2GestureView.LIZJ(nearbyC2GestureView.LIZLLL)) {
            C980760bWJ c980760bWJ = (C980760bWJ) this.a.LIZ.LIZJ(C980760bWJ.class);
            if (c980760bWJ != null) {
                c980760bWJ.f.setValue(Boolean.TRUE);
            }
            final NearbyC2GestureView nearbyC2GestureView2 = this.a;
            nearbyC2GestureView2.getClass();
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0bqx
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:40:0x0143  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 464
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC993560bqx.run():void");
                }
            });
            NearbyC2GestureView nearbyC2GestureView3 = this.a;
            nearbyC2GestureView3.LJ = true;
            C1002590c5W.LIZ(nearbyC2GestureView3.LIZLLL).post(new C960380azR(true));
        }
    }
}
