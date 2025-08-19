package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0fh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class ViewOnTouchListenerC1141150fh0 extends RelativeLayout implements View.OnTouchListener {
    public float a;
    public float b;
    public int c;
    public InterfaceC1141180fh3 d;
    public float e;
    public float f;
    public float g;
    public float h;
    public boolean i;
    public C1141170fh2 j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2954m;
    public boolean n;
    public int o;
    public int p;

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public final float getFinalX() {
        return this.g;
    }

    public final float getFinalY() {
        return this.h;
    }

    public final float getInitX() {
        return this.e;
    }

    public final float getInitY() {
        return this.f;
    }

    public final boolean getIsInDragging() {
        return this.k;
    }

    public final C1141170fh2 getAdsorptionArea() {
        C1141170fh2 c1141170fh2 = this.j;
        if (c1141170fh2 != null) {
            return c1141170fh2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adsorptionArea");
        return null;
    }

    public final void setActionUpAnimationing(boolean z) {
        this.n = z;
    }

    public final void setFinalX(float f) {
        this.g = f;
    }

    public final void setFinalY(float f) {
        this.h = f;
    }

    public final void setInDragging(boolean z) {
        this.k = z;
    }

    public final void setInitX(float f) {
        this.e = f;
    }

    public final void setInitY(float f) {
        this.f = f;
    }

    public final void setAdsorptionArea(C1141170fh2 c1141170fh2) {
        Intrinsics.checkNotNullParameter(c1141170fh2, "<set-?>");
        this.j = c1141170fh2;
    }

    public final void setOnPositionChangedListener(InterfaceC1141180fh3 onPositionChangedListener) {
        Intrinsics.checkNotNullParameter(onPositionChangedListener, "onPositionChangedListener");
        this.d = onPositionChangedListener;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro20.v.CastFlowLayout", "com_ss_android_ugc_aweme_projectscreen_impl_view_CastFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(float f, float f2) {
        float width;
        float height;
        InterfaceC1141180fh3 interfaceC1141180fh3;
        CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set position  ");
        sb.append(f);
        sb.append("  ");
        sb.append(f2);
        castSourceUILog.i("CastSourceBallRelativeLayout", StringBuilderCache.release(sb));
        if (!this.i) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no layout  ");
            sb2.append(f);
            sb2.append("  ");
            sb2.append(f2);
            castSourceUILog.i("CastSourceBallRelativeLayout", StringBuilderCache.release(sb2));
            this.e = f;
            this.f = f2;
            return;
        }
        if (getParent() == null) {
            castSourceUILog.i("CastSourceBallRelativeLayout", "parent is null");
        }
        Object parent = getParent();
        if (parent == null) {
            return;
        }
        if (!(parent instanceof View)) {
            castSourceUILog.i("CastSourceBallRelativeLayout", "parent is not view");
            return;
        }
        View view = (View) parent;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        if (f < 0.0f) {
            width = 0.0f;
        } else {
            width = f;
        }
        if (width > (this.l - 0.0f) - getWidth()) {
            width = (this.l - 0.0f) - getWidth();
        }
        if (f2 < 0.0f) {
            height = 0.0f;
        } else {
            height = f2;
        }
        if (height > (this.f2954m - 0.0f) - getHeight()) {
            height = (this.f2954m - 0.0f) - getHeight();
        }
        setX(width - r8[0]);
        setY(height - r8[1]);
        if ((width != f || height != f2) && (interfaceC1141180fh3 = this.d) != null) {
            interfaceC1141180fh3.LIZ(this);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(f);
        sb3.append(' ');
        sb3.append(f2);
        sb3.append(' ');
        sb3.append(width);
        sb3.append(' ');
        sb3.append(height);
        sb3.append(' ');
        sb3.append(view.getPaddingBottom());
        sb3.append("  ");
        sb3.append(view.getPaddingStart());
        castSourceUILog.e("CastSourceBallRelativeLayout", StringBuilderCache.release(sb3));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View view, MotionEvent motionEvent) {
        int width;
        View view2;
        View view3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return super.onTouchEvent(motionEvent);
                    }
                } else {
                    if (getParent() instanceof View) {
                        int[] iArr = new int[2];
                        Object parent = getParent();
                        if ((parent instanceof View) && (view3 = (View) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr);
                        }
                        float rawX = motionEvent.getRawX() - this.a;
                        float width2 = this.o + rawX;
                        float rawY = this.p + (motionEvent.getRawY() - this.b);
                        if (width2 < 0.0f) {
                            width2 = 0.0f;
                        }
                        if (width2 > (this.l - 0.0f) - getWidth()) {
                            width2 = (this.l - 0.0f) - getWidth();
                        }
                        if (rawY < 0.0f) {
                            rawY = 0.0f;
                        }
                        if (rawY > (this.f2954m - 0.0f) - getHeight()) {
                            rawY = (this.f2954m - 0.0f) - getHeight();
                        }
                        setX(width2 - iArr[0]);
                        setY(rawY - iArr[1]);
                    }
                    return true;
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            float f = rawX2 - this.a;
            float f2 = rawY2 - this.b;
            if (Math.abs(f) < this.c && Math.abs(f2) < this.c && performClick()) {
                return true;
            }
            if (!(getParent() instanceof View)) {
                return false;
            }
            int[] iArr2 = new int[2];
            Object parent2 = getParent();
            if ((parent2 instanceof View) && (view2 = (View) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr2);
            }
            int[] iArr3 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr3);
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = iArr3[0];
            final Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = iArr3[1];
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            int i = intRef.element;
            int i2 = this.l;
            if (i > i2 / 2) {
                booleanRef.element = true;
                width = (int) ((i2 - 0.0f) - getWidth());
            } else {
                booleanRef.element = false;
                width = (int) 0.0f;
            }
            intRef.element = width;
            if (intRef2.element < 0.0f) {
                intRef2.element = (int) 0.0f;
            }
            if (intRef2.element > (this.f2954m - 0.0f) - getHeight()) {
                intRef2.element = (int) ((this.f2954m - 0.0f) - getHeight());
            }
            final float f3 = intRef.element - iArr2[0];
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            float f4 = intRef2.element - iArr2[1];
            floatRef.element = f4;
            if (booleanRef.element) {
                if (f4 >= getAdsorptionArea().LIZLLL) {
                    floatRef.element = getAdsorptionArea().LIZLLL;
                } else if (floatRef.element <= getAdsorptionArea().LIZJ) {
                    floatRef.element = getAdsorptionArea().LIZJ;
                }
                floatRef.element = C1141110fgw.LIZ(intRef.element - iArr2[0], (int) floatRef.element, (int) getAdsorptionArea().LIZLLL, this);
                LIZLLL();
            } else {
                if (f4 >= getAdsorptionArea().LIZIZ) {
                    floatRef.element = getAdsorptionArea().LIZIZ;
                } else if (floatRef.element <= getAdsorptionArea().LIZ) {
                    floatRef.element = getAdsorptionArea().LIZ;
                }
                floatRef.element = C1141110fgw.LIZ(intRef.element - iArr2[0], (int) floatRef.element, (int) getAdsorptionArea().LIZIZ, this);
                LIZJ();
            }
            view.animate().x(f3).y(floatRef.element).setInterpolator(new DecelerateInterpolator()).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: X.0fh1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.a.setInDragging(false);
                    this.a.setX(f3);
                    this.a.setY(floatRef.element);
                    InterfaceC1141180fh3 interfaceC1141180fh3 = this.a.d;
                    if (interfaceC1141180fh3 != null) {
                        interfaceC1141180fh3.LIZ(view);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.setActionUpAnimationing(false);
                    this.a.setInDragging(false);
                    this.a.setX(f3);
                    this.a.setY(floatRef.element);
                    InterfaceC1141180fh3 interfaceC1141180fh3 = this.a.d;
                    if (interfaceC1141180fh3 != null) {
                        interfaceC1141180fh3.LIZ(view);
                    }
                    InterfaceC1141180fh3 interfaceC1141180fh32 = this.a.d;
                    if (interfaceC1141180fh32 != null) {
                        interfaceC1141180fh32.LIZIZ();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                    this.a.setActionUpAnimationing(true);
                    if (booleanRef.element) {
                        this.a.LIZLLL();
                    } else {
                        this.a.LIZJ();
                    }
                }
            }).start();
            return false;
        }
        view.animate().cancel();
        this.k = true;
        this.a = motionEvent.getRawX();
        this.b = motionEvent.getRawY();
        int[] iArr4 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr4);
        this.o = iArr4[0];
        this.p = iArr4[1];
        getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1141150fh0(Context context, AttributeSet attributeSet, int i) {
        int i2;
        Resources resources;
        DisplayMetrics displayMetrics;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        C1141170fh2 c1141170fh2 = new C1141170fh2(0);
        Context context2 = getContext();
        if (context2 != null && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            float statusBarHeight = UIUtils.getStatusBarHeight(context2);
            if (displayMetrics.widthPixels > 720 && displayMetrics.heightPixels > 1280) {
                c1141170fh2.LIZ = UIUtils.dip2Px(context2, 64.0f) + statusBarHeight;
                c1141170fh2.LIZIZ = displayMetrics.heightPixels - UIUtils.dip2Px(context2, 300.0f);
                c1141170fh2.LIZJ = statusBarHeight + UIUtils.dip2Px(context2, 64.0f);
                c1141170fh2.LIZLLL = displayMetrics.heightPixels - UIUtils.dip2Px(context2, 600.0f);
            } else {
                c1141170fh2.LIZ = UIUtils.dip2Px(context2, 54.0f) + statusBarHeight;
                c1141170fh2.LIZIZ = displayMetrics.heightPixels - UIUtils.dip2Px(context2, 260.0f);
                c1141170fh2.LIZJ = statusBarHeight + UIUtils.dip2Px(context2, 54.0f);
                c1141170fh2.LIZLLL = displayMetrics.heightPixels - UIUtils.dip2Px(context2, 565.0f);
            }
        }
        setAdsorptionArea(c1141170fh2);
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        if (displayMetrics2 != null) {
            i2 = displayMetrics2.widthPixels;
        } else {
            i2 = 0;
        }
        DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
        int i3 = displayMetrics3 != null ? displayMetrics3.heightPixels : 0;
        this.l = RangesKt___RangesKt.coerceAtMost(i2, i3);
        this.f2954m = RangesKt___RangesKt.coerceAtLeast(i2, i3);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        C1FQA lastFissionFeedPendantManager;
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ2;
        C1FQA lastFissionFeedPendantManager2;
        C1FPK c1fpkLIZLLL;
        int height;
        Rect coinPendantPosition;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.i) {
            int i5 = (int) this.e;
            int i6 = (int) this.f;
            Rect rect = new Rect(i5 - getWidth(), i6, i5, getHeight() + i6);
            ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
            if (iCoinGlobalManagerLIZ != null && iCoinGlobalManagerLIZ.isCoinVisible()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                ICoinGlobalManager iCoinGlobalManagerLIZ2 = CoinGlobalManager.LIZ();
                if (iCoinGlobalManagerLIZ2 != null && (coinPendantPosition = iCoinGlobalManagerLIZ2.getCoinPendantPosition()) != null && Rect.intersects(rect, coinPendantPosition)) {
                    height = coinPendantPosition.bottom;
                    i6 = height + 1;
                }
                this.f = i6;
            } else {
                IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ2 = RecommendFeedComponentServiceImpl.LIZIZ();
                if (iRecommendFeedComponentServiceLIZIZ2 != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ2.LIZ()) != null && (lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager()) != null && lastFissionFeedPendantManager.LIZJ() && (iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ()) != null && (feedFragmentPanelServiceImplLIZ2 = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null && (lastFissionFeedPendantManager2 = feedFragmentPanelServiceImplLIZ2.getLastFissionFeedPendantManager()) != null && (c1fpkLIZLLL = lastFissionFeedPendantManager2.LIZLLL()) != null) {
                    Rect rect2 = new Rect();
                    c1fpkLIZLLL.getGlobalVisibleRect(rect2);
                    if (Rect.intersects(rect, rect2)) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1fpkLIZLLL, iArr);
                        height = iArr[1] + c1fpkLIZLLL.getHeight();
                        i6 = height + 1;
                    }
                }
                this.f = i6;
            }
        }
        boolean z3 = !this.i;
        this.i = true;
        if (z3) {
            LJ(this.e, this.f);
        }
    }
}
