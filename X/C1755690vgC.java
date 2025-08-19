package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;

/* renamed from: X.0vgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1755690vgC implements VECommonCallback {
    public final /* synthetic */ VEEditor LIZ;
    public final /* synthetic */ InterfaceC1755670vgA LIZIZ;

    @Override // com.ss.android.vesdk.VECommonCallback
    public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
        VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
    }

    public C1755690vgC(VEEditor vEEditor, InterfaceC1755670vgA interfaceC1755670vgA) {
        this.LIZ = vEEditor;
        this.LIZIZ = interfaceC1755670vgA;
    }

    @Override // com.ss.android.vesdk.VECommonCallback
    public final void onCallback(int i, int i2, float f, String str) {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0vgB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.destroy();
                InterfaceC1755670vgA interfaceC1755670vgA = this.a.LIZIZ;
                if (interfaceC1755670vgA != null) {
                    interfaceC1755670vgA.LIZIZ(-1);
                }
            }
        }));
    }
}
