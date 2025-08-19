package X;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.experiment.FeedAdCleanModeSetting;
import com.ss.android.ugc.aweme.feed.experiment.MannorComponentsEnterClearHandleAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.192R, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C192R implements C192T {
    public final View a;
    public final MannorVideoComponent b;
    public final C192T c;
    public Context d;
    public Aweme e;
    public C215161192e f;
    public RelativeLayout g;
    public View h;
    public FrameLayout i;
    public InterfaceC877700YOn j;
    public boolean k;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public String f4486m;
    public Animator n;
    public boolean o;

    @Override // X.C192T
    public final void LJJJJZ() {
    }

    @Override // X.C192T
    public final boolean p() {
        if (this.l) {
            C192T c192t = this.c;
            if (c192t != null) {
                return c192t.p();
            }
            return false;
        }
        return this.o;
    }

    @Override // X.C192T
    public final void f0() {
        InterfaceC877700YOn interfaceC877700YOnLJIIJ;
        View viewRealView;
        InterfaceC215114190j interfaceC215114190j;
        InterfaceC21506818zP interfaceC21506818zPLIZLLL;
        this.l = true;
        this.k = false;
        this.f4486m = "";
        C192T c192t = this.c;
        if (c192t != null) {
            c192t.f0();
        }
        MannorVideoComponent mannorVideoComponent = this.b;
        FrameLayout frameLayout = null;
        if (mannorVideoComponent != null && (interfaceC215114190j = mannorVideoComponent.B) != null && (interfaceC21506818zPLIZLLL = interfaceC215114190j.LIZLLL("1256")) != null && interfaceC21506818zPLIZLLL.LJIIZILJ() == null) {
            interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ();
        } else {
            interfaceC877700YOnLJIIJ = null;
        }
        this.j = interfaceC877700YOnLJIIJ;
        if (interfaceC877700YOnLJIIJ != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
            this.h = viewRealView;
            View view = this.a;
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0u_res_0x7f0a0485);
            }
            this.i = frameLayout;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            FrameLayout frameLayout2 = this.i;
            if (frameLayout2 != null) {
                frameLayout2.addView(this.h);
            }
            View view2 = this.h;
            if (view2 != null && view2.getVisibility() == 8) {
                return;
            }
            View view3 = this.h;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            FrameLayout frameLayout3 = this.i;
            if (frameLayout3 == null) {
                return;
            }
            frameLayout3.setVisibility(8);
        }
    }

    @Override // X.C192T
    public final void G(C215161192e adMaskParams) {
        Intrinsics.checkNotNullParameter(adMaskParams, "adMaskParams");
        Context context = adMaskParams.LIZ;
        RelativeLayout relativeLayout = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.d = context;
        this.e = adMaskParams.LIZIZ();
        if (adMaskParams.LIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adViewController");
        }
        RelativeLayout relativeLayout2 = adMaskParams.LJFF;
        if (relativeLayout2 != null) {
            relativeLayout = relativeLayout2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
        }
        this.g = relativeLayout;
        this.f = adMaskParams;
        C192T c192t = this.c;
        if (c192t != null) {
            c192t.G(adMaskParams);
        }
    }

    @Override // X.C192T
    public final boolean LLLLZLLIL(C21400518iG adMaskShowCallback) {
        InterfaceC215114190j interfaceC215114190j;
        InterfaceC21506818zP interfaceC21506818zPLIZLLL;
        View viewRealView;
        FrameLayout frameLayout;
        ViewParent parent;
        ViewGroup viewGroup;
        long id;
        Long lValueOf;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        Map<String, ComponentData> componentDataMap2;
        ComponentData componentData2;
        String str;
        Intrinsics.checkNotNullParameter(adMaskShowCallback, "adMaskShowCallback");
        boolean z = !this.k;
        this.l = z;
        RelativeLayout relativeLayout = null;
        if (z) {
            String str2 = this.f4486m;
            if (str2 != null && str2.length() != 0) {
                str = this.f4486m;
            } else {
                str = "没有调用cardStatus";
            }
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme = this.e;
            if (aweme == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("background_ad", AwemeRawAdExtensions.LIZIZ(aweme), "othershow_fail", null);
            c19818112ZcLJ.LIZJ(str, "fail_reason");
            c19818112ZcLJ.LJIIIZ();
            C192T c192t = this.c;
            if (c192t != null) {
                c192t.LJJJJZ();
            }
            C192T c192t2 = this.c;
            if (c192t2 != null) {
                c192t2.LLLLZLLIL(adMaskShowCallback);
            }
            return true;
        }
        this.o = true;
        Aweme aweme2 = this.e;
        if (aweme2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme2 = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        if (awemeRawAdLIZIZ != null) {
            HashMap map = new HashMap();
            map.put("background_type", String.valueOf(awemeRawAdLIZIZ.getNativeCardType()));
            StyleTemplate styleTemplate = awemeRawAdLIZIZ.styleTemplate;
            if (styleTemplate != null && (componentDataMap2 = styleTemplate.getComponentDataMap()) != null && (componentData2 = componentDataMap2.get("1256")) != null) {
                id = componentData2.getId();
            } else {
                id = 0;
            }
            map.put("component_id", String.valueOf(id));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mask component_id = ");
            StyleTemplate styleTemplate2 = awemeRawAdLIZIZ.styleTemplate;
            if (styleTemplate2 != null && (componentDataMap = styleTemplate2.getComponentDataMap()) != null && (componentData = componentDataMap.get("1256")) != null) {
                lValueOf = Long.valueOf(componentData.getId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            AdALogHelper.LJIIIIZZ("Spider_Mannor_SDK_Info", StringBuilderCache.release(sb));
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = this.d;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            Aweme aweme3 = this.e;
            if (aweme3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme3 = null;
            }
            iFeedRawAdLogServiceLJLLI.LJJII(context, aweme3, map);
        }
        IFeedRawAdLogService iFeedRawAdLogServiceLJLLI2 = FeedRawAdLogServiceImpl.LJLLI();
        Context context2 = this.d;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context2 = null;
        }
        Aweme aweme4 = this.e;
        if (aweme4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme4 = null;
        }
        iFeedRawAdLogServiceLJLLI2.LJJZ(context2, aweme4);
        MannorVideoComponent mannorVideoComponent = this.b;
        if (mannorVideoComponent != null && (interfaceC215114190j = mannorVideoComponent.B) != null && (interfaceC21506818zPLIZLLL = interfaceC215114190j.LIZLLL("1256")) != null) {
            interfaceC21506818zPLIZLLL.LJIILLIIL();
            this.j = interfaceC21506818zPLIZLLL.LJIIJ();
            InterfaceC877700YOn interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ();
            if (interfaceC877700YOnLJIIJ != null) {
                viewRealView = interfaceC877700YOnLJIIJ.realView();
            } else {
                viewRealView = null;
            }
            this.h = viewRealView;
            if (viewRealView != null) {
                viewRealView.bringToFront();
            }
            if (((Boolean) MannorComponentsEnterClearHandleAB.LIZ.getValue()).booleanValue()) {
                View view = this.a;
                if (view != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0u_res_0x7f0a0485);
                } else {
                    frameLayout = null;
                }
                this.i = frameLayout;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                View view2 = this.h;
                if (view2 != null) {
                    parent = view2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.h);
                }
                FrameLayout frameLayout2 = this.i;
                if (frameLayout2 != null) {
                    frameLayout2.addView(this.h);
                }
            }
        }
        View view3 = this.h;
        if (view3 != null) {
            view3.setAlpha(0.0f);
        }
        RelativeLayout relativeLayout2 = this.g;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
            relativeLayout2 = null;
        }
        C1358390lLO c1358390lLOLIZIZ = C1358410lLQ.LIZIZ(relativeLayout2);
        RelativeLayout relativeLayout3 = this.g;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
        } else {
            relativeLayout = relativeLayout3;
        }
        c1358390lLOLIZIZ.LJFF = new C1356440lIF(relativeLayout, 1.0f, 0.0f);
        c1358390lLOLIZIZ.LIZJ = new ALambdaS517S0200000_44(this, adMaskShowCallback, 14);
        c1358390lLOLIZIZ.LIZJ(150L);
        Animator animatorLIZIZ = c1358390lLOLIZIZ.LIZIZ();
        this.n = animatorLIZIZ;
        if (animatorLIZIZ != null) {
            animatorLIZIZ.start();
        }
        C21403518ik.LIZ.getClass();
        C21403518ik.LIZLLL = true;
        return true;
    }

    @Override // X.C192T
    public final void LJLJL(final boolean z, final C21400118iC adMaskHideCallback) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        Intrinsics.checkNotNullParameter(adMaskHideCallback, "adMaskHideCallback");
        if (this.l) {
            C192T c192t = this.c;
            if (c192t != null) {
                c192t.LJLJL(z, adMaskHideCallback);
                return;
            }
            return;
        }
        if (this.j == null || !this.o) {
            return;
        }
        Animator animator = this.n;
        if (animator != null) {
            animator.cancel();
        }
        RelativeLayout relativeLayout = null;
        this.n = null;
        this.o = false;
        View view = this.h;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view2 = this.h;
        if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(150L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: X.192S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view3 = this.a.h;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                FrameLayout frameLayout = this.a.i;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                if (z) {
                    adMaskHideCallback.resumePlay();
                }
                Aweme aweme = this.a.e;
                if (aweme == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme = null;
                }
                EventBusWrapper.post(new C545990LMs(false, aweme.getAid()));
            }
        })) != null) {
            viewPropertyAnimatorWithEndAction.start();
        }
        C21403518ik.LIZ.getClass();
        C21403518ik.LIZLLL = false;
        Lazy lazy = FeedAdCleanModeSetting.LIZ;
        Aweme aweme = this.e;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (FeedAdCleanModeSetting.LIZ(aweme)) {
            C215161192e c215161192e = this.f;
            if (c215161192e == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adMaskParams");
                c215161192e = null;
            }
            c215161192e.LIZ().LIZ(false);
        } else {
            RelativeLayout relativeLayout2 = this.g;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
                relativeLayout2 = null;
            }
            relativeLayout2.setVisibility(0);
        }
        RelativeLayout relativeLayout3 = this.g;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
            relativeLayout3 = null;
        }
        C1358390lLO c1358390lLOLIZIZ = C1358410lLQ.LIZIZ(relativeLayout3);
        RelativeLayout relativeLayout4 = this.g;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
        } else {
            relativeLayout = relativeLayout4;
        }
        c1358390lLOLIZIZ.LJFF = new C1356440lIF(relativeLayout, 0.0f, 1.0f);
        c1358390lLOLIZIZ.LIZJ(150L);
        Animator animatorLIZIZ = c1358390lLOLIZIZ.LIZIZ();
        if (animatorLIZIZ != null) {
            animatorLIZIZ.start();
        }
    }

    public C192R(View view, MannorVideoComponent mannorVideoComponent, C192T c192t) {
        this.a = view;
        this.b = mannorVideoComponent;
        this.c = c192t;
    }
}
