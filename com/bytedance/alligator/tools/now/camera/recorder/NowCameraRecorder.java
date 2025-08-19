package com.bytedance.alligator.tools.now.camera.recorder;

import X.C1374660lld;
import X.C1764010vtc;
import X.C1764330vu8;
import X.C1764720vul;
import X.C1764750vuo;
import X.C1765100vvN;
import X.C1765930vwi;
import X.C1767280vyt;
import X.C1768530w0u;
import X.C1769590w2c;
import X.C1769630w2g;
import X.C1769640w2h;
import X.C1769660w2j;
import X.C1769690w2m;
import X.C1769700w2n;
import X.C1769750w2s;
import X.C1769770w2u;
import X.C1769790w2w;
import X.C1769960w3D;
import X.C1770070w3O;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1771950w6Q;
import X.C1795780wir;
import X.C777830UWk;
import X.InterfaceC1374590llW;
import X.InterfaceC1764440vuJ;
import X.InterfaceC1766930vyK;
import X.InterfaceC1768580w0z;
import X.InterfaceC1769620w2f;
import X.InterfaceC1770860w4f;
import X.InterfaceC703850RcS;
import X.InterfaceC704500RdV;
import android.os.Build;
import android.view.Surface;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ugc.aweme.closefriends.recorder.beauty.MomentCameraBeautyController;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterController;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VEAudioCapture;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEMulticamMode;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS11S0000001_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class NowCameraRecorder implements InterfaceC1770860w4f {
    public final MutableStateFlow<Map<NowCameraFacing, Float>> LIZ = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());
    public final MutableStateFlow<NowCameraFacing> LIZIZ = StateFlowKt.MutableStateFlow(NowCameraFacing.Rear);
    public final MutableStateFlow<NowCameraFlashMode> LIZJ;
    public final C1768530w0u LIZLLL;
    public C1764720vul LJ;
    public VERecorder LJFF;
    public VECameraCapture LJI;
    public final Lazy LJII;
    public Surface LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int[] LJIIJJI;
    public C1770070w3O LJIIL;
    public final Function4<Integer, Integer, String, VERecorder, Unit> LJIILIIL;
    public final C1769700w2n LJIILJJIL;
    public final C1769750w2s LJIILL;
    public C1374660lld LJIILLIIL;
    public MomentCameraBeautyController LJIIZILJ;
    public final PublishSubject<Unit> LJIJ;
    public final PublishSubject<C1769960w3D> LJIJI;
    public final PublishSubject<NowCameraFacing> LJIJJ;
    public final PublishSubject<Unit> LJIJJLI;
    public final CoroutineScope LJIL;
    public final StateFlow LJJ;
    public final C1769630w2g LJJI;
    public final C1769590w2c LJJIFFI;

    @Override // X.InterfaceC1770860w4f
    public final Observable<NowCameraFacing> LIZ() {
        Observable<NowCameraFacing> observableHide = this.LJIJJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final NowCameraFacing LJIIIZ() {
        return this.LIZIZ.getValue();
    }

    public final NowCameraFlashMode LJIIJ() {
        return this.LIZJ.getValue();
    }

    public final LiteCamVECameraController LJIIL() {
        C1764720vul c1764720vul = this.LJ;
        if (c1764720vul == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul = null;
        }
        return c1764720vul.LIZIZ();
    }

    public final float LJIILJJIL() {
        return LJIIL().a.LIZIZ.getPreviewRenderFps();
    }

    public final int LJIILL() {
        return LJIIL().a.LIZIZ.getPreviewLagCount();
    }

    public final boolean LJIJJ() {
        if (LJIIL().LJIILIIL() == 3) {
            return true;
        }
        return false;
    }

    public final Observable<Unit> LJIJJLI() {
        Observable<Unit> observableHide = this.LJIJJLI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final Observable<Unit> LJIL() {
        Observable<Unit> observableHide = this.LJIJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final void LJJIIZI() {
        LJIILIIL().LJ(AFLambdaS365S0000000_12.get$arr$(4), true);
    }

    public final IMomentCameraBeautyController LIZJ() {
        MomentCameraBeautyController momentCameraBeautyController = this.LJIIZILJ;
        if (momentCameraBeautyController == null) {
            C1764720vul c1764720vul = this.LJ;
            if (c1764720vul == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liteCam");
                c1764720vul = null;
            }
            momentCameraBeautyController = new MomentCameraBeautyController((InterfaceC1374590llW) c1764720vul.LJIIIIZZ.getValue());
            this.LJIIZILJ = momentCameraBeautyController;
        }
        return momentCameraBeautyController;
    }

    public final void LJFF() {
        C1771850w6G.LIZ("NowCameraRecorder", "clearSurface");
        this.LJIIIIZZ = null;
        LJIILIIL().LJIILLIIL();
    }

    public final IMomentFilterController LJIIIIZZ() {
        C1374660lld c1374660lld = this.LJIILLIIL;
        if (c1374660lld == null) {
            C1764720vul c1764720vul = this.LJ;
            if (c1764720vul == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liteCam");
                c1764720vul = null;
            }
            c1374660lld = new C1374660lld(c1764720vul);
            this.LJIILLIIL = c1374660lld;
        }
        return c1374660lld;
    }

    public final InterfaceC1769620w2f LJIILIIL() {
        C1764720vul c1764720vul = this.LJ;
        if (c1764720vul == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul = null;
        }
        return (InterfaceC1769620w2f) c1764720vul.LJFF.getValue();
    }

    public final boolean LJIJ() {
        int iLJIILIIL = LJIIL().LJIILIIL();
        if (iLJIILIIL != 4 && iLJIILIIL != 0) {
            return false;
        }
        return true;
    }

    public final boolean LJIJI() {
        int iLJIILIIL = LJIIL().LJIILIIL();
        if (iLJIILIIL != 3 && iLJIILIIL != 2) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        LiteCamVECameraController liteCamVECameraControllerLJIIL = LJIIL();
        if (liteCamVECameraControllerLJIIL.I) {
            liteCamVECameraControllerLJIIL.I = false;
            ((C1764010vtc) liteCamVECameraControllerLJIIL.h.getValue()).LJIL();
            VEAudioCapture audioCapture = liteCamVECameraControllerLJIIL.a.LIZIZ.getAudioCapture();
            if (audioCapture != null) {
                audioCapture.removeCaptureListener(liteCamVECameraControllerLJIIL.M);
            }
            if (liteCamVECameraControllerLJIIL.f7471t) {
                liteCamVECameraControllerLJIIL.a.LJIILIIL(liteCamVECameraControllerLJIIL.LJIIL());
            }
        }
    }

    public final void LJII() {
        VERecorder vERecorder = null;
        CoroutineScopeKt.cancel$default(this.LJIL, null, 1, null);
        C1771850w6G.LJI("NowCameraRecorder", "destroy");
        C1770070w3O c1770070w3O = this.LJIIL;
        if (c1770070w3O != null && c1770070w3O.LIZJ) {
            VESDK.enableRefactorRecorder(false);
            VESDK.enableAudioCapture(false);
        }
        C1764720vul c1764720vul = this.LJ;
        if (c1764720vul == null) {
            return;
        }
        InterfaceC1768580w0z interfaceC1768580w0z = (InterfaceC1768580w0z) c1764720vul.LJIIIZ.getValue();
        interfaceC1768580w0z.LIZLLL(this.LJIILIIL);
        interfaceC1768580w0z.LJI(this.LJJI);
        LiteCamVECameraController liteCamVECameraControllerLJIIL = LJIIL();
        C1769700w2n listener = this.LJIILJJIL;
        liteCamVECameraControllerLJIIL.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1764330vu8 c1764330vu8 = liteCamVECameraControllerLJIIL.G;
        c1764330vu8.getClass();
        c1764330vu8.LIZLLL.remove(listener);
        liteCamVECameraControllerLJIIL.LJIJ(this.LJJIFFI);
        liteCamVECameraControllerLJIIL.n = null;
        Surface surface = this.LJIIIIZZ;
        if (surface != null) {
            surface.release();
        }
        this.LJIIIIZZ = null;
        LJI(true);
        LJ();
        VERecorder vERecorder2 = this.LJFF;
        if (vERecorder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
        } else {
            vERecorder = vERecorder2;
        }
        vERecorder.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0w2n] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0w2s] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0w2g] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0w2c] */
    public NowCameraRecorder() {
        MutableStateFlow<NowCameraFlashMode> MutableStateFlow = StateFlowKt.MutableStateFlow(NowCameraFlashMode.Off);
        this.LIZJ = MutableStateFlow;
        this.LIZLLL = new C1768530w0u();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(21));
        this.LJIIJJI = new int[]{OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
        this.LJIILIIL = new Function4<Integer, Integer, String, VERecorder, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder$externalInfoCallback$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, String str, VERecorder vERecorder) throws JSONException {
                int iIntValue;
                NowCameraFacing nowCameraFacing;
                Integer intOrNull;
                int iIntValue2 = num.intValue();
                int iIntValue3 = num2.intValue();
                String str2 = str;
                Intrinsics.checkNotNullParameter(vERecorder, "<unused var>");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("externalInfoCallback infoType=");
                sb.append(iIntValue2);
                sb.append(" ext=");
                sb.append(iIntValue3);
                sb.append(" msg=");
                sb.append(str2);
                C1771850w6G.LIZ("NowCameraRecorder", StringBuilderCache.release(sb));
                if (iIntValue2 == 1050) {
                    String str3 = C1771950w6Q.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (C1771950w6Q.LJI > 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", jCurrentTimeMillis - C1771950w6Q.LJI);
                        C1771900w6L.LIZIZ("alligator_performance_effect_first_frame", jSONObject);
                        C1771950w6Q.LJI = 0L;
                    }
                    this.this$0.LJIJJLI.onNext(Unit.INSTANCE);
                } else if (iIntValue2 == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN) {
                    if (str2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    PublishSubject<NowCameraFacing> publishSubject = this.this$0.LJIJJ;
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            nowCameraFacing = NowCameraFacing.Rear;
                        } else {
                            nowCameraFacing = NowCameraFacing.RearWide;
                        }
                    } else {
                        nowCameraFacing = NowCameraFacing.Front;
                    }
                    publishSubject.onNext(nowCameraFacing);
                }
                return Unit.INSTANCE;
            }
        };
        this.LJIILJJIL = new InterfaceC703850RcS() { // from class: X.0w2n
            @Override // X.InterfaceC703850RcS
            public final void LIZJ() {
                C1771850w6G.LJI("NowCameraRecorder", "OnFrameRefreshListener call");
                this.LIZ.LJIJ.onNext(Unit.INSTANCE);
            }
        };
        this.LJIILL = new C1769770w2u() { // from class: X.0w2s
            @Override // X.C1769770w2u, X.InterfaceC1766890vyG
            public final void LJIILL() {
                String str = C1771950w6Q.LIZ;
                C1771950w6Q.LIZLLL(0, true);
            }

            @Override // X.C1769770w2u, X.InterfaceC1766890vyG
            public final void LJIILLIIL(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                String str = C1771950w6Q.LIZ;
                C1771950w6Q.LIZLLL(i, false);
            }
        };
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIJ = publishSubjectCreate;
        PublishSubject<C1769960w3D> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIJI = publishSubjectCreate2;
        PublishSubject<NowCameraFacing> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIJJ = publishSubjectCreate3;
        PublishSubject<Unit> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJIJJLI = publishSubjectCreate4;
        Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create(...)");
        this.LJIL = CoroutineScopeKt.MainScope();
        this.LJJ = FlowKt.asStateFlow(MutableStateFlow);
        this.LJJI = new InterfaceC1764440vuJ() { // from class: X.0w2g
            @Override // X.InterfaceC1764440vuJ
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1764440vuJ
            public final void LIZIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNativeInitCallBack ");
                sb.append(i);
                C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
                if (i >= 0) {
                    C1374660lld c1374660lld = this.LIZ.LJIILLIIL;
                    if (c1374660lld != null) {
                        c1374660lld.onEnvReady();
                    }
                    this.LIZ.LJIJI.onNext(new C1769960w3D(2));
                }
            }
        };
        this.LJJIFFI = new InterfaceC1766930vyK() { // from class: X.0w2c
            @Override // X.InterfaceC1766930vyK
            public final void onChange() {
            }

            @Override // X.InterfaceC1766930vyK
            public final void onZoomSupport(int i, boolean z, boolean z2, float f, List<Integer> list) {
                Integer num;
                NowCameraFacing facing = this.LIZ.LJIIIZ();
                C1768530w0u c1768530w0u = this.LIZ.LIZLLL;
                c1768530w0u.getClass();
                Intrinsics.checkNotNullParameter(facing, "facing");
                LinkedHashMap linkedHashMap = (LinkedHashMap) c1768530w0u.LIZ;
                Object c1769650w2i = linkedHashMap.get(facing);
                if (c1769650w2i == null) {
                    C1769710w2o c1769710w2o = new C1769710w2o();
                    c1769710w2o.LIZ = facing;
                    c1769650w2i = new C1769650w2i(c1769710w2o);
                    linkedHashMap.put(facing, c1769650w2i);
                }
                C1769650w2i c1769650w2i2 = (C1769650w2i) c1769650w2i;
                c1769650w2i2.LIZIZ = i;
                float fIntValue = 0.0f;
                if (c1769650w2i2.LJ <= 0.0f) {
                    c1769650w2i2.LJ = this.LIZ.LJIIJJI(facing);
                }
                C1769710w2o c1769710w2o2 = c1769650w2i2.LIZ;
                if (facing.isBack()) {
                    c1769710w2o2.LIZIZ = C1766870vyE.LIZ(this.LIZ.LJIIL());
                }
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                c1769650w2i2.LIZLLL = list;
                int i2 = (int) f;
                c1769650w2i2.LIZJ = i2;
                if (c1769650w2i2.LIZIZ == 1) {
                    C1769710w2o c1769710w2o3 = c1769650w2i2.LIZ;
                    if (i2 > 0 && (!list.isEmpty()) && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(c1769650w2i2.LIZLLL, c1769650w2i2.LIZJ)) != null) {
                        fIntValue = num.intValue() / ((Number) CollectionsKt___CollectionsKt.first((List) c1769650w2i2.LIZLLL)).floatValue();
                    }
                    c1769710w2o3.LIZJ = fIntValue;
                } else {
                    c1769650w2i2.LIZ.LIZJ = f;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onZoomSupport, cameraType:");
                sb.append(i);
                sb.append(", supportZoom:");
                sb.append(z);
                sb.append(", supportSmooth:");
                sb.append(z2);
                sb.append(", maxZoom:");
                sb.append(f);
                sb.append(", realMax:");
                sb.append(c1769650w2i2.LIZ.LIZJ);
                C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
                C1770070w3O c1770070w3O = this.LIZ.LJIIL;
                if (c1770070w3O == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("initConfig");
                    c1770070w3O = null;
                }
                Function1<C1769710w2o, Unit> function1 = c1770070w3O.LJIIJJI;
                if (function1 != null) {
                    function1.invoke(c1769710w2o2);
                }
            }
        };
    }

    public final int LJJIIJZLJL(String audioPath) {
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        return LJIILIIL().LJIILL(audioPath);
    }

    public final void LJJIJ(Function1<? super Long, Unit> onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        LJIILIIL().LJIJ(onDone);
    }

    public final void LJJIIJ(Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        InterfaceC1769620w2f interfaceC1769620w2fLJIILIIL = LJIILIIL();
        String DEVICE = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
        interfaceC1769620w2fLJIILIIL.LJIIJJI(null, DEVICE, new ALambdaS885S0100000_1(onDone, (Function0<Unit>) 3));
    }

    public final void LJJIJIIJIL(NowCameraFlashMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        LJIIL().LJIJJLI(C1769660w2j.LIZIZ(mode));
        this.LIZJ.setValue(mode);
    }

    public final void LIZIZ(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attachSurface surface=");
        sb.append(surface);
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
        Surface surface2 = this.LJIIIIZZ;
        if (surface2 != null) {
            surface2.release();
        }
        this.LJIIIIZZ = surface;
        VERecorder vERecorder = this.LJFF;
        if (vERecorder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
            vERecorder = null;
        }
        vERecorder.LIZ(this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ);
    }

    public final float LJIILLIIL(NowCameraFacing nowCameraFacing) {
        Float f = this.LIZ.getValue().get(nowCameraFacing);
        float fLJIIJJI = LJIIJJI(nowCameraFacing);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getZoomFactor: ");
        sb.append(f);
        sb.append(" defaultZoom: ");
        sb.append(fLJIIJJI);
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
        if (f != null) {
            return f.floatValue();
        }
        return fLJIIJJI;
    }

    public final void LJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeCamera, async: ");
        sb.append(z);
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
        String str = C1771950w6Q.LIZ;
        C1771950w6Q.LJIIJJI = System.currentTimeMillis();
        C1771900w6L.LIZ.onEventV3("rd_now_close_camera");
        C1770070w3O c1770070w3O = null;
        LJIILIIL().LJ(null, true);
        LiteCamVECameraController liteCamVECameraControllerLJIIL = LJIIL();
        C1770070w3O c1770070w3O2 = this.LJIIL;
        if (c1770070w3O2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initConfig");
        } else {
            c1770070w3O = c1770070w3O2;
        }
        liteCamVECameraControllerLJIIL.LJIILLIIL(new TokenCert(c1770070w3O.LJIIIZ), z);
        LiteCamVECameraController liteCamVECameraControllerLJIIL2 = LJIIL();
        VEMulticamMode mode = VEMulticamMode.NONE;
        liteCamVECameraControllerLJIIL2.getClass();
        Intrinsics.checkNotNullParameter(mode, "mode");
        liteCamVECameraControllerLJIIL2.a.LJIIJJI(mode);
        this.LJIJI.onNext(new C1769960w3D(1));
        C1795780wir.LIZ().LIZIZ().LIZ("NowCameraRecorder");
        C1795780wir.LIZ().LIZIZ().LIZIZ("NowCameraRecorder");
    }

    public final float LJIIJJI(NowCameraFacing nowCameraFacing) {
        int i = C1769640w2h.LIZ[nowCameraFacing.ordinal()];
        C1770070w3O c1770070w3O = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C1770070w3O c1770070w3O2 = this.LJIIL;
                    if (c1770070w3O2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("initConfig");
                    } else {
                        c1770070w3O = c1770070w3O2;
                    }
                    return c1770070w3O.LJFF.LIZJ;
                }
                throw new NoWhenBranchMatchedException();
            }
            C1770070w3O c1770070w3O3 = this.LJIIL;
            if (c1770070w3O3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initConfig");
            } else {
                c1770070w3O = c1770070w3O3;
            }
            return c1770070w3O.LJFF.LIZIZ;
        }
        C1770070w3O c1770070w3O4 = this.LJIIL;
        if (c1770070w3O4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initConfig");
        } else {
            c1770070w3O = c1770070w3O4;
        }
        return c1770070w3O.LJFF.LIZ;
    }

    public final void LJJ(NowCameraFacing nowCameraFacing) {
        StringBuilder sb = new StringBuilder("onCameraOpened, ");
        if (nowCameraFacing.isBack() && LJIIJ() != NowCameraFlashMode.Undefine) {
            LJIIL().LJIJJLI(C1769660w2j.LIZIZ(LJIIJ()));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchFlashMode: ");
            sb2.append(LJIIJ());
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1771850w6G.LJI("NowCameraRecorder", string);
    }

    public final void LJIIZILJ(C1770070w3O config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIL = config;
        C1769790w2w c1769790w2w = config.LIZLLL;
        this.LIZIZ.setValue(config.LJ);
        this.LIZ.setValue(MapsKt__MapsKt.mapOf(TuplesKt.to(NowCameraFacing.Front, Float.valueOf(config.LJFF.LIZ)), TuplesKt.to(NowCameraFacing.Rear, Float.valueOf(config.LJFF.LIZIZ)), TuplesKt.to(NowCameraFacing.RearWide, Float.valueOf(config.LJFF.LIZJ))));
        C1795780wir.LIZ().LJFF().LIZ();
        if (config.LIZJ) {
            VESDK.enableRefactorRecorder(true);
            VESDK.enableAudioCapture(true);
        }
        VECameraSettings.CAMERA_MODE_TYPE camera_mode_type = VECameraSettings.CAMERA_MODE_TYPE.IMAGE_MODE;
        C1769690w2m c1769690w2m = c1769790w2w.LIZ;
        int[] iArr = {c1769690w2m.LIZ, c1769690w2m.LIZIZ};
        this.LJIIJJI = new int[]{c1769690w2m.LIZJ, c1769690w2m.LIZLLL};
        VECameraSettings.PREVIEW_SIZE_STRATEGY preview_size_strategy = VECameraSettings.PREVIEW_SIZE_STRATEGY.MATCH_BY_PIXELS;
        C1771850w6G.LIZJ("NowCameraRecorder", "init before create LiteCamRecorderContext");
        NowCameraRecorder$init$recorderContext$1 nowCameraRecorder$init$recorderContext$1 = new NowCameraRecorder$init$recorderContext$1(this, iArr, camera_mode_type, preview_size_strategy);
        C1764750vuo c1764750vuo = new C1764750vuo(new C1765100vvN());
        C1770070w3O c1770070w3O = this.LJIIL;
        if (c1770070w3O == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initConfig");
            c1770070w3O = null;
        }
        this.LJFF = new VERecorder(c1764750vuo, c1770070w3O.LIZ);
        this.LJI = new VECameraCapture();
        C1764720vul c1764720vul = new C1764720vul(config.LIZIZ, nowCameraRecorder$init$recorderContext$1, new ALambdaS919S0100000_35(this, 45));
        this.LJ = c1764720vul;
        InterfaceC1768580w0z interfaceC1768580w0z = (InterfaceC1768580w0z) c1764720vul.LJIIIZ.getValue();
        interfaceC1768580w0z.LJFF(this.LJIILIIL);
        interfaceC1768580w0z.LIZ(this.LJJI);
        C1771850w6G.LJI("NowCameraRecorder", "startLiteCam");
        C1764720vul c1764720vul2 = this.LJ;
        if (c1764720vul2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul2 = null;
        }
        LiteCamVECameraController liteCamVECameraControllerLIZIZ = c1764720vul2.LIZIZ();
        C1769700w2n listener = this.LJIILJJIL;
        liteCamVECameraControllerLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1764330vu8 c1764330vu8 = liteCamVECameraControllerLIZIZ.G;
        c1764330vu8.getClass();
        c1764330vu8.LIZLLL.add(listener);
        c1764720vul2.LIZIZ().LJ(this.LJJIFFI);
        c1764720vul2.LIZIZ().n = this.LJIILL;
        LiteCamVECameraController liteCamVECameraControllerLIZIZ2 = c1764720vul2.LIZIZ();
        AFLambdaS333S0000000_35 callback = AFLambdaS333S0000000_35.get$arr$(22);
        liteCamVECameraControllerLIZIZ2.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        liteCamVECameraControllerLIZIZ2.f7470m = callback;
        c1764720vul2.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("output width ");
        sb.append(nowCameraRecorder$init$recorderContext$1.LIZLLL.getFirst().intValue());
        sb.append("， height : ");
        sb.append(nowCameraRecorder$init$recorderContext$1.LIZLLL.getSecond().intValue());
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
        C1764720vul c1764720vul3 = this.LJ;
        if (c1764720vul3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul3 = null;
        }
        this.LJIILLIIL = new C1374660lld(c1764720vul3);
        LJIILIIL().LJIILJJIL(new C1764750vuo(new C1765100vvN()));
        VERecorder vERecorder = this.LJFF;
        if (vERecorder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
            vERecorder = null;
        }
        vERecorder.LIZJ(SettingsManager.getInstance().getBooleanValue("now_camera_enable_effect_test", true));
        VERecorder vERecorder2 = this.LJFF;
        if (vERecorder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
            vERecorder2 = null;
        }
        vERecorder2.startPreviewAsync(null, null);
        String str = C1771950w6Q.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1771950w6Q.LJIIJ = jCurrentTimeMillis;
        C1771950w6Q.LJ = jCurrentTimeMillis;
        C1771900w6L.LIZ.onEventV3("rd_now_open_camera");
    }

    public final void LJJIJIL(C777830UWk shootConfig, Function1<? super C1765930vwi, Unit> function1) {
        Intrinsics.checkNotNullParameter(shootConfig, "shootConfig");
        BuildersKt__Builders_commonKt.launch$default(this.LJIL, Dispatchers.getMain().getImmediate(), null, new NowCameraRecorder$takePhoto$1(this, new NowCameraRecorder$takePhoto$takePhotoActual$1(shootConfig, this, null), function1, null), 2, null);
    }

    public final void LIZLLL(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSurfaceSize width=");
        sb.append(i);
        sb.append(" height=");
        sb.append(i2);
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        Surface surface = this.LJIIIIZZ;
        if (surface != null) {
            VERecorder vERecorder = this.LJFF;
            if (vERecorder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
                vERecorder = null;
            }
            vERecorder.LIZ(surface, i, i2);
            return;
        }
        C1771850w6G.LJIIJ("NowCameraRecorder", "changeSurfaceSize primarySurface is null");
    }

    public final void LJJIII(C777830UWk shootConfig, Function1<? super C1765930vwi, Unit> function1) {
        Intrinsics.checkNotNullParameter(shootConfig, "shootConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shotScreen config=");
        sb.append(shootConfig);
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this.LJIL, Dispatchers.getMain().getImmediate(), null, new NowCameraRecorder$shotScreen$1(this, shootConfig, function1, null), 2, null);
    }

    public final void LJJIJL(NowCameraFacing nowCameraFacing, float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("now recorder update zoom, facing: ");
        sb.append(nowCameraFacing.name());
        sb.append(", and factor is ");
        sb.append(f);
        C1771850w6G.LJI("zoom", StringBuilderCache.release(sb));
        Map<NowCameraFacing, Float> mutableMap = MapsKt__MapsKt.toMutableMap(this.LIZ.getValue());
        mutableMap.put(nowCameraFacing, Float.valueOf(f));
        this.LIZ.setValue(mutableMap);
    }

    public final void LJJIFFI(Function1 audioRecordListener, Function0 onDone) {
        Intrinsics.checkNotNullParameter(audioRecordListener, "audioRecordListener");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        LiteCamVECameraController liteCamVECameraControllerLJIIL = LJIIL();
        ALambdaS508S0200000_35 aLambdaS508S0200000_35 = new ALambdaS508S0200000_35(this, (NowCameraRecorder) onDone, (Function0<Unit>) 5);
        liteCamVECameraControllerLJIIL.getClass();
        liteCamVECameraControllerLJIIL.r.lock();
        if (liteCamVECameraControllerLJIIL.o) {
            liteCamVECameraControllerLJIIL.LJIILLIIL(null, true);
        }
        liteCamVECameraControllerLJIIL.r.unlock();
        if (!liteCamVECameraControllerLJIIL.f7469J) {
            liteCamVECameraControllerLJIIL.f7469J = true;
            liteCamVECameraControllerLJIIL.K = 20.0f;
            liteCamVECameraControllerLJIIL.L = audioRecordListener;
            ((C1764010vtc) liteCamVECameraControllerLJIIL.h.getValue()).LJIILIIL(liteCamVECameraControllerLJIIL.v);
        }
        VEAudioCapture audioCapture = liteCamVECameraControllerLJIIL.a.LIZIZ.getAudioCapture();
        if (audioCapture != null) {
            audioCapture.addCaptureListener(liteCamVECameraControllerLJIIL.M);
        }
        if (liteCamVECameraControllerLJIIL.s) {
            liteCamVECameraControllerLJIIL.a.LJIILIIL((C1764010vtc) liteCamVECameraControllerLJIIL.h.getValue());
            liteCamVECameraControllerLJIIL.H = true;
        }
        liteCamVECameraControllerLJIIL.I = true;
        aLambdaS508S0200000_35.invoke(Boolean.valueOf(liteCamVECameraControllerLJIIL.s));
        LJIILIIL().LJIILLIIL();
    }

    public final void LJJII(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCameraSize width=");
        sb.append(i);
        sb.append(" height=");
        sb.append(i2);
        sb.append(" fill=");
        sb.append(false);
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
        this.LJIIJJI = new int[]{i, i2};
        VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
        builder.setRenderSize(new VESize(i, i2));
        builder.setFitMode(VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_INSIDE);
        VEDisplaySettings vEDisplaySettingsBuild = builder.build();
        InterfaceC1769620w2f interfaceC1769620w2fLJIILIIL = LJIILIIL();
        Intrinsics.checkNotNull(vEDisplaySettingsBuild);
        interfaceC1769620w2fLJIILIIL.LJIIL(vEDisplaySettingsBuild);
        LJIILIIL().LIZ(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x01c3, code lost:
    
        if (r2 < 1.0f) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01c5, code lost:
    
        r4 = r7.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01c7, code lost:
    
        if (r4 > 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01c9, code lost:
    
        r4 = r7.LIZLLL.size() - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(final float r13, final kotlin.jvm.functions.Function1<? super com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing, kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder.LJJIIZ(float, kotlin.jvm.functions.Function1):void");
    }

    public final void LJJIJIIJI(final NowCameraFacing cameraFacing, Float f, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(cameraFacing, "cameraFacing");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchCamera ");
        sb.append(cameraFacing.name());
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
        if (f != null) {
            LJJIJL(cameraFacing, f.floatValue());
        }
        LJIIL().LJIL(new ALambdaS508S0200000_35(this, cameraFacing, 7));
        LiteCamVECameraController liteCamVECameraControllerLJIIL = LJIIL();
        VECameraSettings.CAMERA_FACING_ID camera_facing_idLIZ = C1769660w2j.LIZ(cameraFacing);
        InterfaceC704500RdV interfaceC704500RdV = new InterfaceC704500RdV() { // from class: X.0w2e
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("switchCamera openSuccess facing=");
                sb2.append(cameraFacing);
                sb2.append(", cameraType=");
                sb2.append(i);
                C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb2));
                this.LIZIZ.setValue(cameraFacing);
                this.LJJ(cameraFacing);
                if (cameraFacing == NowCameraFacing.RearWide) {
                    this.LJJIJL(NowCameraFacing.Rear, 1.0f);
                }
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("switchCamera openFailed facing=");
                sb2.append(cameraFacing);
                sb2.append(", cameraType=");
                sb2.append(cameraFacing);
                sb2.append(", errorCode=");
                sb2.append(i2);
                sb2.append(", info=");
                sb2.append(str);
                C1771850w6G.LIZJ("NowCameraRecorder", StringBuilderCache.release(sb2));
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }
        };
        C1770070w3O c1770070w3O = this.LJIIL;
        if (c1770070w3O == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initConfig");
            c1770070w3O = null;
        }
        liteCamVECameraControllerLJIIL.LJIIJ(camera_facing_idLIZ, interfaceC704500RdV, new TokenCert(c1770070w3O.LJIIJ));
    }

    public final void LJJI(final NowCameraFacing facing, boolean z, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(facing, "facing");
        String str = C1771950w6Q.LIZ;
        C1771950w6Q.LJIIJJI = 0L;
        if (z && LJIJI()) {
            C1771950w6Q.LIZLLL(-1, true);
            return;
        }
        final NowCameraFacing nowCameraFacingLJIIIZ = LJIIIZ();
        this.LIZIZ.setValue(facing);
        float fLJIILLIIL = LJIILLIIL(facing);
        LJIIL().LJIL(new ALambdaS11S0000001_35(fLJIILLIIL, 0));
        LJIIL().y = true;
        LJIIL().LJIJI(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCameraAntiShake=");
        sb.append(false);
        sb.append(" zoom=");
        sb.append(fLJIILLIIL);
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("previewCamera facing=");
        sb2.append(facing);
        sb2.append(' ');
        C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb2));
        InterfaceC1769620w2f interfaceC1769620w2fLJIILIIL = LJIILIIL();
        Surface surface = this.LJIIIIZZ;
        String DEVICE = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
        C1770070w3O c1770070w3O = null;
        interfaceC1769620w2fLJIILIIL.LJIIJJI(surface, DEVICE, null);
        C1795780wir.LIZ().LIZIZ().LJI("NowCameraRecorder");
        LiteCamVECameraController liteCamVECameraControllerLJIIL = LJIIL();
        VECameraSettings.CAMERA_FACING_ID facingId = C1769660w2j.LIZ(facing);
        InterfaceC704500RdV interfaceC704500RdV = new InterfaceC704500RdV() { // from class: X.0w2d
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("openCamera success cameraType=");
                sb3.append(i);
                sb3.append(" facing=");
                sb3.append(facing);
                C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb3));
                LiteCamVECameraController liteCamVECameraControllerLJIIL2 = this.LJIIL();
                VEMulticamMode mode = VEMulticamMode.NONE;
                liteCamVECameraControllerLJIIL2.getClass();
                Intrinsics.checkNotNullParameter(mode, "mode");
                liteCamVECameraControllerLJIIL2.w = mode;
                liteCamVECameraControllerLJIIL2.a.LIZIZ.setMultiCamModeAsync(mode);
                VERecorder vERecorder = this.LJFF;
                if (vERecorder == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
                    vERecorder = null;
                }
                vERecorder.LIZIZ.LIZ.enableEffectWithCameraFacing(false, -1);
                this.LJJ(facing);
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
                this.LJIJI.onNext(new C1769960w3D(0));
                C1795780wir.LIZ().LIZIZ().LJFF("NowCameraRecorder");
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str2) {
                this.getClass();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("openCamera failed ");
                sb3.append(i);
                sb3.append(" info=");
                sb3.append(str2);
                C1771850w6G.LIZJ("NowCameraRecorder", StringBuilderCache.release(sb3));
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
                this.LIZIZ.setValue(nowCameraFacingLJIIIZ);
                InterfaceC1769720w2p interfaceC1769720w2pLIZIZ = C1795780wir.LIZ().LIZIZ();
                if (str2 == null) {
                    str2 = "";
                }
                interfaceC1769720w2pLIZIZ.LIZJ("NowCameraRecorder", str2);
            }
        };
        C1770070w3O c1770070w3O2 = this.LJIIL;
        if (c1770070w3O2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initConfig");
        } else {
            c1770070w3O = c1770070w3O2;
        }
        TokenCert tokenCert = new TokenCert(c1770070w3O.LJIIIIZZ);
        liteCamVECameraControllerLJIIL.getClass();
        Intrinsics.checkNotNullParameter(facingId, "facingId");
        liteCamVECameraControllerLJIIL.LJIIZILJ(facingId, interfaceC704500RdV, tokenCert);
    }

    @Override // X.InterfaceC1770860w4f
    public final void focusAtPoint(int i, int i2, float f, int i3, int i4) {
        VECameraSettings.CAMERA_FACING_ID camera_facing_id;
        NowCameraFacing nowCameraFacingLJIIIZ = LJIIIZ();
        Intrinsics.checkNotNullParameter(nowCameraFacingLJIIIZ, "<this>");
        if (nowCameraFacingLJIIIZ.isBack()) {
            camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
        } else {
            camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_FRONT;
        }
        VECameraCapture vECameraCapture = this.LJI;
        if (vECameraCapture == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraCapture");
            vECameraCapture = null;
        }
        int iOrdinal = camera_facing_id.ordinal();
        C1767280vyt c1767280vyt = vECameraCapture.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.changeCurrentControlCam(c1767280vyt, iOrdinal);
        LJIIL().LJII(i, f, new float[]{i3, i4}, i2);
    }
}
