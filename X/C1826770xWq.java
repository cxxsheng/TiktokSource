package X;

import X.C1473905j4;
import X.C1826770xWq;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430840GoB;
import X.InterfaceC1826820xWv;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import X.RunnableC1826780xWr;
import Y.AUListenerS228S0200000_36;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.widget.CheckableImageView;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleView;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0xWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826770xWq implements InterfaceC1826030xVe, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final LifecycleOwner b;
    public final IGenericEffectDataManager c;
    public final FavoriteGenericEffectViewModel d;
    public final Function2<GenericEffectPanelModel, Boolean, Unit> e;
    public final IStickerMob f;
    public final Function0<String> g;
    public final float h;
    public final float i;
    public FrameLayout j;
    public CheckableImageView k;
    public Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f3788m;
    public StyleView n;
    public TextView o;
    public View p;
    public boolean q;
    public C1826080xVj r;
    public CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f3789t;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        CheckableImageView checkableImageView = this.k;
        if (checkableImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkableImageView");
            checkableImageView = null;
        }
        checkableImageView.setOnStateChangeListener(null);
        CheckableImageView checkableImageView2 = this.k;
        if (checkableImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkableImageView");
            checkableImageView2 = null;
        }
        checkableImageView2.clearAnimation();
        C1826080xVj c1826080xVj = this.r;
        if (c1826080xVj != null) {
            C0H1V.LJ(c1826080xVj);
            this.r = null;
        }
        CompositeDisposable compositeDisposable = this.s;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // X.InterfaceC1826030xVe
    public final void LIZ(GenericEffectPanelModel genericEffectPanelModel) {
        boolean z;
        if (!this.q) {
            return;
        }
        int i = 0;
        if (genericEffectPanelModel != null) {
            z = true;
        } else {
            z = false;
        }
        FrameLayout frameLayout = this.j;
        StyleView styleView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeLayout");
            frameLayout = null;
        }
        if (!z) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        boolean zLIZLLL = LIZLLL(genericEffectPanelModel);
        LIZJ(zLIZLLL);
        StyleView styleView2 = this.n;
        if (styleView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeOval");
            styleView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = styleView2.getLayoutParams();
        if (zLIZLLL) {
            layoutParams.width = (int) this.i;
        } else {
            layoutParams.width = (int) this.h;
        }
        StyleView styleView3 = this.n;
        if (styleView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeOval");
        } else {
            styleView = styleView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleView, layoutParams);
    }

    public final void LIZJ(boolean z) {
        TextView textView = null;
        if (z) {
            CheckableImageView checkableImageView = this.k;
            if (checkableImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checkableImageView");
                checkableImageView = null;
            }
            Drawable drawable = this.l;
            if (drawable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectedDrawable");
                drawable = null;
            }
            checkableImageView.setImageDrawable(drawable);
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("likeStr");
            } else {
                textView = textView2;
            }
            textView.setText(this.a.getString(R.string.__res_0x7f1185f3));
            return;
        }
        CheckableImageView checkableImageView2 = this.k;
        if (checkableImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkableImageView");
            checkableImageView2 = null;
        }
        Drawable drawable2 = this.f3788m;
        if (drawable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unCollectedDrawable");
            drawable2 = null;
        }
        checkableImageView2.setImageDrawable(drawable2);
        TextView textView3 = this.o;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeStr");
        } else {
            textView = textView3;
        }
        textView.setText(this.a.getString(R.string.__res_0x7f1185ee));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L3a
            com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel r1 = r4.d
            r1.getClass()
            boolean r0 = r5 instanceof X.C1826830xWw
            if (r0 == 0) goto L5b
            r0 = r5
            X.0xWw r0 = (X.C1826830xWw) r0
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L1f
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 == 0) goto L1f
            boolean r0 = r0.is_collected()
        L1d:
            if (r0 != 0) goto L59
        L1f:
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel>> r0 = r1.u
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L2d
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L2d:
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L3b
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3b
        L3a:
            return r3
        L3b:
            java.util.Iterator r2 = r1.iterator()
        L3f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r0 = (com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel) r0
            java.lang.String r1 = r5.getEffectId()
            java.lang.String r0 = r0.getEffectId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3f
        L59:
            r3 = 1
            return r3
        L5b:
            boolean r0 = r5 instanceof X.C0G8Q
            if (r0 == 0) goto L1f
            r0 = r5
            X.0G8Q r0 = (X.C0G8Q) r0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L1f
            boolean r0 = r0.is_collected()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1826770xWq.LIZLLL(com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v58, types: [X.0H1W, X.0xVj] */
    @Override // X.InterfaceC1826030xVe
    public final void LIZIZ(FrameLayout container) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(container, "container");
        this.j = container;
        this.q = true;
        this.b.getLifecycle().addObserver(this);
        FrameLayout frameLayout = this.j;
        CheckableImageView checkableImageView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeLayout");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewController$init$1
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                boolean zIsLogin;
                InterfaceC497690JWy accountService;
                C1826770xWq c1826770xWq = this.d;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                if (!zIsLogin) {
                    C430840GoB c430840GoB = new C430840GoB();
                    c430840GoB.LIZ.putString("login_title", c1826770xWq.a.getString(R.string.__res_0x7f112f3b));
                    CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LIZLLL(c420420GTt, c1826770xWq.a, "favorite_sticker", "click_favorite_prop", c430840GoB.LIZ), new ALambdaS867S0100000_36(c1826770xWq, 914));
                    return;
                }
                CheckableImageView checkableImageView2 = null;
                C1826770xWq c1826770xWq2 = this.d;
                ValueAnimator valueAnimator = c1826770xWq2.f3789t;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    return;
                }
                CheckableImageView checkableImageView3 = c1826770xWq2.k;
                if (checkableImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkableImageView");
                } else {
                    checkableImageView2 = checkableImageView3;
                }
                InterfaceC1826820xWv interfaceC1826820xWv = checkableImageView2.a;
                if (interfaceC1826820xWv == null) {
                    return;
                }
                interfaceC1826820xWv.onStateChange(0);
                TimonTransmit.android_view_View_postDelayed(checkableImageView2, new RunnableC1826780xWr(checkableImageView2), 100);
            }
        });
        FrameLayout frameLayout2 = this.j;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeLayout");
            frameLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.lm1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout3 = this.j;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeLayout");
            frameLayout3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.y_3_res_0x7f0aa4a0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.o = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        FrameLayout frameLayout4 = this.j;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeLayout");
            frameLayout4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.oh__res_0x7f0a6115);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.n = (StyleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        FrameLayout frameLayout5 = this.j;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeLayout");
            frameLayout5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout5, R.id.oh9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        TextView textView = this.o;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeStr");
            textView = null;
        }
        C1473905j4.LJ(textView, new ALambdaS867S0100000_36(this, 915));
        StyleView styleView = this.n;
        if (styleView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeOval");
            styleView = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(this.a, 6.0f));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f061b80));
        styleView.setBackground(gradientDrawable);
        ViewGroup.LayoutParams layoutParams = styleView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) this.h;
            layoutParams.height = (int) UIUtils.dip2Px(this.a, 36.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleView, layoutParams);
            View view = this.p;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("likeContainer");
                view = null;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                layoutParams3.gravity = 8388627;
                layoutParams3.setMarginStart((int) UIUtils.dip2Px(this.a, 10.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                CheckableImageView checkableImageView2 = this.k;
                if (checkableImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkableImageView");
                    checkableImageView2 = null;
                }
                ViewGroup.LayoutParams layoutParams4 = checkableImageView2.getLayoutParams();
                if (layoutParams4 != null) {
                    LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
                    layoutParams5.width = (int) UIUtils.dip2Px(this.a, 16.0f);
                    layoutParams5.height = (int) UIUtils.dip2Px(this.a, 16.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(checkableImageView2, layoutParams5);
                    TextView textView2 = this.o;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("likeStr");
                        textView2 = null;
                    }
                    ViewGroup.LayoutParams layoutParams6 = textView2.getLayoutParams();
                    if (layoutParams6 != null) {
                        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams6;
                        layoutParams7.setMarginStart((int) UIUtils.dip2Px(this.a, 4.0f));
                        layoutParams7.leftMargin = (int) UIUtils.dip2Px(this.a, 4.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams7);
                        Drawable drawable = this.a.getResources().getDrawable(R.drawable.__res_0x7f085f05);
                        DrawableCompat.wrap(drawable);
                        Intrinsics.checkNotNullExpressionValue(drawable, "wrap(...)");
                        this.l = drawable;
                        Drawable drawable2 = this.a.getResources().getDrawable(R.drawable.__res_0x7f085f04);
                        DrawableCompat.wrap(drawable2);
                        Intrinsics.checkNotNullExpressionValue(drawable2, "wrap(...)");
                        this.f3788m = drawable2;
                        TextView textView3 = this.o;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("likeStr");
                            textView3 = null;
                        }
                        textView3.setVisibility(0);
                        StyleView styleView2 = this.n;
                        if (styleView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("likeOval");
                            styleView2 = null;
                        }
                        final ViewGroup.LayoutParams layoutParams8 = styleView2.getLayoutParams();
                        CheckableImageView checkableImageView3 = this.k;
                        if (checkableImageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("checkableImageView");
                        } else {
                            checkableImageView = checkableImageView3;
                        }
                        checkableImageView.setOnStateChangeListener(new InterfaceC1826820xWv() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewController$init$7
                            public GenericEffectPanelModel LIZ;

                            /* JADX WARN: Removed duplicated region for block: B:39:0x00fc  */
                            @Override // X.InterfaceC1826820xWv
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onAnimationEnd() {
                                /*
                                    Method dump skipped, instructions count: 290
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewController$init$7.onAnimationEnd():void");
                            }

                            @Override // X.InterfaceC1826820xWv
                            public final void onStateChange(int i) {
                                Pair pair;
                                boolean z;
                                int i2;
                                if (i == 0) {
                                    this.LIZ = this.c.getCurrentEffect();
                                    C1826770xWq c1826770xWq = this;
                                    final boolean zLIZLLL = c1826770xWq.LIZLLL(c1826770xWq.c.getCurrentEffect());
                                    if (zLIZLLL) {
                                        pair = TuplesKt.to(Float.valueOf(this.i), Float.valueOf(this.h));
                                    } else {
                                        pair = TuplesKt.to(Float.valueOf(this.h), Float.valueOf(this.i));
                                    }
                                    if (layoutParams8.width == ((Number) pair.getSecond()).floatValue()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    CheckableImageView checkableImageView4 = null;
                                    if (!z) {
                                        C1826770xWq c1826770xWq2 = this;
                                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) ((Number) pair.getFirst()).floatValue(), (int) ((Number) pair.getSecond()).floatValue());
                                        final C1826770xWq c1826770xWq3 = this;
                                        ViewGroup.LayoutParams layoutParams9 = layoutParams8;
                                        StyleView styleView3 = c1826770xWq3.n;
                                        if (styleView3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("likeOval");
                                            styleView3 = null;
                                        }
                                        valueAnimatorOfInt.setTarget(styleView3);
                                        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                                        valueAnimatorOfInt.setDuration(200L);
                                        valueAnimatorOfInt.addUpdateListener(new AUListenerS228S0200000_36(layoutParams9, c1826770xWq3, 13));
                                        Intrinsics.checkNotNull(valueAnimatorOfInt);
                                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0xWt
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationCancel(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationRepeat(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                                if (zLIZLLL) {
                                                    c1826770xWq3.LIZJ(false);
                                                }
                                            }
                                        });
                                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0xWs
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationCancel(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationRepeat(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                                if (!zLIZLLL) {
                                                    c1826770xWq3.LIZJ(true);
                                                }
                                            }
                                        });
                                        valueAnimatorOfInt.start();
                                        c1826770xWq2.f3789t = valueAnimatorOfInt;
                                    }
                                    this.d.v.setValue(Boolean.valueOf(!zLIZLLL));
                                    CheckableImageView checkableImageView5 = this.k;
                                    if (checkableImageView5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("checkableImageView");
                                    } else {
                                        checkableImageView4 = checkableImageView5;
                                    }
                                    FragmentActivity fragmentActivity = this.a;
                                    if (zLIZLLL) {
                                        i2 = R.string.__res_0x7f1185ec;
                                    } else {
                                        i2 = R.string.__res_0x7f1185f3;
                                    }
                                    C1473905j4.LIZ(checkableImageView4, fragmentActivity.getString(i2));
                                }
                            }
                        });
                        C0H1V.LIZJ(this.a);
                        ?? r0 = new C0H1W() { // from class: X.0xVj
                            public boolean LIZ = true;

                            @Override // X.C0H1W
                            public final void LIZ() {
                                this.LIZ = false;
                            }

                            @Override // X.C0H1W
                            public final void LIZIZ() {
                                if (!this.LIZ) {
                                    FavoriteGenericEffectViewModel favoriteGenericEffectViewModel = this.LIZIZ.d;
                                    favoriteGenericEffectViewModel.clearData();
                                    favoriteGenericEffectViewModel.loadData("2");
                                    this.LIZ = true;
                                }
                            }
                        };
                        this.r = r0;
                        C0H1V.LIZLLL(r0);
                        LIZ(this.c.getCurrentEffect());
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public C1826770xWq(AppCompatActivity fragmentActivity, LifecycleOwner lifecycleOwner, IGenericEffectDataManager stickerDataManager, FavoriteGenericEffectViewModel viewModel, C1826370xWC configure, IGenericEffectViewMob stickerMob, Function0 categoryNameProvider) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerMob, "stickerMob");
        Intrinsics.checkNotNullParameter(categoryNameProvider, "categoryNameProvider");
        this.a = fragmentActivity;
        this.b = lifecycleOwner;
        this.c = stickerDataManager;
        this.d = viewModel;
        this.e = null;
        this.f = stickerMob;
        this.g = categoryNameProvider;
        this.h = UIUtils.dip2Px(fragmentActivity, 70.0f);
        this.i = UIUtils.dip2Px(fragmentActivity, 85.0f);
    }
}
