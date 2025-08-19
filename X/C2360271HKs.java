package X;

import Y.ACallableS437S0100000_51;
import Y.AContinuationS695S0100000_51;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.live.game.LiveBgMirrorActivity;
import com.ss.android.ugc.aweme.live.game.LiveBroadcastGameQRCodeActivity;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService;
import com.ss.android.ugc.aweme.qrcode.presenter.ScanSuccessObj;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.camera.AVCameraParams;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigma;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVScanSettings;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* renamed from: X.1HKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360271HKs extends Fragment implements IScanView, SceneInterface {
    public boolean d;
    public IQRCodeScanner e;
    public InterfaceC2360561HLv f;
    public C2360341HKz g;
    public QrCodeScanService h;
    public ViewGroup j;
    public boolean k;
    public View l;
    public long n;
    public Map<Integer, View> c = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final C819260VyD f4975m = new IQRCodeScanner.OnEnigmaScanListener() { // from class: X.0VyD
        @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner.OnEnigmaScanListener
        public final void onFail(final int i) {
            FragmentActivity activity = this.LIZ.getActivity();
            if (activity != null && (activity instanceof LiveBroadcastGameQRCodeActivity)) {
                final LiveBroadcastGameQRCodeActivity liveBroadcastGameQRCodeActivity = (LiveBroadcastGameQRCodeActivity) activity;
                TimonTransmit.android_app_Activity_runOnUiThread(liveBroadcastGameQRCodeActivity, new Runnable() { // from class: X.0VyC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bundle bundleFn;
                        Bundle bundle = new Bundle();
                        bundle.putString("cmd", "onScanFail");
                        bundle.putInt("onScanErrorCode", i);
                        InterfaceC819210Vy8 interfaceC819210Vy8 = liveBroadcastGameQRCodeActivity.d;
                        if (interfaceC819210Vy8 != null && (bundleFn = interfaceC819210Vy8.Fn(bundle)) != null) {
                            if (Intrinsics.areEqual(bundleFn.getString("cmd"), "continueScan")) {
                                ((C2360271HKs) liveBroadcastGameQRCodeActivity.g.getValue()).YU();
                                return;
                            } else {
                                liveBroadcastGameQRCodeActivity.finish();
                                return;
                            }
                        }
                        liveBroadcastGameQRCodeActivity.finish();
                    }
                });
            }
        }

        @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner.OnEnigmaScanListener
        public final void onSuccess(AVEnigmaResult aVEnigmaResult) {
            final String text;
            AVEnigma[] result;
            AVEnigma aVEnigma;
            if (aVEnigmaResult != null && (result = aVEnigmaResult.getResult()) != null && (aVEnigma = result[0]) != null) {
                text = aVEnigma.getText();
            } else {
                text = null;
            }
            FragmentActivity activity = this.LIZ.getActivity();
            if (activity != null) {
                if (activity instanceof LiveBgMirrorActivity) {
                    final LiveBgMirrorActivity liveBgMirrorActivity = (LiveBgMirrorActivity) activity;
                    if (text != null) {
                        TimonTransmit.android_app_Activity_runOnUiThread(liveBgMirrorActivity, new Runnable() { // from class: X.0VyA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Bundle bundleFn;
                                Bundle bundle = new Bundle();
                                bundle.putString("cmd", "onScanResult");
                                bundle.putString("data", text);
                                InterfaceC819210Vy8 interfaceC819210Vy8 = liveBgMirrorActivity.d;
                                if (interfaceC819210Vy8 != null && (bundleFn = interfaceC819210Vy8.Fn(bundle)) != null) {
                                    LiveBgMirrorActivity liveBgMirrorActivity2 = liveBgMirrorActivity;
                                    if (Intrinsics.areEqual(bundleFn.getString("cmd"), "onScanError")) {
                                        ((C2360271HKs) liveBgMirrorActivity2.e.getValue()).YU();
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                if (!(activity instanceof LiveBroadcastGameQRCodeActivity)) {
                    return;
                }
                final LiveBroadcastGameQRCodeActivity liveBroadcastGameQRCodeActivity = (LiveBroadcastGameQRCodeActivity) activity;
                if (text == null) {
                    return;
                }
                if (System.currentTimeMillis() - liveBroadcastGameQRCodeActivity.e < 500 && Intrinsics.areEqual(text, liveBroadcastGameQRCodeActivity.f)) {
                    return;
                }
                TimonTransmit.android_app_Activity_runOnUiThread(liveBroadcastGameQRCodeActivity, new Runnable() { // from class: X.0VyB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bundle bundleFn;
                        liveBroadcastGameQRCodeActivity.e = System.currentTimeMillis();
                        liveBroadcastGameQRCodeActivity.f = text;
                        Bundle bundle = new Bundle();
                        bundle.putString("cmd", "onScanSuccess");
                        bundle.putString("onScanResult", text);
                        InterfaceC819210Vy8 interfaceC819210Vy8 = liveBroadcastGameQRCodeActivity.d;
                        if (interfaceC819210Vy8 != null && (bundleFn = interfaceC819210Vy8.Fn(bundle)) != null) {
                            if (Intrinsics.areEqual(bundleFn.getString("cmd"), "continueScan")) {
                                ((C2360271HKs) liveBroadcastGameQRCodeActivity.g.getValue()).YU();
                                return;
                            } else {
                                liveBroadcastGameQRCodeActivity.finish();
                                return;
                            }
                        }
                        liveBroadcastGameQRCodeActivity.finish();
                    }
                });
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void LLLJL() {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void Ni(int i) {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void TK() {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void finish() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/game/LiveQRCodeFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveQRCodeFragment";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void mq(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void showLoadingDialog() {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void vq() {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void YU() {
        ThreadUtils.LIZJ(4000L, new Runnable() { // from class: X.1HL0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IQRCodeScanner iQRCodeScanner;
                this.a.getClass();
                C2360271HKs c2360271HKs = this.a;
                InterfaceC2360561HLv interfaceC2360561HLv = c2360271HKs.f;
                if (interfaceC2360561HLv != null && (iQRCodeScanner = c2360271HKs.e) != null) {
                    iQRCodeScanner.enableCameraScan(true, interfaceC2360561HLv.LIZIZ());
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.k = false;
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void stopCamera() {
        Task.callInBackground(new ACallableS437S0100000_51(this, 4));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC2360561HLv interfaceC2360561HLv = this.f;
        if (interfaceC2360561HLv != null) {
            Intrinsics.checkNotNull(interfaceC2360561HLv);
            interfaceC2360561HLv.onDestroy();
        }
        this.f = null;
        Task.callInBackground(new ACallableS437S0100000_51(this, 3));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.n = System.currentTimeMillis();
        ((SurfaceView) _$_findCachedViewById(R.id.zj9)).setVisibility(4);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        QrCodeScanService qrCodeScanService = this.h;
        if (qrCodeScanService != null) {
            qrCodeScanService.LIZIZ();
        }
        super.onResume();
        ((SurfaceView) _$_findCachedViewById(R.id.zj9)).setVisibility(0);
        IQRCodeScanner iQRCodeScanner = this.e;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.removeCloseCameraVerification((SurfaceView) _$_findCachedViewById(R.id.zj9));
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void startScan() {
        final Context context = getContext();
        if (context == null) {
            return;
        }
        if (this.e == null) {
            uV(null);
        }
        final AVCameraParams aVCameraParams = new AVCameraParams(AppContextManager.INSTANCE.getApplicationContext(), 1);
        final AVScanSettings aVScanSettings = new AVScanSettings();
        aVScanSettings.width = OpenOptimizeTakePhotoMaxH.OPTION_H;
        aVScanSettings.height = OpenOptimizeTakePhotoMaxW.OPTION_W;
        float screenWidth = ScreenUtils.getScreenWidth(context);
        float screenHeight = ScreenUtils.getScreenHeight(context);
        aVScanSettings.detectRectLeft = _$_findCachedViewById(R.id.i5__res_0x7f0a3e96).getX() / screenWidth;
        aVScanSettings.detectRectTop = _$_findCachedViewById(R.id.i5__res_0x7f0a3e96).getY() / screenHeight;
        aVScanSettings.detectRectWidth = _$_findCachedViewById(R.id.i5__res_0x7f0a3e96).getWidth() / screenWidth;
        aVScanSettings.detectRectHeight = _$_findCachedViewById(R.id.i5__res_0x7f0a3e96).getHeight() / screenHeight;
        InterfaceC2360561HLv interfaceC2360561HLv = this.f;
        Intrinsics.checkNotNull(interfaceC2360561HLv);
        aVScanSettings.detectRequirement = interfaceC2360561HLv.LIZIZ();
        aVScanSettings.buildChainFlag = 1;
        aVScanSettings.enableDetectRect = true;
        Callable callable = new Callable() { // from class: X.1HKw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                IQRCodeScanner iQRCodeScanner;
                C2360271HKs c2360271HKs = this.a;
                Context context2 = context;
                AVCameraParams aVCameraParams2 = aVCameraParams;
                AVScanSettings aVScanSettings2 = aVScanSettings;
                synchronized (c2360271HKs) {
                    if (c2360271HKs.d && (iQRCodeScanner = c2360271HKs.e) != null) {
                        SurfaceHolder holder = ((SurfaceView) c2360271HKs._$_findCachedViewById(R.id.zj9)).getHolder();
                        Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
                        iQRCodeScanner.startScan(context2, aVCameraParams2, holder, aVScanSettings2);
                    }
                }
                return null;
            }
        };
        ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
        Task.call(callable, executorService).continueWith(new AContinuationS695S0100000_51(this, 6), executorService).continueWith((Continuation) new Continuation() { // from class: X.02fg
            @Override // bolts.Continuation
            public final Object then(Task<Object> task) {
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void O4(ScanFrom scanFrom) {
        IScanView.DefaultImpls.setFinishScanFrom(this, scanFrom);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1HKz] */
    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.h = QrCodeScanImpl.LJIIL();
        uV(null);
        ?? r0 = new InterfaceC2360561HLv(this) { // from class: X.1HKz
            public IScanView LIZ;
            public IQrCodeService LIZIZ;

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void LIZ(ScanSuccessObj obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final long LIZIZ() {
                return 65536L;
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void LIZJ(int i, int i2, String result, String str, boolean z) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void LJ(int i, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void onActivityResult(int i, int i2, Intent intent) {
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void onDestroy() {
                this.LIZ = null;
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void onResume() {
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void dismissLoading() {
                IScanPresenter.DefaultImpls.dismissLoading(this);
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void showLoading() {
                IScanPresenter.DefaultImpls.showLoading(this);
            }

            @Override // X.InterfaceC2360561HLv
            public final boolean isViewValid() {
                if (this.LIZ != null) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void onCreate() {
                this.LIZIZ = QrCodeImpl.LJIIJJI();
            }

            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void start() {
                IScanView iScanView = this.LIZ;
                if (iScanView != null) {
                    iScanView.mq(false);
                }
            }

            {
                this.LIZ = this;
            }
        };
        this.g = r0;
        r0.onCreate();
        C2360341HKz c2360341HKz = this.g;
        this.f = c2360341HKz;
        if (c2360341HKz != null) {
            c2360341HKz.start();
        }
    }

    public final void uV(final C1GPG c1gpg) {
        final Context context = getContext();
        if (context == null) {
            return;
        }
        if (c1gpg == null) {
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService != null) {
                iExternalService.asyncServiceWithOutPanel("ScanQRCodeActivityV2#null", new SimpleServiceLoadCallback() { // from class: X.1HKu
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        IAbilityService iAbilityServiceAbilityService;
                        IAVCameraService iAVCameraServiceCameraService;
                        Intrinsics.checkNotNullParameter(service, "service");
                        IExternalService iExternalService2 = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
                        if (iExternalService2 != null && (iAbilityServiceAbilityService = iExternalService2.abilityService()) != null && (iAVCameraServiceCameraService = iAbilityServiceAbilityService.cameraService()) != null) {
                            Context context2 = context;
                            SurfaceHolder holder = ((SurfaceView) this._$_findCachedViewById(R.id.zj9)).getHolder();
                            TokenCert.Companion companion = TokenCert.Companion;
                            TokenCert tokenCertWith = companion.with("bpea-live_scan_qr_code_screen_cast_open_camera_self");
                            TokenCert tokenCertWith2 = companion.with("bpea-live_scan_qr_code_screen_cast_close_camera_self");
                            final C2360271HKs c2360271HKs = this;
                            final C1HL5 c1hl5 = c1gpg;
                            iAVCameraServiceCameraService.getScanner(true, context2, holder, tokenCertWith, tokenCertWith2, new IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner>() { // from class: X.1HKx
                                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService.IAVCameraReadyCallback
                                public final void finish(IQRCodeScanner iQRCodeScanner) {
                                    IQRCodeScanner iQRCodeScanner2 = iQRCodeScanner;
                                    if (iQRCodeScanner2 != null) {
                                        C2360271HKs c2360271HKs2 = c2360271HKs;
                                        c2360271HKs2.e = iQRCodeScanner2;
                                        if (c2360271HKs2.f == c2360271HKs2.g) {
                                            iQRCodeScanner2.setScanListener(c2360271HKs2.f4975m);
                                        }
                                    }
                                    C1HL5 c1hl52 = c1hl5;
                                    if (c1hl52 != null) {
                                        c1hl52.onReady();
                                    }
                                }
                            });
                        }
                    }
                });
                return;
            }
            return;
        }
        IExternalService iExternalService2 = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService2 == null) {
            return;
        }
        iExternalService2.asyncService(context, "ScanQRCodeActivityV2", new SimpleServiceLoadCallback() { // from class: X.1HKv
            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                super.onFailed();
                this.getClass();
            }

            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                super.onOK();
                this.getClass();
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                IAbilityService iAbilityServiceAbilityService;
                IAVCameraService iAVCameraServiceCameraService;
                Intrinsics.checkNotNullParameter(service, "service");
                IExternalService iExternalService3 = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService3 != null && (iAbilityServiceAbilityService = iExternalService3.abilityService()) != null && (iAVCameraServiceCameraService = iAbilityServiceAbilityService.cameraService()) != null) {
                    Context context2 = context;
                    SurfaceHolder holder = ((SurfaceView) this._$_findCachedViewById(R.id.zj9)).getHolder();
                    TokenCert.Companion companion = TokenCert.Companion;
                    TokenCert tokenCertWith = companion.with("bpea-live_scan_qr_code_screen_cast_open_camera");
                    TokenCert tokenCertWith2 = companion.with("bpea-live_scan_qr_code_screen_cast_close_camera");
                    final C2360271HKs c2360271HKs = this;
                    final C1HL5 c1hl5 = c1gpg;
                    iAVCameraServiceCameraService.getScanner(true, context2, holder, tokenCertWith, tokenCertWith2, new IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner>() { // from class: X.1HKy
                        @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService.IAVCameraReadyCallback
                        public final void finish(IQRCodeScanner iQRCodeScanner) {
                            IQRCodeScanner iQRCodeScanner2 = iQRCodeScanner;
                            if (iQRCodeScanner2 != null) {
                                C2360271HKs c2360271HKs2 = c2360271HKs;
                                c2360271HKs2.e = iQRCodeScanner2;
                                if (c2360271HKs2.f == c2360271HKs2.g) {
                                    iQRCodeScanner2.setScanListener(c2360271HKs2.f4975m);
                                }
                            }
                            C1HL5 c1hl52 = c1hl5;
                            if (c1hl52 != null) {
                                c1hl52.onReady();
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SurfaceHolder holder = ((SurfaceView) _$_findCachedViewById(R.id.zj9)).getHolder();
        SurfaceHolderCallbackC2360281HKt surfaceHolderCallbackC2360281HKt = new SurfaceHolderCallbackC2360281HKt(this);
        CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC2360281HKt);
        holder.addCallback(surfaceHolderCallbackC2360281HKt);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2213, viewGroup, false);
        this.j = viewGroup2;
        return viewGroup2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
    }
}
