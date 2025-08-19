package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoader;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16UQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16UQ implements LynxLoader {
    public final boolean LIZ;
    public C16UY LIZIZ;
    public InterfaceC20824516Ue LIZJ;
    public final AtomicInteger LIZLLL = new AtomicInteger(0);
    public IPoiLynxKitDelegate LJ;
    public final TransmitHandler LJFF;
    public final C16UU LJI;

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoader
    public final void cancel() {
        this.LIZLLL.set(2);
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LJ = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJFF, null);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.16UU] */
    public C16UQ(boolean z) {
        this.LIZ = z;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DefaultLynxLoader_<init>_mHandler");
        this.LJFF = transmitHandler;
        this.LJI = new ICubeListener.Base() { // from class: X.16UU
            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onRuntimeReady(CubeContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onRuntimeReady(context);
                this.a.getClass();
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onFirstScreen(context);
                IPoiLynxKitDelegate iPoiLynxKitDelegate = this.a.LJ;
                if (iPoiLynxKitDelegate != null) {
                    iPoiLynxKitDelegate.syncFlush();
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onLoadSuccess(CubeContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onLoadSuccess(context);
                InterfaceC20824516Ue interfaceC20824516Ue = this.a.LIZJ;
                if (interfaceC20824516Ue != null) {
                    interfaceC20824516Ue.LIZ();
                }
                this.a.LIZJ = null;
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onTimingSetup(CubeContext context, Map<String, Object> map) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onTimingSetup(context, map);
                this.a.getClass();
                this.a.LIZIZ(null);
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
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
            C16UY c16uy = this.LIZIZ;
            if (c16uy != null) {
                c16uy.onLoadError(th);
            }
        } else {
            C16UY c16uy2 = this.LIZIZ;
            if (c16uy2 != null) {
                c16uy2.LIZIZ(new C962380b2f(false, false));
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
    public final void LIZ(java.lang.String r8, com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r9, X.InterfaceC20824116Ua r10, X.C16US r11, X.C20824916Ui r12) {
        /*
            r7 = this;
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "loadParamsGenerator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "loadResultCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.concurrent.atomic.AtomicInteger r0 = r7.LIZLLL
            r2 = 0
            r5 = 1
            boolean r0 = r0.compareAndSet(r2, r5)
            if (r0 != 0) goto L24
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "in running state"
            r1.<init>(r0)
            r11.onLoadError(r1)
            return
        L24:
            r1 = 0
            if (r9 == 0) goto L7d
            android.view.View r0 = r9.realView()
            if (r0 == 0) goto L73
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L71
            if (r9 == 0) goto L3f
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r9.getCubeContext()
            if (r0 == 0) goto L3f
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r1 = r0.LIZ()
        L3f:
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r0 = com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus.INIT
            if (r1 == r0) goto L66
            X.1GFB r3 = X.C1GFB.LIZ
            long r0 = java.lang.System.currentTimeMillis()
            r3.getClass()
            com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r4 = X.C1GFB.LIZLLL(r0, r8)
            java.util.Map r3 = r10.LIZJ(r8)
            java.util.Map r1 = r10.LIZIZ()
            boolean r0 = r7.LIZ
            X.C1918310zuU.LIZ(r0, r9, r4, r3, r1)
            X.0b2f r0 = new X.0b2f
            r0.<init>(r2, r5)
            r11.LIZIZ(r0)
            return
        L66:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "view in screen,but cube in init state"
            r1.<init>(r0)
            r11.onLoadError(r1)
            return
        L71:
            if (r9 == 0) goto L7d
        L73:
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r9.getCubeContext()
            if (r0 == 0) goto L7d
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r1 = r0.LIZ()
        L7d:
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r0 = com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus.INIT
            if (r1 != r0) goto L82
            r5 = 0
        L82:
            X.1GFB r3 = X.C1GFB.LIZ
            long r0 = java.lang.System.currentTimeMillis()
            r3.getClass()
            com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r4 = X.C1GFB.LIZLLL(r0, r8)
            if (r5 == 0) goto L9c
            com.ss.android.ugc.aweme.trade.goods.container.view.lynx.DefaultLynxLoader$load$schemaModel$1$1 r0 = new com.ss.android.ugc.aweme.trade.goods.container.view.lynx.DefaultLynxLoader$load$schemaModel$1$1
            r0.<init>()
            com.ss.android.ugc.aweme.trade.goods.container.view.lynx.DefaultLynxLoader$load$schemaModel$1$1 r0 = (com.ss.android.ugc.aweme.trade.goods.container.view.lynx.DefaultLynxLoader$load$schemaModel$1$1) r0
            com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r4 = X.C1GFB.LIZ(r4, r0)
        L9c:
            java.util.Map r6 = r10.LIZJ(r8)
            if (r5 == 0) goto Lae
            java.lang.String r1 = "preload"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r6.put(r1, r0)
            com.ss.android.ugc.aweme.trade.goods.opt.GoodsLynxTimingApiManager$FLAG r0 = com.ss.android.ugc.aweme.trade.goods.opt.GoodsLynxTimingApiManager.FLAG.PRELOAD
            com.ss.android.ugc.aweme.trade.goods.opt.GoodsLynxTimingApiManager.LIZ(r6, r0)
        Lae:
            java.util.Map r3 = r10.LIZIZ()
            X.0b2f r1 = new X.0b2f
            r1.<init>(r5, r2)
            java.lang.String r0 = r4.getSchema()
            r11.LIZ(r1, r0, r6)
            if (r5 == 0) goto Lcc
            boolean r0 = r7.LIZ
            X.C1918310zuU.LIZ(r0, r9, r4, r6, r3)
            r11.LIZJ(r1)
            r11.LIZIZ(r1)
            return
        Lcc:
            if (r9 == 0) goto Ld1
            r9.updateGlobalProps(r3, r4)
        Ld1:
            r7.LIZIZ = r11
            r7.LIZJ = r12
            r7.LJ = r9
            if (r9 == 0) goto Le8
            X.16UU r0 = r7.LJI
            r9.addCubeListener(r0)
            kotlin.jvm.internal.ALambdaS515S0200000_42 r1 = new kotlin.jvm.internal.ALambdaS515S0200000_42
            r0 = 97
            r1.<init>(r6, r10, r0)
            r9.load(r4, r1)
        Le8:
            X.0b2f r0 = new X.0b2f
            r0.<init>(r2, r2)
            r11.LIZJ(r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = r7.LJFF
            X.16Uc r2 = new X.16Uc
            r2.<init>()
            r0 = 400(0x190, double:1.976E-321)
            r3.postDelayed(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16UQ.LIZ(java.lang.String, com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate, X.16Ua, X.16US, X.16Ui):void");
    }
}
