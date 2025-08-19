package X;

import Y.AObjectS155S0100000_17;
import Y.AUListenerS222S0100000_38;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.nestscroll.NestedScrollOperationPanel;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileVideoCoverClickOpt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserAwemeCover;
import com.ss.android.ugc.aweme.profile.panda.PandaVideoCover;
import com.ss.android.ugc.aweme.profile.panda.VideoCoverType;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileBrandGuideTextView;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.widget.UnderCoverContainerDelegateView;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19296310Uk implements InterfaceC1323960kRr, InterfaceC1323930kRo, ByteXGenericLifecycleObserver {
    public boolean A;
    public boolean B;
    public boolean C;
    public User D;
    public Aweme E;
    public UserAwemeCover F;
    public Rect G;
    public InterfaceC1555710qTe H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f3923J;
    public boolean K;
    public C1354560lFD L;
    public final Lazy M;
    public C1684260toz N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS155S0100000_17 f3924O;
    public final float P;
    public final int Q;
    public final float R;
    public final /* synthetic */ PandaVideoCover S;
    public final VideoCoverType a;
    public final Context b;
    public final C10UV c;
    public final ViewGroup d;
    public final ViewGroup e;
    public final View f;
    public final FrameLayout g;
    public final ChangeCoverPresenter h;
    public final String i;
    public WeakReference<LifecycleOwner> j;
    public TextView k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3925m;
    public float n;
    public int o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float f3926t;
    public float u;
    public long v;
    public PandaVideoCover.Direction w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final boolean LJII() {
        if (this.a == VideoCoverType.BRAND_VIDEO_COVER) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ() {
        if (this.a == VideoCoverType.COMMON_VIDEO_COVER) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        if (C220900mS.LIZ && !this.S.LJJJLIIL() && this.S.k) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LifecycleOwner lifecycleOwner;
        WeakReference<LifecycleOwner> weakReference = this.j;
        if (weakReference != null && (lifecycleOwner = weakReference.get()) != null) {
            LIZJ();
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }

    public final void LJIIIZ() {
        if (this.z) {
            return;
        }
        this.w = PandaVideoCover.Direction.DOWN;
        if (LJII()) {
            this.I = "click";
            LJIIJJI(true);
        } else {
            if (!LJIIIIZZ()) {
                return;
            }
            this.I = "click_cover";
            LJ(true);
        }
    }

    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        if (!LJIILJJIL()) {
            if (this.z) {
                if (this.s >= ((Number) this.r.getValue()).intValue() && this.w == PandaVideoCover.Direction.UP && !this.x) {
                    LJFF();
                } else {
                    LJIIJJI(false);
                    return true;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() {
        /*
            r4 = this;
            boolean r0 = r4.LJII()
            r3 = 1
            if (r0 != 0) goto L2c
            boolean r0 = r4.LJIIIIZZ()
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.profile.panda.PandaVideoCover r0 = r4.S
            boolean r0 = r0.LJJJLL()
            r2 = 0
            if (r0 == 0) goto L2f
            kotlin.Lazy r0 = r4.M
            java.lang.Object r0 = r0.getValue()
            X.19ej r0 = (X.AbstractC21633419ej) r0
            if (r0 == 0) goto L2d
            java.lang.String r1 = r0.getCurrentPagerName()
        L24:
            java.lang.String r0 = "page_feed"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2f
        L2c:
            return r3
        L2d:
            r1 = r2
            goto L24
        L2f:
            kotlin.Lazy r0 = r4.M
            java.lang.Object r0 = r0.getValue()
            X.19ej r0 = (X.AbstractC21633419ej) r0
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.getCurrentPagerName()
        L3d:
            java.lang.String r0 = "page_profile"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2c
            java.lang.ref.WeakReference<androidx.lifecycle.LifecycleOwner> r0 = r4.j
            if (r0 == 0) goto L60
            java.lang.Object r1 = r0.get()
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
        L4f:
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L5b
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto L5b
            androidx.fragment.app.FragmentActivity r2 = r1.getActivity()
        L5b:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.profile.ui.UserProfileActivity
            if (r0 == 0) goto L64
            return r3
        L60:
            r1 = r2
            goto L4f
        L62:
            r1 = r2
            goto L3d
        L64:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19296310Uk.LIZIZ():boolean");
    }

    public final void LIZJ() {
        C1354560lFD c1354560lFD;
        PandaVideoCover pandaVideoCover = this.S;
        pandaVideoCover.getClass();
        try {
            if (pandaVideoCover.LJJJIL().getActivity() != null) {
                FragmentManager childFragmentManager = pandaVideoCover.LJJJIL().getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.uwz);
                if (fragmentFindFragmentById != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.pan33", "clevicovfr", "java/lang/Throwable", ProfileManager.VERSION);
            PandaLog.LIZIZ(pandaVideoCover.d, th.getMessage());
        }
        this.N = null;
        if (LJIIIIZZ() && (c1354560lFD = this.L) != null) {
            c1354560lFD.c.setValue(Boolean.FALSE);
        }
    }

    public final void LJFF() {
        InterfaceC1555710qTe interfaceC1555710qTe;
        PandaLog.LIZLLL(this.i, "exit success");
        this.z = false;
        this.A = false;
        this.w = PandaVideoCover.Direction.UP;
        C10UV c10uv = this.c;
        if (c10uv != null) {
            c10uv.Kx();
        }
        if (!LIZ() && (interfaceC1555710qTe = this.H) != null) {
            interfaceC1555710qTe.enable(false);
        }
        this.S.LJJIZ().LJJIII(false);
        C1684260toz c1684260toz = this.N;
        if (c1684260toz != null) {
            c1684260toz.mute();
        }
        if (LJII()) {
            LIZLLL(this.N, true, false);
            return;
        }
        if (!LJIIIIZZ()) {
            return;
        }
        LIZLLL(this.N, true, true);
        C10UV c10uv2 = this.c;
        if (c10uv2 == null) {
            return;
        }
        c10uv2.qz(200L, new Runnable() { // from class: X.10Un
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View containerView;
                IHomeBottomTabAbility bottomTabAbility;
                C19296310Uk c19296310Uk = this.a;
                if (!c19296310Uk.z) {
                    c19296310Uk.getClass();
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 != null) {
                        containerView = bottomTabAbility2.getContainerView();
                    } else {
                        containerView = null;
                    }
                    if ((containerView != null && containerView.getVisibility() == 0) || (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null) {
                        return;
                    }
                    bottomTabAbility.i81("ProfileVideoCoverManager2", true);
                }
            }
        });
    }

    public final boolean LJIILJJIL() {
        boolean z;
        String strName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("!entered=");
        sb.append(!this.z);
        sb.append(" lastTranslationY < enterTranslationY=");
        if (this.s < ((Number) this.q.getValue()).intValue()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" direction=");
        PandaVideoCover.Direction direction = this.w;
        if (direction != null) {
            strName = direction.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(" !pressed=");
        sb.append(!this.x);
        sb.append(" canEnterFullScreenByState()=");
        sb.append(LIZIZ());
        StringBuilderCache.release(sb);
        if (this.z || this.s >= ((Number) this.q.getValue()).intValue() || this.w != PandaVideoCover.Direction.DOWN || this.x || !LIZIZ()) {
            return false;
        }
        LJ(false);
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.10Uq] */
    public final void LJIIJJI(final boolean z) {
        C2387041IPr c2387041IPr;
        NestedScrollOperationPanel nestedScrollPanel;
        if (ProfileNestedScrollOptExp.LIZ()) {
            Object obj = this.c;
            if ((obj instanceof C2387021IPp) && (c2387041IPr = (C2387041IPr) obj) != null && (nestedScrollPanel = c2387041IPr.getNestedScrollPanel()) != null) {
                nestedScrollPanel.LIZ.setScrollY(0);
                ParentPullDownView parentPullDownView = nestedScrollPanel.LIZLLL;
                C1FY7 c1fy7 = parentPullDownView.d;
                if (c1fy7 != null) {
                    c1fy7.cancel();
                }
                ValueAnimator valueAnimator = parentPullDownView.c;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                parentPullDownView.d = null;
                parentPullDownView.c = null;
                parentPullDownView.a.abortAnimation();
                nestedScrollPanel.LIZLLL.LIZJ();
                return;
            }
            return;
        }
        C10UV c10uv = this.c;
        if (c10uv != null) {
            c10uv.setMinY(-this.l);
        }
        C10UV c10uv2 = this.c;
        if (c10uv2 == null) {
            return;
        }
        int i = -this.l;
        final ?? r3 = new Runnable() { // from class: X.10Uq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C10UV c10uv3;
                if (z && (c10uv3 = this.c) != null) {
                    c10uv3.tR();
                }
            }
        };
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(c10uv2.getCurScrollY(), i);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS222S0100000_38(c10uv2, 2));
        valueAnimatorOfInt.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.10Up
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Runnable runnable = r3;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        valueAnimatorOfInt.start();
    }

    public final void LJIILIIL(int i) {
        Float fValueOf;
        float f;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("视频背景图引导 currentY=");
        sb.append(i);
        sb.append(" SHOW_END_Y=");
        int i2 = ProfileBrandGuideTextView.d;
        sb.append(i2);
        sb.append(" SHOW_START_Y=");
        int i3 = ProfileBrandGuideTextView.c;
        sb.append(i3);
        sb.append(" alpha=");
        TextView textView = this.k;
        if (textView != null) {
            fValueOf = Float.valueOf(textView.getAlpha());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        StringBuilderCache.release(sb);
        TextView textView2 = this.k;
        if (textView2 != null && (viewPropertyAnimatorAnimate = textView2.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        TextView textView3 = this.k;
        Lazy lazy = PandaViewUtils.LIZ;
        ViewUtils.LJIILLIIL(textView3);
        TextView textView4 = this.k;
        if (textView4 != null) {
            if (i > i3) {
                f = 0.0f;
            } else if (i <= i3 && i2 <= i) {
                f = (i - i3) / (i2 - i3);
            } else {
                f = 1.0f;
            }
            textView4.setAlpha(f);
        }
    }

    public final void LJIIJ(BasePandaFragment fragment) {
        InterfaceC1323960kRr motionEventConsumer;
        View view;
        int i;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        PandaBaseRoot pandaBaseRootLJI;
        C10UV c10uv;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setTranslationY(0.0f);
        }
        this.s = 0;
        C10UV c10uv2 = this.c;
        if (c10uv2 != null) {
            motionEventConsumer = c10uv2.getMotionEventConsumer();
        } else {
            motionEventConsumer = null;
        }
        if (Intrinsics.areEqual(motionEventConsumer, this) && (c10uv = this.c) != null) {
            c10uv.setMotionEventConsumer(null);
        }
        C10UV c10uv3 = this.c;
        if (c10uv3 != null) {
            c10uv3.Fl(this);
        }
        C10TZ c10tz = fragment.f;
        if (c10tz != null && (pandaBaseRootLJI = c10tz.LJI()) != null) {
            pandaBaseRootLJI.LJJLJLI();
        }
        WeakReference<LifecycleOwner> weakReference = this.j;
        if (weakReference != null && (lifecycleOwner = weakReference.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        LIZJ();
        C19295410Ub c19295410Ub = (C19295410Ub) this.S.LJJIJ(C19295410Ub.class);
        if (c19295410Ub != null) {
            c19295410Ub.LJL(false);
        }
        this.H = null;
        this.K = false;
        if (LJIIIIZZ() && this.z) {
            LJFF();
            this.S.LJJIZ().LJJIIJZLJL(this);
            this.S.LJJIZ().LJJIII(false);
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            ViewGroup viewGroup3 = this.e;
            if (viewGroup3 != null) {
                viewGroup3.setAlpha(this.P);
            }
            if ((fragment instanceof MyPandaFragment) && (i = this.Q) == 0) {
                View view2 = this.f;
                if (view2 != null) {
                    view2.setVisibility(i);
                }
                View view3 = this.f;
                if (view3 != null) {
                    view3.setAlpha(this.R);
                }
            }
        }
        C19295410Ub c19295410Ub2 = (C19295410Ub) this.S.LJJIJ(C19295410Ub.class);
        if (c19295410Ub2 != null && (view = c19295410Ub2.s) != null) {
            UtilityKotlinExtentionsKt.LJ(view, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    @Override // X.InterfaceC1323960kRr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onDispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            float r1 = r7.getX()
            float r0 = r6.f3926t
            float r1 = r1 - r0
            float r5 = r7.getY()
            float r0 = r6.u
            float r5 = r5 - r0
            float r4 = java.lang.Math.abs(r1)
            float r3 = java.lang.Math.abs(r5)
            int r1 = r7.getAction()
            r2 = 1
            if (r1 == 0) goto Lad
            if (r1 == r2) goto L59
            r0 = 2
            if (r1 == r0) goto L37
            r0 = 3
            if (r1 == r0) goto L59
            r0 = 5
            if (r1 == r0) goto Lad
        L2d:
            android.view.ViewGroup r0 = r6.d
            if (r0 == 0) goto L34
            r0.dispatchTouchEvent(r7)
        L34:
            boolean r0 = r6.f3923J
            return r0
        L37:
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 <= 0) goto L2d
            kotlin.Lazy r0 = r6.p
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            float r0 = (float) r0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L2d
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 <= 0) goto L56
            com.ss.android.ugc.aweme.profile.panda.PandaVideoCover$Direction r0 = com.ss.android.ugc.aweme.profile.panda.PandaVideoCover.Direction.DOWN
        L53:
            r6.w = r0
            goto L2d
        L56:
            com.ss.android.ugc.aweme.profile.panda.PandaVideoCover$Direction r0 = com.ss.android.ugc.aweme.profile.panda.PandaVideoCover.Direction.UP
            goto L53
        L59:
            r0 = 0
            r6.x = r0
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r6.v
            long r3 = r3 - r0
            r1 = 100
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L96
            android.graphics.Rect r2 = r6.G
            float r0 = r6.f3926t
            int r1 = (int) r0
            float r0 = r6.u
            int r0 = (int) r0
            boolean r0 = r2.contains(r1, r0)
            if (r0 == 0) goto L96
            android.graphics.Rect r3 = r6.G
            float r0 = r7.getX()
            int r2 = (int) r0
            float r0 = r7.getY()
            int r1 = (int) r0
            int r0 = r6.s
            int r1 = r1 + r0
            boolean r0 = r3.contains(r2, r1)
            if (r0 == 0) goto L96
            boolean r0 = com.ss.android.ugc.aweme.profile.experiment.ProfileVideoCoverClickOpt.LIZ()
            if (r0 != 0) goto L2d
            r6.LJIIIZ()
            goto L2d
        L96:
            boolean r0 = r6.LJII()
            if (r0 == 0) goto La1
            java.lang.String r0 = "slidedown"
        L9e:
            r6.I = r0
            goto L2d
        La1:
            boolean r0 = r6.LJIIIIZZ()
            if (r0 == 0) goto Laa
            java.lang.String r0 = "slide_cover"
            goto L9e
        Laa:
            java.lang.String r0 = "none"
            goto L9e
        Lad:
            float r0 = r7.getX()
            r6.f3926t = r0
            float r0 = r7.getY()
            r6.u = r0
            long r0 = java.lang.System.currentTimeMillis()
            r6.v = r0
            r6.x = r2
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19296310Uk.onDispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LJ(boolean z) {
        String uid;
        String uid2;
        String strValueOf;
        String strValueOf2;
        C19295410Ub c19295410Ub;
        View view;
        Integer numValueOf;
        String uid3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String uid4;
        String authorUid;
        InterfaceC1555710qTe interfaceC1555710qTe;
        PandaLog.LIZLLL(this.i, "enter video full screen");
        this.z = true;
        this.A = false;
        if (!LIZ() && (interfaceC1555710qTe = this.H) != null) {
            interfaceC1555710qTe.enable(true);
        }
        boolean zLIZ = C1683800toF.LIZ(this.E);
        if (!zLIZ && !this.S.LJJIZ().LJJ()) {
            C1684260toz c1684260toz = this.N;
            if (c1684260toz != null) {
                c1684260toz.unMute();
            }
        } else {
            C1684260toz c1684260toz2 = this.N;
            if (c1684260toz2 != null) {
                c1684260toz2.mute();
            }
            boolean z2 = !zLIZ;
            this.A = z2;
            if (z2 && !this.B) {
                FragmentActivity fragmentActivityLJJIJIIJI = this.S.LJJIJIIJI();
                if (fragmentActivityLJJIJIIJI != null) {
                    PandaVideoCover pandaVideoCover = this.S;
                    LiveData<C0XZ2> liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(fragmentActivityLJJIJIIJI);
                    if (liveDataLJJI != null) {
                        liveDataLJJI.observe(pandaVideoCover.LJJJIL(), new C511330Jui(new ALambdaS922S0100000_38(this, 706)));
                    }
                }
                this.B = true;
            }
        }
        this.S.LJJIZ().LJJIII(true);
        String str = "personal_homepage";
        String uid5 = null;
        if (LJII()) {
            if (Intrinsics.areEqual(this.I, "slidedown") && !z) {
                LJIIJJI(true);
            }
            LIZLLL(this.N, false, false);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            User user = this.D;
            if (user != null) {
                uid4 = user.getUid();
            } else {
                uid4 = null;
            }
            if (!Intrinsics.areEqual(uid4, AccountProxyService.userService().getCurUserId())) {
                str = "others_homepage";
            }
            linkedHashMap.put("enter_from", str);
            Aweme aweme = this.E;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            linkedHashMap.put("author_id", authorUid);
            Aweme aweme2 = this.E;
            if (aweme2 != null) {
                uid5 = aweme2.getAid();
            }
            linkedHashMap.put("group_id", uid5);
            linkedHashMap.put("enter_method", this.I);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_head_fullscreen", linkedHashMap, "com.ss.android.ugc.aweme.profile.panda.PandaVideoCover", "com.ss.android.ugc.aweme.profile.panda.PandaVideoCover$ProfileVideoCoverManager2", "handleBrandVideoCoverEnterFullScreen", "(Z)V", "0");
            C10UV c10uv = this.c;
            if (c10uv != null) {
                c10uv.qz(200L, new Runnable() { // from class: X.0lDU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1354560lFD c1354560lFD = this.a.L;
                        if (c1354560lFD != null) {
                            c1354560lFD.b.setValue(Boolean.TRUE);
                        }
                        EventBusWrapper.post(new Object() { // from class: X.0Y1B
                        });
                    }
                });
            }
            InterfaceC1555710qTe interfaceC1555710qTe2 = this.H;
            if (interfaceC1555710qTe2 != null) {
                interfaceC1555710qTe2.enable(true);
                return;
            }
            return;
        }
        if (!LJIIIIZZ()) {
            return;
        }
        C10TZ c10tzLJJIZ = this.S.LJJIZ();
        c10tzLJJIZ.getClass();
        PandaBaseRoot pandaBaseRootLJI = c10tzLJJIZ.LJI();
        if (pandaBaseRootLJI != null) {
            pandaBaseRootLJI.LJJZ().Fl(pandaBaseRootLJI.f11836t);
            pandaBaseRootLJI.LJJZ().setMotionEventConsumer(this);
            pandaBaseRootLJI.LJJZ().Yk(this);
        }
        InterfaceC1555710qTe interfaceC1555710qTe3 = this.H;
        if (interfaceC1555710qTe3 != null) {
            interfaceC1555710qTe3.enable(true);
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.back_btn)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(false);
        }
        this.C = false;
        LJIIJJI(true);
        LIZLLL(this.N, true, false);
        User user2 = this.D;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            uid2 = curUser.getUid();
        } else {
            uid2 = null;
        }
        if (!Intrinsics.areEqual(uid, uid2)) {
            User user3 = this.D;
            if (user3 != null) {
                numValueOf = Integer.valueOf(user3.getFollowStatus());
            } else {
                numValueOf = null;
            }
            strValueOf = String.valueOf(numValueOf);
            User user4 = this.D;
            if (user4 != null) {
                uid3 = user4.getUid();
            } else {
                uid3 = null;
            }
            strValueOf2 = String.valueOf(uid3);
            str = "others_homepage";
        } else {
            strValueOf = "";
            strValueOf2 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.I);
        User user5 = this.D;
        if (user5 != null) {
            uid5 = user5.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid5);
        eventMapBuilderNewBuilder.appendParam("relation_tag", strValueOf);
        eventMapBuilderNewBuilder.appendParam("to_user_id", strValueOf2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_profile_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaVideoCover", "com.ss.android.ugc.aweme.profile.panda.PandaVideoCover$ProfileVideoCoverManager2", "mobEnterCommonVideoCover", "()V", "0");
        if (!ProfileVideoCoverClickOpt.LIZ() || (c19295410Ub = (C19295410Ub) this.S.LJJIJ(C19295410Ub.class)) == null || (view = c19295410Ub.s) == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJ(view, false);
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        int i3;
        TextView textView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewPropertyAnimator duration;
        View view_$_findCachedViewById;
        C10UV c10uv;
        C19295410Ub c19295410Ub;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction2;
        ViewPropertyAnimator duration2;
        View view_$_findCachedViewById2;
        int i4;
        C10UV c10uv2;
        Float fValueOf = null;
        int i5 = 8;
        if (LJII()) {
            if (this.w == PandaVideoCover.Direction.DOWN) {
                LJIILJJIL();
            }
            int i6 = this.o;
            if (i >= i6 && this.w == PandaVideoCover.Direction.UP && (c10uv2 = this.c) != null) {
                c10uv2.setMinY(i6);
            }
            float f = this.n;
            float f2 = i;
            float f3 = ((f / this.l) * f2) + f;
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                viewGroup.setTranslationY(Math.min(f3, 0.0f));
            }
            C1684260toz c1684260toz = this.N;
            if (c1684260toz != null && (view_$_findCachedViewById2 = c1684260toz._$_findCachedViewById(R.id.iv_close)) != null) {
                float f4 = this.n;
                view_$_findCachedViewById2.setTranslationY(-(((f4 / this.l) * f2) + f4));
                view_$_findCachedViewById2.setAlpha(-(((2.0f / this.l) * f2) + 1));
                if (view_$_findCachedViewById2.getAlpha() > 0.0f) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                view_$_findCachedViewById2.setVisibility(i4);
            }
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 != null) {
                viewGroup2.setAlpha(((2.0f / this.l) * f2) + 1);
                if (viewGroup2.getAlpha() > 0.0f) {
                    i5 = 0;
                }
                viewGroup2.setVisibility(i5);
            }
            if (!this.z && this.x) {
                LJIILIIL(i);
            } else {
                TextView textView3 = this.k;
                if (textView3 != null) {
                    fValueOf = Float.valueOf(textView3.getAlpha());
                }
                if (Intrinsics.areEqual(fValueOf, 1.0f) && (textView2 = this.k) != null && (viewPropertyAnimatorAnimate2 = textView2.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (viewPropertyAnimatorWithEndAction2 = viewPropertyAnimatorAlpha2.withEndAction(new Runnable() { // from class: X.0lDS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView4 = this.a.k;
                        if (textView4 != null) {
                            textView4.setVisibility(8);
                        }
                    }
                })) != null && (duration2 = viewPropertyAnimatorWithEndAction2.setDuration(200L)) != null) {
                    duration2.start();
                }
            }
            this.s = i;
            return;
        }
        if (!LJIIIIZZ()) {
            return;
        }
        if (i >= 0 && this.s < 0) {
            this.S.LJJIZ().LJJIIJZLJL(this);
            this.C = true;
            InterfaceC1555710qTe interfaceC1555710qTe = this.H;
            if (interfaceC1555710qTe != null) {
                interfaceC1555710qTe.enable(false);
            }
            ViewGroup viewGroup3 = this.e;
            if (viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.back_btn)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(true);
            }
            if (ProfileVideoCoverClickOpt.LIZ() && (c19295410Ub = (C19295410Ub) this.S.LJJIJ(C19295410Ub.class)) != null && (view = c19295410Ub.s) != null) {
                UtilityKotlinExtentionsKt.LJ(view, true);
            }
        }
        int i7 = this.o;
        if (i >= i7 && this.w == PandaVideoCover.Direction.UP && (c10uv = this.c) != null) {
            c10uv.setMinY(i7);
        }
        float f5 = this.n;
        float f6 = i;
        float f7 = ((f5 / this.l) * f6) + f5;
        ViewGroup viewGroup4 = this.d;
        if (viewGroup4 != null) {
            viewGroup4.setTranslationY(Math.min(f7, 0.0f));
        }
        float f8 = ((2.0f / this.l) * f6) + 1;
        if (f8 > 0.0f) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        C1684260toz c1684260toz2 = this.N;
        if (c1684260toz2 != null && (view_$_findCachedViewById = c1684260toz2._$_findCachedViewById(R.id.iv_close)) != null) {
            float f9 = this.n;
            view_$_findCachedViewById.setTranslationY(-(((f9 / this.l) * f6) + f9));
            view_$_findCachedViewById.setAlpha(-f8);
            if (view_$_findCachedViewById.getAlpha() > 0.0f) {
                i5 = 0;
            }
            view_$_findCachedViewById.setVisibility(i5);
        }
        ViewGroup viewGroup5 = this.e;
        if (viewGroup5 != null) {
            viewGroup5.setAlpha(f8);
            viewGroup5.setVisibility(i3);
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setAlpha(f8);
            view2.setVisibility(i3);
        }
        if (!this.z && this.x) {
            LJIILIIL(i);
        } else {
            TextView textView4 = this.k;
            if (textView4 != null) {
                fValueOf = Float.valueOf(textView4.getAlpha());
            }
            if (Intrinsics.areEqual(fValueOf, 1.0f) && (textView = this.k) != null && (viewPropertyAnimatorAnimate = textView.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (viewPropertyAnimatorWithEndAction = viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.0lDT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView5 = this.a.k;
                    if (textView5 != null) {
                        textView5.setVisibility(8);
                    }
                }
            })) != null && (duration = viewPropertyAnimatorWithEndAction.setDuration(200L)) != null) {
                duration.start();
            }
        }
        this.s = i;
    }

    public final void LIZLLL(InterfaceC1684310tp4 interfaceC1684310tp4, boolean z, boolean z2) {
        int previewStart;
        Integer num;
        if (interfaceC1684310tp4 == null) {
            return;
        }
        if (z) {
            UserAwemeCover userAwemeCover = this.F;
            if (userAwemeCover != null) {
                previewStart = userAwemeCover.getPreviewStart();
            } else {
                previewStart = 0;
            }
            long jIntValue = 0;
            if (z2) {
                if (this.F != null) {
                    jIntValue = r0.getPreviewEnd() * 1000;
                }
            } else {
                Aweme aweme = this.E;
                if (aweme != null && (num = aweme.duration) != null) {
                    jIntValue = num.intValue();
                }
            }
            long j = previewStart;
            if (j < jIntValue) {
                interfaceC1684310tp4.wB(TimeUnit.SECONDS.toMillis(j), jIntValue, true);
                return;
            }
            return;
        }
        interfaceC1684310tp4.wB(0L, 0L, false);
    }

    public final void LJI(int i, Aweme aweme, BasePandaFragment basePandaFragment, String eventType) {
        String uid;
        String uid2;
        int i2;
        if (LJII()) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Bundle bundle = new Bundle();
            bundle.putString("extra_event_type", eventType);
            bundle.putInt("extra_page_type", i);
            bundle.putString("extra_business_type", "long_video_player_activity");
            bundle.putString("fragment_type", "BRAND_VIDEO_COVER");
            final C1684260toz c1684260toz = new C1684260toz();
            c1684260toz.setArguments(bundle);
            c1684260toz.e = aweme;
            final PandaVideoCover pandaVideoCover = this.S;
            c1684260toz.k = new InterfaceC1684300tp3(c1684260toz, pandaVideoCover) { // from class: X.10Uo
                public final /* synthetic */ PandaVideoCover LIZIZ;

                @Override // X.InterfaceC1684300tp3
                public final void onBackPressed() {
                    this.LIZ.LJFF();
                }

                @Override // X.InterfaceC1684300tp3
                public final void LIZIZ() {
                    C19296310Uk c19296310Uk = this.LIZ;
                    if (!c19296310Uk.K) {
                        c19296310Uk.LJIIJ(this.LIZIZ.LJJJIL());
                    }
                }

                @Override // X.InterfaceC1684300tp3
                public final void LIZ(boolean z) {
                    this.LIZ.f3923J = z;
                }

                {
                    this.LIZIZ = pandaVideoCover;
                }
            };
            c1684260toz.mute();
            LIZLLL(c1684260toz, true, false);
            FragmentTransaction fragmentTransactionBeginTransaction = basePandaFragment.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.uwz, c1684260toz);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.N = c1684260toz;
        } else if (LJIIIIZZ()) {
            User user = this.D;
            Aweme aweme2 = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null) {
                uid2 = curUser.getUid();
            } else {
                uid2 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(uid, uid2);
            if (basePandaFragment.getActivity() == null) {
                PandaLog.LIZIZ(this.i, "fragment.activity == null, reset cover!");
                LJIIJ(basePandaFragment);
            }
            try {
                C1684260toz c1684260toz2 = this.N;
                if (c1684260toz2 != null) {
                    aweme2 = c1684260toz2.e;
                }
                if (!Intrinsics.areEqual(aweme, aweme2) || !Intrinsics.areEqual(basePandaFragment.getChildFragmentManager().findFragmentById(R.id.uwz), this.N)) {
                    if (zAreEqual) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    final C1684260toz c1684260tozLIZ = C1684280tp1.LIZ(eventType, aweme, i, i2);
                    c1684260tozLIZ.o = this.h;
                    c1684260tozLIZ.k = new InterfaceC1684300tp3(c1684260tozLIZ) { // from class: X.10Ur
                        @Override // X.InterfaceC1684300tp3
                        public final void LIZ(boolean z) {
                        }

                        @Override // X.InterfaceC1684300tp3
                        public final void onBackPressed() {
                            this.LIZ.LJFF();
                        }

                        @Override // X.InterfaceC1684300tp3
                        public final void LIZIZ() {
                            C19296310Uk c19296310Uk = this.LIZ;
                            if (!c19296310Uk.K) {
                                c19296310Uk.LIZJ();
                            }
                        }
                    };
                    c1684260tozLIZ.p = true;
                    c1684260tozLIZ.mute();
                    LIZLLL(c1684260tozLIZ, true, true);
                    FragmentTransaction fragmentTransactionBeginTransaction2 = basePandaFragment.getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction2.replace(R.id.uwz, c1684260tozLIZ);
                    fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                    C1354560lFD c1354560lFD = this.L;
                    if (c1354560lFD != null) {
                        c1354560lFD.c.setValue(Boolean.TRUE);
                    }
                    this.N = c1684260tozLIZ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.pan23", "incomviplfr", "java/lang/Exception", ProfileManager.VERSION);
                PandaLog.LIZIZ(this.i, e.getMessage());
                User user2 = this.D;
                LJIIJ(basePandaFragment);
                C19295710Ue c19295710Ue = (C19295710Ue) this.S.LJJIJ(C19295710Ue.class);
                if (c19295710Ue != null) {
                    c19295710Ue.LJJLJLI(user2);
                }
                C19295410Ub c19295410Ub = (C19295410Ub) this.S.LJJIJ(C19295410Ub.class);
                if (c19295410Ub != null) {
                    UnderCoverContainerDelegateView underCoverContainerDelegateView = c19295410Ub.f3921t;
                    if (underCoverContainerDelegateView != null) {
                        underCoverContainerDelegateView.setEnable(true);
                    }
                    c19295410Ub.LJJLJLI(C19297110Us.LIZLLL(0, user2));
                }
            }
        }
        C19295410Ub c19295410Ub2 = (C19295410Ub) this.S.LJJIJ(C19295410Ub.class);
        if (c19295410Ub2 != null) {
            c19295410Ub2.LJJLJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(final int r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, final com.ss.android.ugc.aweme.profile.model.User r16, final com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19296310Uk.LJIIL(int, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.profile.model.User, com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, java.lang.String):boolean");
    }

    public C19296310Uk(PandaVideoCover pandaVideoCover, VideoCoverType type, FragmentActivity fragmentActivity, C10UV c10uv, ViewGroup viewGroup, ViewGroup viewGroup2, View view, FrameLayout frameLayout, ChangeCoverPresenter changeCoverPresenter) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.S = pandaVideoCover;
        this.a = type;
        this.b = fragmentActivity;
        this.c = c10uv;
        this.d = viewGroup;
        this.e = viewGroup2;
        this.f = view;
        this.g = frameLayout;
        this.h = changeCoverPresenter;
        this.i = "PandaVideoCover";
        this.l = UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
        this.f3925m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 623));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 625));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(834));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 564));
        this.C = true;
        this.G = new Rect(0, 0, 0, 0);
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 624));
        this.f3924O = new AObjectS155S0100000_17(this, 11);
        this.P = 1.0f;
        this.Q = 8;
        this.R = 1.0f;
    }
}
