package com.bytedance.android.live.liveinteract.interactivesong.panel;

import X.AbstractC658040Pkl;
import X.C0CID;
import X.C0PXH;
import X.C0PXQ;
import X.C0PXZ;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C286760B5r;
import X.C307960BvT;
import X.C945080aal;
import X.InterfaceC639450Ovs;
import X.InterfaceC658070Pko;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class InteractiveSongMvManager {
    public static final /* synthetic */ int LJJI = 0;
    public final Context LIZ;
    public DataCenter LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public FrameLayout LJ;
    public TextureView LJFF;
    public View LJI;
    public IOrderSingMVInfo LJII;
    public IOrderSingMVInfo LJIIIIZZ;
    public boolean LJIIIZ;
    public InterfaceC658070Pko LJIIJ;
    public long LJIIJJI;
    public Disposable LJIIL;
    public Disposable LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public String LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public Function1<? super Integer, Unit> LJIJJLI;
    public String LJIL;
    public Boolean LJJ;

    public static void LIZJ(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(1823996641);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    public final void LIZ() {
        if (this.LJIJI == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIJI;
        this.LJIJJ += jCurrentTimeMillis;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            interactiveSongContextLIZIZ.v += jCurrentTimeMillis;
        }
        this.LJIJI = 0L;
    }

    public final Boolean LIZLLL() {
        Boolean boolValueOf;
        C286760B5r multiLinkPerfAbilityManager;
        if (this.LJJ == null) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) != null) {
                boolValueOf = Boolean.valueOf(multiLinkPerfAbilityManager.LIZ("multilink_dynamic_bg"));
            } else {
                boolValueOf = Boolean.TRUE;
            }
            this.LJJ = boolValueOf;
        }
        return this.LJJ;
    }

    public final void LJFF() {
        IInteractService iInteractService;
        C286760B5r multiLinkPerfAbilityManager;
        LJI();
        this.LJ = null;
        String str = this.LJIL;
        if (str != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(false)) != null) {
            multiLinkPerfAbilityManager.LIZLLL("multilink_dynamic_bg", str);
        }
        this.LJIL = null;
        InterfaceC658070Pko interfaceC658070Pko = this.LJIIJ;
        if (interfaceC658070Pko != null) {
            interfaceC658070Pko.release();
        }
        this.LJIIJ = null;
        this.LIZIZ = null;
    }

    public final void LIZIZ() {
        AbstractC658040Pkl<?> playerClient;
        this.LJIILLIIL = "";
        InterfaceC658070Pko interfaceC658070Pko = this.LJIIJ;
        if (interfaceC658070Pko != null && (playerClient = interfaceC658070Pko.getPlayerClient()) != null) {
            playerClient.stop();
        }
        LIZ();
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            interactiveSongContextLIZIZ.w = false;
        }
        FrameLayout frameLayout = this.LJ;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_audio_background_load", Boolean.TRUE);
        }
        this.LJIILJJIL = false;
        Disposable disposable = this.LJIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIILIIL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            r12 = this;
            r3 = 0
            r12.LJII = r3
            r12.LJIIIIZZ = r3
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            r5 = 1
            r2 = 0
            if (r0 == 0) goto L77
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L77
            boolean r0 = r0.isLiveTypeAudio()
            if (r0 != r5) goto L77
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.06ep r0 = r0.getLiveStream()
            if (r0 == 0) goto L77
            java.lang.Object r8 = r0.getValue()
            X.0Ovs r8 = (X.InterfaceC639450Ovs) r8
            if (r8 == 0) goto L77
            r4 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r1 = 5
            if (r0 != 0) goto La3
            java.lang.Object[] r9 = new java.lang.Object[r5]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r9[r2] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto La3
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r11.<init>(r2, r0)
            r0 = 1656871450(0x62c1da1a, float:1.7879687E21)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "switchVideoCapture"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto La3
        L70:
            X.0Pko r0 = r12.LJIIJ
            if (r0 == 0) goto L77
            r0.LIZJ(r2, r8, r2)
        L77:
            boolean r0 = X.C0Q6W.LJLIIL()
            if (r0 != 0) goto L8d
            android.widget.FrameLayout r0 = r12.LJ
            r1 = 8
            if (r0 == 0) goto L86
            r0.setVisibility(r1)
        L86:
            android.view.View r0 = r12.LJI
            if (r0 == 0) goto L8d
            r0.setVisibility(r1)
        L8d:
            io.reactivex.disposables.Disposable r0 = r12.LJIIL
            if (r0 == 0) goto L94
            r0.dispose()
        L94:
            io.reactivex.disposables.Disposable r0 = r12.LJIILIIL
            if (r0 == 0) goto L9b
            r0.dispose()
        L9b:
            android.view.TextureView r0 = r12.LJFF
            if (r0 == 0) goto La2
            r0.setSurfaceTextureListener(r3)
        La2:
            return
        La3:
            r8.switchVideoCapture(r1)
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager.LJI():void");
    }

    public final void LJIIIIZZ(FrameLayout frameLayout) {
        int i;
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        this.LJ = frameLayout;
        View view = new View(this.LIZ);
        view.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f062025));
        view.setAlpha(0.3f);
        int i2 = 0;
        if (C0Q6W.LJLIIL()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        this.LJI = view;
        this.LJFF = new TextureView(this.LIZ);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout2 = this.LJ;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
            frameLayout2.addView(this.LJFF, layoutParams);
            frameLayout2.addView(this.LJI, layoutParams);
            if (!C0Q6W.LJLIIL()) {
                i2 = 8;
            }
            frameLayout2.setVisibility(i2);
        }
        TextureView textureView = this.LJFF;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0Pkp
                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i3, int i4) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i3, int i4) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    InterfaceC658070Pko interfaceC658070Pko = this.a.LJIIJ;
                    if (interfaceC658070Pko != null) {
                        interfaceC658070Pko.setDisplay(new Surface(surface));
                    }
                }
            });
        }
    }

    public final void LJIIJ(Function0<Unit> closeMvBg) {
        Intrinsics.checkNotNullParameter(closeMvBg, "closeMvBg");
        Disposable disposable = this.LJIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observableTimer = Observable.timer(((Number) C0Q6W.LLLLLLLLL.getValue(null, C0Q6W.LIZ[196])).intValue(), TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJIIL = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS888S0100000_4(closeMvBg, (Function0<Unit>) 30), 82));
    }

    public InteractiveSongMvManager(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = C0Q6W.LJLIIIL().getSeiExamineTimerDiff();
        C0PXZ c0pxzLIZ = null;
        this.LIZLLL = ((Boolean) C0Q6W.LLLLLLLZIL.getValue(null, C0Q6W.LIZ[198])).booleanValue();
        this.LJIILLIIL = "";
        C0PXQ c0pxqCreateOpusMvService = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).createOpusMvService();
        if (c0pxqCreateOpusMvService != null) {
            HashMap map = new HashMap();
            map.put(199, 1);
            C0PXH c0pxhLIZIZ = c0pxqCreateOpusMvService.LIZIZ(map);
            if (c0pxhLIZIZ != null) {
                c0pxzLIZ = c0pxhLIZIZ.LIZ(context);
            }
        }
        this.LJIIJ = c0pxzLIZ;
    }

    public final void LJ(boolean z, boolean z2) {
        IOrderSingMVInfo iOrderSingMVInfo;
        AbstractC658040Pkl<?> playerClient;
        if (z && this.LJIILJJIL && this.LJ != null && this.LJII != null) {
            return;
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ, "background_Load", 0L, 2, null);
        }
        FrameLayout frameLayout = this.LJ;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        View view = this.LJI;
        if (view != null) {
            view.setVisibility(0);
        }
        InterfaceC658070Pko interfaceC658070Pko = this.LJIIJ;
        if (interfaceC658070Pko != null && (playerClient = interfaceC658070Pko.getPlayerClient()) != null) {
            playerClient.start();
        }
        this.LJIJI = System.currentTimeMillis();
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            interactiveSongContextLIZIZ.w = true;
        }
        this.LJIILJJIL = true;
        if (!z2 && ((iOrderSingMVInfo = this.LJII) == null || iOrderSingMVInfo.getMvType() != 1)) {
            Disposable disposable = this.LJIILIIL;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<Long> observableInterval = Observable.interval(this.LIZJ, TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJIILIIL = observableInterval.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 182), 82));
        }
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_audio_background_load", Boolean.FALSE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x011f, code lost:
    
        if (r13 == false) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(kotlin.jvm.functions.Function1 r19, org.json.JSONObject r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager.LJII(kotlin.jvm.functions.Function1, org.json.JSONObject):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo r8, boolean r9, boolean r10, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r11, final kotlin.jvm.functions.Function0<kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager.LJIIIZ(com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):void");
    }
}
