package X;

import com.GlobalProxyLancet;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeLynxError;
import com.bytedance.locallife.pdp.container.view.lynx.LynxLoader;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16UP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16UP implements LynxLoader {
    public final boolean LIZ;
    public C16UX LIZIZ;
    public InterfaceC20824416Ud LIZJ;
    public final AtomicInteger LIZLLL = new AtomicInteger(0);
    public IPoiLynxKitDelegate LJ;
    public final TransmitHandler LJFF;
    public final C16UT LJI;

    @Override // com.bytedance.locallife.pdp.container.view.lynx.LynxLoader
    public final void cancel() {
        this.LIZLLL.set(2);
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LJ = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJFF, null);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.16UT] */
    public C16UP(boolean z) {
        this.LIZ = z;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DefaultLynxLoader_<init>_mHandler");
        this.LJFF = transmitHandler;
        this.LJI = new ICubeListener.Base() { // from class: X.16UT
            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onRuntimeReady(CubeContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onRuntimeReady(context);
                this.a.getClass();
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onFirstScreen(context);
                IPoiLynxKitDelegate iPoiLynxKitDelegate = this.a.LJ;
                if (iPoiLynxKitDelegate != null) {
                    iPoiLynxKitDelegate.syncFlush();
                }
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onLoadSuccess(CubeContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onLoadSuccess(context);
                InterfaceC20824416Ud interfaceC20824416Ud = this.a.LIZJ;
                if (interfaceC20824416Ud != null) {
                    interfaceC20824416Ud.LIZ();
                }
                this.a.LIZJ = null;
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onTimingSetup(CubeContext context, Map<String, Object> map) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onTimingSetup(context, map);
                this.a.getClass();
                this.a.LIZIZ(null);
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onReceivedError(context, cubeLynxError);
                if (cubeLynxError != null) {
                    if (cubeLynxError.getErrorCode() == 100 || cubeLynxError.getErrorCode() == 103 || cubeLynxError.getErrorCode() == 102) {
                        this.a.LIZIZ(cubeLynxError);
                    }
                }
            }
        };
    }

    public final void LIZIZ(Throwable th) {
        if (th != null) {
            C16UX c16ux = this.LIZIZ;
            if (c16ux != null) {
                c16ux.onLoadError(th);
            }
        } else {
            C16UX c16ux2 = this.LIZIZ;
            if (c16ux2 != null) {
                c16ux2.LIZ(new C962370b2e(false, false));
            }
        }
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LJ = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJFF, null);
        this.LIZLLL.set(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r8, com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate r9, X.C16UZ r10, X.C16UR r11, X.C20824816Uh r12) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16UP.LIZ(java.lang.String, com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate, X.16UZ, X.16UR, X.16Uh):void");
    }
}
