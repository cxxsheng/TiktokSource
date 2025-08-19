package X;

import android.graphics.Bitmap;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserverFactory;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.duet.IDuetController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.Enum;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704240Rd5<KEY extends Enum<KEY>> implements ICaptureSessionService<KEY> {
    public final C0RA8<KEY> LIZ;
    public final InterfaceC704290RdA<KEY> LIZIZ;
    public final InterfaceC704260Rd7<KEY> LIZJ;
    public final InterfaceC704400RdL LIZLLL;
    public final Function0<IPlatformLifecycleObserverFactory> LJ;
    public final Function0<C0RSH> LJFF;
    public final Map<C0RA8<KEY>, InterfaceC700340RSj<KEY>> LJI;
    public InterfaceC700340RSj<KEY> LJII;
    public IRecorder LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final PublishSubject<AbstractC704370RdI> LJIILIIL;
    public final PublishSubject<SessionContextChangeEvent> LJIILJJIL;
    public final PublishSubject<InterfaceC700340RSj<KEY>> LJIILL;
    public final PublishSubject<C0RAC> LJIILLIIL;

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final CompositeDisposable getCompositeDisposable() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void cameraScaleEnd() {
        LIZLLL().cameraScaleEnd();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void clearZoom() {
        LIZLLL().clearZoom();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final int getCameraFacing() {
        return LIZJ(false);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final IRecorder getIRecorder() {
        return LJ();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService
    public final InterfaceC700340RSj<KEY> getSession() {
        return LIZLLL();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void switchCameraFacing() {
        LIZLLL().switchCameraFacing();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void switchCameraOnlyStoreFacing() {
        LIZLLL().switchCameraOnlyStoreFacing();
    }

    public final InterfaceC700340RSj<KEY> LIZLLL() {
        InterfaceC700340RSj<KEY> interfaceC700340RSj = this.LJII;
        if (interfaceC700340RSj != null) {
            return interfaceC700340RSj;
        }
        "no active session found, make sure are not accessing session before init or during switch".toString();
        throw new IllegalArgumentException("no active session found, make sure are not accessing session before init or during switch");
    }

    public final IRecorder LJ() {
        IRecorder iRecorder = this.LJIIIIZZ;
        if (iRecorder != null) {
            return iRecorder;
        }
        "recorder not initialized yet, make sure you access recorder after init".toString();
        throw new IllegalArgumentException("recorder not initialized yet, make sure you access recorder after init");
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final C703910RcY f8() {
        return (C703910RcY) this.LJIIJJI.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final InterfaceC704500RdV generateFirstOpenCameraListener() {
        return LIZLLL().generateFirstOpenCameraListener();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final IAudioController getAudioController() {
        return LJ().getAudioController();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final ICameraController getCameraController() {
        return LJ().getCameraController();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final int getCameraType() {
        return LIZLLL().getCameraType();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final IDuetController getDuetController() {
        return LJ().getDuetController();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final IEffectController getEffectController() {
        return LJ().getEffectController();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final C0RSH getGlobalContext() {
        return (C0RSH) this.LJIIJ.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final IMediaController getMediaController() {
        return LJ().getMediaController();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final IRecorderCallbackRegistry getRecordCallbackRegistry() {
        return LJ().getRecorderCallbackRegistry();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final IScanController getScanController() {
        return LJ().getScanController();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final boolean isCameraFacingFront() {
        return LIZLLL().isCameraFacingFront();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService
    public final Observable<SessionContextChangeEvent> observeSessionContextChangeEvent() {
        Observable<SessionContextChangeEvent> observableHide = this.LJIILJJIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final Observable<C0RAC> observeSessionContextRatioChangeEvent() {
        Observable<C0RAC> observableHide = this.LJIILLIIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final Observable<Unit> closeCameraEvent() {
        Observable<Unit> observableHide = ((C704310RdC) this.LJIIL.getValue()).LIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final Observable<Unit> mayEnableReverseCameraEvent() {
        Observable<Unit> observableHide = ((C704310RdC) this.LJIIL.getValue()).LIZIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService
    public final void release() {
        CukaieManifest.LJFF().i("CaptureLog release");
        InterfaceC700340RSj<KEY> interfaceC700340RSj = this.LJII;
        if (interfaceC700340RSj != null) {
            interfaceC700340RSj.LIZIZ();
            interfaceC700340RSj.release();
        }
        IRecorder iRecorder = this.LJIIIIZZ;
        if (iRecorder != null) {
            iRecorder.release();
        }
        this.LJIIIZ.dispose();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void attachFirstOpenCameraListeners(boolean z) {
        LIZLLL().attachFirstOpenCameraListeners(z);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void scaleCameraByRatio(float f) {
        LIZLLL().scaleCameraByRatio(f);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
        LIZLLL().setControllerCallback(interfaceC1767010vyS);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void setDragEnable(boolean z) {
        LIZLLL().setDragEnable(z);
    }

    @Override // X.InterfaceC704250Rd6
    public final int LIZJ(boolean z) {
        return LIZLLL().LIZJ(false);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService
    public final void switchSession(C0RA8<KEY> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJII(key, null);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService
    public final void registerOnCameraListener(InterfaceC705330Req listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C704310RdC c704310RdC = (C704310RdC) this.LJIIL.getValue();
        c704310RdC.getClass();
        c704310RdC.LIZJ = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService
    public final void init(RecorderConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LJII != null) {
            return;
        }
        CukaieManifest.LJFF().i("CaptureLog init");
        LJII(this.LIZ, config);
        Function0<IPlatformLifecycleObserverFactory> function0 = this.LJ;
        if (function0 != null) {
            IPlatformLifecycleObserverFactory iPlatformLifecycleObserverFactoryInvoke = function0.invoke();
            Intrinsics.checkNotNullParameter(iPlatformLifecycleObserverFactoryInvoke, "<this>");
            C704270Rd8 c704270Rd8 = new C704270Rd8(iPlatformLifecycleObserverFactoryInvoke.getLifecycleOwner());
            for (Object observer : iPlatformLifecycleObserverFactoryInvoke.LIZ(this)) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                c704270Rd8.LIZ.add(observer);
            }
        }
    }

    /* JADX WARN: Incorrect types in method signature: <STRATEGY:Ljava/lang/Enum<*>;:LX/0ReC;>([TSTRATEGY;)V */
    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService
    public final void updateSession(Enum... strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        InterfaceC700340RSj<KEY> interfaceC700340RSjLIZLLL = LIZLLL();
        ICaptureSessionContext sessionContext = interfaceC700340RSjLIZLLL.getSessionContext();
        if (!this.LIZJ.LIZ(interfaceC700340RSjLIZLLL.getKey(), ArraysKt___ArraysKt.toList(strategy))) {
            return;
        }
        ICaptureSessionContext iCaptureSessionContextLIZJ = this.LIZJ.LIZJ(interfaceC700340RSjLIZLLL.getKey());
        C0RA8<KEY> key = interfaceC700340RSjLIZLLL.getKey();
        LJI(TuplesKt.to(key, sessionContext), TuplesKt.to(key, iCaptureSessionContextLIZJ), false);
        this.LIZLLL.LIZ(iCaptureSessionContextLIZJ, null);
        LJFF(TuplesKt.to(key, sessionContext), TuplesKt.to(key, iCaptureSessionContextLIZJ), false);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void closeCamera(Cert cert, boolean z) {
        LIZLLL().closeCamera(cert, z);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void openCamera(Cert cert, boolean z) {
        LIZLLL().openCamera(cert, z);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void switchWideMode(Cert cert, boolean z) {
        LIZLLL().switchWideMode(cert, z);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final boolean scaleCamera(float f, float f2) {
        return LIZLLL().scaleCamera(f, f2);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final Observable<Bitmap> shotScreenAndBlur(int i, int i2) {
        return LIZLLL().shotScreenAndBlur(i, i2);
    }

    public final void LJII(C0RA8<KEY> c0ra8, RecorderConfig recorderConfig) {
        C0RA8<KEY> key;
        Pair<? extends C0RA8<KEY>, ICaptureSessionContext> pair;
        Pair<? extends C0RA8<KEY>, ICaptureSessionContext> pair2;
        final InterfaceC700340RSj<KEY> interfaceC700340RSj = this.LJII;
        if (interfaceC700340RSj != null) {
            interfaceC700340RSj.LIZIZ();
            this.LJIILIIL.onNext(new AbstractC704370RdI(interfaceC700340RSj) { // from class: X.0RdF
                public final InterfaceC700340RSj<?> LIZ;

                {
                    Intrinsics.checkNotNullParameter(interfaceC700340RSj, "session");
                    this.LIZ = interfaceC700340RSj;
                }
            });
        }
        InterfaceC704260Rd7<KEY> interfaceC704260Rd7 = this.LIZJ;
        C0RA8<KEY> key2 = null;
        if (interfaceC700340RSj != null) {
            key = interfaceC700340RSj.getKey();
        } else {
            key = null;
        }
        ICaptureSessionContext iCaptureSessionContextLIZIZ = interfaceC704260Rd7.LIZIZ(key, c0ra8);
        if (interfaceC700340RSj != null) {
            pair = TuplesKt.to(interfaceC700340RSj.getKey(), interfaceC700340RSj.getSessionContext());
        } else {
            pair = null;
        }
        LJI(pair, TuplesKt.to(c0ra8, iCaptureSessionContextLIZIZ), true);
        IRecorder iRecorderLIZ = this.LIZLLL.LIZ(iCaptureSessionContextLIZIZ, recorderConfig);
        this.LJIIIIZZ = iRecorderLIZ;
        C704580Rdd c704580Rdd = new C704580Rdd(getGlobalContext(), iRecorderLIZ, f8(), (C704310RdC) this.LJIIL.getValue(), new ALambdaS541S0200000_16((C704240Rd5) this, (C704240Rd5<Enum<Object>>) c0ra8, (C0RA8<Enum<Object>>) 4));
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJI;
        InterfaceC700340RSj<KEY> interfaceC700340RSjLIZ = (InterfaceC700340RSj<KEY>) linkedHashMap.get(c0ra8);
        if (interfaceC700340RSjLIZ == null) {
            interfaceC700340RSjLIZ = this.LIZIZ.LIZ(c0ra8, c704580Rdd);
            linkedHashMap.put(c0ra8, interfaceC700340RSjLIZ);
        }
        final InterfaceC700340RSj<KEY> interfaceC700340RSj2 = interfaceC700340RSjLIZ;
        this.LJII = interfaceC700340RSj2;
        if (interfaceC700340RSj != null) {
            this.LJIILIIL.onNext(new AbstractC704370RdI(interfaceC700340RSj, interfaceC700340RSj2) { // from class: X.0RdE
                public final InterfaceC700340RSj<?> LIZ;
                public final InterfaceC700340RSj<?> LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(interfaceC700340RSj, "from");
                    Intrinsics.checkNotNullParameter(interfaceC700340RSj2, "to");
                    this.LIZ = interfaceC700340RSj;
                    this.LIZIZ = interfaceC700340RSj2;
                }
            });
        }
        interfaceC700340RSj2.LIZ();
        if (interfaceC700340RSj != null) {
            pair2 = TuplesKt.to(interfaceC700340RSj.getKey(), interfaceC700340RSj.getSessionContext());
        } else {
            pair2 = null;
        }
        LJFF(pair2, TuplesKt.to(c0ra8, interfaceC700340RSj2.getSessionContext()), true);
        if (interfaceC700340RSj != null) {
            this.LJIILIIL.onNext(new AbstractC704370RdI(interfaceC700340RSj, interfaceC700340RSj2) { // from class: X.0RdD
                public final InterfaceC700340RSj<?> LIZ;
                public final InterfaceC700340RSj<?> LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(interfaceC700340RSj, "from");
                    Intrinsics.checkNotNullParameter(interfaceC700340RSj2, "to");
                    this.LIZ = interfaceC700340RSj;
                    this.LIZIZ = interfaceC700340RSj2;
                }
            });
        } else {
            this.LJIILL.onNext(interfaceC700340RSj2);
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CaptureLog switchSessionActual [oldSessionKey, newSessionKey] | [");
        if (interfaceC700340RSj != null) {
            key2 = interfaceC700340RSj.getKey();
        }
        sb.append(key2);
        sb.append(", ");
        sb.append(interfaceC700340RSj2.getKey());
        sb.append(']');
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final void releaseCamera(Cert cert, boolean z, boolean z2) {
        LIZLLL().releaseCamera(cert, z, z2);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService, X.InterfaceC704250Rd6
    public final int switchCamera(Cert cert, String str, boolean z) {
        return LIZLLL().switchCamera(cert, str, z);
    }

    public final void LJFF(Pair<? extends C0RA8<KEY>, ICaptureSessionContext> pair, Pair<? extends C0RA8<KEY>, ICaptureSessionContext> pair2, boolean z) {
        ICaptureSessionContext second;
        this.LJIILJJIL.onNext(new SessionContextChangeEvent.DidChange(pair2));
        if (pair != null) {
            second = pair.getSecond();
        } else {
            second = null;
        }
        LJIIIIZZ(second, pair2.getSecond(), false);
    }

    public final void LJI(Pair<? extends C0RA8<KEY>, ICaptureSessionContext> pair, Pair<? extends C0RA8<KEY>, ICaptureSessionContext> pair2, boolean z) {
        ICaptureSessionContext second;
        this.LJIILJJIL.onNext(new C695480R9r(pair, pair2, z));
        if (pair != null) {
            second = pair.getSecond();
        } else {
            second = null;
        }
        LJIIIIZZ(second, pair2.getSecond(), true);
    }

    public final void LJIIIIZZ(ICaptureSessionContext iCaptureSessionContext, ICaptureSessionContext iCaptureSessionContext2, boolean z) {
        Float fValueOf;
        C0RAC c0rac;
        PreviewRatio previewRatio;
        if (iCaptureSessionContext != null && (previewRatio = iCaptureSessionContext.LJ) != null) {
            fValueOf = Float.valueOf(previewRatio.getRatio());
        } else {
            fValueOf = null;
        }
        if (!Intrinsics.areEqual(fValueOf, iCaptureSessionContext2.LJ.getRatio()) && iCaptureSessionContext != null) {
            final C705270Rek c705270Rek = new C705270Rek(iCaptureSessionContext.LIZJ, iCaptureSessionContext.LJ, iCaptureSessionContext.LJFF, iCaptureSessionContext.getTranslate(), iCaptureSessionContext.LJIILIIL, iCaptureSessionContext.LJIILJJIL, iCaptureSessionContext.LJIILL);
            final C705270Rek c705270Rek2 = new C705270Rek(iCaptureSessionContext2.LIZJ, iCaptureSessionContext2.LJ, iCaptureSessionContext2.LJFF, iCaptureSessionContext2.getTranslate(), iCaptureSessionContext2.LJIILIIL, iCaptureSessionContext2.LJIILJJIL, iCaptureSessionContext2.LJIILL);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CaptureLog tryEmitRatioChangeEvent isWillChange:");
            sb.append(z);
            sb.append(", [fromStrategy, toStrategy] | [");
            sb.append(c705270Rek);
            sb.append(", ");
            sb.append(c705270Rek2);
            sb.append(']');
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            if (z) {
                c0rac = new C0RAC(c705270Rek, c705270Rek2) { // from class: X.0RAE
                    public final C705270Rek LIZ;
                    public final C705270Rek LIZIZ;

                    @Override // X.C0RAC
                    public final C705270Rek LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.C0RAC
                    public final C705270Rek LIZIZ() {
                        return this.LIZIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c705270Rek, "fromStrategy");
                        Intrinsics.checkNotNullParameter(c705270Rek2, "toStrategy");
                        this.LIZ = c705270Rek;
                        this.LIZIZ = c705270Rek2;
                    }
                };
            } else {
                c0rac = new C0RAC(c705270Rek, c705270Rek2) { // from class: X.0RAD
                    public final C705270Rek LIZ;
                    public final C705270Rek LIZIZ;

                    @Override // X.C0RAC
                    public final C705270Rek LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.C0RAC
                    public final C705270Rek LIZIZ() {
                        return this.LIZIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c705270Rek, "fromStrategy");
                        Intrinsics.checkNotNullParameter(c705270Rek2, "toStrategy");
                        this.LIZ = c705270Rek;
                        this.LIZIZ = c705270Rek2;
                    }
                };
            }
            this.LJIILLIIL.onNext(c0rac);
            return;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CaptureLog tryEmitRatioChangeEvent preview ratio not change, isWillChange:");
        sb2.append(z);
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
    }

    public C704240Rd5(C0RA8 defaultSessionKey, InterfaceC704290RdA sessionFactory, InterfaceC704260Rd7 contextProvider, C705000ReJ recorderProvider, Function0 function0, Function0 globalContextProvider) {
        Intrinsics.checkNotNullParameter(defaultSessionKey, "defaultSessionKey");
        Intrinsics.checkNotNullParameter(sessionFactory, "sessionFactory");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(recorderProvider, "recorderProvider");
        Intrinsics.checkNotNullParameter(globalContextProvider, "globalContextProvider");
        this.LIZ = defaultSessionKey;
        this.LIZIZ = sessionFactory;
        this.LIZJ = contextProvider;
        this.LIZLLL = recorderProvider;
        this.LJ = function0;
        this.LJFF = globalContextProvider;
        this.LJI = new LinkedHashMap();
        this.LJIIIZ = new CompositeDisposable();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (C704240Rd5<Enum<Object>>) 36));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (C704240Rd5<Enum<Object>>) 37));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(24));
        PublishSubject<AbstractC704370RdI> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIILIIL = publishSubjectCreate;
        PublishSubject<SessionContextChangeEvent> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIILJJIL = publishSubjectCreate2;
        PublishSubject<InterfaceC700340RSj<KEY>> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIILL = publishSubjectCreate3;
        PublishSubject<C0RAC> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJIILLIIL = publishSubjectCreate4;
    }
}
