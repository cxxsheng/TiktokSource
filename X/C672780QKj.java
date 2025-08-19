package X;

import Y.ARunnableS351S0100000_15;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.preview.ILiveCamera;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import io.reactivex.disposables.Disposable;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0QKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C672780QKj extends C04YA implements InterfaceC639540Ow1, ILiveCamera, InterfaceC639670OwE, InterfaceC1445130nbI {
    public static int x = 720;
    public static int y = 1280;
    public SurfaceView c;
    public HSImageView d;
    public View e;
    public AbstractC659440Pn1 f;
    public InterfaceC639450Ovs g;
    public View h;
    public InterfaceC672830QKo j;
    public InterfaceC2399651Iq0 k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2023m;
    public Disposable n;
    public C0QCN o;
    public InterfaceC1447900nfl p;
    public InterfaceC1447700nfR q;
    public InterfaceC672850QKq r;
    public PreviewWidgetContext s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2024t;
    public boolean u;
    public volatile boolean v;
    public int l = 1;
    public final ArrayList<Runnable> w = new ArrayList<>(2);

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void G2(LiveMode liveMode, LiveMode liveMode2) {
    }

    @Override // X.InterfaceC1445130nbI
    public final void LJJJLIIL(boolean z) {
    }

    @Override // X.InterfaceC639670OwE
    public final boolean LJJJLL() {
        return true;
    }

    @Override // X.InterfaceC1445130nbI
    public final int LJJLIIIJJI(String str, String str2) {
        return 0;
    }

    @Override // X.InterfaceC639670OwE
    public final List<Point> LLD() {
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final void LLZILL(int i, int i2) {
    }

    @Override // X.InterfaceC1445130nbI
    public final void MI(Map<String, String> map) {
    }

    @Override // X.InterfaceC1445130nbI
    public final void Q1() {
    }

    @Override // X.InterfaceC1445130nbI
    public final void T() {
    }

    @Override // X.InterfaceC1445130nbI
    public final boolean Te() {
        return true;
    }

    @Override // X.InterfaceC1445130nbI
    public final void Xl(boolean z) {
    }

    @Override // X.InterfaceC1445130nbI
    public final void a8() {
    }

    @Override // X.InterfaceC1445130nbI
    public final void dt(Sticker sticker, String str) {
    }

    @Override // X.InterfaceC639670OwE
    public final void ge(boolean z) {
    }

    @Override // X.InterfaceC639670OwE
    public final C637690Ot2 getCameraECInfo() {
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final float getPreviewFps() {
        return 0.0f;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/preview/StartLivePreviewFragmentForSaaS";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StartLivePreviewFragmentForSaaS";
    }

    @Override // X.InterfaceC639670OwE
    public final void nI(float f, float f2, float f3, float f4) {
    }

    @Override // X.InterfaceC1445130nbI
    public final void onViewCreated() {
    }

    @Override // X.InterfaceC1445130nbI
    public final void qF(Sticker sticker, String str) {
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void qQ(ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener) {
    }

    @Override // X.InterfaceC1445130nbI
    public final InterfaceC1449330ni4 s1() {
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final void setPreviewSize(int i, int i2) {
    }

    @Override // X.InterfaceC639670OwE
    public final void startZoom(float f) {
    }

    @Override // X.InterfaceC639670OwE
    public final void x2(int i) {
    }

    @Override // X.InterfaceC639670OwE
    public final View G() {
        return this.c;
    }

    @Override // X.InterfaceC639670OwE
    public final Point LLIILZL() {
        return new Point(0, 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean getUserVisibleHint() {
        return super.getUserVisibleHint();
    }

    @Override // X.InterfaceC1445130nbI
    public final void onCloseButtonClick() {
        getActivity().finish();
    }

    @Override // X.InterfaceC639670OwE
    public final Point LJIILJJIL() {
        return new Point(OpenOptimizeTakePhotoMaxW.OPTION_W, 1080);
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJJJZI() {
        InterfaceC672830QKo interfaceC672830QKo = this.j;
        if (interfaceC672830QKo != null) {
            interfaceC672830QKo.LIZJ();
            return 0;
        }
        return 0;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        InterfaceC2399651Iq0 interfaceC2399651Iq0 = this.k;
        if (interfaceC2399651Iq0 != null) {
            interfaceC2399651Iq0.getFragment().onDestroyView();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        InterfaceC2399651Iq0 interfaceC2399651Iq0 = this.k;
        if (interfaceC2399651Iq0 != null) {
            interfaceC2399651Iq0.getFragment().onStop();
        }
        super.onStop();
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJJJLL() {
        try {
            InterfaceC672830QKo interfaceC672830QKo = this.j;
            if (interfaceC672830QKo != null) {
                interfaceC672830QKo.show();
                return 0;
            }
            return 0;
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.StartLivePreviewFragmentForSaaS", "setComposerResourcePath", "java/io/FileNotFoundException", ProfileManager.VERSION);
            ALogger.e("StartLivePreviewFragment", e);
            return -1;
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.u && this.f2024t) {
            return;
        }
        wV();
        InterfaceC2399651Iq0 interfaceC2399651Iq0 = this.k;
        if (interfaceC2399651Iq0 != null) {
            interfaceC2399651Iq0.LLJ();
        }
    }

    public final void vV() {
        synchronized (this.w) {
            while (this.w.size() > 0) {
                this.w.remove(0).run();
            }
        }
    }

    @Override // X.InterfaceC639540Ow1
    public final void LJZI() {
        AbstractC659440Pn1 abstractC659440Pn1 = this.f;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJ();
            this.f.LIZJ();
            this.f = null;
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.pause("preview before start live");
            this.g.release();
            this.g = null;
        }
        getActivity().finish();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        AbstractC659440Pn1 abstractC659440Pn1 = this.f;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LIZJ();
            this.f = null;
        }
        Disposable disposable = this.n;
        if (disposable != null && !disposable.isDisposed()) {
            this.n.dispose();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.release();
            this.g = null;
        }
        InterfaceC2399651Iq0 interfaceC2399651Iq0 = this.k;
        if (interfaceC2399651Iq0 != null) {
            interfaceC2399651Iq0.U1(null);
        }
        ((C639520Ovz) ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).startLiveManager()).LJ(this);
        super.onDestroy();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        InterfaceC2399651Iq0 interfaceC2399651Iq0 = this.k;
        if (interfaceC2399651Iq0 != null) {
            interfaceC2399651Iq0.LLJI();
        }
        InterfaceC2399651Iq0 interfaceC2399651Iq02 = this.k;
        if (interfaceC2399651Iq02 != null) {
            interfaceC2399651Iq02.getFragment().onPause();
        }
        AbstractC659440Pn1 abstractC659440Pn1 = this.f;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJ();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.pause("start live preview");
        }
        if (this.u && this.f2024t) {
            super.onPause();
        } else {
            super.onPause();
        }
    }

    public C672780QKj() {
        BroadcastService.Companion.getClass();
        C1455060nrJ c1455060nrJLIZIZ = ((C1454900nr3) BroadcastService.diComponent).LIZIZ();
        this.o = c1455060nrJLIZIZ.LIZ.LJIIJ.get();
        this.p = c1455060nrJLIZIZ.LIZ.LIZIZ.get();
        this.q = c1455060nrJLIZIZ.LIZ.LIZJ.get();
        this.r = c1455060nrJLIZIZ.LIZ.LJIIJJI.get();
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void closeCamera() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeCamera mLiveStream: ");
        sb.append(this.g);
        ALogger.d("StartLivePreviewFragment", StringBuilderCache.release(sb));
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(-531885589);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200010, "com/bytedance/android/live/pushstream/ILiveStream", "stopVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.stopVideoCapture();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void openCamera() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCamera mLiveStream: ");
        sb.append(this.g);
        ALogger.d("StartLivePreviewFragment", StringBuilderCache.release(sb));
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(-356297539);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.startVideoCapture();
        }
    }

    public final void wV() {
        AbstractC659440Pn1 abstractC659440Pn1 = this.f;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJFF();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
                Object[] objArr = {"live_resume_in_preview"};
                if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(273012660);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.resume("live_resume_in_preview");
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJIIJ(String[] strArr) {
        InterfaceC672830QKo interfaceC672830QKo = this.j;
        if (interfaceC672830QKo != null && strArr.length != 0) {
            interfaceC672830QKo.LJ(strArr, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJIJIL(String[] strArr) {
        InterfaceC672830QKo interfaceC672830QKo = this.j;
        if (interfaceC672830QKo != null) {
            interfaceC672830QKo.LIZLLL(strArr);
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void LJJLIIJ(int i) {
        if (i == this.l) {
            return;
        }
        this.l = i;
        AbstractC659440Pn1 abstractC659440Pn1 = this.f;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJIIIZ();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void Ph(C638600OuV c638600OuV) {
        InterfaceC672830QKo interfaceC672830QKo = this.j;
        if (interfaceC672830QKo != null) {
            interfaceC672830QKo.LIZIZ(c638600OuV, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.u = z;
        if (this.f2024t) {
            if (z) {
                InterfaceC2399651Iq0 interfaceC2399651Iq0 = this.k;
                if (interfaceC2399651Iq0 != null) {
                    interfaceC2399651Iq0.LLJI();
                }
                AbstractC659440Pn1 abstractC659440Pn1 = this.f;
                if (abstractC659440Pn1 != null) {
                    abstractC659440Pn1.LJ();
                }
                InterfaceC639450Ovs interfaceC639450Ovs = this.g;
                if (interfaceC639450Ovs != null) {
                    interfaceC639450Ovs.pause("start live preview");
                    return;
                }
                return;
            }
            InterfaceC2399651Iq0 interfaceC2399651Iq02 = this.k;
            if (interfaceC2399651Iq02 != null) {
                interfaceC2399651Iq02.LLJ();
            }
            wV();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        if (this.p != null) {
            LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJIIIIZZ(this.p.LJII());
        }
        super.onCreate(bundle);
        if (ServiceManager.getService(IPerformanceManager.class) != null) {
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).setIsAnchor(true);
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("create_live_preview");
        }
        if (getArguments() != null) {
            this.f2024t = getArguments().getBoolean("is_xg_publish_page", false);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0QKm] */
    public final void uV(final ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        Context context = getContext();
        final ?? r6 = new InterfaceC1774330wAG() { // from class: X.0QKm
            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... strArr) {
                aRunnableS351S0100000_15.run();
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... strArr) {
                FragmentActivity activity = this.LIZIZ.getActivity();
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    activity.finish();
                }
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        if (!C197309121o.LJ(context, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            String[] strArr2 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
            new C21244117y8((Activity) context).LIZJ(new InterfaceC1774330wAG() { // from class: X.0wAF
                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    InterfaceC1774330wAG interfaceC1774330wAG = r6;
                    if (interfaceC1774330wAG != null) {
                        interfaceC1774330wAG.LIZ((String[]) Arrays.copyOf(permissions, permissions.length));
                    }
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... permissions) {
                    InterfaceC1774330wAG interfaceC1774330wAG;
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    try {
                        if (Camera.getNumberOfCameras() > 0 && (interfaceC1774330wAG = r6) != null) {
                            interfaceC1774330wAG.LIZJ((String[]) Arrays.copyOf(permissions, permissions.length));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro.pre2.ut.PermissionCheckerForSaas$checkVideoBroadcastPermission$1", "onPermissionGrant", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }, (String[]) Arrays.copyOf(strArr2, strArr2.length));
        } else {
            String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
            r6.LIZJ((String[]) Arrays.copyOf(strArr3, strArr3.length));
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJIIJ(String[] strArr, String[] strArr2) {
        InterfaceC672830QKo interfaceC672830QKo = this.j;
        if (interfaceC672830QKo != null && strArr.length != 0) {
            interfaceC672830QKo.LJIIIIZZ(strArr, strArr2, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void setCustomEffect(String str, String str2) {
        InterfaceC672830QKo interfaceC672830QKo = this.j;
        if (interfaceC672830QKo != null) {
            interfaceC672830QKo.LJII(str, str2, true);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        Window window;
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PreviewWidgetContext.H.getClass();
            PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ == null) {
                previewWidgetContextLIZ = (PreviewWidgetContext) C183P.LIZJ(activity, null).LIZ(PreviewWidgetContext.class);
            }
            this.s = previewWidgetContextLIZ;
            Intent intent = activity.getIntent();
            if (intent != null && StringUtils.equal(intent.getStringExtra("orientation"), "landscape")) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, 0);
            }
            if (!this.f2024t && (window = activity.getWindow()) != null) {
                if (window.getAttributes() == null || (window.getAttributes().flags & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                }
                window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 0);
            }
        }
        C672860QKr.LIZ().getDisplayMetrics();
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ugw);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ugy);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ipe);
        this.c = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zkf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ipf);
        new ARunnableS351S0100000_15(this, 3).run();
        BaseMonitor.MonitorEventModule eventModule = BaseMonitor.MonitorEventModule.BROADCAST;
        LiveTraceSchemaMonitor.Status status = LiveTraceSchemaMonitor.Status.SUCCESS;
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(status, "status");
        LiveTraceSchemaMonitor.LJIIZILJ(eventModule, status, "开播成功", "", "StartLivePreviewFragmentV2", null);
    }

    @Override // X.InterfaceC1445130nbI
    public final void G0(String str, boolean z) throws JSONException {
        if (getContext() == null) {
            return;
        }
        if (z) {
            this.d.setImageAlpha(255);
            UIUtils.setViewVisibility(this.d, 0);
            if (!TextUtils.isEmpty(str)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                ImageLoader.bindImage(this.d, new ImageModel(null, arrayList), R.drawable.__res_0x7f0860af);
                return;
            }
            float screenWidth = UIUtils.getScreenWidth(r4) / Float.valueOf(UIUtils.getScreenHeight(r4)).floatValue();
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && iUserService.user() != null && iUserService.user().getCurrentUser() != null) {
                ImageModel avatarMedium = iUserService.user().getCurrentUser().getAvatarMedium();
                if (avatarMedium == null) {
                    String avatarUrl = iUserService.user().getCurrentUser().getAvatarUrl();
                    if (!TextUtils.isEmpty(avatarUrl)) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(avatarUrl);
                        avatarMedium = new ImageModel(null, arrayList2);
                    }
                }
                this.d.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                ImageLoader.LJIIIZ(this.d, avatarMedium, new LiveBlurProcessor(5, screenWidth, null));
            } else {
                ImageLoader.LJIILJJIL(this.d, null, getContext().getDrawable(R.drawable.__res_0x7f0860af), -1, -1, new LiveBlurProcessor(5, screenWidth, null), null, false);
            }
            PreviewWidgetContext previewWidgetContext = this.s;
            if (previewWidgetContext != null && previewWidgetContext.gl1().getValue() != null && this.s.gl1().getValue() == LiveMode.SCREEN_RECORD) {
                UIUtils.setViewVisibility(this.e, 0);
                return;
            } else {
                UIUtils.setViewVisibility(this.e, 8);
                return;
            }
        }
        ARunnableS351S0100000_15 aRunnableS351S0100000_15 = new ARunnableS351S0100000_15(this, 2);
        if (this.v) {
            aRunnableS351S0100000_15.run();
            return;
        }
        synchronized (this.w) {
            if (this.v) {
                aRunnableS351S0100000_15.run();
            } else {
                this.w.add(aRunnableS351S0100000_15);
                if (this.w.size() == 1) {
                    this.c.setVisibility(8);
                    uV(new ARunnableS351S0100000_15(this, 4));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0nbF] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d379e, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setFitsSystemWindows(!this.f2024t);
        if (this.f2024t) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e87).setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e8__res_0x7f0a25f3).setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e86).setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e89).setVisibility(4);
        }
        InterfaceC672850QKq interfaceC672850QKq = this.r;
        if (interfaceC672850QKq != 0) {
            interfaceC672850QKq.LIZIZ(new InterfaceC1445070nbC() { // from class: X.0nbF
                @Override // X.InterfaceC1445070nbC
                public final void G0(String str, boolean z) throws JSONException {
                    this.a.G0(str, z);
                }
            });
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1445130nbI
    public final void sendEffectMsg(int i, int i2, int i3, String str) {
        this.f.LJI(i, i2, i3, str);
    }
}
