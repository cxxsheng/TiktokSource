package X;

import Y.ACallableS422S0100000_35;
import Y.ACallableS438S0100000_52;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.velivepusher.app.CoreAppPreview;
import com.bytedance.velivepusher.app.CoreAppPreviewImpl;
import com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.1ILw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386051ILw extends CoreAppPreviewImpl {
    public final TransmitHandler LJJIIZ;
    public boolean LJJIIZI;

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl
    public final void LIZJ() {
        this.LJJIIZ.post(new Runnable() { // from class: X.1IM6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.LIZJ();
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final void pause() {
        this.LJJIIZ.post(new Runnable() { // from class: X.1IM4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.pause();
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final void resume() {
        this.LJJIIZ.post(new Runnable() { // from class: X.1IM5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.resume();
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final SurfaceTexture getOffScreenSurface() {
        SurfaceTexture surfaceTexture = this.LJIIJ;
        if (surfaceTexture != null) {
            return surfaceTexture;
        }
        return (SurfaceTexture) C2268691DkG.LIZ(this.LJJIIZ, new ACallableS438S0100000_52(this, 0));
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final VeLiveVideoEffectManagerExt getVideoEffectManager() {
        VeLiveVideoEffectManagerExt veLiveVideoEffectManagerExt = this.LJFF;
        if (veLiveVideoEffectManagerExt != null) {
            return veLiveVideoEffectManagerExt;
        }
        return (VeLiveVideoEffectManagerExt) C2268691DkG.LIZ(this.LJJIIZ, new ACallableS438S0100000_52(this, 1));
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final void release() {
        if (this.LJJIIZI) {
            return;
        }
        this.LJJIIZI = true;
        C2268691DkG.LIZ(this.LJJIIZ, new ACallableS422S0100000_35(new Runnable() { // from class: X.1IM3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.release();
            }
        }, 17));
        ThreadMethodProxy.quitSafely(this.LJJIIZ.getLooper());
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final void setExternalProcessor(final CoreAppPreview.CoreAppPreviewExternalProcessor coreAppPreviewExternalProcessor) {
        this.LJJIIZ.post(new Runnable() { // from class: X.1IM0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.setExternalProcessor(coreAppPreviewExternalProcessor);
            }
        });
    }

    public C2386051ILw(CoreAppPreview.Builder builder) {
        super(builder);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PreviewProxyThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "CoreAppPreviewImplProxy_<init>_mWorkhandler");
        this.LJJIIZ = transmitHandler;
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final void setCropAndDisplayRect(final RectF rectF, final RectF rectF2) {
        this.LJJIIZ.post(new Runnable() { // from class: X.1ILz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.setCropAndDisplayRect(rectF, rectF2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final void setDisplay(final Surface surface, final int i, final int i2) {
        this.LJJIIZ.post(new Runnable() { // from class: X.1ILy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.setDisplay(surface, i, i2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final void setOutputs(final int i, final int i2, final int i3) {
        this.LJJIIZ.post(new Runnable() { // from class: X.1IM2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.setOutputs(i, i2, i3);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreviewImpl, com.bytedance.velivepusher.app.CoreAppPreview
    public final void updateSurfaceResolution(final SurfaceTexture surfaceTexture, final int i, final int i2) {
        this.LJJIIZ.post(new Runnable() { // from class: X.1IM1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.updateSurfaceResolution(surfaceTexture, i, i2);
            }
        });
    }
}
