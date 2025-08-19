package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.PointDialogPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AMG, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AMG {
    public final long LIZ = 500;
    public InterfaceC679930Qey LIZIZ;
    public Activity LIZJ;
    public final TransmitHandler LIZLLL;

    public C1AMG() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "StickPointDialogManager_<init>_mHandler");
        this.LIZLLL = transmitHandler;
    }

    public final void LIZ() {
        AVPerformance.a.end(PointDialogPerformanceMonitor.a, "dismissMusicDialog");
        InterfaceC679930Qey interfaceC679930Qey = this.LIZIZ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
    }

    public final void LIZJ() {
        Activity activity = this.LIZJ;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (!activity.isFinishing()) {
                AVPerformance.a.start(PointDialogPerformanceMonitor.a, "showMusicDialog");
                if (this.LIZIZ == null) {
                    LIZIZ(this.LIZJ);
                }
                final InterfaceC679930Qey interfaceC679930Qey = this.LIZIZ;
                if (interfaceC679930Qey != null && (!interfaceC679930Qey.isShowing())) {
                    this.LIZLLL.postDelayed(new Runnable() { // from class: X.1AMM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC679930Qey.show();
                        }
                    }, this.LIZ);
                }
            }
        }
    }

    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        this.LIZJ = activity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            Activity activity2 = this.LIZJ;
            Intrinsics.checkNotNull(activity2);
            creativeStyleProgressBuilder.LIZ.LIZJ = activity2.getString(R.string.__res_0x7f11862b);
            this.LIZIZ = CreativeStyleProgressFactory.LIZ(activity, 1301, creativeStyleProgressBuilder);
        }
    }
}
