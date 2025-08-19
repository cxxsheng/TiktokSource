package X;

import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.engine.mediaio.SurfaceEglRender;
import com.ss.bytertc.engine.mediaio.TextureEglRenderer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xSB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823880xSB {
    public final String LIZ;
    public final C1828450xZY LIZIZ;
    public TextureViewSurfaceTextureListenerC2362791HUk LIZJ;
    public final /* synthetic */ C1823870xSA LIZLLL;

    public final void LIZ(boolean z) {
        if (z && !Intrinsics.areEqual(this.LIZ, String.valueOf(XrUserManager.LIZJ()))) {
            TextureViewSurfaceTextureListenerC2362791HUk textureViewSurfaceTextureListenerC2362791HUk = this.LIZJ;
            if (textureViewSurfaceTextureListenerC2362791HUk != null) {
                textureViewSurfaceTextureListenerC2362791HUk.b = false;
            }
            InterfaceC1824100xSX interfaceC1824100xSX = this.LIZLLL.LIZIZ;
            if (interfaceC1824100xSX != null) {
                interfaceC1824100xSX.LIZ(this.LIZ);
            }
        }
        final TextureViewSurfaceTextureListenerC2362791HUk textureViewSurfaceTextureListenerC2362791HUk2 = this.LIZJ;
        if (textureViewSurfaceTextureListenerC2362791HUk2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xr/sink, RTCRenderVideoSink release...");
            sb.append(ThreadMethodProxy.currentThread().getName());
            IMLog.i(StringBuilderCache.release(sb));
            synchronized (textureViewSurfaceTextureListenerC2362791HUk2) {
                if (XrUseSurfaceViewExp.LIZIZ()) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0xSa
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SurfaceEglRender surfaceEglRender = textureViewSurfaceTextureListenerC2362791HUk2.d;
                            if (surfaceEglRender != null) {
                                surfaceEglRender.release();
                            }
                            textureViewSurfaceTextureListenerC2362791HUk2.d = null;
                        }
                    });
                }
                TextureEglRenderer textureEglRenderer = textureViewSurfaceTextureListenerC2362791HUk2.c;
                if (textureEglRenderer != null) {
                    textureEglRenderer.release();
                }
                textureViewSurfaceTextureListenerC2362791HUk2.c = null;
            }
        }
        this.LIZJ = null;
    }

    public C1823880xSB(C1823870xSA c1823870xSA, String uid, C1828450xZY c1828450xZY, TextureViewSurfaceTextureListenerC2362791HUk textureViewSurfaceTextureListenerC2362791HUk) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZLLL = c1823870xSA;
        this.LIZ = uid;
        this.LIZIZ = c1828450xZY;
        this.LIZJ = textureViewSurfaceTextureListenerC2362791HUk;
    }
}
