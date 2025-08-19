package X;

import X.InterfaceC687550QrG;
import Y.AObjectS103S0000000_6;
import Y.AObjectS286S0100000_16;
import Y.AObjectS496S0100000_16;
import Y.AObjectS824S0100000_16;
import Y.ARunnableS352S0100000_16;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.util.Consumer;
import androidx.core.util.Pair;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.view.CKCameraView;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.util.RecordFirstFramePerfMobKt$provideCameraTracker$1;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VESDK;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS120S0101000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C703880RcV<T extends InterfaceC687550QrG> extends C703870RcU<T> implements InterfaceC687550QrG {
    public ImageView G3;
    public boolean H3;
    public boolean P3;
    public boolean V3;
    public boolean b4;
    public boolean k4;
    public final C704000Rch l4;
    public C694510R5y<Pair<Boolean, Cert>> m4;

    @Override // X.InterfaceC687550QrG
    public final boolean QM0() {
        return this.k4;
    }

    public Drawable D1() {
        return new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
    }

    @Override // X.InterfaceC687550QrG
    public final boolean gk0() {
        return !u0().LJIILJJIL();
    }

    @Override // com.bytedance.als.LogicComponent
    public void onPause() {
        super.onPause();
        ((C1766030vws) C704300RdB.LIZJ()).LIZ().logD("ktv-syz CameraLogicComponent onPause");
        this.l4.LIZ(new AObjectS496S0100000_16(this, 7));
    }

    @Override // X.C703870RcU, com.bytedance.als.LogicComponent
    public void onResume() {
        super.onResume();
        C704000Rch c704000Rch = this.l4;
        c704000Rch.LIZ = false;
        c704000Rch.LIZJ.clear();
        QmiHandler.removeCallbacksAndMessages2(c704000Rch.LIZLLL, null);
        H1(C1496380ovx.LIZ("bpea-camera_tools_return_from_background_open"), true);
    }

    @Override // X.C703870RcU, com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        Xi1(i0());
        C701770RXw.LIZ = new C701750RXu(this);
    }

    @Override // X.InterfaceC687550QrG
    public final void cX0() {
        this.l4.LIZ = false;
        C704000Rch c704000Rch = this.l4;
        if (c704000Rch.LIZ) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                c704000Rch.LIZIZ();
            } else {
                c704000Rch.LIZLLL.post(new ARunnableS352S0100000_16(c704000Rch, 13));
            }
        }
    }

    public final void J1() {
        LifecycleOwner lifecycleOwnerLJ = C0R66.LJ(this.a, this.f2082O, false);
        if (lifecycleOwnerLJ.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("close intercept lifecycle:");
            sb.append(lifecycleOwnerLJ.getLifecycle().getCurrentState());
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
            return;
        }
        ICameraController cameraController = l0().getCameraController();
        this.Z.LIZ();
        C696210RCm c696210RCm = C696210RCm.LIZ;
        cameraController.LLLFF(C696210RCm.LJ);
        l0().getRecordCallbackRegistry().LJI();
        l0().getRecordCallbackRegistry().LIZLLL(this.G2);
        l0().getRecordCallbackRegistry().LIZJ();
        this.f2084Y = false;
        this.d.LJFF(Boolean.FALSE);
        this.b4 = false;
    }

    @Override // X.C703870RcU
    public void T0() {
        this.B.LJI(Unit.INSTANCE);
        if (!this.l4.LIZ) {
            CukaieManifest.LJFF().e("stopPreviewAsync called()");
            l0().getMediaController().LJ(new AObjectS103S0000000_6(1), this.V0);
            J1();
            return;
        }
        l0().getMediaController().LJJJLZIJ(null);
        CukaieManifest.LJFF().e("stopPreviewAsync called(), but it will delay invoke");
        this.l4.LIZ(new AObjectS496S0100000_16(this, 8));
    }

    @Override // com.bytedance.als.LogicComponent
    public void onStop() {
        super.onStop();
        l0().getCameraController().LJI(0);
        if (this.x1.LJJIJL) {
            if (!this.l4.LIZ) {
                CukaieManifest.LJFF().d("CameraLogicComponent => release camera in onStop");
                H1(C1496380ovx.LIZ("bpea-camera_tools_enter_background_delayed_release"), false);
            } else {
                CukaieManifest.LJFF().d("CameraLogicComponent => release camera in onStop, but it will delay invoke");
                this.l4.LIZ(new AObjectS496S0100000_16(this, 10));
            }
        }
        if (this.P3) {
            ICameraController cameraController = l0().getCameraController();
            this.Z.LIZ();
            C696210RCm c696210RCm = C696210RCm.LIZ;
            cameraController.LLLFF(C696210RCm.LJFF);
            this.P3 = false;
        }
    }

    @Override // X.C703870RcU
    public void U0() throws Exception {
        SurfaceView surfaceView;
        InterfaceC704170Rcy interfaceC704170Rcy = this.x2;
        if (interfaceC704170Rcy != null) {
            surfaceView = interfaceC704170Rcy.getSurfaceView();
        } else {
            surfaceView = null;
        }
        CKCameraView cKCameraView = new CKCameraView(this.f2082O);
        AppCompatActivity activity = this.f2082O;
        ICaptureSessionProtoService captureService = l0();
        this.p2.LJFF.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(captureService, "captureService");
        cKCameraView.init(activity);
        cKCameraView.getFunctionApiMgr().LIZIZ(false, InterfaceC704210Rd2.class, new ALambdaS120S0101000_16(0, surfaceView, 4));
        cKCameraView.getFunctionApiMgr().LIZIZ(false, IBuiltInCameraFunctionApi.class, new ALambdaS120S0101000_16(captureService, R.drawable.__res_0x7f081fda, 5));
        cKCameraView.getFunctionApiMgr().LIZIZ(true, InterfaceC704420RdN.class, AFLambdaS371S0000000_16.get$arr$(224));
        C0RA2 c0ra2LIZ = cKCameraView.getFunctionApiMgr().LIZ(IBuiltInCameraFunctionApi.class);
        if (c0ra2LIZ != null) {
            this.P = new C703930Rca(cKCameraView, (IBuiltInCameraFunctionApi) c0ra2LIZ);
            if (Boolean.TRUE.equals(this.x1.LJJIIZI.invoke())) {
                if (this.G3 == null) {
                    ImageView imageView = new ImageView(this.f2082O);
                    this.G3 = imageView;
                    imageView.setBackground(D1());
                    C703930Rca c703930Rca = this.P;
                    ImageView child = this.G3;
                    Intrinsics.checkNotNullParameter(c703930Rca, "<this>");
                    Intrinsics.checkNotNullParameter(child, "child");
                    c703930Rca.getCkCameraViewLikeFunction().addView(child);
                    this.G3.bringToFront();
                }
                this.G3.setVisibility(0);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not exist Impl for ");
        sb.append(IBuiltInCameraFunctionApi.class.getName());
        throw new Exception(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0RdG] */
    @Override // X.C703870RcU
    public final void p1() {
        CukaieManifest.LJFF().i("CameraLogicComponentopenCamera");
        VESDK.monitorClear();
        if (this.m4 == null) {
            this.m4 = new C694510R5y<>();
        }
        this.m4.observe(this, new AObjectS286S0100000_16(this, 211));
        InterfaceC704170Rcy interfaceC704170Rcy = this.x2;
        if (interfaceC704170Rcy != null) {
            if (this.y2 == null) {
                this.y2 = new C704140Rcv(this);
            }
            interfaceC704170Rcy.oo();
            this.x2.Fx0(this.y2);
        } else {
            u0().LJIIZILJ(new InterfaceC705260Rej() { // from class: X.0RdG
                @Override // X.InterfaceC705260Rej
                public final void onSurfaceDestroyed() {
                    this.T0();
                }

                @Override // X.InterfaceC705260Rej
                public final void LIZIZ(Surface surface) {
                    this.Q0(surface);
                }

                @Override // X.InterfaceC705260Rej
                public final void LIZ(Surface surface, int i, int i2) {
                    this.P0(surface, i, i2);
                }
            });
        }
        CukaieManifest.LJFF().i("lazy_camera: openCamera trigger");
        if (Boolean.TRUE.equals(this.x1.LJJIJ.invoke()) && !getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            this.k4 = true;
        } else {
            CukaieManifest.LJFF().i("lazy_camera: real openCamera");
            G1(C1496380ovx.LIZ("bpea-camera_tools_oncreate_open"));
        }
        l0().getRecordCallbackRegistry().registerExternalOnInfoCallback(new AObjectS824S0100000_16(this, 1));
        if (this.x1.LIZIZ) {
            l0().getCameraController().LLIIZ(new C0RM2() { // from class: X.0ReB
            });
        }
        X0();
        this.H3 = false;
    }

    @Override // X.InterfaceC687550QrG
    public final void CL(boolean z) {
        this.k4 = z;
    }

    @Override // X.InterfaceC687550QrG
    public final void Zj0(C0R5H c0r5h) {
        this.x.LJI(c0r5h);
    }

    @Override // X.InterfaceC687550QrG
    public final void c00(Function1 function1) {
        this.S.LJFF(function1);
    }

    @Override // X.InterfaceC687550QrG
    public final void Y51(int i) {
        this.l4.LIZIZ = i;
        this.l4.LIZ = true;
    }

    public final void G1(Cert cert) {
        if (Boolean.FALSE.equals(this.x1.LJJIIZI.invoke()) && Z0()) {
            t1(cert);
            this.b4 = true;
        }
    }

    @Override // X.InterfaceC687550QrG
    public final void bz0(TokenCert tokenCert) {
        int cameraFacing = getCameraFacing();
        if (cameraFacing == 0) {
            C685620Qo9 c685620Qo9LIZ = C685620Qo9.LIZ();
            c685620Qo9LIZ.LIZIZ = false;
            z1(c685620Qo9LIZ, tokenCert, "shoot_icon", false);
        } else {
            if (cameraFacing != 1) {
                return;
            }
            C685620Qo9 c685620Qo9LIZIZ = C685620Qo9.LIZIZ();
            c685620Qo9LIZIZ.LIZIZ = false;
            z1(c685620Qo9LIZIZ, tokenCert, "shoot_icon", false);
        }
    }

    @Override // X.InterfaceC687550QrG
    public final void Mh1(boolean z) {
        int i;
        C703910RcY c703910RcYF8 = f8();
        c703910RcYF8.getClass();
        C703910RcY.LJI = z;
        C704430RdO c704430RdOLIZ = C704430RdO.LIZ(c703910RcYF8.LIZIZ);
        int i2 = 2;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        c704430RdOLIZ.LIZIZ(i);
        c703910RcYF8.LIZLLL(z);
        yM();
        if (i0() != 0) {
            NM0(0);
        }
        C694510R5y<Integer> c694510R5y = this.v;
        if (z) {
            i2 = 3;
        }
        c694510R5y.LJI(Integer.valueOf(i2));
    }

    @Override // X.C703870RcU
    public void Q0(Surface surface) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraLogicComponent => surfaceCreated isFirstSurfaceCreated: ");
        sb.append(this.P3);
        sb.append(" isOpenCameraSuccess: ");
        sb.append(this.V3);
        sb.append(" cameraClosed: ");
        sb.append(this.H3);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        l0().getRecordCallbackRegistry().LIZ(this.G2);
        W0();
        x1(false);
        s0(new ARunnableS352S0100000_16(this, 16));
        if (this.P3) {
            this.P3 = false;
            if (this.V3) {
                q1(true);
            }
        }
    }

    @Override // X.C703870RcU
    public void D0(int i) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraLogicComponent => handleCameraOpen isFirstSurfaceCreated: ");
        sb.append(this.P3);
        sb.append(" isOpenCameraSuccess: ");
        sb.append(this.V3);
        sb.append(" isSurfaceDestroyed: ");
        sb.append(u0().LJIILJJIL());
        sb.append(" hasCalledOpenCamera: ");
        sb.append(this.b4);
        sb.append(" mSurface: ");
        sb.append(u0().getSurface());
        sb.append(" cameraSurfaceView Visible: ");
        sb.append(G().getVisibility());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (G().getVisibility() == 8) {
            return;
        }
        if (u0().LJIILJJIL() && !this.b4) {
            return;
        }
        d1();
        this.V3 = true;
        if (u0().getSurface() != null) {
            l0().getRecordCallbackRegistry().LIZ(this.G2);
            q1(false);
        }
        l0().getRecordCallbackRegistry().LJ(this.H1);
    }

    @Override // X.InterfaceC687550QrG
    public final void CO0(Cert cert, boolean z) {
        F1(cert, z);
    }

    @Override // X.InterfaceC687550QrG
    public final void HL(TokenCert tokenCert, boolean z) {
        l0().closeCamera(tokenCert, z);
        this.H3 = true;
    }

    public void F1(Cert cert, boolean z) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open camera func, need block camera");
        sb.append(z);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (z) {
            this.k4 = false;
        }
        G1(cert);
    }

    @Override // X.InterfaceC687550QrG
    public final void fo(TokenCert tokenCert, boolean z) {
        if (this.m4 == null) {
            this.m4 = new C694510R5y<>();
        }
        this.m4.LJI(new Pair<>(Boolean.valueOf(z), tokenCert));
    }

    public void H1(TokenCert tokenCert, boolean z) {
        if (z) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CameraCapturePreOpener: isFirstSurfaceCreated=");
            sb.append(this.P3);
            sb.append(" getBlockCamera()=");
            sb.append(this.k4);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            if (!this.P3 && !this.k4) {
                F1(tokenCert, false);
                return;
            }
            return;
        }
        Kf1(tokenCert, false, false);
    }

    @Override // X.InterfaceC687550QrG
    public final int rX(C685620Qo9 c685620Qo9, TokenCert tokenCert, boolean z) {
        boolean z2 = true;
        if (getCameraFacing() != 1) {
            z2 = false;
        }
        if (z2 == c685620Qo9.LIZ) {
            ICameraController cameraController = l0().getCameraController();
            if (z2) {
                return cameraController.getFrontCameraPos();
            }
            return cameraController.getBackCameraPos();
        }
        return z1(c685620Qo9, tokenCert, null, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Kf1(com.bytedance.bpea.basics.Cert r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            X.0RQu r1 = com.ss.android.ugc.tools.CukaieManifest.LJFF()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "close camera func, need block camera"
            r2.append(r0)
            r2.append(r7)
            java.lang.String r0 = ", stop recording:"
            r2.append(r0)
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r5.l0()
            com.ss.android.ugc.asve.recorder.media.IMediaController r0 = r0.getMediaController()
            boolean r0 = r0.LJJJJIZL()
            r2.append(r0)
            java.lang.String r0 = ", need auto release:"
            r2.append(r0)
            r2.append(r8)
            java.lang.String r0 = " needAdaptPreOpen:"
            r2.append(r0)
            boolean r0 = X.C1766180vx7.LJ()
            r2.append(r0)
            java.lang.String r0 = "hasCalledOpenCamera:"
            r2.append(r0)
            boolean r0 = r5.b4
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r1.i(r0)
            com.ss.android.ugc.aweme.shortvideo.record.RecorderContext r0 = r5.p2
            r1 = 1
            r4 = 0
            if (r0 == 0) goto L9f
            boolean r0 = r0.LJIIJJI
            if (r0 == 0) goto L9f
            boolean r0 = X.C1766180vx7.LJ()
            if (r0 != 0) goto L9d
            boolean r0 = r5.b4
            if (r0 != 0) goto L9d
            r0 = 0
        L5e:
            if (r7 == 0) goto L64
            if (r0 == 0) goto L64
        L62:
            r5.k4 = r1
        L64:
            X.0R5y<kotlin.Unit> r1 = r5.M
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.LJI(r0)
            r5.b4 = r4
            boolean r1 = r5.V0
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r5.l0()
            r0.releaseCamera(r6, r1, r4)
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r5.l0()
            com.ss.android.ugc.asve.recorder.media.IMediaController r3 = r0.getMediaController()
            boolean r2 = r5.V0
            Y.AObjectS110S0000000_16 r1 = new Y.AObjectS110S0000000_16
            r0 = 4
            r1.<init>(r0)
            r3.LJ(r1, r2)
            r5.NM0(r4)
            if (r8 == 0) goto L9c
            X.0Azi r3 = r5.T
            Y.ARunnableS352S0100000_16 r2 = new Y.ARunnableS352S0100000_16
            r0 = 15
            r2.<init>(r5, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            r3.postDelayed(r2, r0)
        L9c:
            return
        L9d:
            r0 = 1
            goto L5e
        L9f:
            if (r7 == 0) goto L64
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703880RcV.Kf1(com.bytedance.bpea.basics.Cert, boolean, boolean):void");
    }

    @Override // X.InterfaceC687550QrG
    public final int RD(boolean z, Cert cert, String str, boolean z2) {
        C685620Qo9 c685620Qo9LIZ;
        if (getCameraFacing() == 1) {
            c685620Qo9LIZ = C685620Qo9.LIZIZ();
        } else {
            c685620Qo9LIZ = C685620Qo9.LIZ();
        }
        c685620Qo9LIZ.LIZIZ = z;
        return z1(c685620Qo9LIZ, cert, str, z2);
    }

    public C703880RcV(ObjectContainer objectContainer, CameraComponentModel cameraComponentModel, C0RSK c0rsk, InterfaceC704450RdQ interfaceC704450RdQ, InterfaceC704870Re6 interfaceC704870Re6, Consumer consumer, C703800RcN c703800RcN, RecordFirstFramePerfMobKt$provideCameraTracker$1 recordFirstFramePerfMobKt$provideCameraTracker$1, C515460K3h c515460K3h) {
        super(objectContainer, cameraComponentModel, c0rsk, interfaceC704450RdQ, interfaceC704870Re6, consumer, c703800RcN, recordFirstFramePerfMobKt$provideCameraTracker$1, c515460K3h);
        this.P3 = true;
        this.l4 = new C704000Rch();
    }
}
