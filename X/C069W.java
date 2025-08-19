package X;

import com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069W, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069W implements Runnable {
    public CallbackRunnable _d_p;
    public final Function2<IRoom, Boolean, Unit> a;
    public final /* synthetic */ AbsLiveWidgetLoadTaskScheduler b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.LIZ.checkCanLoad()) {
            AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskScheduler = this.b;
            if (!absLiveWidgetLoadTaskScheduler.LJII) {
                C1544805uV c1544805uV = absLiveWidgetLoadTaskScheduler.LIZIZ.get();
                this.a.invoke(c1544805uV.LIZ, Boolean.valueOf(c1544805uV.LIZIZ));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C069W(AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskScheduler, Function2<? super IRoom, ? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.b = absLiveWidgetLoadTaskScheduler;
        this.a = action;
    }
}
