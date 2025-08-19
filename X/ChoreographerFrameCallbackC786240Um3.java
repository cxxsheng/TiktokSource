package X;

import android.content.Context;
import android.os.Debug;
import android.view.Choreographer;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadEventDistributorExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0Um3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class ChoreographerFrameCallbackC786240Um3 implements Choreographer.FrameCallback {
    public static final boolean c = PadEventDistributorExperiment.LIZ().LJ();
    public static final long d = PadEventDistributorExperiment.LIZ().LJFF() * 1000000;
    public final Context a;
    public long b = -1;

    public final void LIZ() {
        Context context;
        if (c && (context = this.a) != null && ProcessUtils.isMainProcess(context) && !ActivityStack.isAppBackGround()) {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public ChoreographerFrameCallbackC786240Um3(Context context) {
        this.a = context;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (!ActivityStack.isAppBackGround()) {
            Choreographer.getInstance().postFrameCallback(this);
        }
        long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
        long j2 = this.b;
        if (j2 < 0) {
            this.b = jThreadCpuTimeNanos;
            return;
        }
        if (jThreadCpuTimeNanos - j2 > d) {
            C789890Urw.LIZIZ.LIZ(new C785960Ulb(true));
        } else {
            C789890Urw.LIZIZ.LIZ(new C785960Ulb(false));
        }
        this.b = jThreadCpuTimeNanos;
    }
}
