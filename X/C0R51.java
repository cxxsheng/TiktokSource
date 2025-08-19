package X;

import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;

/* renamed from: X.0R51, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R51 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecordControlCoreComponent<InterfaceC692890Qzs> a;

    public C0R51(RecordControlCoreComponent<InterfaceC692890Qzs> recordControlCoreComponent) {
        this.a = recordControlCoreComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.b.LJIIJ.invoke().booleanValue()) {
            RecordControlCoreComponent<InterfaceC692890Qzs> recordControlCoreComponent = this.a;
            recordControlCoreComponent.s0().getRecordCallbackRegistry().removeOnProgressUpdateCallback((C0R5F) recordControlCoreComponent.V.getValue());
            ((C0R5F) this.a.V.getValue()).a = -100L;
        }
        this.a.w.LJI(Unit.INSTANCE);
    }
}
