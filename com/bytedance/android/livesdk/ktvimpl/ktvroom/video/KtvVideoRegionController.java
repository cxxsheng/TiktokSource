package com.bytedance.android.livesdk.ktvimpl.ktvroom.video;

import X.AbstractC658900Pm9;
import X.C05F3;
import X.C0CBI;
import X.C0CKQ;
import X.C0Q6W;
import X.C313870CBy;
import X.C314500CEj;
import X.C658870Pm6;
import X.C662830PsU;
import X.C668970Q5s;
import X.InterfaceC314030CCo;
import X.InterfaceC315850CJo;
import X.InterfaceC657900PkX;
import X.InterfaceC658800Plz;
import X.ViewOnAttachStateChangeListenerC658650Plk;
import X.ViewOnClickListenerC1274604s1;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoRegionController;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvVideoRegionController implements InterfaceC315850CJo {
    public final InterfaceC658800Plz LIZ;
    public final ViewGroup LIZIZ;
    public final boolean LIZJ;
    public InterfaceC657900PkX LIZLLL;
    public IRenderView LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public ViewGroup LJII;
    public ViewGroup.LayoutParams LJIIIIZZ;
    public int LJIIIZ;
    public Integer LJIIJ;
    public final ViewOnClickListenerC1274604s1 LJIIJJI;
    public final boolean LJIIL;
    public int LJIILIIL;
    public final ViewOnAttachStateChangeListenerC658650Plk LJIILJJIL;
    public boolean LJIILL;
    public final C0CKQ LJIILLIIL;
    public AbstractC658900Pm9 LJIIZILJ;

    @Override // X.InterfaceC315850CJo
    public final void LIZJ() {
        InterfaceC657900PkX interfaceC657900PkX = this.LIZLLL;
        if (interfaceC657900PkX != null) {
            interfaceC657900PkX.p20();
        }
    }

    @Override // X.InterfaceC315850CJo
    public final boolean LJ() {
        if (this.LIZIZ.getChildCount() > 0) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ() {
        if (KtvSettingHelper.LJIJ() && this.LIZIZ.getChildCount() == 0) {
            ALogger.e("ttlive_link_ktv", "removeAndHideVideoView  has not video view");
            this.LIZIZ.setVisibility(8);
        } else {
            if (LJ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LIZIZ, 0);
            }
            ALogger.i("ttlive_link_ktv", "删除renderView");
            this.LIZIZ.setVisibility(8);
        }
    }

    public final void LJIIL() {
        View selfView;
        View selfView2;
        if (KtvSettingHelper.LJIJ()) {
            IRenderView iRenderView = this.LJ;
            if (iRenderView == null || (selfView2 = iRenderView.getSelfView()) == null || selfView2.getVisibility() != 0 || this.LIZIZ.getVisibility() != 0) {
                LJIIIIZZ(false);
                IRenderView iRenderView2 = this.LJ;
                if (iRenderView2 != null && (selfView = iRenderView2.getSelfView()) != null) {
                    selfView.setVisibility(0);
                }
                this.LIZIZ.setVisibility(0);
                return;
            }
            return;
        }
        this.LIZIZ.setVisibility(0);
    }

    @Override // X.InterfaceC315850CJo
    public final void LIZIZ() {
        ViewParent parent;
        View selfView;
        View selfView2;
        View selfView3;
        View selfView4;
        ALogger.i("ttlive_link_ktv", "resetVideoRegion");
        this.LIZIZ.setVisibility(8);
        IRenderView iRenderView = this.LJ;
        if (iRenderView != null && (selfView4 = iRenderView.getSelfView()) != null) {
            selfView4.removeOnLayoutChangeListener(this.LJIILLIIL);
        }
        IRenderView iRenderView2 = this.LJ;
        if (iRenderView2 != null && (selfView3 = iRenderView2.getSelfView()) != null) {
            selfView3.removeOnAttachStateChangeListener(this.LJIILJJIL);
        }
        InterfaceC657900PkX interfaceC657900PkX = this.LIZLLL;
        if (interfaceC657900PkX != null) {
            interfaceC657900PkX.p20();
        }
        InterfaceC657900PkX interfaceC657900PkX2 = this.LIZLLL;
        if (interfaceC657900PkX2 != null) {
            interfaceC657900PkX2.ZA0();
        }
        if (LJ()) {
            if (this.LIZJ) {
                DataCenter dataCenterLIZ = this.LIZ.LIZ();
                if (dataCenterLIZ != null) {
                    dataCenterLIZ.lambda$put$1("cmd_reset_audio_widget_surface_view", Boolean.TRUE);
                }
            } else {
                IRenderView iRenderView3 = this.LJ;
                if (iRenderView3 != null && (selfView2 = iRenderView3.getSelfView()) != null) {
                    parent = selfView2.getParent();
                } else {
                    parent = null;
                }
                if (Intrinsics.areEqual(parent, this.LIZIZ)) {
                    IRenderView iRenderView4 = this.LJ;
                    if (iRenderView4 != null) {
                        iRenderView4.setLayoutParams(this.LJIIIIZZ);
                    }
                    IRenderView iRenderView5 = this.LJ;
                    if (iRenderView5 != null && (selfView = iRenderView5.getSelfView()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZIZ, selfView);
                        ViewGroup viewGroup = this.LJII;
                        if (viewGroup != null) {
                            viewGroup.addView(selfView, 0);
                        }
                    }
                }
            }
            if (LJ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LIZIZ, 0);
            }
        }
    }

    public final void LJIIIIZZ(boolean z) {
        AbsLivePlayerView absLivePlayerView;
        ILivePlayerClient client;
        View view;
        ILivePlayerClient currentClient;
        if (KtvSettingHelper.LJIJ()) {
            if (this.LJI && (currentClient = C662830PsU.a.getCurrentClient()) != null) {
                currentClient.disableVideoRender(z);
                return;
            }
            return;
        }
        if (!this.LJI) {
            return;
        }
        Object obj = this.LJ;
        ViewParent parent = null;
        if ((obj instanceof View) && (view = (View) obj) != null) {
            parent = view.getParent();
        }
        if (!(parent instanceof LivePlayerView) || (absLivePlayerView = (AbsLivePlayerView) parent) == null || (client = absLivePlayerView.getClient()) == null) {
            return;
        }
        client.disableVideoRender(z);
    }

    public final void LJIIJJI(IRenderView iRenderView) {
        ViewParent parent;
        this.LJ = iRenderView;
        this.LJIILIIL = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerView update:");
        sb.append(iRenderView);
        sb.append(" ;; ");
        if (iRenderView != null) {
            parent = iRenderView.getParent();
        } else {
            parent = null;
        }
        sb.append(parent);
        ALogger.e("ttlive_link_ktv", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC315850CJo
    public final void LJFF(AbstractC658900Pm9 abstractC658900Pm9) {
        InterfaceC657900PkX interfaceC657900PkX;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerViewGone:");
        sb.append(abstractC658900Pm9);
        ALogger.e("ttlive_link_ktv", StringBuilderCache.release(sb));
        if (!LJ()) {
            ALogger.e("ttlive_link_ktv", "onPlayerViewGone video is already gone");
            return;
        }
        if (abstractC658900Pm9 != null && abstractC658900Pm9.LIZ()) {
            return;
        }
        if (!KtvSettingHelper.LJIJ()) {
            LJIIIIZZ(true);
        }
        this.LJIILIIL = 0;
        this.LJIIZILJ = abstractC658900Pm9;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPlayerViewGone state=");
        sb2.append(abstractC658900Pm9);
        ALogger.i("ttlive_link_ktv", StringBuilderCache.release(sb2));
        DataCenter dataCenterLIZ = this.LIZ.LIZ();
        if (dataCenterLIZ != null) {
            dataCenterLIZ.lambda$put$1("ktv_mv_style_flag", Boolean.FALSE);
        }
        LJIIIZ();
        LJIIJ(false);
        if (abstractC658900Pm9 != null && (interfaceC657900PkX = this.LIZLLL) != null) {
            interfaceC657900PkX.p20();
        }
    }

    public final void LJII(View view) {
        ViewGroup viewGroup;
        if (KtvSettingHelper.LJIJ() && Intrinsics.areEqual(this.LIZIZ.getChildAt(0), view) && Intrinsics.areEqual(view.getParent(), this.LIZIZ)) {
            LJIIL();
            ALogger.e("ttlive_link_ktv", "addVideoViewToContainer has add video view");
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (KtvSettingHelper.LJIJ()) {
            layoutParams.gravity = 17;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        if (LJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LIZIZ, 0);
            if (!this.LJFF) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
            }
        }
        this.LJIILIIL++;
        this.LIZIZ.addView(view, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("添加renderView");
        sb.append(this.LIZIZ);
        sb.append("---");
        sb.append(view);
        sb.append("---");
        sb.append(this.LIZIZ.getChildCount());
        ALogger.i("ttlive_link_ktv", StringBuilderCache.release(sb));
        LJIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(boolean r5) {
        /*
            r4 = this;
            com.bytedance.android.livesdkapi.view.IRenderView r2 = r4.LJ
            if (r2 == 0) goto L1a
            android.view.View r1 = r2.getSelfView()
            if (r1 == 0) goto Lf
            X.0Plk r0 = r4.LJIILJJIL
            r1.removeOnAttachStateChangeListener(r0)
        Lf:
            android.view.View r1 = r2.getSelfView()
            if (r1 == 0) goto L1a
            X.0CKQ r0 = r4.LJIILLIIL
            r1.removeOnLayoutChangeListener(r0)
        L1a:
            android.view.ViewGroup$LayoutParams r0 = r4.LJIIIIZZ
            if (r0 == 0) goto L23
            if (r2 == 0) goto L23
            r2.setLayoutParams(r0)
        L23:
            int r0 = r4.LJIIIZ
            if (r2 == 0) goto L2a
            r2.setScaleType(r0)
        L2a:
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJIJ()
            if (r0 == 0) goto L42
            java.lang.Integer r1 = r4.LJIIJ
            if (r1 == 0) goto L42
            if (r2 == 0) goto L42
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            int r0 = r1.intValue()
            r2.setVisibility(r0)
        L42:
            r3 = 0
            if (r2 == 0) goto L8a
            android.view.View r0 = r2.getSelfView()
            if (r0 == 0) goto L8a
            android.view.ViewParent r1 = r0.getParent()
        L4f:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L87
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L87
            android.view.View r0 = r2.getSelfView()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r0)
        L5e:
            android.view.View r2 = r2.getSelfView()
            if (r2 == 0) goto L6c
            android.view.ViewGroup r1 = r4.LJII
            if (r1 == 0) goto L6c
            r0 = 0
            r1.addView(r2, r0)
        L6c:
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJIJ()
            if (r0 == 0) goto L78
            if (r5 != 0) goto L79
            r0 = 1
            r4.LJIIIIZZ(r0)
        L78:
            return
        L79:
            java.lang.Boolean r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJIILIIL()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L78
            r4.LJIIJJI(r3)
            return
        L87:
            if (r2 == 0) goto L6c
            goto L5e
        L8a:
            r1 = r3
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoRegionController.LJIIJ(boolean):void");
    }

    @Override // X.InterfaceC315850CJo
    public final void LIZ(AbstractC658900Pm9 state, boolean z) {
        DataCenter dataCenterLIZ;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!LJ()) {
            ALogger.e("ttlive_link_ktv", "onLinkerVideoGone video is already gone");
            return;
        }
        if (state.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLinkerVideoGone state=");
        sb.append(state);
        sb.append(" self=");
        sb.append(z);
        ALogger.i("ttlive_link_ktv", StringBuilderCache.release(sb));
        LJIIIZ();
        InterfaceC657900PkX interfaceC657900PkX = this.LIZLLL;
        if (interfaceC657900PkX != null) {
            interfaceC657900PkX.p20();
        }
        if (this.LIZJ && z && (dataCenterLIZ = this.LIZ.LIZ()) != null) {
            dataCenterLIZ.lambda$put$1("cmd_reset_audio_widget_surface_view", Boolean.TRUE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0Plk] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0CKQ] */
    public KtvVideoRegionController(C314500CEj dataCenterProvider, ViewGroup videoContainer) {
        IRenderView renderView;
        ViewParent parent;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(dataCenterProvider, "dataCenterProvider");
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        this.LIZ = dataCenterProvider;
        this.LIZIZ = videoContainer;
        this.LIZJ = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenterProvider.LIZ(), false);
        ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
        if (currentClient != null) {
            renderView = currentClient.getRenderView();
        } else {
            renderView = null;
        }
        this.LJ = renderView;
        ReadOnlyProperty readOnlyProperty = C0Q6W.N3;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        this.LJFF = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[478])).booleanValue();
        this.LJI = ((Boolean) C668970Q5s.w.getValue(null, C668970Q5s.LIZ[255])).booleanValue();
        IRenderView iRenderView = this.LJ;
        if (iRenderView != null) {
            parent = iRenderView.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        this.LJII = viewGroup;
        this.LJIIIZ = 2;
        this.LJIIJJI = C05F3.LIZ(500L, AFLambdaS358S0000000_6.get$arr$(235));
        this.LJIIL = ((Boolean) C0Q6W.Z0.getValue(null, kPropertyArr[335])).booleanValue();
        this.LJIILJJIL = new View.OnAttachStateChangeListener() { // from class: X.0Plk
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                ViewParent parent2;
                ViewParent parent3;
                ViewParent parent4;
                View selfView;
                View selfView2;
                View selfView3;
                Intrinsics.checkNotNullParameter(v, "v");
                KtvVideoRegionController ktvVideoRegionController = this.a;
                if (ktvVideoRegionController.LJIILIIL < 3) {
                    IRenderView iRenderView2 = ktvVideoRegionController.LJ;
                    Boolean boolValueOf = null;
                    if (iRenderView2 != null && (selfView3 = iRenderView2.getSelfView()) != null) {
                        parent2 = selfView3.getParent();
                    } else {
                        parent2 = null;
                    }
                    if (!Intrinsics.areEqual(parent2, this.a.LIZIZ)) {
                        KtvVideoRegionController ktvVideoRegionController2 = this.a;
                        AbstractC658900Pm9 abstractC658900Pm9 = ktvVideoRegionController2.LJIIZILJ;
                        boolean z = false;
                        if (abstractC658900Pm9 != null && abstractC658900Pm9.LIZ == 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onViewAttachedToWindow,rs:");
                            IRenderView iRenderView3 = ktvVideoRegionController2.LJ;
                            if (iRenderView3 != null && (selfView2 = iRenderView3.getSelfView()) != null) {
                                parent3 = selfView2.getParent();
                            } else {
                                parent3 = null;
                            }
                            sb.append(!Intrinsics.areEqual(parent3, ktvVideoRegionController2.LIZIZ));
                            sb.append("---parent:");
                            IRenderView iRenderView4 = ktvVideoRegionController2.LJ;
                            if (iRenderView4 != null && (selfView = iRenderView4.getSelfView()) != null) {
                                parent4 = selfView.getParent();
                            } else {
                                parent4 = null;
                            }
                            sb.append(parent4);
                            sb.append("--videoContainer:");
                            sb.append(ktvVideoRegionController2.LIZIZ);
                            sb.append(",isCameraMode");
                            AbstractC658900Pm9 abstractC658900Pm92 = ktvVideoRegionController2.LJIIZILJ;
                            if (abstractC658900Pm92 != null) {
                                if (abstractC658900Pm92.LIZ == 1) {
                                    z = true;
                                }
                                boolValueOf = Boolean.valueOf(z);
                            }
                            sb.append(boolValueOf);
                            ALogger.i("ttlive_link_ktv", StringBuilderCache.release(sb));
                            ktvVideoRegionController2.LIZLLL(abstractC658900Pm9, true);
                        }
                    }
                }
            }
        };
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        this.LJIILL = false;
        this.LJIILLIIL = new View.OnLayoutChangeListener() { // from class: X.0CKQ
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ViewParent parent2;
                boolean z;
                View selfView;
                KtvVideoRegionController ktvVideoRegionController = this.a;
                if (!ktvVideoRegionController.LJIILL) {
                    return;
                }
                int i9 = i3 - i;
                int i10 = i4 - i2;
                int width = ktvVideoRegionController.LIZIZ.getWidth();
                int height = this.a.LIZIZ.getHeight();
                IRenderView iRenderView2 = this.a.LJ;
                if (iRenderView2 != null && (selfView = iRenderView2.getSelfView()) != null) {
                    parent2 = selfView.getParent();
                } else {
                    parent2 = null;
                }
                if (Intrinsics.areEqual(parent2, this.a.LIZIZ) && C309430Bxq.LJIJI()) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playerViewLayoutChange parent: target=[");
                sb.append(width);
                sb.append(',');
                sb.append(height);
                sb.append("] w=");
                sb.append(i9);
                sb.append(" h=");
                sb.append(i10);
                sb.append(' ');
                sb.append(i);
                sb.append(',');
                sb.append(i2);
                sb.append('-');
                sb.append(i3);
                sb.append(',');
                sb.append(i4);
                sb.append(' ');
                sb.append(z);
                ALogger.i("ttlive_link_ktv", StringBuilderCache.release(sb));
                if ((i9 < width - 1 || i10 < height - 1) && z) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("width", Integer.valueOf(i9));
                    linkedHashMap.put("height", Integer.valueOf(i10));
                    C0CB7.LJLJJL("ktv_video_view_force_resize", linkedHashMap);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
                }
            }
        };
    }

    @Override // X.InterfaceC315850CJo
    public final void LIZLLL(final AbstractC658900Pm9 abstractC658900Pm9, boolean z) {
        boolean z2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        DataCenter dataCenterLIZ;
        final IRenderView iRenderView = this.LJ;
        if (abstractC658900Pm9 == null) {
            abstractC658900Pm9 = this.LJIIZILJ;
        }
        if (iRenderView == null) {
            ALogger.e("ttlive_link_ktv", "player renderView invalid");
            return;
        }
        int i = 1;
        if (abstractC658900Pm9 != null && abstractC658900Pm9.LIZ()) {
            return;
        }
        LJIIIIZZ(false);
        if (KtvSettingHelper.LJIJ() && abstractC658900Pm9 != null && (abstractC658900Pm9 instanceof C658870Pm6)) {
            ALogger.e("ttlive_link_ktv", "onPlayerViewShow video is off, hide player view");
            LJFF(abstractC658900Pm9);
            return;
        }
        if (KtvSettingHelper.LJIJ() && Intrinsics.areEqual(this.LIZIZ.getChildAt(0), iRenderView.getSelfView()) && Intrinsics.areEqual(this.LIZIZ, iRenderView.getSelfView().getParent())) {
            ALogger.e("ttlive_link_ktv", "onPlayerViewShow video is already shown");
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
        this.LIZIZ.setClickable(false);
        if (!this.LJFF && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        if (z2) {
            if (LJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("childCount:");
                sb.append(this.LIZIZ.getChildCount());
                ALogger.e("ttlive_link_ktv", StringBuilderCache.release(sb));
                int childCount = this.LIZIZ.getChildCount();
                boolean z3 = false;
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = this.LIZIZ.getChildAt(i2);
                    if ((childAt instanceof IRenderView) && childAt != null) {
                        ALogger.e("ttlive_link_ktv", "有IRenderView");
                        if (!Intrinsics.areEqual(childAt, iRenderView.getSelfView())) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("remove before renderview:");
                            sb2.append(childAt);
                            sb2.append(",new:");
                            sb2.append(iRenderView.getSelfView());
                            ALogger.e("ttlive_link_ktv", StringBuilderCache.release(sb2));
                            LJFF(null);
                            z3 = true;
                        }
                    }
                }
                if (!z3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("return player show:");
                    sb3.append(z3);
                    ALogger.e("ttlive_link_ktv", StringBuilderCache.release(sb3));
                    return;
                }
            }
        } else {
            LJ();
        }
        this.LJIIZILJ = abstractC658900Pm9;
        if (((Boolean) C0Q6W.V1.getValue(null, C0Q6W.LIZ[383])).booleanValue() && (dataCenterLIZ = this.LIZ.LIZ()) != null) {
            dataCenterLIZ.lambda$put$1("ktv_mv_style_flag", Boolean.TRUE);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onPlayerViewShow state=");
        sb4.append(abstractC658900Pm9);
        sb4.append("--");
        sb4.append(LJ());
        ALogger.i("ttlive_link_ktv", StringBuilderCache.release(sb4));
        IRenderView iRenderView2 = this.LJ;
        if (iRenderView2 != null) {
            ViewParent parent = iRenderView2.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            } else {
                viewGroup2 = null;
            }
            this.LJII = viewGroup2;
            this.LJIIIIZZ = iRenderView2.getLayoutParams();
            this.LJIIIZ = iRenderView2.getScaleType();
            if (KtvSettingHelper.LJIJ()) {
                this.LJIIJ = Integer.valueOf(iRenderView2.getVisibility());
            }
            iRenderView2.setScaleType(2);
        }
        ViewParent parent2 = this.LIZIZ.getParent();
        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
            viewGroup.setClipChildren(true);
        }
        if (this.LJIIL) {
            if (KtvSettingHelper.LJIJ()) {
                View selfView = iRenderView.getSelfView();
                Intrinsics.checkNotNullExpressionValue(selfView, "getSelfView(...)");
                LJII(selfView);
            } else {
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS540S0200000_15(this, iRenderView, 54));
            }
        } else {
            View selfView2 = iRenderView.getSelfView();
            Intrinsics.checkNotNullExpressionValue(selfView2, "getSelfView(...)");
            LJII(selfView2);
        }
        iRenderView.getSelfView().addOnLayoutChangeListener(this.LJIILLIIL);
        View selfView3 = iRenderView.getSelfView();
        Intrinsics.checkNotNullExpressionValue(selfView3, "getSelfView(...)");
        UtilityKotlinExtentionsKt.LJIL(selfView3);
        if (KtvSettingHelper.LJIJ()) {
            this.LIZIZ.getTop();
            if (abstractC658900Pm9 != null) {
                i = abstractC658900Pm9.LIZ;
            }
            InterfaceC657900PkX interfaceC657900PkX = this.LIZLLL;
            if (interfaceC657900PkX != null) {
                interfaceC657900PkX.s91(this.LIZIZ.getTop(), i);
            }
            iRenderView.getSelfView().removeOnAttachStateChangeListener(this.LJIILJJIL);
            iRenderView.getSelfView().addOnAttachStateChangeListener(this.LJIILJJIL);
            return;
        }
        TimonTransmit.android_view_View_post(this.LIZIZ, new Runnable() { // from class: X.0Pll
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                KtvVideoRegionController ktvVideoRegionController = this.a;
                ktvVideoRegionController.LIZIZ.getTop();
                AbstractC658900Pm9 abstractC658900Pm92 = abstractC658900Pm9;
                if (abstractC658900Pm92 != null) {
                    i3 = abstractC658900Pm92.LIZ;
                } else {
                    i3 = 1;
                }
                InterfaceC657900PkX interfaceC657900PkX2 = ktvVideoRegionController.LIZLLL;
                if (interfaceC657900PkX2 != null) {
                    interfaceC657900PkX2.s91(ktvVideoRegionController.LIZIZ.getTop(), i3);
                }
                iRenderView.getSelfView().removeOnAttachStateChangeListener(this.a.LJIILJJIL);
                iRenderView.getSelfView().addOnAttachStateChangeListener(this.a.LJIILJJIL);
            }
        });
    }

    @Override // X.InterfaceC315850CJo
    public final void LJI(SurfaceView surfaceView, final AbstractC658900Pm9 state, boolean z) {
        C0CBI c0cbiRtcManger;
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        C0CBI c0cbiRtcManger2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (surfaceView == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remote surfaceView of ");
            sb.append(state.LIZIZ);
            sb.append(" is null");
            ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
            return;
        }
        if (KtvSettingHelper.LJIJ()) {
            if (Intrinsics.areEqual(this.LIZIZ.getChildAt(0), surfaceView) && Intrinsics.areEqual(this.LIZIZ, surfaceView.getParent())) {
                ALogger.e("ttlive_link_ktv", "onLinkerVideoShow video is already shown");
                return;
            }
        } else if (LJ()) {
            ALogger.e("ttlive_link_ktv", "onLinkerVideoShow video is already shown");
            return;
        }
        if (state.LIZ()) {
            return;
        }
        if (z) {
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ2 = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ2 != null && (c0cbiRtcManger = interfaceC314030CCoLIZ2.rtcManger()) != null && !c0cbiRtcManger.LJJLIL() && (interfaceC314030CCoLIZ = C313870CBy.LIZ()) != null && (c0cbiRtcManger2 = interfaceC314030CCoLIZ.rtcManger()) != null) {
                c0cbiRtcManger2.LJJJLZIJ("onSelfVideoShow fallback", true);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onLinkerVideoShow state=");
        sb2.append(state);
        sb2.append(" self=");
        sb2.append(z);
        ALogger.i("ttlive_link_ktv", StringBuilderCache.release(sb2));
        LJII(surfaceView);
        UtilityKotlinExtentionsKt.LJIL(surfaceView);
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, this.LJIIJJI);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ.setClickable(false);
        }
        TimonTransmit.android_view_View_post(this.LIZIZ, new Runnable() { // from class: X.0Plm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                KtvVideoRegionController ktvVideoRegionController = this.a;
                ktvVideoRegionController.LIZIZ.getTop();
                int i = state.LIZ;
                InterfaceC657900PkX interfaceC657900PkX = ktvVideoRegionController.LIZLLL;
                if (interfaceC657900PkX != null) {
                    interfaceC657900PkX.s91(ktvVideoRegionController.LIZIZ.getTop(), i);
                }
            }
        });
    }
}
