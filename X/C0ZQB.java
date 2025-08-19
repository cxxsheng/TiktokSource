package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderController;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderDescView;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderShadowInteractView;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderView;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0ZQB, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZQB implements C0ZQJ, C0ZQI, C0ZQK {
    public final ExtraRenderController LIZ;
    public C903580ZQb LIZIZ;
    public ExtraRenderDescView LIZJ;
    public ExtraRenderView LIZLLL;
    public ExtraRenderShadowInteractView LJ;
    public FrameLayout LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public PlayerMainRenderLayoutConfig LJIIIZ;
    public C0ZQ9 LJIIJ;

    @Override // X.C0ZQJ
    public final View LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.C0ZQJ
    public final void LJIIIIZZ() {
        LJIILL();
    }

    public final int LIZLLL() {
        if (this.LIZ.LJFF.LJ) {
            return C0ZP9.LIZIZ(30.0f);
        }
        return C0ZP9.LIZIZ(44.0f);
    }

    @Override // X.C0ZQJ
    public final boolean LJIILL() {
        LJIJJ(null);
        this.LJI = true;
        View viewLJJII = LJJII();
        if (viewLJJII != null) {
            TimonTransmit.android_view_View_post(viewLJJII, new Runnable() { // from class: X.0ZQD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewParent parent;
                    ViewGroup viewGroup;
                    ViewGroup viewGroup2;
                    ViewGroup viewGroup3;
                    FrameLayout frameLayout;
                    ViewGroup viewGroup4;
                    View selfView;
                    C0ZQF c0zqf;
                    C0ZQB c0zqb = this.a;
                    c0zqb.LJI = false;
                    PlayerExtraRenderInfo playerExtraRenderInfo = c0zqb.LIZ.LJFF;
                    if (playerExtraRenderInfo.LIZJ.LJI) {
                        c0zqb.LJJ("updateViewLayout failed! hidden extra render");
                        return;
                    }
                    if (playerExtraRenderInfo.LIZJ()) {
                        C0ZQB c0zqb2 = this.a;
                        PlayerExtraRenderInfo playerExtraRenderInfo2 = c0zqb2.LIZ.LJFF;
                        if (!playerExtraRenderInfo2.LJI && (c0zqf = playerExtraRenderInfo2.LJFF) != null && c0zqf.LJIIIIZZ) {
                            c0zqb2.LJJ("updateViewLayout failed! horizontal hide");
                            return;
                        }
                    }
                    if (!this.a.LIZIZ()) {
                        this.a.LJJ("updateViewLayout failed! activityIsValid == false");
                        return;
                    }
                    C0ZQB c0zqb3 = this.a;
                    if (c0zqb3.LJII && !c0zqb3.LIZ.LJFF.LIZJ.LIZ.LJ) {
                        c0zqb3.LJJ("updateViewLayout failed! in padAdapter model!");
                        return;
                    }
                    ExtraRenderController extraRenderController = c0zqb3.LIZ;
                    PlayerExtraRenderInfo playerExtraRenderInfo3 = extraRenderController.LJFF;
                    if (!playerExtraRenderInfo3.LJI && !playerExtraRenderInfo3.LJ && !extraRenderController.isGameRoom()) {
                        extraRenderController.LJIIJ = true;
                        this.a.LJJ("updateViewLayout failed! cur controller status not allow crop extra view");
                        return;
                    }
                    C0ZQB c0zqb4 = this.a;
                    c0zqb4.LJJIIJZLJL(c0zqb4.LJIIIZ);
                    C0ZQB c0zqb5 = this.a;
                    c0zqb5.LJJ("attachRenderViewAndDescView start");
                    IRenderView renderView = c0zqb5.LIZ.LIZIZ.getRenderView();
                    if (renderView != null && (selfView = renderView.getSelfView()) != null) {
                        parent = selfView.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof LivePlayerView) && (viewGroup = (ViewGroup) parent) != null) {
                        if (c0zqb5.LIZ.LJFF.LIZJ() && (frameLayout = c0zqb5.LJFF) != null) {
                            ViewParent parent2 = frameLayout.getParent();
                            if ((parent2 instanceof ViewGroup) && (viewGroup4 = (ViewGroup) parent2) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, frameLayout);
                            }
                            viewGroup.addView(frameLayout);
                        }
                        ExtraRenderView extraRenderView = c0zqb5.LIZLLL;
                        if (extraRenderView != null) {
                            ViewParent parent3 = extraRenderView.getParent();
                            if ((parent3 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent3) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, extraRenderView);
                            }
                            extraRenderView.LIZ();
                            ExtraRenderController extraRenderController2 = c0zqb5.LIZ;
                            C0ZP7 c0zp7 = extraRenderController2.LJFF.LIZJ;
                            int i = c0zp7.LIZLLL;
                            int i2 = c0zp7.LJ;
                            int i3 = 2;
                            if (extraRenderController2.LJIIIZ() == 2) {
                                i3 = 3;
                            }
                            extraRenderView.setScaleType(i3);
                            extraRenderView.setVideoSize(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
                            viewGroup.addView(extraRenderView);
                            if (extraRenderView.getVisibility() == 8) {
                                extraRenderView.setVisibility(0);
                            }
                        }
                        ExtraRenderDescView extraRenderDescView = c0zqb5.LIZJ;
                        if (extraRenderDescView != null && extraRenderDescView.getParent() != null) {
                            ViewParent parent4 = extraRenderDescView.getParent();
                            if ((parent4 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent4) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, extraRenderDescView);
                            }
                        }
                        if (c0zqb5.LIZ.LJFF.LIZLLL()) {
                            ExtraRenderDescView extraRenderDescView2 = c0zqb5.LIZJ;
                            if (extraRenderDescView2 != null) {
                                if (c0zqb5.LIZ.LJFF.LJ) {
                                    ExtraRenderView extraRenderView2 = c0zqb5.LIZLLL;
                                    if (extraRenderView2 != null) {
                                        extraRenderView2.addView(extraRenderDescView2, 0);
                                    }
                                } else {
                                    viewGroup.addView(extraRenderDescView2, 0);
                                }
                            }
                            ExtraRenderDescView extraRenderDescView3 = c0zqb5.LIZJ;
                            if (extraRenderDescView3 != null) {
                                extraRenderDescView3.LIZ(c0zqb5.LIZ.LJFF.LJ);
                            }
                        }
                        c0zqb5.LIZIZ = null;
                    }
                    this.a.LJJIIJ();
                    this.a.LJIIIZ(false);
                    this.a.LJIJ();
                    this.a.LJIIIIZZ = false;
                }
            });
            return true;
        }
        this.LJI = false;
        LJJ("updateViewLayout render view post failed!");
        return true;
    }

    public final View LJJII() {
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        if (renderView != null) {
            return renderView.getSelfView();
        }
        return null;
    }

    @Override // X.C0ZQJ
    public final void LJIIL() {
        ExtraRenderView extraRenderView;
        LJJ("onScreenLandscape hide extraRenderView");
        if (!this.LIZ.isGameRoom() && (extraRenderView = this.LIZLLL) != null) {
            extraRenderView.setVisibility(8);
        }
        ExtraRenderDescView extraRenderDescView = this.LIZJ;
        if (extraRenderDescView != null) {
            extraRenderDescView.setVisibility(8);
        }
        LJJI(false);
        LJIIZILJ(true);
    }

    @Override // X.C0ZQI
    public final boolean LJIILLIIL() {
        Context context;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
            if (iLivePlayerHostServiceHostService == null) {
                return false;
            }
            return iLivePlayerHostServiceHostService.isPad();
        }
        callScope.getCallResult();
        ExtraRenderView extraRenderView = this.LIZLLL;
        if (extraRenderView == null || (context = extraRenderView.getContext()) == null || (context.getResources().getConfiguration().screenLayout & 15) < 3) {
            return false;
        }
        return true;
    }

    @Override // X.C0ZQI
    public final void LJIJ() {
        if (this.LIZ.isGameRoom()) {
            return;
        }
        C0ZP4 c0zp4 = this.LIZ.LIZIZ.context().LIZJ;
        LivePlayerScene.LIZ.getClass();
        if (!Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ)) {
            LJJ("player use scene != inner draw, jump syncViewStatusToInteractionView!");
            return;
        }
        View viewLJJII = LJJII();
        if (viewLJJII != null) {
            TimonTransmit.android_view_View_post(viewLJJII, new Runnable() { // from class: X.0ZQC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    int iStatusBarHeight;
                    FrameLayout renderView;
                    ViewGroup viewGroup;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewGroup viewGroup2;
                    View selfView;
                    this.a.LJJ("syncViewStatusToInteractionView start");
                    if (!this.a.LIZIZ()) {
                        this.a.LJJ(" syncViewStatusToInteractionView activityIsValid == false");
                        return;
                    }
                    C0ZQB c0zqb = this.a;
                    boolean z = c0zqb.LIZ.LJFF.LIZJ.LIZ.LJ;
                    ExtraRenderDescView extraRenderDescView = c0zqb.LIZJ;
                    ExtraRenderView extraRenderView = c0zqb.LIZLLL;
                    ExtraRenderShadowInteractView extraRenderShadowInteractView = c0zqb.LJ;
                    if (extraRenderDescView != null && extraRenderView != null && extraRenderShadowInteractView != null) {
                        extraRenderShadowInteractView.setVisibility(extraRenderDescView.getVisibility());
                        IRenderView renderView2 = this.a.LIZ.LIZIZ.getRenderView();
                        Object parent = null;
                        if (renderView2 != null && (selfView = renderView2.getSelfView()) != null) {
                            parent = selfView.getParent();
                        }
                        if ((parent instanceof LivePlayerView) && (view = (View) parent) != null) {
                            C0ZQN c0zqn = this.a.LIZ.LJ;
                            if (c0zqn != null) {
                                iStatusBarHeight = c0zqn.statusBarHeight();
                            } else {
                                iStatusBarHeight = 0;
                            }
                            ViewGroup.LayoutParams layoutParams = extraRenderShadowInteractView.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = view.getWidth();
                                layoutParams.height = view.getHeight();
                            }
                            FrameLayout renderView3 = extraRenderShadowInteractView.getRenderView();
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(extraRenderView.getWidth(), extraRenderView.getHeight());
                            layoutParams2.gravity = 85;
                            layoutParams2.rightMargin = C903550ZPy.LIZJ(extraRenderView);
                            layoutParams2.bottomMargin = C903550ZPy.LIZ(extraRenderView) + iStatusBarHeight;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(renderView3, layoutParams2);
                            if (!Intrinsics.areEqual(renderView3.getParent(), extraRenderShadowInteractView)) {
                                ViewParent parent2 = renderView3.getParent();
                                if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, renderView3);
                                }
                                extraRenderShadowInteractView.addView(renderView3);
                            }
                            View descView = extraRenderShadowInteractView.getDescView();
                            if (z) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, new FrameLayout.LayoutParams(extraRenderDescView.getWidth(), extraRenderDescView.getHeight()));
                                ViewGroup.LayoutParams layoutParams3 = descView.getLayoutParams();
                                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                    marginLayoutParams.topMargin = -iStatusBarHeight;
                                }
                                renderView = extraRenderShadowInteractView.getRenderView();
                            } else {
                                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(extraRenderDescView.getWidth(), extraRenderDescView.getHeight());
                                layoutParams4.topMargin = C903550ZPy.LIZLLL(extraRenderDescView) - iStatusBarHeight;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, layoutParams4);
                                renderView = extraRenderShadowInteractView;
                            }
                            if (!Intrinsics.areEqual(descView.getParent(), renderView)) {
                                ViewParent parent3 = descView.getParent();
                                if ((parent3 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent3) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, descView);
                                }
                                renderView.addView(descView);
                            }
                            extraRenderShadowInteractView.setDescInfo(this.a.LIZ.LJFF.LIZLLL);
                            this.a.LJJ("syncViewStatusToInteractionView end");
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("syncViewStatusToInteractionView failed! null descView");
                    sb.append(extraRenderDescView);
                    sb.append(" renderView");
                    sb.append(extraRenderView);
                    sb.append(" shadowInteractView");
                    sb.append(extraRenderShadowInteractView);
                    c0zqb.LJJ(StringBuilderCache.release(sb));
                }
            });
        } else {
            LJJ("syncViewStatusToInteractionView failed!");
        }
    }

    public final int LJIL() {
        C0ZP4 c0zp4 = this.LIZ.LIZIZ.context().LIZJ;
        LivePlayerScene.LIZ.getClass();
        if (Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ)) {
            if (LJIILLIIL()) {
                return C0ZP9.LIZIZ(66.0f);
            }
            return C0ZP9.LIZIZ(54.0f);
        }
        return this.LIZ.LJFF.LIZJ.LJFF.bottom;
    }

    @Override // X.C0ZQJ
    public final void LIZ() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide extraRenderView@");
        ExtraRenderView extraRenderView = this.LIZLLL;
        if (extraRenderView != null) {
            numValueOf = Integer.valueOf(extraRenderView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LJJ(StringBuilderCache.release(sb));
        ExtraRenderView extraRenderView2 = this.LIZLLL;
        if (extraRenderView2 != null) {
            extraRenderView2.setVisibility(8);
        }
        if (this.LIZ.LJFF.LJ) {
            ExtraRenderDescView extraRenderDescView = this.LIZJ;
            if (extraRenderDescView != null) {
                extraRenderDescView.setVisibility(8);
            }
            ExtraRenderDescView extraRenderDescView2 = this.LIZJ;
            if (extraRenderDescView2 != null) {
                extraRenderDescView2.LIZJ();
            }
        }
        if (this.LIZ.isGameRoom()) {
            FrameLayout frameLayout = this.LJFF;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            C0ZQ9 c0zq9 = this.LJIIJ;
            int i = c0zq9.LIZ;
            int i2 = c0zq9.LIZIZ;
            int i3 = c0zq9.LIZJ;
            int i4 = c0zq9.LIZLLL;
            int i5 = c0zq9.LJ;
            int i6 = c0zq9.LJFF;
            int i7 = c0zq9.LJI;
            int i8 = c0zq9.LJII;
            boolean z = c0zq9.LJIIIIZZ;
            int i9 = c0zq9.LJIIJ;
            Rect rect = c0zq9.LJIIJJI;
            c0zq9.getClass();
            this.LJIIJ = new C0ZQ9(i, i2, i3, i4, i5, i6, i7, i8, z, false, i9, rect);
        }
        LJJI(false);
        LJIJ();
        this.LIZIZ = null;
    }

    public final boolean LIZIZ() {
        Context context;
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        Activity activity = null;
        if (renderView != null) {
            context = renderView.getContext();
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        if (activity == null) {
            return true;
        }
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activityIsValid is false! activity :");
        sb.append(activity);
        sb.append(", is finish : ");
        sb.append(Boolean.valueOf(activity.isFinishing()));
        sb.append(", is destroy : ");
        sb.append(activity.isDestroyed());
        LJJ(StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.C0ZQJ
    public final void LJIILIIL() {
        ExtraRenderDescView extraRenderDescView;
        LJJ("onScreenPortrait show extraRenderView");
        ExtraRenderController extraRenderController = this.LIZ;
        if (extraRenderController.LJFF.LIZJ.LJI) {
            C0ZQN c0zqn = extraRenderController.LJ;
            if (c0zqn != null && c0zqn.LIZIZ() && !this.LIZ.LJFF.LJ && (extraRenderDescView = this.LIZJ) != null && extraRenderDescView.getVisibility() == 8) {
                ExtraRenderDescView extraRenderDescView2 = this.LIZJ;
                if (extraRenderDescView2 != null) {
                    extraRenderDescView2.setVisibility(0);
                }
                LJIJ();
            }
            LJJ("show extraRenderView failed! cur must hidden it!");
            return;
        }
        ExtraRenderView extraRenderView = this.LIZLLL;
        if (extraRenderView != null) {
            extraRenderView.setVisibility(0);
        }
        ExtraRenderDescView extraRenderDescView3 = this.LIZJ;
        if (extraRenderDescView3 != null) {
            extraRenderDescView3.setVisibility(0);
        }
        LJJI(true);
        LJIJ();
    }

    @Override // X.C0ZQJ
    public final boolean LJIILJJIL() {
        View selfView;
        ViewParent parent;
        ExtraRenderView extraRenderView = this.LIZLLL;
        if (extraRenderView == null) {
            return true;
        }
        if (this.LJII) {
            return false;
        }
        if (extraRenderView.getVisibility() == 8) {
            return true;
        }
        if (this.LJI) {
            return false;
        }
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        ViewParent parent2 = null;
        if (renderView == null || (selfView = renderView.getSelfView()) == null || (parent = selfView.getParent()) == null) {
            return false;
        }
        ExtraRenderView extraRenderView2 = this.LIZLLL;
        if (extraRenderView2 != null) {
            parent2 = extraRenderView2.getParent();
        }
        return !Intrinsics.areEqual(parent2, parent);
    }

    @Override // X.C0ZQI
    public final void LJIJJLI() {
        if (this.LIZ.isGameRoom() || !LJIILLIIL()) {
            return;
        }
        PlayerExtraRenderInfo playerExtraRenderInfo = this.LIZ.LJFF;
        if (playerExtraRenderInfo.LJI) {
            return;
        }
        if (playerExtraRenderInfo.LJ) {
            ExtraRenderView extraRenderView = this.LIZLLL;
            if (extraRenderView != null && extraRenderView.getVisibility() == 8) {
                LJJ("padLandscapeLayoutStatusCheck, extra view need show!");
                LJIILL();
                ExtraRenderView extraRenderView2 = this.LIZLLL;
                if (extraRenderView2 != null) {
                    extraRenderView2.setVisibility(0);
                }
                ExtraRenderDescView extraRenderDescView = this.LIZJ;
                if (extraRenderDescView != null) {
                    extraRenderDescView.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        ExtraRenderView extraRenderView3 = this.LIZLLL;
        if (extraRenderView3 == null || extraRenderView3.getVisibility() != 0) {
            return;
        }
        LJJ("padLandscapeLayoutStatusCheck, extra view need gone!");
        ExtraRenderView extraRenderView4 = this.LIZLLL;
        if (extraRenderView4 == null) {
            return;
        }
        extraRenderView4.setVisibility(8);
    }

    public final void LJJIIJ() {
        String str;
        View selfView;
        FrameLayout renderViewWrapper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRenderViewAndDescLayoutParams for ");
        if (this.LIZ.LJFF.LIZJ()) {
            str = "game";
        } else {
            str = "ugc";
        }
        sb.append(str);
        sb.append(", extra view info : ");
        sb.append(this.LIZ.LJFF.LIZJ);
        LJJ(StringBuilderCache.release(sb));
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        if (renderView != null && (selfView = renderView.getSelfView()) != null) {
            if (this.LIZ.LJFF.LIZJ()) {
                if (this.LJIIIIZZ) {
                    this.LIZ.LJIIJJI();
                    return;
                }
                return;
            }
            if (this.LIZ.LJFF.LIZLLL()) {
                ExtraRenderView extraRenderView = this.LIZLLL;
                if (extraRenderView != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 85;
                    layoutParams.rightMargin = C0ZP9.LIZIZ(13.0f);
                    layoutParams.bottomMargin = LJIL();
                    this.LIZ.LJFF.LIZJ.LJFF.right = layoutParams.rightMargin;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(extraRenderView, layoutParams);
                }
                LJJI(true);
            }
            ExtraRenderView extraRenderView2 = this.LIZLLL;
            if (extraRenderView2 != null && (renderViewWrapper = extraRenderView2.getRenderViewWrapper()) != null) {
                C0ZP7 c0zp7 = this.LIZ.LJFF.LIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(renderViewWrapper, new LinearLayout.LayoutParams(c0zp7.LIZIZ, c0zp7.LIZJ));
            }
            if (this.LIZ.LJFF.LIZLLL()) {
                if (this.LIZ.LJFF.LJ) {
                    int iLIZLLL = LIZLLL();
                    int i = this.LIZ.LJFF.LIZJ.LIZIZ;
                    ExtraRenderDescView extraRenderDescView = this.LIZJ;
                    if (extraRenderDescView != null) {
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i, iLIZLLL);
                        layoutParams2.bottomMargin = -C0ZP9.LIZIZ(4.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(extraRenderDescView, layoutParams2);
                    }
                    this.LIZ.LJFF.LJII = iLIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("layout desc view on extra render view, width : ");
                    sb2.append(this.LIZ.LJFF.LIZJ.LIZIZ);
                    sb2.append(" , height : ");
                    sb2.append(iLIZLLL);
                    LJJ(StringBuilderCache.release(sb2));
                    return;
                }
                int iLIZLLL2 = LIZLLL();
                int bottom = selfView.getBottom() - C0ZP9.LIZIZ(8.0f);
                ExtraRenderDescView extraRenderDescView2 = this.LIZJ;
                if (extraRenderDescView2 != null) {
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(selfView.getWidth(), iLIZLLL2);
                    layoutParams3.topMargin = bottom;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(extraRenderDescView2, layoutParams3);
                }
                this.LIZ.LJFF.LJII = iLIZLLL2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("layout desc view on main render view , width : ");
                sb3.append(selfView.getWidth());
                sb3.append(" , height : ");
                sb3.append(iLIZLLL2);
                sb3.append(", render view bottom : ");
                sb3.append(selfView.getBottom());
                sb3.append(", top margin : ");
                sb3.append(bottom);
                LJJ(StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        LJJ("attachRenderView failed! null render view");
    }

    public final void LJJ(String str) {
        this.LIZ.LJJ(str, false);
    }

    @Override // X.C0ZQK
    public final void LJIIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FrameLayout frameLayout = this.LJFF;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            frameLayout.addView(view, -1, -1);
        }
    }

    public C0ZQB(ExtraRenderController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        Boolean bool = Boolean.FALSE;
        new Pair(bool, bool);
        this.LJIIJ = new C0ZQ9(0, 0, 0, 0, 0, 0, 0, 0, false, false, 0, 4095);
    }

    @Override // X.C0ZQI
    public final void LJI(C903580ZQb desInfo) {
        String str;
        Intrinsics.checkNotNullParameter(desInfo, "desInfo");
        if (desInfo.LIZLLL.length() == 0) {
            return;
        }
        String str2 = desInfo.LIZLLL;
        C903580ZQb c903580ZQb = this.LIZIZ;
        if (c903580ZQb != null) {
            str = c903580ZQb.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            return;
        }
        PlayerExtraRenderInfo playerExtraRenderInfo = this.LIZ.LJFF;
        if ((!playerExtraRenderInfo.LJI && !playerExtraRenderInfo.LJ) || playerExtraRenderInfo.LIZJ.LJI) {
            return;
        }
        ExtraRenderDescView extraRenderDescView = this.LIZJ;
        if (extraRenderDescView != null) {
            extraRenderDescView.setVisibility(0);
        }
        ExtraRenderDescView extraRenderDescView2 = this.LIZJ;
        if (extraRenderDescView2 != null && extraRenderDescView2.LIZIZ(desInfo)) {
            LJJ("renderRoomDesInfo success!");
            this.LIZIZ = desInfo;
            ExtraRenderShadowInteractView extraRenderShadowInteractView = this.LJ;
            if (extraRenderShadowInteractView != null) {
                extraRenderShadowInteractView.setDescInfo(desInfo);
            }
            LJIJ();
        }
    }

    @Override // X.C0ZQI
    public final void LJIIIZ(boolean z) {
        if (this.LIZ.isGameRoom() || !LJIILLIIL()) {
            return;
        }
        PlayerExtraRenderInfo playerExtraRenderInfo = this.LIZ.LJFF;
        if (!playerExtraRenderInfo.LJI) {
            return;
        }
        if (playerExtraRenderInfo.LJ) {
            if (this.LJII) {
                ExtraRenderView extraRenderView = this.LIZLLL;
                if (extraRenderView != null) {
                    extraRenderView.setVisibility(0);
                }
                ExtraRenderDescView extraRenderDescView = this.LIZJ;
                if (extraRenderDescView != null) {
                    extraRenderDescView.setVisibility(0);
                }
                this.LJII = false;
                return;
            }
            return;
        }
        if (this.LJI) {
            return;
        }
        if (z) {
            View viewLJJII = LJJII();
            if (viewLJJII != null) {
                TimonTransmit.android_view_View_post(viewLJJII, new Runnable() { // from class: X.0ZQM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0ZQB.LJJIFFI(this.a);
                    }
                });
                return;
            } else {
                this.LJII = false;
                return;
            }
        }
        LJJIFFI(this);
    }

    @Override // X.C0ZQI
    public final void LJIIZILJ(boolean z) {
        FrameLayout renderView;
        ViewGroup viewGroup;
        View descView;
        ViewGroup viewGroup2;
        ExtraRenderView extraRenderView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroyInteractShadowView interactShadowView@");
        ExtraRenderShadowInteractView extraRenderShadowInteractView = this.LJ;
        Integer numValueOf = null;
        if (extraRenderShadowInteractView != null) {
            numValueOf = Integer.valueOf(extraRenderShadowInteractView.hashCode());
        }
        sb.append(numValueOf);
        LJJ(StringBuilderCache.release(sb));
        if (!z && (extraRenderView = this.LIZLLL) != null) {
            extraRenderView.setVisibility(8);
        }
        ExtraRenderDescView extraRenderDescView = this.LIZJ;
        if (extraRenderDescView != null) {
            extraRenderDescView.setVisibility(8);
        }
        ExtraRenderShadowInteractView extraRenderShadowInteractView2 = this.LJ;
        if (extraRenderShadowInteractView2 != null && (descView = extraRenderShadowInteractView2.getDescView()) != null) {
            ViewParent parent = descView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, descView);
            }
        }
        ExtraRenderShadowInteractView extraRenderShadowInteractView3 = this.LJ;
        if (extraRenderShadowInteractView3 != null && (renderView = extraRenderShadowInteractView3.getRenderView()) != null) {
            ViewParent parent2 = renderView.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, renderView);
            }
        }
    }

    public final void LJJI(boolean z) {
        int i;
        if (z) {
            i = this.LIZ.LJFF.LIZJ.LIZIZ;
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyPublicScreenUpdate width : ");
        sb.append(i);
        LJJ(StringBuilderCache.release(sb));
        if (z) {
            if (this.LIZLLL != null) {
                this.LIZ.LJJIII().LIZ.setValue(Integer.valueOf(i));
                return;
            }
            return;
        }
        this.LIZ.LJJIII().LIZ.setValue(Integer.valueOf(i));
    }

    public static final void LJJIFFI(C0ZQB c0zqb) {
        View selfView;
        View view;
        ExtraRenderView extraRenderView;
        ExtraRenderDescView extraRenderDescView;
        View selfView2;
        IRenderView renderView = c0zqb.LIZ.LIZIZ.getRenderView();
        if (renderView != null && (selfView = renderView.getSelfView()) != null) {
            int bottom = selfView.getBottom();
            IRenderView renderView2 = c0zqb.LIZ.LIZIZ.getRenderView();
            Object parent = null;
            if (renderView2 != null && (selfView2 = renderView2.getSelfView()) != null) {
                parent = selfView2.getParent();
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                if (view.getBottom() - bottom < c0zqb.LIZ.LJFF.LIZJ.LIZJ + c0zqb.LIZLLL() + C0ZP9.LIZIZ(5.0f) + c0zqb.LJIL()) {
                    if (c0zqb.LJII && (extraRenderView = c0zqb.LIZLLL) != null && extraRenderView.getVisibility() == 8 && (extraRenderDescView = c0zqb.LIZJ) != null && extraRenderDescView.getVisibility() == 8) {
                        return;
                    }
                    c0zqb.LJJ("padLayoutInspect,  gone extra render view!");
                    ExtraRenderView extraRenderView2 = c0zqb.LIZLLL;
                    if (extraRenderView2 != null) {
                        extraRenderView2.setVisibility(8);
                    }
                    ExtraRenderDescView extraRenderDescView2 = c0zqb.LIZJ;
                    if (extraRenderDescView2 != null) {
                        extraRenderDescView2.setVisibility(8);
                    }
                    c0zqb.LJII = true;
                } else {
                    if (!c0zqb.LJII) {
                        return;
                    }
                    c0zqb.LJJ("padLayoutInspect, restore extra render view, forceReCrop()!");
                    ExtraRenderView extraRenderView3 = c0zqb.LIZLLL;
                    if (extraRenderView3 != null) {
                        extraRenderView3.setVisibility(0);
                    }
                    ExtraRenderDescView extraRenderDescView3 = c0zqb.LIZJ;
                    if (extraRenderDescView3 != null) {
                        extraRenderDescView3.setVisibility(0);
                    }
                    c0zqb.LJII = false;
                    C0ZQE c0zqe = (C0ZQE) c0zqb.LIZ.LJIIIZ.getValue();
                    C0ZQF c0zqf = c0zqe.LIZ.LJFF.LJFF;
                    if (c0zqf != null) {
                        C0ZQE.LJ(c0zqe, c0zqf, false, true, null, 10);
                    }
                }
                c0zqb.LJJIIJ();
            }
        }
    }

    @Override // X.C0ZQJ
    public final void LJIJJ(Context context) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Context context2;
        if (this.LIZLLL != null) {
            return;
        }
        this.LJIIIIZZ = true;
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        Integer numValueOf4 = null;
        if ((renderView == null || renderView.getContext() == null) && context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render view context is null!! use context");
            sb.append(context);
            sb.append(" from param");
            LJJ(StringBuilderCache.release(sb));
        }
        IRenderView renderView2 = this.LIZ.LIZIZ.getRenderView();
        if (renderView2 != null && (context2 = renderView2.getContext()) != null) {
            context = context2;
        } else if (context == null) {
            LJJ("create failed! render view context is null!");
            return;
        }
        ExtraRenderView extraRenderView = new ExtraRenderView(context, this.LIZ);
        extraRenderView.setVisibility(8);
        this.LIZLLL = extraRenderView;
        ExtraRenderDescView extraRenderDescView = new ExtraRenderDescView(context);
        extraRenderDescView.setVisibility(8);
        this.LIZJ = extraRenderDescView;
        this.LJ = new ExtraRenderShadowInteractView(context, this.LIZ);
        if (this.LIZ.isGameRoom()) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setVisibility(8);
            this.LJFF = frameLayout;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create extraRenderView@");
        ExtraRenderView extraRenderView2 = this.LIZLLL;
        if (extraRenderView2 != null) {
            numValueOf = Integer.valueOf(extraRenderView2.hashCode());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(", renderDesView@");
        ExtraRenderDescView extraRenderDescView2 = this.LIZJ;
        if (extraRenderDescView2 != null) {
            numValueOf2 = Integer.valueOf(extraRenderDescView2.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        sb2.append(", interactShadowView@");
        ExtraRenderShadowInteractView extraRenderShadowInteractView = this.LJ;
        if (extraRenderShadowInteractView != null) {
            numValueOf3 = Integer.valueOf(extraRenderShadowInteractView.hashCode());
        } else {
            numValueOf3 = null;
        }
        sb2.append(numValueOf3);
        sb2.append(", backgroundView@");
        FrameLayout frameLayout2 = this.LJFF;
        if (frameLayout2 != null) {
            numValueOf4 = Integer.valueOf(frameLayout2.hashCode());
        }
        sb2.append(numValueOf4);
        sb2.append(", validContext : ");
        sb2.append(context);
        LJJ(StringBuilderCache.release(sb2));
    }

    public final void LJJIII(C0ZQ9 c0zq9) {
        int i;
        if (c0zq9 != null && !Intrinsics.areEqual(this.LJIIJ, c0zq9)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apply config\n");
            sb.append(this.LJIIIZ);
            sb.append('\n');
            sb.append(c0zq9);
            LJJ(StringBuilderCache.release(sb));
            this.LJIIJ = c0zq9;
            this.LIZ.LJJIII().LIZ.setValue(Integer.valueOf(c0zq9.LIZ));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c0zq9.LIZ, c0zq9.LIZIZ);
            layoutParams.gravity = c0zq9.LIZJ;
            layoutParams.leftMargin = c0zq9.LIZLLL;
            layoutParams.topMargin = c0zq9.LJ;
            FrameLayout frameLayout = this.LJFF;
            int i2 = 0;
            if (frameLayout != null) {
                if (c0zq9.LJIIIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                    if (frameLayout.getVisibility() == 8) {
                        frameLayout.setVisibility(0);
                    }
                } else {
                    frameLayout.setVisibility(8);
                }
            }
            ExtraRenderView extraRenderView = this.LIZLLL;
            if (extraRenderView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(extraRenderView, layoutParams);
                extraRenderView.setScaleType(c0zq9.LJIIJ);
                FrameLayout renderViewWrapper = extraRenderView.getRenderViewWrapper();
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(c0zq9.LJFF, c0zq9.LJI);
                layoutParams2.gravity = c0zq9.LJII;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(renderViewWrapper, layoutParams2);
                if (c0zq9.LJIIIIZZ) {
                    FrameLayout renderViewWrapper2 = extraRenderView.getRenderViewWrapper();
                    renderViewWrapper2.setOutlineProvider(new C0ZQH(extraRenderView));
                    renderViewWrapper2.setClipToOutline(true);
                } else {
                    extraRenderView.getRenderViewWrapper().setClipToOutline(false);
                }
                if (extraRenderView.getVisibility() == 8) {
                    extraRenderView.setVisibility(0);
                }
            }
            int i3 = c0zq9.LJ;
            if (i3 > 0) {
                if (c0zq9.LIZJ == 3) {
                    i = c0zq9.LIZIZ;
                } else {
                    i = c0zq9.LJI;
                }
                i2 = i3 + i;
            }
            this.LIZ.LJJIII().LJFF.setValue(Integer.valueOf(i2));
        }
    }

    @Override // X.C0ZQK
    public final PlayerMainApplyConfig LJII(PlayerMainRenderLayoutConfig mainConfig) {
        boolean z;
        float fFloatValue;
        int iRoundToInt;
        FrameLayout frameLayout;
        PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig;
        boolean z2;
        float fLIZIZ;
        PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig2;
        Intrinsics.checkNotNullParameter(mainConfig, "mainConfig");
        Float fValueOf = Float.valueOf(mainConfig.LJFF);
        float fFloatValue2 = fValueOf.floatValue();
        boolean z3 = true;
        if (!Float.isNaN(fFloatValue2) && fFloatValue2 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            fValueOf = null;
        }
        float fFloatValue3 = 1.0f;
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        PlayerExtraRenderInfo playerExtraRenderInfo = this.LIZ.LJFF;
        if (mainConfig.LJ) {
            int i = mainConfig.LIZIZ - mainConfig.LIZJ;
            if (playerExtraRenderInfo.LIZIZ()) {
                fLIZIZ = mainConfig.LIZ / 3.0f;
            } else {
                fLIZIZ = (mainConfig.LIZ / 4.0f) + C0ZP9.LIZIZ(48);
            }
            float f = i - fLIZIZ;
            int iRoundToInt2 = mainConfig.LIZ;
            if (iRoundToInt2 * fFloatValue > f) {
                FrameLayout frameLayout2 = this.LJFF;
                if ((frameLayout2 == null || frameLayout2.getChildCount() != 0) && ((playerMainRenderLayoutConfig2 = this.LJIIIZ) == null || playerMainRenderLayoutConfig2.LJ)) {
                    z3 = false;
                }
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt((mainConfig.LIZ * 3) / 4.0f);
            } else {
                z3 = false;
            }
            return new PlayerMainApplyConfig(0, 3, iRoundToInt2, MathKt__MathJVMKt.roundToInt(iRoundToInt2 * fFloatValue), z3, false, 0, null, 224);
        }
        C0ZP7 c0zp7 = playerExtraRenderInfo.LIZJ;
        Float fValueOf2 = Float.valueOf(c0zp7.LJ / c0zp7.LIZLLL);
        if (!Float.isNaN(fValueOf2.floatValue())) {
            fFloatValue3 = fValueOf2.floatValue();
        }
        float f2 = mainConfig.LIZ;
        float f3 = f2 / 4.0f;
        float f4 = f2 - f3;
        float f5 = mainConfig.LIZIZ;
        float f6 = f5 / f4;
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(f5 / fFloatValue);
        int i2 = mainConfig.LIZ - iRoundToInt3;
        if (fFloatValue > f6 && i2 > f3) {
            if (playerExtraRenderInfo.LIZIZ()) {
                f3 = mainConfig.LIZIZ / fFloatValue3;
            }
            if (iRoundToInt3 + f3 < mainConfig.LIZ) {
                iRoundToInt = ((mainConfig.LIZ - iRoundToInt3) - MathKt__MathJVMKt.roundToInt(f3)) / 2;
            }
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(iRoundToInt3 * fFloatValue);
            frameLayout = this.LJFF;
            if ((frameLayout == null && frameLayout.getChildCount() == 0) || ((playerMainRenderLayoutConfig = this.LJIIIZ) != null && playerMainRenderLayoutConfig.LJ)) {
                z2 = true;
            }
            return new PlayerMainApplyConfig(iRoundToInt, 19, iRoundToInt3, iRoundToInt4, z2, false, 0, null, 224);
        }
        iRoundToInt3 = MathKt__MathJVMKt.roundToInt(f4);
        iRoundToInt = 0;
        int iRoundToInt42 = MathKt__MathJVMKt.roundToInt(iRoundToInt3 * fFloatValue);
        frameLayout = this.LJFF;
        z2 = frameLayout == null ? false : false;
        return new PlayerMainApplyConfig(iRoundToInt, 19, iRoundToInt3, iRoundToInt42, z2, false, 0, null, 224);
    }

    @Override // X.C0ZQK
    public final PlayerMainApplyConfig LJIIJJI(PlayerMainRenderLayoutConfig mainConfig) {
        boolean z;
        float fFloatValue;
        boolean z2;
        float fFloatValue2;
        int iRoundToInt;
        int iRoundToInt2;
        boolean z3;
        Intrinsics.checkNotNullParameter(mainConfig, "mainConfig");
        Float fValueOf = Float.valueOf(mainConfig.LJFF);
        float fFloatValue3 = fValueOf.floatValue();
        int iRoundToInt3 = 0;
        if (!Float.isNaN(fFloatValue3) && fFloatValue3 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ExtraRenderController extraRenderController = this.LIZ;
        PlayerExtraRenderInfo playerExtraRenderInfo = extraRenderController.LJFF;
        if (extraRenderController.LJIIIZ() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0ZPO c0zpoLIZ = playerExtraRenderInfo.LIZ(z2);
        Float fValueOf2 = Float.valueOf((c0zpoLIZ.LIZLLL * fFloatValue) / c0zpoLIZ.LIZJ);
        float fFloatValue4 = fValueOf2.floatValue();
        if (!Float.isNaN(fFloatValue4) && fFloatValue4 > 0.0f) {
            fFloatValue2 = fValueOf2.floatValue();
        } else {
            fFloatValue2 = 1.7777778f;
        }
        if (mainConfig.LJ) {
            int i = mainConfig.LIZIZ - mainConfig.LIZJ;
            int iRoundToInt4 = mainConfig.LIZ;
            float f = iRoundToInt4;
            float f2 = i - (f / 2.0f);
            int iRoundToInt5 = MathKt__MathJVMKt.roundToInt(f * fFloatValue);
            if (iRoundToInt5 > f2) {
                if (this.LIZ.LJIIIZ() == 4) {
                    iRoundToInt5 = MathKt__MathJVMKt.roundToInt(mainConfig.LIZ * ((fFloatValue * fFloatValue2) / (fFloatValue2 + fFloatValue)));
                    iRoundToInt4 = MathKt__MathJVMKt.roundToInt(iRoundToInt5 / fFloatValue);
                }
                z3 = true;
            } else {
                z3 = false;
            }
            return new PlayerMainApplyConfig(0, 3, iRoundToInt4, iRoundToInt5, false, z3, 0, null, 192);
        }
        float f3 = mainConfig.LIZIZ / mainConfig.LIZ;
        if (this.LIZ.LJIIIZ() == 3) {
            if (fFloatValue > f3) {
                iRoundToInt = mainConfig.LIZIZ;
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(iRoundToInt / fFloatValue);
                iRoundToInt3 = (mainConfig.LIZ - iRoundToInt2) / 2;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(mainConfig.LIZ * fFloatValue);
                iRoundToInt2 = mainConfig.LIZ;
            }
        } else {
            float f4 = (fFloatValue * fFloatValue2) / (fFloatValue2 + fFloatValue);
            if (f4 > f3) {
                iRoundToInt = mainConfig.LIZIZ;
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(iRoundToInt / fFloatValue);
                iRoundToInt3 = MathKt__MathJVMKt.roundToInt((mainConfig.LIZ - (mainConfig.LIZIZ / f4)) / 2);
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(mainConfig.LIZ * f4);
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(iRoundToInt / fFloatValue);
            }
        }
        return new PlayerMainApplyConfig(iRoundToInt3, 19, iRoundToInt2, iRoundToInt, false, false, 0, null, 224);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0116 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0187 A[PHI: r2 r3 r10 r12 r15 r16
      0x0187: PHI (r2v39 int) = (r2v41 int), (r2v44 int) binds: [B:33:0x00ee, B:49:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r3v23 int) = (r3v34 int), (r3v41 int) binds: [B:33:0x00ee, B:49:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r10v11 int) = (r10v13 int), (r10v17 int) binds: [B:33:0x00ee, B:49:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r12v13 int) = (r12v15 int), (r12v18 int) binds: [B:33:0x00ee, B:49:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r15v5 int) = (r15v7 int), (r15v9 int) binds: [B:33:0x00ee, B:49:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r16v7 int) = (r16v9 int), (r16v16 int) binds: [B:33:0x00ee, B:49:0x0180] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig r21) {
        /*
            Method dump skipped, instructions count: 1132
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZQB.LJJIIJZLJL(com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig):void");
    }

    @Override // X.C0ZQK
    public final void LJ(PlayerMainRenderLayoutConfig mainConfig, C0ZQ9 c0zq9) {
        Intrinsics.checkNotNullParameter(mainConfig, "mainConfig");
        if (c0zq9 == null) {
            this.LJIIIZ = mainConfig;
            LJJIIJZLJL(mainConfig);
        } else {
            LJJIII(c0zq9);
        }
    }

    @Override // X.C0ZQI
    public final ExtraRenderShadowInteractView LJFF(Context context, C1926707Zu outerClickListener) {
        ExtraRenderView extraRenderView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(outerClickListener, "outerClickListener");
        if (context != null) {
            LJIJJ(context);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createInteractShadowView interactShadowView@");
        ExtraRenderShadowInteractView extraRenderShadowInteractView = this.LJ;
        Integer numValueOf = null;
        if (extraRenderShadowInteractView != null) {
            numValueOf = Integer.valueOf(extraRenderShadowInteractView.hashCode());
        }
        sb.append(numValueOf);
        LJJ(StringBuilderCache.release(sb));
        ExtraRenderShadowInteractView extraRenderShadowInteractView2 = this.LJ;
        if (extraRenderShadowInteractView2 != null) {
            ViewParent parent = extraRenderShadowInteractView2.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, extraRenderShadowInteractView2);
            }
            extraRenderShadowInteractView2.setOuterClickListener(outerClickListener);
        }
        if (this.LIZ.LJFF.LIZLLL()) {
            LJIJ();
        }
        if (!this.LIZ.LJFF.LIZJ.LJI && !LJIILLIIL() && (extraRenderView = this.LIZLLL) != null) {
            extraRenderView.setVisibility(0);
        }
        return this.LJ;
    }

    @Override // X.C0ZQJ
    public final void LJIJI(boolean z, boolean z2) {
        Integer numValueOf;
        boolean z3;
        ExtraRenderDescView extraRenderDescView;
        FrameLayout frameLayout;
        ExtraRenderDescView extraRenderDescView2;
        if (!z2) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invisible extraRenderView@");
        ExtraRenderView extraRenderView = this.LIZLLL;
        if (extraRenderView != null) {
            numValueOf = Integer.valueOf(extraRenderView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LJJ(StringBuilderCache.release(sb));
        ExtraRenderView extraRenderView2 = this.LIZLLL;
        if (extraRenderView2 != null && extraRenderView2.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && !z) {
            ExtraRenderView extraRenderView3 = this.LIZLLL;
            if (extraRenderView3 != null) {
                extraRenderView3.setVisibility(4);
            }
            if (this.LIZ.LJFF.LJ && (extraRenderDescView2 = this.LIZJ) != null) {
                extraRenderDescView2.setVisibility(4);
            }
        } else {
            ExtraRenderView extraRenderView4 = this.LIZLLL;
            if (extraRenderView4 != null && extraRenderView4.getVisibility() == 4 && z) {
                ExtraRenderView extraRenderView5 = this.LIZLLL;
                if (extraRenderView5 != null) {
                    extraRenderView5.setVisibility(0);
                }
                if (this.LIZ.LJFF.LJ && (extraRenderDescView = this.LIZJ) != null) {
                    extraRenderDescView.setVisibility(0);
                }
            }
        }
        if (this.LJIIJ.LJIIIZ) {
            FrameLayout frameLayout2 = this.LJFF;
            if (frameLayout2 != null && frameLayout2.getVisibility() == 0 && !z) {
                FrameLayout frameLayout3 = this.LJFF;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(4);
                    return;
                }
                return;
            }
            FrameLayout frameLayout4 = this.LJFF;
            if (frameLayout4 == null || frameLayout4.getVisibility() != 4 || !z || (frameLayout = this.LJFF) == null) {
                return;
            }
            frameLayout.setVisibility(0);
        }
    }
}
