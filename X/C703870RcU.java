package X;

import X.C0R1H;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS110S0000000_16;
import Y.AObjectS286S0100000_16;
import Y.AObjectS307S0100000_16;
import Y.AObjectS496S0100000_16;
import Y.ARunnableS352S0100000_16;
import Y.ARunnableS37S0101000_16;
import Y.ARunnableS37S0201000_16;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.opengl.EGLContext;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.util.Consumer;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import com.bytedance.creativex.recorder.camera.api.CameraChangedLogEvent;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ugc.asve.recorder.ASMediaSegment;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.record.CameraLogicComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.record.CameraZoomInfo;
import com.ss.android.ugc.aweme.shortvideo.record.OpenCameraStage;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions;
import com.ss.android.ugc.aweme.shortvideo.record.RecorderContext;
import com.ss.android.ugc.aweme.shortvideo.ui.EmbaddedWindowInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.component.NotSupportedException;
import com.ss.android.ugc.aweme.shortvideo.util.RecordFirstFramePerfMobKt$provideCameraTracker$1;
import com.ss.android.ugc.aweme.sticker.SavePhotoStickerInfo;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEFocusSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.lens.VELumaDetectParams;
import com.ss.android.vesdk.lens.VEOneKeyProcessParams;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0RcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C703870RcU<T extends C0R1H> extends LogicComponent<T> implements InterfaceC680210QfQ, C0R1H {
    public final C694510R5y<Unit> A;
    public final C694510R5y<Unit> B;
    public RecordingSpeed C;
    public boolean C1;
    public PhotoSessionCompanions C2;
    public boolean C3;
    public final C692300Qyv<Double> D;
    public final C694510R5y<Unit> E;
    public final C694510R5y<Tuple3<Integer, Integer, String>> F;
    public final C694510R5y<Pair<Integer, Integer>> G;
    public final C1764600vuZ G2;
    public final MutableLiveData<Float> H;
    public final InterfaceC704870Re6 H0;
    public final C704220Rd3 H1;
    public List<String> H2;
    public final MutableLiveData<CameraZoomInfo> I;

    /* renamed from: J, reason: collision with root package name */
    public final C694510R5y<Boolean> f2081J;
    public final C694510R5y<Unit> K;
    public final C694510R5y<Boolean> L;
    public long L0;
    public boolean L1;
    public final C694510R5y<Unit> M;
    public final C694510R5y<Pair<Integer, Boolean>> N;

    /* renamed from: O, reason: collision with root package name */
    public final AppCompatActivity f2082O;
    public C703930Rca P;
    public long P0;
    public boolean P1;
    public String P2;
    public final CameraComponentModel Q;
    public final C703820RcP R;
    public C705360Ret S;
    public final HandlerC285110Azi T;
    public boolean T1;
    public String T2;
    public volatile boolean U;
    public boolean V;
    public boolean V0;
    public boolean V1;
    public Boolean V2;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public int f2083X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f2084Y;
    public final InterfaceC704450RdQ Z;
    public final ObjectContainer a;
    public final C692300Qyv<Boolean> b;
    public boolean b1;
    public boolean b2;
    public final C692300Qyv<Boolean> c;
    public final C692300Qyv<Boolean> d;
    public final C694510R5y<Unit> e;
    public final C694510R5y<Unit> f;
    public final C694510R5y<Integer> g;
    public boolean g1;
    public final InterfaceC704850Re4 g2;
    public final C694510R5y<CameraChangedLogEvent> h;
    public final C694510R5y<Boolean> i;
    public final C694510R5y<Boolean> j;
    public final MutableLiveData<C690180QvV> k;
    public final C694510R5y<Long> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<Long> f2085m;
    public final C692300Qyv<Long> n;
    public final C694510R5y<Long> o;
    public boolean o3;
    public final C694510R5y<Long> p;
    public boolean p1;
    public final RecorderContext p2;
    public final MutableLiveData<Boolean> q;
    public final C694510R5y<Unit> r;
    public final C694510R5y<Pair<Integer, Float>> s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y<Integer> f2086t;
    public final C694510R5y<C685620Qo9> u;
    public boolean u1;
    public InterfaceC704210Rd2 u2;
    public final C694510R5y<Integer> v;
    public boolean v1;
    public final ICaptureSessionService<?> v2;
    public final C694510R5y<Integer> w;
    public final C694510R5y<C0R5H> x;
    public final CameraLogicComponentConfigure x1;
    public final InterfaceC704170Rcy x2;
    public final C694510R5y<C682660QjN> y;
    public long y1;
    public C704140Rcv y2;
    public final C694510R5y<C687660QrR> z;

    public void B0() {
    }

    public void C1() {
    }

    public void D0(int i) {
        throw null;
    }

    public void Q0(Surface surface) {
        throw null;
    }

    public void T0() {
        throw null;
    }

    public void U0() {
        throw null;
    }

    public boolean Z0() {
        return true;
    }

    public boolean a1() {
        return this instanceof C703680RcB;
    }

    public void d1() {
    }

    @Override // X.C0R1H
    public final void eU() {
    }

    public void g1(long j) {
    }

    public void h1() {
    }

    public void i1() {
    }

    public void k1(int i) {
    }

    public void m1(int i) {
    }

    @Override // X.C0R1H
    public final void nM0() {
    }

    public void p1() {
        throw null;
    }

    public T t0() {
        return this;
    }

    public void x0() {
    }

    public void x1(boolean z) {
    }

    public void z0(int i, String str) {
    }

    public void zm(boolean z) {
    }

    @Override // X.C0R1H
    public final boolean AQ0() {
        return this.C3;
    }

    @Override // X.C0R1H
    public final C694510R5y BC0() {
        return this.r;
    }

    @Override // X.C0R1H
    public final C694510R5y C71() {
        return this.h;
    }

    @Override // X.C0R1H
    public final C692300Qyv CN() {
        return this.b;
    }

    @Override // X.C0R1H
    public final C694510R5y Ch0() {
        return this.v;
    }

    @Override // X.C0R1H
    public final C694510R5y Dx() {
        return this.l;
    }

    @Override // X.C0R1H
    public final C694510R5y Eb1() {
        return this.y;
    }

    @Override // X.C0R1H
    public final C692300Qyv Ek1() {
        return this.D;
    }

    @Override // X.C0R1H
    public final InterfaceC691920QyJ Ep() {
        return this.S;
    }

    @Override // X.C0R1H
    public final C694510R5y F71() {
        return this.u;
    }

    @Override // X.C0R1H
    public final C694510R5y FX0() {
        return this.j;
    }

    @Override // X.C0R1H
    public final C694510R5y Go() {
        return this.f2086t;
    }

    @Override // X.C0R1H
    public final C694510R5y Gu0() {
        return this.N;
    }

    @Override // X.C0R1H
    public final C694510R5y HY() {
        return this.f2085m;
    }

    @Override // X.C0R1H
    public final C692300Qyv IW() {
        return this.n;
    }

    @Override // X.C0R1H
    public final C692300Qyv K21() {
        return this.c;
    }

    @Override // X.C0R1H
    public final C694510R5y LB() {
        return this.o;
    }

    @Override // X.C0R1H
    public final PhotoSessionCompanions Ne0() {
        return this.C2;
    }

    @Override // X.C0R1H
    public final C694510R5y Nl0() {
        return this.w;
    }

    @Override // X.C0R1H
    public final C694510R5y O21() {
        return this.M;
    }

    @Override // X.C0R1H
    public final C703930Rca Of1() {
        return this.P;
    }

    @Override // X.C0R1H
    public final MutableLiveData PY0() {
        return this.k;
    }

    @Override // X.C0R1H
    public final C694510R5y RB0() {
        return this.f2081J;
    }

    @Override // X.C0R1H
    public final boolean UT0() {
        return this.T1;
    }

    @Override // X.C0R1H
    public final C694510R5y VX0() {
        return this.x;
    }

    @Override // X.C0R1H
    public final C694510R5y Vd1() {
        return this.z;
    }

    @Override // X.C0R1H
    public final boolean WU0() {
        return this.V1;
    }

    @Override // X.C0R1H
    public final C694510R5y aP() {
        return this.E;
    }

    @Override // X.C0R1H
    public final C694510R5y c70() {
        return this.s;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0R1H
    public final RecordingSpeed getSpeed() {
        return this.C;
    }

    @Override // X.C0R1H
    public final C694510R5y gh1() {
        return this.B;
    }

    @Override // X.C0R1H
    public final MutableLiveData i41() {
        return this.I;
    }

    @Override // X.C0R1H
    public final MutableLiveData jX0() {
        return this.H;
    }

    public ICaptureSessionProtoService l0() {
        return this.v2;
    }

    @Override // X.C0R1H
    public final C703820RcP oN() {
        return this.R;
    }

    @Override // X.C0R1H
    public final C692300Qyv oS0() {
        return this.d;
    }

    @Override // X.C0R1H
    public final C694510R5y od1() {
        return this.e;
    }

    @Override // X.C0R1H
    public final C694510R5y rK0() {
        return this.g;
    }

    @Override // X.C0R1H
    public final C694510R5y sX() {
        return this.p;
    }

    @Override // X.C0R1H
    public final C694510R5y sz0() {
        return this.i;
    }

    @Override // X.C0R1H
    public final C694510R5y ty0() {
        return this.f;
    }

    @Override // X.C0R1H
    public final boolean uK() {
        return this.b2;
    }

    @Override // X.C0R1H
    public final CameraComponentModel vD0() {
        return this.Q;
    }

    @Override // X.C0R1H
    public final C694510R5y vJ() {
        return this.A;
    }

    @Override // X.C0R1H
    public final void Bd1() {
        this.e.LJI(Unit.INSTANCE);
    }

    @Override // X.C0R1H
    public final void D40() {
        this.p1 = false;
        this.u1 = true;
    }

    @Override // X.C0R1H
    public final void cameraScaleEnd() {
        l0().cameraScaleEnd();
    }

    @Override // X.C0R1H
    public final void clearZoom() {
        l0().clearZoom();
    }

    public void finish() {
        this.f2082O.finish();
    }

    @Override // com.bytedance.als.LogicComponent
    public /* bridge */ /* synthetic */ InterfaceC383470Ety getApiComponent() {
        t0();
        return this;
    }

    @Override // X.C0R1H
    public final void xk0() {
        this.b1 = true;
        y1();
    }

    @Override // X.C0R1H
    public final int A31() {
        return l0().getCameraController().LLILZ();
    }

    @Override // X.C0R1H
    public final View G() {
        return u0().od();
    }

    @Override // X.C0R1H
    public final void Hi() {
        l0().getCameraController().Hi();
    }

    @Override // X.C0R1H
    public final int JQ() {
        return l0().getCameraController().LLLIL();
    }

    @Override // X.C0R1H
    public final int K5() {
        return l0().getCameraController().K5();
    }

    @Override // X.C0R1H
    public final C703910RcY f8() {
        return l0().f8();
    }

    @Override // X.C0R1H
    public final int getCameraFacing() {
        return l0().getCameraFacing();
    }

    @Override // X.C0R1H
    public final Surface getSurface() {
        return u0().getSurface();
    }

    @Override // X.C0R1H
    public final int gi() {
        return l0().getCameraController().gi();
    }

    @Override // X.C0R1H
    public final void hideExposureSeekBar() {
        if (this.P.getExposureCompensationEnable()) {
            this.P.hideExposureSeekBar();
        }
    }

    @Override // X.C0R1H
    public final int i0() {
        return l0().getCameraController().i0();
    }

    @Override // X.C0R1H
    public final boolean isCameraFacingFront() {
        return l0().isCameraFacingFront();
    }

    @Override // X.C0R1H
    public final void n8() {
        C0RAW.LIZ(this.P).n8();
    }

    @Override // X.C0R1H
    public final View od() {
        return u0().od();
    }

    @Override // X.C0R1H
    public final boolean O5() {
        return l0().getCameraController().LLILLL().O5();
    }

    @Override // X.C0R1H
    public final boolean Rc() {
        return l0().getCameraController().LLILLL().Rc();
    }

    public void V0() {
        if (!this.Q.LJII()) {
            return;
        }
        DuetContext duetContext = this.Q.s;
        C2370491Hk4 c2370491Hk4 = EmbaddedWindowInfo.CREATOR;
        int i = duetContext.h;
        int i2 = duetContext.i;
        c2370491Hk4.getClass();
        duetContext.l = C2370491Hk4.LIZ(i, i2);
    }

    @Override // X.C0R1H
    public final void YR() {
        List<String> list = this.H2;
        if (list != null) {
            list.clear();
            this.H2 = null;
        }
        this.T2 = null;
        this.P2 = null;
        this.V2 = Boolean.FALSE;
    }

    @Override // X.C0R1H
    public final void fY0() {
        if (this.C1) {
            this.C1 = false;
            l0().getMediaController().LJJIIZI();
        }
    }

    @Override // X.C0R1H
    public final SavePhotoStickerInfo jc0() {
        if (C676810QZw.LIZ(this.H2)) {
            return null;
        }
        return new SavePhotoStickerInfo(new ArrayList(this.H2), this.P2, this.T2, this.V2);
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        if (this.x1.LIZJ == OpenCameraStage.STAGE_ON_CREATE) {
            p1();
        }
        this.e.observe(this, new AObjectS286S0100000_16(this, 212));
    }

    @Override // com.bytedance.als.LogicComponent
    public void onResume() {
        super.onResume();
        this.p1 = true;
        l0().getEffectController().setModelDownloadInterface(new C1761750vpy(this));
        InterfaceC704170Rcy interfaceC704170Rcy = this.x2;
        if (interfaceC704170Rcy != null) {
            interfaceC704170Rcy.zX();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public void onStart() {
        super.onStart();
        InterfaceC704170Rcy interfaceC704170Rcy = this.x2;
        if (interfaceC704170Rcy != null) {
            if (this.y2 == null) {
                this.y2 = new C704140Rcv(this);
            }
            interfaceC704170Rcy.oo();
            this.x2.Fx0(this.y2);
        }
    }

    @Override // X.C0R1H
    public final boolean wb() {
        return l0().getCameraController().LLILLL().wb();
    }

    public final void y1() {
        boolean z;
        C703930Rca c703930Rca = this.P;
        if (this.b1 && this.g1 && !this.v1) {
            z = true;
        } else {
            z = false;
        }
        c703930Rca.setExposureCompensationEnable(z);
    }

    @Override // X.C0R1H
    public final boolean yM() {
        l0().getCameraController().LLILLL().LJFF();
        return false;
    }

    @Override // X.C0R1H
    public final boolean zs() {
        return l0().getCameraController().LLILLL().LJIIIIZZ();
    }

    @Override // X.C0R1H
    public final long iZ() {
        long j;
        long jLJJIZ = l0().getMediaController().LJJIZ() / 1000;
        CameraComponentModel cameraComponentModel = this.Q;
        if (cameraComponentModel.k) {
            j = cameraComponentModel.l;
        } else {
            j = cameraComponentModel.i;
        }
        if (jLJJIZ > 0) {
            return j + TimeSpeedModelExtension.calculateRealTime(jLJJIZ, this.C.value());
        }
        return j;
    }

    @Override // X.C0R1H
    public final Point lg() {
        Point point = new Point();
        View viewG = G();
        if (G().getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewG.getLayoutParams();
            point.x = layoutParams.width;
            point.y = layoutParams.height;
        }
        return point;
    }

    public final InterfaceC704210Rd2 u0() throws Exception {
        if (this.u2 == null) {
            C703930Rca ckCameraView = this.P;
            Intrinsics.checkNotNullParameter(ckCameraView, "ckCameraView");
            C0RA2 c0ra2LIZ = ckCameraView.getFunctionApiMgr().LIZ(InterfaceC704210Rd2.class);
            if (c0ra2LIZ != null) {
                this.u2 = (InterfaceC704210Rd2) c0ra2LIZ;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Not exist Impl for ");
                sb.append(InterfaceC704210Rd2.class.getName());
                throw new Exception(StringBuilderCache.release(sb));
            }
        }
        return this.u2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ReK] */
    public void W0() {
        l0().getIRecorder().LIZLLL();
        l0().getEffectController().LJJJJ(new InterfaceC705020ReL() { // from class: X.0ReK
        });
        if (this.Q.r != null) {
            l0().getEffectController().LJJLIIIJLLLLLLLZ(this.Q.r.getMatrix(), this.Q.r.getDuration(), this.Q.r.getSegUseCher());
        }
        V0();
        if (this.L1) {
            CameraComponentModel cameraComponentModel = this.Q;
            int i = cameraComponentModel.a;
            if ((i == 2 || i == 1) && !cameraComponentModel.LIZIZ().isEmpty()) {
                this.L1 = false;
                A1();
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public void onDestroy() {
        C704140Rcv c704140Rcv;
        super.onDestroy();
        l0().getRecordCallbackRegistry().LJFF(this.H1);
        l0().getCameraController().LLIIZ(null);
        l0().getRecordCallbackRegistry().LJI();
        l0().getRecordCallbackRegistry().LIZLLL(this.G2);
        l0().getRecordCallbackRegistry().LIZJ();
        C701770RXw.LIZ = null;
        this.p1 = false;
        this.u1 = true;
        InterfaceC704170Rcy interfaceC704170Rcy = this.x2;
        if (interfaceC704170Rcy != null && (c704140Rcv = this.y2) != null) {
            interfaceC704170Rcy.qJ0(c704140Rcv);
        }
    }

    public void w1() {
        this.r.LJI(Unit.INSTANCE);
        this.Q.j.V3();
        this.Q.j.a.O8();
        for (int i = 0; i < this.Q.LIZIZ().size(); i++) {
            l0().getMediaController().LJJIJIIJIL(null, new AObjectS110S0000000_16(3));
            ((C1766030vws) C704300RdB.LIZJ()).LIZ().logD(Log.getStackTraceString(new Throwable()));
        }
        this.Q.LIZIZ().clear();
        CameraComponentModel cameraComponentModel = this.Q;
        if (cameraComponentModel.k) {
            cameraComponentModel.l = 0L;
        } else {
            cameraComponentModel.i = 0L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0RcZ] */
    public void A1() {
        String musicPath;
        CameraComponentModel cameraComponentModel;
        ShortVideoSegments shortVideoSegmentsLIZIZ = this.Q.LIZIZ();
        if (!shortVideoSegmentsLIZIZ.isEmpty()) {
            final File fileCv = this.Q.j.cv();
            final ArrayList arrayList = new ArrayList();
            Iterator<TimeSpeedModelExtension> it = shortVideoSegmentsLIZIZ.iterator();
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                if (this.x1.LJJJ.invoke(next).booleanValue()) {
                    arrayList.add(new ASMediaSegment(next.getSpeed(), next.getDuration()));
                }
            }
            if (!arrayList.isEmpty()) {
                IMediaController mediaController = l0().getIRecorder().getMediaController();
                String path = fileCv.getPath();
                if (a1() || ((musicPath = (cameraComponentModel = this.Q).getMusicPath()) == null && (musicPath = cameraComponentModel.s.d) == null)) {
                    musicPath = null;
                }
                mediaController.LJJJZ(arrayList, path, musicPath, this.Q.f12347t, new VEListener.VECallListener() { // from class: X.0RcZ
                    @Override // com.ss.android.vesdk.VEListener.VECallListener
                    public final void onDone(int i) {
                        C703870RcU c703870RcU = this.LIZ;
                        List list = arrayList;
                        File file = fileCv;
                        c703870RcU.getClass();
                        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CameraLogicComponent Restore the segments");
                        sb.append(list.size());
                        sb.append(" dir: ");
                        sb.append(file.getPath());
                        sb.append("  res: ");
                        sb.append(i);
                        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
                        if (i != 0) {
                            TimonTransmit.android_app_Activity_runOnUiThread(c703870RcU.f2082O, new ARunnableS37S0201000_16(c703870RcU, file, i, 2));
                            InterfaceC705590RfG interfaceC705590RfGLIZ = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("CameraLogicComponent tryRestoreAsync -> VECallListener.onDone:");
                            sb2.append(i);
                            interfaceC705590RfGLIZ.logD(StringBuilderCache.release(sb2));
                            ((C1766030vws) C704300RdB.LIZJ()).LIZ().logD(Log.getStackTraceString(new Throwable()));
                        }
                    }
                });
            }
        }
    }

    public void X0() {
        Application application = this.f2082O.getApplication();
        String str = this.x1.LJIJ;
        IMediaController mediaController = l0().getMediaController();
        int videoWidth = this.Z.getVideoWidth();
        int videoHeight = this.Z.getVideoHeight();
        CameraLogicComponentConfigure cameraLogicComponentConfigure = this.x1;
        boolean z = cameraLogicComponentConfigure.LJIIJ;
        boolean z2 = cameraLogicComponentConfigure.LJIILIIL;
        InterfaceC704890Re8 interfaceC704890Re8 = cameraLogicComponentConfigure.LJJIIJ;
        int i = cameraLogicComponentConfigure.LJIILJJIL;
        boolean z3 = cameraLogicComponentConfigure.LJIILL;
        boolean z4 = cameraLogicComponentConfigure.LJIILLIIL;
        boolean z5 = cameraLogicComponentConfigure.LJIIZILJ;
        boolean z6 = cameraLogicComponentConfigure.LJIIJJI;
        int i2 = cameraLogicComponentConfigure.LJIIL;
        C703880RcV c703880RcV = (C703880RcV) this;
        C705360Ret c705360Ret = new C705360Ret(application, str, mediaController, videoWidth, videoHeight, z, z2, interfaceC704890Re8, c703880RcV, i, z3, z4, z5, z6, i2);
        this.S = c705360Ret;
        CameraComponentModel cameraComponentModel = this.Q;
        if (cameraComponentModel != null) {
            c705360Ret.LJJII = cameraComponentModel.I;
        }
        c705360Ret.LJIJJLI = new C704380RdJ(c703880RcV);
        CameraComponentModel cameraComponentModel2 = this.Q;
        if (cameraComponentModel2 != null) {
            C705360Ret c705360Ret2 = this.S;
            ExtractFramesModel extractFramesModel = cameraComponentModel2.B;
            if (extractFramesModel == null) {
                c705360Ret2.getClass();
            } else {
                c705360Ret2.LJIIZILJ = extractFramesModel;
                c705360Ret2.LJIJJ.LIZIZ = extractFramesModel.getExtractFramesDir();
            }
        }
        C705360Ret c705360Ret3 = this.S;
        ((CopyOnWriteArrayList) c705360Ret3.LJJIIJ.getValue()).clear();
        c705360Ret3.LJIIZILJ.removeMultiImages();
    }

    @Override // X.C0R1H
    public final String i9() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (Ob(isCameraFacingFront()) && C704230Rd4.LJIIJ(this.f2082O)) {
            z = true;
        } else {
            z = false;
        }
        C703910RcY c703910RcYF8 = f8();
        c703910RcYF8.getClass();
        if (c703910RcYF8.LIZLLL.LIZ(c703910RcYF8.LIZIZ, c703910RcYF8.LIZJ) && C703910RcY.LIZ(this.f2082O)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.s.LIZLLL() != null && this.s.LIZLLL().getFirst().intValue() == VECameraSettings.CAMERA_FACING_ID.FACING_TELEPHOTO.ordinal()) {
            z3 = true;
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(1);
        }
        if (z2) {
            if (sb.length() != 0) {
                sb.append(Constants.COLON_SEPARATOR);
            }
            sb.append(2);
        }
        if (z3) {
            if (sb.length() != 0) {
                sb.append(Constants.COLON_SEPARATOR);
            }
            sb.append(3);
        }
        return sb.toString();
    }

    public void s0(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        aRunnableS352S0100000_16.run();
    }

    @Override // X.C0R1H
    public final void zE(String str) {
        this.P2 = str;
    }

    @Override // X.C0R1H
    public final void Fn0(boolean z) {
        this.g1 = z;
        y1();
    }

    @Override // X.C0R1H
    public final void UA0(boolean z) {
        this.v1 = z;
        y1();
    }

    public void setFilter(String str) {
        this.R.LIZ.setFilter(str);
    }

    @Override // X.C0R1H
    public final void Kt0(boolean z) {
        C0RAW.LIZ(this.P).LIZJ(z, this.x1.LJI);
    }

    @Override // X.C0R1H
    public final void SP0(int i) {
        l0().getCameraController().LLLIIII(i);
    }

    @Override // X.C0R1H
    public final void Xi1(int i) {
        this.f2086t.LJI(Integer.valueOf(i));
    }

    public void t1(Cert cert) {
        l0().openCamera(cert, false);
    }

    public boolean yi(VESize vESize) {
        return l0().getCameraController().LLILL(vESize);
    }

    @Override // X.C0R1H
    public final void z91(int i) {
        l0().getCameraController().LLLF(i);
    }

    @Override // X.C0R1H
    public final void zw0(boolean z) {
        this.j.LJI(Boolean.valueOf(z));
    }

    @Override // X.C0R1H
    public final void Ah1(boolean z) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            this.i.LJI(Boolean.valueOf(z));
        } else {
            this.i.LJFF(Boolean.valueOf(z));
        }
    }

    @Override // X.C0R1H
    public final void NM0(int i) {
        int iI0 = i0();
        l0().getCameraController().LJI(i);
        this.f2086t.LJI(Integer.valueOf(i));
        if (this.b2) {
            O31(iI0);
        }
    }

    @Override // X.C0R1H
    public final void O31(int i) {
        l0().getCameraController().LLJLL(i);
        this.f2086t.LJI(Integer.valueOf(i));
    }

    @Override // X.C0R1H
    public final boolean Ob(boolean z) {
        return l0().getCameraController().LLILLL().Ob(z);
    }

    public final void b1(C685620Qo9 c685620Qo9) {
        this.u.LJI(c685620Qo9);
        if (!c685620Qo9.LIZ) {
            NM0(0);
            Kt0(false);
        }
    }

    public boolean f11(ScaleGestureDetector scaleGestureDetector) {
        return l0().scaleCamera(scaleGestureDetector.getCurrentSpan() - scaleGestureDetector.getPreviousSpan(), scaleGestureDetector.getScaleFactor());
    }

    @Override // X.C0R1H
    public final void nw(RecordingSpeed recordingSpeed) {
        this.C = recordingSpeed;
        this.D.LJFF(Double.valueOf(recordingSpeed.value()));
        this.E.LJI(Unit.INSTANCE);
    }

    @Override // X.C0R1H
    public final void zW0(C0R5H c0r5h) {
        AppCompatActivity appCompatActivity = this.f2082O;
        CameraComponentModel cameraComponentModel = this.Q;
        CameraLogicComponentConfigure cameraLogicComponentConfigure = this.x1;
        C699060RNl.onEvent(appCompatActivity, cameraComponentModel, c0r5h, cameraLogicComponentConfigure.LJFF, cameraLogicComponentConfigure.LJII, false);
        this.x.LJI(c0r5h);
    }

    public void A0(int i) {
        cameraScaleEnd();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            this.g.LJI(Integer.valueOf(i));
        } else {
            this.g.LJFF(Integer.valueOf(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Rd1] */
    @Override // X.C0R1H
    public final void DM0(final VEListener.VECallListener vECallListener) {
        boolean z;
        Function0<Boolean> function0 = this.x1.LJJII;
        if (function0 != null && function0.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (!this.x1.LJ && !z) {
            vECallListener.onDone(-105);
        } else {
            this.C1 = true;
            l0().getMediaController().LJJJI(new VEListener.VECallListener() { // from class: X.0Rd1
                @Override // com.ss.android.vesdk.VEListener.VECallListener
                public final void onDone(int i) {
                    this.LIZ.T.post(new ARunnableS37S0101000_16(vECallListener, i, 1));
                }
            });
        }
    }

    @Override // X.C0R1H
    public final void setExposureSeekBarProgress(float f) {
        if (this.P.getExposureCompensationEnable() && this.P.isExposureSeekBarShowing()) {
            this.P.setExposureSeekBarProgress(f);
            if (this.p1 && this.u1) {
                this.K.LJI(Unit.INSTANCE);
            }
            this.u1 = false;
        }
    }

    @Override // X.C0R1H
    public final void gR(C704130Rcu event) {
        C682660QjN c682660QjN;
        C687660QrR c687660QrR;
        C694510R5y<C687660QrR> c694510R5y = this.z;
        final C694510R5y<C682660QjN> onChange = this.y;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        boolean z = event.LIZ;
        boolean z2 = event.LIZIZ;
        final boolean z3 = event.LIZJ;
        if (z2) {
            if (c694510R5y != null) {
                if (!z) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(150L);
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Ra9
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            onChange.LJI(new C682660QjN(z3, false));
                        }
                    });
                    c687660QrR = new C687660QrR(alphaAnimation, false);
                } else {
                    AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation2.setDuration(150L);
                    alphaAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: X.0RaA
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            onChange.LJI(new C682660QjN(z3, true));
                        }
                    });
                    c687660QrR = new C687660QrR(alphaAnimation2, true);
                }
                c694510R5y.LJI(c687660QrR);
                return;
            }
            return;
        }
        if (!z) {
            c682660QjN = new C682660QjN(z3, false);
        } else {
            c682660QjN = new C682660QjN(z3, true);
        }
        onChange.LJI(c682660QjN);
    }

    public void n1(int i) {
        this.d.LJFF(Boolean.TRUE);
        if (this.p2.LJIILJJIL.LJI) {
            CukaieManifest.LJFF().i("ResolutionUni Open Try EffectSuperResolution");
            this.R.LIZ.LJJJJL();
        }
        this.A.LJI(Unit.INSTANCE);
        IEffectController iEffectController = this.R.LIZ;
        boolean z = true;
        if (iEffectController != null) {
            iEffectController.enableComposerMode(true);
        }
        l0().getEffectController().LJJLIIIJJIZ(this.x1.LJIIIIZZ);
        l0().getEffectController().LJJLIIIJLJLI(!this.x1.LJIIIZ);
        if (this.Q != null) {
            IEffectController effectController = l0().getEffectController();
            if (!this.Q.LJFF()) {
                this.Q.getClass();
                z = false;
            }
            effectController.LJJIJIIJIL(z);
        }
        if (this.x1.LJJIZ) {
            AObjectS496S0100000_16 aObjectS496S0100000_16 = new AObjectS496S0100000_16(this, 9);
            TransmitHandler transmitHandler = ThreadExtensionKt.LIZ;
            ThreadExtensionKt.LIZIZ(aObjectS496S0100000_16);
        }
    }

    public final void q1(boolean z) {
        CukaieManifest.LJFF().d("CameraLogicComponent => previewCamera");
        if (this.Q.LJFF()) {
            l0().getMediaController().LJJLIIIJLJLI(this.Q.LJ(), this.Q.LIZJ(), this.Q.j.getMusicPath(), this.Q.E);
            if (Boolean.TRUE.equals(this.x1.LJJIJLIJ.invoke())) {
                l0().getMediaController().LJJIIJ();
                this.Q.q = true;
            }
        }
        Lazy lazy = SCreationConfig.LIZ;
        if (!((Boolean) SCreationConfig.LJJIII.getValue()).booleanValue() || !z) {
            s0(new ARunnableS352S0100000_16(this, 16));
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            this.c.LJFF(Boolean.TRUE);
        } else {
            this.c.LJ(Boolean.TRUE);
        }
        this.V = true;
    }

    public void b6(float f, String str) {
        this.R.LIZ.b6(f, str);
    }

    public void wR0(float f, float f2) {
        throw new NotSupportedException("scaleRatioChange not support");
    }

    public void F0(int i, int i2) {
        if (!this.f2084Y) {
            this.W = i;
            this.f2083X = i2;
            this.f2084Y = true;
        }
    }

    @Override // X.C0R1H
    public final void O20(C694510R5y c694510R5y, boolean z) {
        C704020Rcj c704020Rcj = new C704020Rcj(this, z, c694510R5y);
        VELumaDetectParams vELumaDetectParams = new VELumaDetectParams();
        vELumaDetectParams.algorithmFlag = 27;
        vELumaDetectParams.detectFrames = 1;
        l0().getEffectController().setLensParams(vELumaDetectParams, c704020Rcj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Rcq] */
    @Override // X.C0R1H
    public final void Kn(boolean z, final Rect[] rectArr) {
        if (this.P1 == z) {
            return;
        }
        this.P1 = z;
        l0().getEffectController().LJJIL(28, z);
        if (z) {
            this.o3 = false;
            this.C3 = false;
            l0().getCameraController().LLJJ(new Function3() { // from class: X.0Rcq
                public final /* synthetic */ String b = "";

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    C703870RcU c703870RcU = this.a;
                    String str = this.b;
                    Rect[] rectArr2 = rectArr;
                    Integer num = (Integer) obj;
                    Integer num2 = (Integer) obj2;
                    Integer num3 = (Integer) obj3;
                    if (!c703870RcU.o3) {
                        c703870RcU.o3 = true;
                        if (!TextUtils.isEmpty(str)) {
                            c703870RcU.C3 = true;
                        }
                        VEOneKeyProcessParams vEOneKeyProcessParams = new VEOneKeyProcessParams();
                        vEOneKeyProcessParams.algorithmFlag = 28;
                        vEOneKeyProcessParams.faceRects = rectArr2;
                        vEOneKeyProcessParams.iso = num.intValue();
                        vEOneKeyProcessParams.minIso = num2.intValue();
                        vEOneKeyProcessParams.maxIso = num3.intValue();
                        vEOneKeyProcessParams.lutTablePath = str;
                        c703870RcU.l0().getEffectController().setLensParams(vEOneKeyProcessParams, new VERecorder.VERecorderLensCallback() { // from class: X.0RdR
                            @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                            public final void onError(int i, int i2, String str2) {
                            }

                            @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                            public final void onInfo(int i, int i2, int i3, String str2) {
                            }

                            @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                            public final void onSuccess(int i, float f, int i2) {
                            }
                        });
                        return null;
                    }
                    return null;
                }
            });
        }
    }

    public void o1(int i, File file) {
        CukaieManifest.LJFF().e("CameraLogicComponentonRestoreFailed");
        w1();
        if (this.Q.a == 1) {
            Context applicationContext = this.f2082O.getApplicationContext();
            CukaieToast.LJ.getClass();
            C1773190w8Q.LIZ(R.string.__res_0x7f11b73a, 0, applicationContext).LIZ();
            finish();
        }
    }

    @Override // X.C0R1H
    public final void Ot0(Cert cert, boolean z) {
        int i;
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("policyPlaceholder: ");
        sb.append(cert);
        C705490Rf6.LIZ("ACTION_NAME_SWITCH_WIDE_CAMERA", StringBuilderCache.release(sb));
        boolean z2 = !zs();
        l0().switchWideMode(cert, z);
        C694510R5y<Integer> c694510R5y = this.w;
        if (z2) {
            i = 3;
        } else {
            i = 2;
        }
        c694510R5y.LJI(Integer.valueOf(i));
        yM();
        if (wb()) {
            if (z2) {
                i2 = 5;
            } else {
                i2 = 6;
            }
            Xi1(i2);
        }
        NM0(0);
        if (this.b2) {
            SP0(0);
        }
    }

    public void s1(int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.L0 = jCurrentTimeMillis;
        this.f2085m.LJFF(Long.valueOf(jCurrentTimeMillis));
        this.n.LJ(Long.valueOf(this.L0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" => asve OnFrameAvailable cost time: ");
        sb.append(this.L0 - C0RZB.LIZ);
        sb.append(",  mode is ");
        sb.append(LiveAudienceAvatarConfig.DEFAULT);
        sb.append(", ext:");
        sb.append(i);
        sb.append(", msg:");
        sb.append(str);
        StringBuilderCache.release(sb);
    }

    @Override // X.C0R1H
    public final void dp0(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        boolean zLLJILLL = l0().getCameraController().LLJILLL(new VEFocusSettings(i, i2, G().getWidth(), G().getHeight(), this.f2082O.getResources().getDisplayMetrics().density, new C704040Rcl(new WeakReference(this.T), this.G)));
        long jNanoTime = System.nanoTime();
        long j = this.y1;
        boolean z = false;
        if (j <= 0 || TimeUnit.NANOSECONDS.toMillis(jNanoTime - j) > this.x1.LJJI) {
            this.y1 = jNanoTime;
            if (zLLJILLL) {
                z = true;
                this.P.hideFocusIcon();
                this.P.showFocusIcon(i, i2);
                if (this.P.getExposureCompensationEnable()) {
                    this.P.showExposureSeekBar(f, f2);
                }
            }
        }
        this.L.LJI(Boolean.valueOf(z));
    }

    @Override // X.C0R1H
    public final int Db1(C685620Qo9 c685620Qo9, Cert cert, String str) {
        return z1(c685620Qo9, cert, str, false);
    }

    public void E0(int i, int i2, String str) {
        c1(i2, str, this.V);
    }

    public void c1(int i, String str, boolean z) {
        this.H0.LIZ(this.f2082O);
    }

    public void I0(float f, int i, boolean z) {
        this.H.postValue(Float.valueOf(f));
    }

    public void P0(Surface surface, int i, int i2) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraLogicComponent => surfaceChanged : width:");
        sb.append(i);
        sb.append(" height:");
        sb.append(i2);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        l0().getMediaController().LJJJLZIJ(surface);
    }

    @Override // X.C0R1H
    public final void Yv0(float f, Pair pair, Pair pair2) {
        float fAbs;
        if (pair != null && pair2 != null) {
            if (f < 0.0f) {
                fAbs = Math.abs(f);
            } else {
                fAbs = 1.0f - f;
            }
            this.R.LIZ.setFilter((String) pair.getFirst(), (String) pair2.getFirst(), fAbs, ((Float) pair.getSecond()).floatValue(), ((Float) pair2.getSecond()).floatValue());
        }
    }

    @Override // X.C0R1H
    public final void zn(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.H2 == null) {
            this.H2 = new ArrayList();
        }
        ((ArrayList) this.H2).add(str2);
        this.T2 = str;
        this.V2 = Boolean.valueOf(z);
    }

    @Override // X.C0R1H
    public final void BJ0(boolean z, TECameraSettings.ARConfig aRConfig, TokenCert tokenCert) {
        int i;
        if (z) {
            this.w.LJI(0);
            this.v.LJI(0);
            this.f2086t.LJI(5);
            l0().getCameraController().LLJJIJI(aRConfig, tokenCert);
            return;
        }
        C694510R5y<Integer> c694510R5y = this.w;
        int i2 = 3;
        if (l0().getCameraController().LLILLL().LJIIIIZZ()) {
            i = 3;
        } else {
            i = 2;
        }
        c694510R5y.LJI(Integer.valueOf(i));
        this.v.LJI(1);
        boolean zLIZJ = C703910RcY.LIZJ(this.f2082O);
        C694510R5y<Integer> c694510R5y2 = this.v;
        if (!zLIZJ) {
            i2 = 2;
        }
        c694510R5y2.LJI(Integer.valueOf(i2));
        this.w.LJI(1);
        this.f2086t.LJI(6);
        l0().getCameraController().LLJJIJIL(tokenCert);
    }

    public int z1(C685620Qo9 c685620Qo9, Cert cert, String str, boolean z) {
        int iSwitchCamera = l0().switchCamera(cert, str, z);
        c685620Qo9.LIZJ = str;
        b1(c685620Qo9);
        return iSwitchCamera;
    }

    public void N0(int i, boolean z, boolean z2, float f, List<Integer> list) {
        this.I.postValue(new CameraZoomInfo(i, z, z2, f, list));
    }

    public void O0(EGLContext eGLContext, int i, int i2, int i3, int i4, long j) {
        CukaieManifest.LJFF().i("CameraLogicComponent => OnFrameAvailable");
        if (!a1()) {
            s1(0, "");
        }
        l0().getRecordCallbackRegistry().LJFF(this.H1);
        this.f2081J.LJFF(Boolean.TRUE);
        if (this.U) {
            this.U = false;
            CukaieManifest.LJFF().d("CameraLogicComponent => addFragment Open Camera Frame Optimize");
            this.T.post(new ARunnableS352S0100000_16(this, 14));
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0Rd3] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0Rcd] */
    public C703870RcU(ObjectContainer objectContainer, CameraComponentModel cameraComponentModel, C0RSK c0rsk, InterfaceC704450RdQ interfaceC704450RdQ, InterfaceC704870Re6 interfaceC704870Re6, Consumer consumer, C703800RcN c703800RcN, RecordFirstFramePerfMobKt$provideCameraTracker$1 recordFirstFramePerfMobKt$provideCameraTracker$1, C515460K3h c515460K3h) {
        InterfaceC704360RdH<?> interfaceC704360RdHInvoke;
        C0RSK c704160Rcx = c0rsk;
        Boolean bool = Boolean.FALSE;
        this.b = new C692300Qyv<>(bool);
        this.c = new C692300Qyv<>(bool);
        this.d = new C692300Qyv<>(bool);
        this.e = new C694510R5y<>();
        this.f = new C694510R5y<>();
        this.g = new C694510R5y<>();
        this.h = new C694510R5y<>();
        this.i = new C694510R5y<>();
        this.j = new C694510R5y<>();
        this.k = new MutableLiveData<>();
        this.l = new C694510R5y<>();
        this.f2085m = new C694510R5y<>();
        this.n = new C692300Qyv<>(0L);
        this.o = new C694510R5y<>();
        this.p = new C694510R5y<>();
        this.q = new MutableLiveData<>();
        this.r = new C694510R5y<>();
        this.s = new C694510R5y<>();
        this.f2086t = new C694510R5y<>();
        this.u = new C694510R5y<>();
        this.v = new C694510R5y<>();
        this.w = new C694510R5y<>();
        this.x = new C694510R5y<>();
        this.y = new C694510R5y<>();
        this.z = new C694510R5y<>();
        this.A = new C694510R5y<>();
        this.B = new C694510R5y<>();
        this.C = RecordingSpeed.NORMAL;
        this.D = new C692300Qyv<>(Double.valueOf(r0.value()));
        this.E = new C694510R5y<>();
        this.F = new C694510R5y<>();
        this.G = new C694510R5y<>();
        this.H = new MutableLiveData<>();
        this.I = new MutableLiveData<>();
        this.f2081J = new C694510R5y<>();
        new MutableLiveData();
        this.K = new C694510R5y<>();
        this.L = new C694510R5y<>();
        this.M = new C694510R5y<>();
        this.N = new C694510R5y<>();
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "CommonCameraLogicComponent_<init>_mSafeHandler");
        HandlerC285110Azi handlerC285110Azi2 = handlerC285110Azi;
        this.T = handlerC285110Azi2;
        this.U = true;
        boolean z = false;
        this.V = false;
        this.W = OpenOptimizeTakePhotoMaxH.OPTION_H;
        this.f2083X = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.V0 = false;
        this.b1 = false;
        this.g1 = true;
        this.p1 = false;
        this.u1 = true;
        this.v1 = false;
        CameraLogicComponentConfigure cameraLogicComponentConfigure = new CameraLogicComponentConfigure();
        this.x1 = cameraLogicComponentConfigure;
        this.C1 = false;
        final C703880RcV c703880RcV = (C703880RcV) this;
        this.H1 = new InterfaceC1763540vsr() { // from class: X.0Rd3
            @Override // X.InterfaceC1762820vrh
            public final void LIZ() {
            }

            @Override // X.InterfaceC1762820vrh
            public final void LIZIZ(EGLContext eGLContext, int i, int i2, int i3, int i4, long j, long j2) {
                c703880RcV.O0(eGLContext, i, i2, i3, i4, j);
            }
        };
        this.L1 = true;
        this.P1 = false;
        this.y2 = null;
        C1764600vuZ c1764600vuZ = new C1764600vuZ(handlerC285110Azi2, new InterfaceC1764440vuJ() { // from class: X.0Rcd
            @Override // X.InterfaceC1764440vuJ
            public final void LIZ(int i) {
                C703870RcU c703870RcU = c703880RcV;
                CameraComponentModel cameraComponentModel2 = c703870RcU.Q;
                if (cameraComponentModel2.a == 0) {
                    cameraComponentModel2.f = i ^ 1;
                }
                c703870RcU.m1(i);
            }

            @Override // X.InterfaceC1764440vuJ
            public final void LIZIZ(int i) throws Resources.NotFoundException {
                if (i < 0) {
                    AppCompatActivity appCompatActivity = c703880RcV.f2082O;
                    String string = appCompatActivity.getResources().getString(R.string.__res_0x7f11615d, Integer.valueOf(i));
                    CukaieToast.LJ.getClass();
                    new CukaieToast(appCompatActivity, string, 0, 2).LIZ();
                    c703880RcV.k1(i);
                    c703880RcV.finish();
                    return;
                }
                c703880RcV.n1(i);
            }
        });
        this.G2 = c1764600vuZ;
        InterfaceC705330Req interfaceC705330Req = new InterfaceC705330Req() { // from class: X.0RcD
            @Override // X.InterfaceC705330Req
            public final void LJIIIIZZ(List list, float f, boolean z2) {
            }

            @Override // X.InterfaceC705330Req
            public final void LIZLLL() {
                c703880RcV.x0();
            }

            @Override // X.InterfaceC705330Req
            public final void LJFF() {
                c703880RcV.B0();
            }

            @Override // X.InterfaceC705330Req
            public final void LIZIZ(int i) {
                c703880RcV.D0(i);
            }

            @Override // X.InterfaceC705330Req
            public final void LJII(int i) {
                c703880RcV.A0(i);
            }

            @Override // X.InterfaceC705330Req
            public final void previewSize(int i, int i2) {
                c703880RcV.F0(i, i2);
            }

            @Override // X.InterfaceC705330Req
            public final void LIZJ(float f, int i, boolean z2) {
                c703880RcV.I0(f, i, z2);
            }

            @Override // X.InterfaceC705330Req
            public final void LJ(int i, int i2, String str) {
                c703880RcV.E0(i, i2, str);
            }

            @Override // X.InterfaceC705330Req
            public final void LJI(int i, int i2, String str) {
                c703880RcV.z0(i2, str);
            }

            @Override // X.InterfaceC705330Req
            public void onCameraChangedLogEvent(long j, String str, String str2, String str3) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                    c703880RcV.h.LJI(new CameraChangedLogEvent(j, str, str2, str3));
                } else {
                    c703880RcV.h.LJFF(new CameraChangedLogEvent(j, str, str2, str3));
                }
            }

            @Override // X.InterfaceC705330Req
            public final void LIZ(int i, boolean z2, boolean z3, float f, List<Integer> list) {
                c703880RcV.N0(i, z2, z3, f, list);
            }
        };
        this.H2 = null;
        this.o3 = false;
        this.C3 = false;
        this.a = objectContainer;
        AppCompatActivity appCompatActivity = (AppCompatActivity) objectContainer.LJII(null, AppCompatActivity.class);
        this.f2082O = appCompatActivity;
        this.Q = cameraComponentModel;
        c704160Rcx = c704160Rcx == null ? new C704160Rcx() : c704160Rcx;
        this.Z = interfaceC704450RdQ;
        this.H0 = interfaceC704870Re6;
        consumer.accept(cameraLogicComponentConfigure);
        this.x2 = (InterfaceC704170Rcy) objectContainer.LJIILIIL(null, InterfaceC704170Rcy.class);
        RecorderContext recorderContext = new RecorderContext(appCompatActivity, cameraComponentModel, new AObjectS496S0100000_16(c703880RcV, 4));
        recorderContext.LJI = cameraLogicComponentConfigure.LJIJI;
        recorderContext.LJII = cameraLogicComponentConfigure.LJIJJ;
        recorderContext.LJIIIIZZ = cameraLogicComponentConfigure.LJIJJLI;
        recorderContext.LJIIJ = cameraLogicComponentConfigure.LJIL;
        recorderContext.LJIIJJI = cameraLogicComponentConfigure.LJJ;
        recorderContext.LJIIIZ = cameraLogicComponentConfigure.LJJIFFI;
        recorderContext.LJIL = cameraLogicComponentConfigure.LJJIIJZLJL;
        recorderContext.LJJ = cameraLogicComponentConfigure.LJJIJIIJI;
        recorderContext.LJJI = cameraLogicComponentConfigure.LJJIJIIJIL;
        recorderContext.LJJIFFI = cameraLogicComponentConfigure.LJJIJIL;
        recorderContext.LJJIII = cameraLogicComponentConfigure.LJJIZ;
        if (cameraLogicComponentConfigure.LJJJI && a1()) {
            z = true;
        }
        recorderContext.LJJIIJ = z;
        Function0<Boolean> function0 = cameraLogicComponentConfigure.LJJJIL;
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        recorderContext.LJJIIZ = function0;
        recorderContext.LJJIJ = cameraLogicComponentConfigure.LJJJJI;
        recorderContext.LJJIJIIJI = cameraLogicComponentConfigure.LJJJJIZL;
        recorderContext.LJJIJIIJIL = cameraLogicComponentConfigure.LJJJJJ;
        recorderContext.LJJIJIL = cameraLogicComponentConfigure.LJJJJJL;
        recorderContext.LJJIJL = cameraLogicComponentConfigure.LJJJJL;
        recorderContext.LJJIJLIJ = cameraLogicComponentConfigure.LJJJJLI;
        Function1<? super RecorderContext, Unit> function1 = cameraLogicComponentConfigure.LIZ.LIZIZ;
        if (function1 != null) {
            function1.invoke(recorderContext);
        }
        this.p2 = recorderContext;
        InterfaceC704850Re4 interfaceC704850Re4 = cameraLogicComponentConfigure.LJJIL;
        this.g2 = interfaceC704850Re4 == null ? new C0RSJ(c704160Rcx) : interfaceC704850Re4;
        C703940Rcb c703940Rcb = new C703940Rcb(appCompatActivity.getApplicationContext(), recorderContext, c703880RcV, c703800RcN != null ? c703800RcN.LIZ() : null, c1764600vuZ, interfaceC705330Req, recordFirstFramePerfMobKt$provideCameraTracker$1, new AObjectS496S0100000_16(c703880RcV, 12), c515460K3h);
        RecorderConfig recorderConfig = new RecorderConfig(c703940Rcb.LIZJ, c703940Rcb.LIZIZ, c703940Rcb.LIZ, c703940Rcb.LIZLLL, c703940Rcb.LJI, c703940Rcb.LJIIIIZZ);
        Function0<? extends InterfaceC704360RdH<?>> function02 = cameraLogicComponentConfigure.LJJJJ;
        C704240Rd5 c704240Rd5Create = ((function02 == null || (interfaceC704360RdHInvoke = function02.invoke()) == null) ? C704630Rdi.LIZ(new ALambdaS489S0200000_16(cameraLogicComponentConfigure, c703940Rcb, 209)) : interfaceC704360RdHInvoke).create();
        c704240Rd5Create.init(recorderConfig);
        c704240Rd5Create.getRecordCallbackRegistry().LIZ(c703940Rcb.LJ);
        c704240Rd5Create.registerOnCameraListener(c703940Rcb.LJFF);
        C704030Rck c704030Rck = new C704030Rck(new AObjectS496S0100000_16(c703880RcV, 5), new AObjectS496S0100000_16(c703880RcV, 6), new AObjectS307S0100000_16(c703880RcV, 3));
        c704240Rd5Create.LJIIIZ.add(c704240Rd5Create.closeCameraEvent().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(c704030Rck, 521), 28)));
        Disposable disposableSubscribe = c704240Rd5Create.mayEnableReverseCameraEvent().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(c704030Rck, 522), 28));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        c704240Rd5Create.LJIIIZ.add(disposableSubscribe);
        Observable<SessionContextChangeEvent> observableObserveSessionContextChangeEvent = c704240Rd5Create.observeSessionContextChangeEvent();
        final AFLambdaS371S0000000_16 aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(223);
        Disposable disposableSubscribe2 = observableObserveSessionContextChangeEvent.filter(new Predicate(aFLambdaS371S0000000_16) { // from class: X.0RdK
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS371S0000000_16, "function");
                this.a = aFLambdaS371S0000000_16;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(c704030Rck, 523), 28));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        c704240Rd5Create.LJIIIZ.add(disposableSubscribe2);
        this.v2 = c704240Rd5Create;
        U0();
        Function0<Unit> function03 = cameraLogicComponentConfigure.LIZ.LIZ;
        if (function03 != null) {
            function03.invoke();
        }
        this.V0 = recorderContext.LJFF.LIZLLL();
        recorderContext.LJFF.getClass();
        if (cameraLogicComponentConfigure.LJJIIZ && this.P != null) {
            this.C2 = new PhotoSessionCompanions(l0(), this.P);
        }
        this.R = new C703820RcP(l0().getEffectController());
        x1(true);
        if (cameraLogicComponentConfigure.LIZJ == OpenCameraStage.STAGE_CONSTRUCT) {
            p1();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(this.P.getCkCameraViewLikeFunction().getView().getViewTreeObserver(), new ViewTreeObserverOnDrawListenerC703990Rcg(c703880RcV));
    }
}
