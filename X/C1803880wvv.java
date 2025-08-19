package X;

import com.bytedance.minigame.merge.appbase.base.thread.Scheduler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803880wvv extends AbstractRunnableC1237530iCS<Object> {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC1803900wvx c;
    public final /* synthetic */ C1803860wvt d;

    @Override // X.AbstractRunnableC1237530iCS
    public final void LIZ(Throwable th) {
        InterfaceC1803900wvx interfaceC1803900wvx = this.c;
        if (interfaceC1803900wvx != null) {
            interfaceC1803900wvx.onError(th);
        }
    }

    @Override // X.AbstractRunnableC1237530iCS
    public final void LIZIZ(final Object obj) {
        Scheduler scheduler = this.d.LIZIZ;
        if (scheduler == null) {
            InterfaceC1803900wvx interfaceC1803900wvx = this.c;
            if (interfaceC1803900wvx != null) {
                interfaceC1803900wvx.onSuccess(obj);
                return;
            }
            return;
        }
        scheduler.execute(new Runnable() { // from class: X.0wvz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1803900wvx interfaceC1803900wvx2 = this.b.c;
                if (interfaceC1803900wvx2 != null) {
                    interfaceC1803900wvx2.onSuccess(obj);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1803880wvv(C1803860wvt c1803860wvt, CallableC1803890wvw callableC1803890wvw, AbstractC484300IsD abstractC484300IsD) {
        super(callableC1803890wvw);
        this.d = c1803860wvt;
        this.c = abstractC484300IsD;
    }
}
