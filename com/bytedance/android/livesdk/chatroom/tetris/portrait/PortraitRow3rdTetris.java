package com.bytedance.android.livesdk.chatroom.tetris.portrait;

import X.C1528505rs;
import X.C1534105sm;
import X.C1621630sBy;
import X.C1623106Ha;
import X.C1623706Hg;
import X.C1623806Hh;
import X.C1699506eM;
import X.C277990AoE;
import X.InterfaceC1631406Kf;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.event.HideShortTouchAreaEvent;
import com.bytedance.android.livesdk.chatroom.tetris.portrait.PortraitRow3rdTetris;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class PortraitRow3rdTetris extends LiveTetris implements InterfaceC1631406Kf {
    public boolean A;
    public DataCenter B;
    public ViewGroup o;
    public ViewGroup p;
    public ViewGroup q;
    public ViewGroup r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public WidgetElement f6335t;
    public WidgetElement u;
    public ViewGroup w;
    public C1623106Ha x;
    public boolean y;
    public boolean z;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, CameraPositionSearchWaitTime.DEFAULT));
    public final CompositeDisposable C = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.C.clear();
        this.u = null;
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1534105sm.class, C1623806Hh.class, C1623706Hg.class, HideShortTouchAreaEvent.class});
    }

    public final boolean LJJJJI() {
        ITemplateContext templateContext = LJJIJIIJI().getTemplateContext();
        if (templateContext == null || !templateContext.needHideOldElement(((MiddlewareBaseLayerContext) LJJIJIIJI()).getElementList().getOldBanner())) {
            return false;
        }
        return true;
    }

    public final boolean LJJJJIZL() {
        ITemplateContext templateContext = LJJIJIIJI().getTemplateContext();
        if (templateContext == null || !templateContext.needHideOldElement(((MiddlewareBaseLayerContext) LJJIJIIJI()).getElementList().getOldLongTouch())) {
            return false;
        }
        return true;
    }

    public final boolean LJJJJJ() {
        ITemplateContext templateContext = LJJIJIIJI().getTemplateContext();
        if (templateContext == null || !templateContext.needHideOldElement(((MiddlewareBaseLayerContext) LJJIJIIJI()).getElementList().getOldShortTouch())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.tetris.portrait.PortraitRow3rdTetris.LJJIJLIJ():void");
    }

    public final boolean LJJJJ(boolean z) {
        if (this.z) {
            if (LiveFlavorUtils.isDouyin) {
                return z;
            }
            return false;
        }
        if (LiveFlavorUtils.isDouyin && z) {
            if (C277990AoE.LIZLLL(this.B) || this.A) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        float f;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJJJJJ() && !LJJJJIZL() && !LJJJJI()) {
            ViewGroup viewGroup = null;
            if (event instanceof C1534105sm) {
                ViewGroup viewGroup2 = this.r;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
                } else {
                    viewGroup = viewGroup2;
                }
                if (LJJJJ(((C1534105sm) event).LIZ)) {
                    i = 0;
                } else {
                    i = 4;
                }
                viewGroup.setVisibility(i);
                return;
            }
            if (event instanceof C1623806Hh) {
                ViewGroup viewGroup3 = this.r;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
                } else {
                    viewGroup = viewGroup3;
                }
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06HY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C06HS c06hs = (C06HS) this.a.v.getValue();
                        if (c06hs != null) {
                            PortraitRow3rdTetris portraitRow3rdTetris = this.a;
                            C1623106Ha c1623106Ha = portraitRow3rdTetris.x;
                            if (c1623106Ha == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("bannerViewHolder");
                                c1623106Ha = null;
                            }
                            C1623206Hb.LIZLLL(c1623106Ha, c06hs, portraitRow3rdTetris.z);
                        }
                    }
                });
                return;
            }
            if (event instanceof C1623706Hg) {
                ViewGroup viewGroup4 = this.r;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
                } else {
                    viewGroup = viewGroup4;
                }
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06HZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PortraitRow3rdTetris portraitRow3rdTetris = this.a;
                        if (portraitRow3rdTetris.v.getValue() != null) {
                            C1623106Ha c1623106Ha = portraitRow3rdTetris.x;
                            if (c1623106Ha == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("bannerViewHolder");
                                c1623106Ha = null;
                            }
                            C1623206Hb.LIZJ(c1623106Ha, (C06HS) portraitRow3rdTetris.v.getValue(), portraitRow3rdTetris.z);
                        }
                    }
                });
                return;
            }
            if (!(event instanceof HideShortTouchAreaEvent)) {
                return;
            }
            boolean shouldHideShortTouchAreaEvent = ((HideShortTouchAreaEvent) event).getShouldHideShortTouchAreaEvent();
            View viewLJJIJIIJIL = LJJIJIIJIL();
            if (shouldHideShortTouchAreaEvent) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            viewLJJIJIIJIL.setAlpha(f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r1 == com.bytedance.android.livesdk.chatroom.model.PadOrientation.LANDSCAPE) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJJIL(com.bytedance.android.livesdk.chatroom.tetris.portrait.PortraitRow3rdTetris r14) {
        /*
            X.0rPs r0 = X.C313670CBe.LJ()
            java.lang.Boolean r1 = r0.LLJJIJIIJIL()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r4 = 0
            r9 = r14
            if (r0 != 0) goto L32
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 == 0) goto L87
            com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r9.LJJIJIIJI()
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = (com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) r0
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C1619206Fn.LJIIJJI(r0)
            if (r0 == 0) goto L85
            X.04Zy r0 = r0.mm1()
            if (r0 == 0) goto L85
            java.lang.Object r1 = r0.getValue()
        L2e:
            com.bytedance.android.livesdk.chatroom.model.PadOrientation r0 = com.bytedance.android.livesdk.chatroom.model.PadOrientation.LANDSCAPE
            if (r1 != r0) goto L87
        L32:
            com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement r0 = r9.u
            if (r0 != 0) goto L84
            X.06Bi r0 = X.C1756906nc.LJIILL()
            if (r0 == 0) goto L84
            java.lang.Class r11 = r0.LJIIIZ()
            if (r11 == 0) goto L84
            android.view.ViewGroup r10 = r9.s
            java.lang.String r2 = "mFirstShowHintView"
            if (r10 != 0) goto L4c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r10 = r4
        L4c:
            r8 = 0
            r12 = 1
            r13 = r8
            r14 = r4
            com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement r0 = r9.LJJIL(r10, r11, r12, r13, r14)
            r9.u = r0
            java.lang.Class<com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService> r0 = com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService r1 = (com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService) r1
            if (r1 == 0) goto L84
            com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r9.LJJIJIIJI()
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = (com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) r0
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.getDataCenter()
            X.06XK r1 = r1.provideVSPlayerViewControlService(r0)
            if (r1 == 0) goto L84
            com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl$KEY r5 = com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl.KEY.FirstShowHintAlpha
            com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl$Type r7 = com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl.Type.ALPHA
            com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl$Style r6 = com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl.Style.HIDE
            android.view.ViewGroup r3 = r9.s
            if (r3 != 0) goto L7e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r3 = r4
        L7e:
            r2 = 0
            r9 = r8
            r10 = r8
            r1.LIZLLL(r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L84:
            return
        L85:
            r1 = r4
            goto L2e
        L87:
            com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement r0 = r9.u
            if (r0 == 0) goto L84
            r9.LJJIIZI(r0)
            r9.u = r4
            java.lang.Class<com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService> r0 = com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService r1 = (com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService) r1
            if (r1 == 0) goto L84
            com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r9.LJJIJIIJI()
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = (com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) r0
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.getDataCenter()
            X.06XK r1 = r1.provideVSPlayerViewControlService(r0)
            if (r1 == 0) goto L84
            com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl$KEY r0 = com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl.KEY.FirstShowHintAlpha
            r1.LJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.tetris.portrait.PortraitRow3rdTetris.LJJJIL(com.bytedance.android.livesdk.chatroom.tetris.portrait.PortraitRow3rdTetris):void");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3ed9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.x_2_res_0x7f0a9e9e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.o = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.fqg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.ufo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.q = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.wm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.z1r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.w = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.isi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.s = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._1dy_res_0x7f0ab25e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._1dz_res_0x7f0ab25f);
        if (PadConfigUtils.LIZJ()) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
            LayoutParamExtensionsKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cc2));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
            LayoutParamExtensionsKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cc2));
        }
        ViewGroup viewGroup = this.w;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTaskIndicatorView");
            viewGroup = null;
        }
        ViewGroup viewGroup3 = this.r;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivityBannerView");
        } else {
            viewGroup2 = viewGroup3;
        }
        this.x = new C1623106Ha(viewGroup, viewGroup2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        return viewLIZJ;
    }
}
