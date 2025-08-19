package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;

/* renamed from: X.0vfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1755440vfn implements InterfaceC1755810vgO {
    public final /* synthetic */ VEEditor LIZ;
    public AsyncContext _async_context;

    @Override // X.InterfaceC1755810vgO
    public final /* synthetic */ void LIZ(int i, int i2, float f, long j) {
    }

    public C1755440vfn(VEEditor vEEditor) {
        this.LIZ = vEEditor;
    }

    @Override // X.InterfaceC1755810vgO
    public final void onCallback(final int i, final int i2, final float f, final String str) {
        HandlerC1755820vgP handlerC1755820vgP;
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            this.LIZ.onMonitorError();
            VECommonCallback vECommonCallback = this.LIZ.mUserCommonErrorCallback;
            if (vECommonCallback != null) {
                vECommonCallback.onCallback(i, i2, f, str);
            }
            if (this.LIZ.mCompileListener != null && (handlerC1755820vgP = this.LIZ.mMessageHandler) != null) {
                handlerC1755820vgP.post(new Runnable() { // from class: X.0vfs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.e.LIZ.mCompileListener != null) {
                            this.e.LIZ.mCompileListener.onCompileError(i, i2, f, str);
                        }
                    }
                });
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
