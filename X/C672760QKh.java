package X;

import Y.ATListenerS622S0100000_15;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0QKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C672760QKh extends C04YA implements InterfaceC639540Ow1, InterfaceC639670OwE {
    public static int y = 720;
    public static int z = 1280;
    public SurfaceView c;
    public HSImageView d;
    public View e;
    public AbstractC659440Pn1 f;
    public InterfaceC639450Ovs g;
    public View h;
    public InterfaceC672830QKo j;
    public GestureDetectLayout k;
    public GestureDetector l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC2399651Iq0 f2021m;
    public boolean o;
    public boolean p;
    public Disposable q;
    public PreviewWidgetContext r;
    public C1433630nIk s;

    /* renamed from: t, reason: collision with root package name */
    public C0QCN f2022t;
    public InterfaceC1447900nfl u;
    public InterfaceC1447700nfR v;
    public int n = 1;
    public final C672770QKi w = new C638280Otz() { // from class: X.0QKi
        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final void MI(Map<String, String> map) {
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final void a8() {
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final void dt(Sticker sticker, String str) {
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final void onViewCreated() {
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final void qF(Sticker sticker, String str) {
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final int LJJJJZI() {
            InterfaceC672830QKo interfaceC672830QKo = this.a.j;
            if (interfaceC672830QKo != null) {
                interfaceC672830QKo.LIZJ();
                return 0;
            }
            return 0;
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final void onCloseButtonClick() {
            this.a.getActivity().finish();
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final int LJJJJLL() {
            try {
                InterfaceC672830QKo interfaceC672830QKo = this.a.j;
                if (interfaceC672830QKo != null) {
                    interfaceC672830QKo.show();
                    return 0;
                }
                return 0;
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.StartLivePreviewFragmentV2$3", "setComposerResourcePath", "java/io/FileNotFoundException", ProfileManager.VERSION);
                ALogger.e("StartLivePreviewFragmentV2", e);
                return -1;
            }
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final int LJIIJ(String[] strArr) {
            InterfaceC672830QKo interfaceC672830QKo = this.a.j;
            if (interfaceC672830QKo != null && strArr.length != 0) {
                interfaceC672830QKo.LJ(strArr, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
                return 0;
            }
            return 0;
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final int LJJIJIL(String[] strArr) {
            InterfaceC672830QKo interfaceC672830QKo = this.a.j;
            if (interfaceC672830QKo != null) {
                interfaceC672830QKo.LIZLLL(strArr);
                return 0;
            }
            return 0;
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final void LJJLIIJ(int i) {
            C672760QKh c672760QKh = this.a;
            if (i == c672760QKh.n) {
                return;
            }
            c672760QKh.n = i;
            AbstractC659440Pn1 abstractC659440Pn1 = c672760QKh.f;
            if (abstractC659440Pn1 != null) {
                abstractC659440Pn1.LJIIIZ();
            }
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final int LJJIIJ(String[] strArr, String[] strArr2) {
            InterfaceC672830QKo interfaceC672830QKo = this.a.j;
            if (interfaceC672830QKo != null && strArr.length != 0) {
                interfaceC672830QKo.LJIIIIZZ(strArr, strArr2, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
                return 0;
            }
            return 0;
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final int LJJLIIIJJI(String str, String str2) {
            InterfaceC672830QKo interfaceC672830QKo = this.a.j;
            if (interfaceC672830QKo != null) {
                interfaceC672830QKo.LJII(str, str2, true);
                return 0;
            }
            return 0;
        }

        @Override // X.C638280Otz, X.InterfaceC1445130nbI
        public final void G0(String str, boolean z2) {
            C672760QKh c672760QKh = this.a;
            if (c672760QKh.getContext() != null) {
                if (z2) {
                    c672760QKh.d.setImageAlpha(255);
                    UIUtils.setViewVisibility(c672760QKh.d, 0);
                    if (!TextUtils.isEmpty(str)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str);
                        ImageLoader.bindImage(c672760QKh.d, new ImageModel(null, arrayList), R.drawable.__res_0x7f0860af);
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
                        c672760QKh.d.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        ImageLoader.LJIIIZ(c672760QKh.d, avatarMedium, new LiveBlurProcessor(5, screenWidth, null));
                    } else {
                        ImageLoader.LJIILJJIL(c672760QKh.d, null, c672760QKh.getContext().getDrawable(R.drawable.__res_0x7f0860af), -1, -1, new LiveBlurProcessor(5, screenWidth, null), null, false);
                    }
                    PreviewWidgetContext previewWidgetContext = c672760QKh.r;
                    if (previewWidgetContext != null && previewWidgetContext.gl1().getValue() != null && c672760QKh.r.gl1().getValue() == LiveMode.SCREEN_RECORD) {
                        UIUtils.setViewVisibility(c672760QKh.e, 0);
                        return;
                    } else {
                        UIUtils.setViewVisibility(c672760QKh.e, 8);
                        return;
                    }
                }
                c672760QKh.d.setImageAlpha(0);
                UIUtils.setViewVisibility(c672760QKh.d, 4);
                UIUtils.setViewVisibility(c672760QKh.e, 8);
            }
        }
    };
    public final ATListenerS622S0100000_15 x = new ATListenerS622S0100000_15(this, 1);

    @Override // X.InterfaceC639670OwE
    public final View G() {
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final Point LJIILJJIL() {
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final boolean LJJJLL() {
        return true;
    }

    @Override // X.InterfaceC639670OwE
    public final List<Point> LLD() {
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final void LLZILL(int i, int i2) {
    }

    @Override // X.InterfaceC639670OwE
    public final void ge(boolean z2) {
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
        return "com/bytedance/android/live/broadcast/preview/StartLivePreviewFragmentV2";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StartLivePreviewFragmentV2";
    }

    @Override // X.InterfaceC639670OwE
    public final void nI(float f, float f2, float f3, float f4) {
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
    public final Point LLIILZL() {
        return new Point(0, 0);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        InterfaceC2399651Iq0 interfaceC2399651Iq0 = this.f2021m;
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
        }
        super.onPause();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0QKi] */
    public C672760QKh() {
        BroadcastService.Companion.getClass();
        C1455060nrJ c1455060nrJLIZIZ = ((C1454900nr3) BroadcastService.diComponent).LIZIZ();
        this.f2022t = c1455060nrJLIZIZ.LIZ.LJIIJ.get();
        this.u = c1455060nrJLIZIZ.LIZ.LIZIZ.get();
        this.v = c1455060nrJLIZIZ.LIZ.LIZJ.get();
    }

    @Override // X.InterfaceC639670OwE
    public final void closeCamera() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeCamera mLiveStream: ");
        sb.append(this.g);
        ALogger.d("StartLivePreviewFragmentV2", StringBuilderCache.release(sb));
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(335714110);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200010, "com/bytedance/android/live/pushstream/ILiveStream", "stopVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.stopVideoCapture();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r12 = this;
            super.onResume()
            X.0Pn1 r0 = r12.f
            if (r0 == 0) goto La
            r0.LJFF()
        La:
            X.0Ovs r8 = r12.g
            r2 = 1
            if (r8 == 0) goto L4c
            r4 = 9200004(0x8c6184, float:1.2891951E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            java.lang.String r1 = "start live preview"
            if (r0 != 0) goto L53
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r3 = 0
            r9[r3] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L53
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)V"
            r11.<init>(r3, r0)
            r0 = 2102461165(0x7d5102ed, float:1.736399E37)
            r11.setHashTokenValue(r0)
            r11.psm = r3
            r5 = 9200004(0x8c6184, float:1.2891951E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "resume"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L53
        L4c:
            X.1Iq0 r0 = r12.f2021m
            if (r0 != 0) goto L57
            r12.p = r2
            return
        L53:
            r8.resume(r1)
            goto L4c
        L57:
            r0.LLJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C672760QKh.onResume():void");
    }

    @Override // X.InterfaceC639670OwE
    public final void openCamera() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCamera mLiveStream: ");
        sb.append(this.g);
        ALogger.d("StartLivePreviewFragmentV2", StringBuilderCache.release(sb));
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(511302160);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.startVideoCapture();
        }
    }

    @Override // X.InterfaceC639540Ow1
    public final void LJZI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartLive, enter: ");
        sb.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
        AbstractC659440Pn1 abstractC659440Pn1 = this.f;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJ();
            this.f.LIZJ();
            this.f = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onStartLive, release camera: ");
        sb2.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onStartLive, release filter: ");
        sb3.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb3));
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.pause("preview before start live");
            this.g.release();
            this.g = null;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onStartLive, release stream: ");
        sb4.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb4));
        getActivity().finish();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preview on destroy, #1: enter ");
        sb.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
        AbstractC659440Pn1 abstractC659440Pn1 = this.f;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LIZJ();
            this.f = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preview on destroy, #2: camera released ");
        sb2.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("preview on destroy, #3: filter release ");
        sb3.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb3));
        Disposable disposable = this.q;
        if (disposable != null && !disposable.isDisposed()) {
            this.q.dispose();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.g;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.release();
            this.g = null;
        }
        InterfaceC2399651Iq0 interfaceC2399651Iq0 = this.f2021m;
        if (interfaceC2399651Iq0 != null) {
            interfaceC2399651Iq0.U1(null);
        }
        ((C639520Ovz) ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).startLiveManager()).LJ(this);
        super.onDestroy();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("preview on destroy, #4: leave ");
        sb4.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb4));
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        if (this.u != null) {
            LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJIIIIZZ(this.u.LJII());
        }
        if (this.s == null) {
            this.s = new C1433630nIk(getActivity());
        }
        super.onCreate(bundle);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).setIsAnchor(true);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("create_live_preview");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C672760QKh.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d379d, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setFitsSystemWindows(true);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
