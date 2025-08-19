package X;

import Y.ASListenerS22S0100000_33;
import Y.AUListenerS217S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.control.progressbar.ui.gallery.GalleryRecyclerView;
import com.ss.android.ugc.aweme.slides.SlidesPhotosLoader;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0tAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659250tAe extends RelativeLayout {
    public static int N = -1;
    public ValueAnimator A;
    public View B;
    public View C;
    public View D;
    public InterfaceC1659330tAm E;
    public InterfaceC1657930t8W F;
    public boolean G;
    public RunnableC1659310tAk H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f3577J;
    public final float K;
    public final int L;
    public Pair<Integer, Float> M;
    public final Context a;
    public final GalleryRecyclerView b;
    public final LinearLayoutManager c;
    public final SmartImageView d;
    public final View e;
    public final DmtTextView f;
    public final View g;
    public final DmtTextView h;
    public final ViewOnClickListenerC554810Lie i;
    public View j;
    public int k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public View f3578m;
    public View n;
    public float o;
    public float p;
    public Function1<? super InterfaceC1657900t8T, Unit> q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f3579t;
    public ValueAnimator u;
    public View v;
    public ValueAnimator w;
    public View x;
    public ValueAnimator y;
    public View z;

    public View getRealView() {
        return this;
    }

    public final Context getCtx() {
        return this.a;
    }

    public ViewParent getParentView() {
        return getParent();
    }

    public final Set<Integer> getExposureItemSet() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.i.c);
        return linkedHashSet;
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.w;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.y;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.A;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
    }

    private final int getScrollXDistance() {
        int iFindFirstVisibleItemPosition;
        LinearLayoutManager linearLayoutManager = this.c;
        if (!(linearLayoutManager instanceof LinearLayoutManager)) {
            linearLayoutManager = null;
        }
        int right = 0;
        if (linearLayoutManager != null) {
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        View viewFindViewByPosition = this.c.findViewByPosition(iFindFirstVisibleItemPosition);
        int iDip2Px = ((int) UIUtils.dip2Px(getContext(), 37.0f)) * (iFindFirstVisibleItemPosition + 1);
        if (viewFindViewByPosition != null) {
            right = viewFindViewByPosition.getRight();
        }
        return iDip2Px - right;
    }

    public final void LIZLLL() {
        View view = this.C;
        if (view != null) {
            C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(getContext(), 33.0f));
            View view2 = this.D;
            if (view2 != null) {
                C1044620dBJ.LJJJZ(view2, (int) UIUtils.dip2Px(getContext(), 37.0f));
            }
            this.C = null;
            this.D = null;
        }
    }

    public final boolean LIZJ() {
        Boolean bool = this.f3579t;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = true;
        if (N > 0) {
            if (this.i.getItemCount() <= N) {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.f3579t = boolValueOf;
            return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        N = (this.L - ((int) UIUtils.dip2Px(getContext(), 49.0f))) / ((int) UIUtils.dip2Px(getContext(), 37.0f));
        if (this.i.getItemCount() <= N) {
            z = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        this.f3579t = boolValueOf2;
        return Intrinsics.areEqual(boolValueOf2, Boolean.TRUE);
    }

    public void setGalleryLayoutListener(InterfaceC1659330tAm interfaceC1659330tAm) {
        this.E = interfaceC1659330tAm;
    }

    public void setPreviewDataCallback(InterfaceC1657930t8W callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.F = callback;
    }

    public void setThumbBitmap(Function1<? super Integer, Bitmap> thumbBitmapHelper) {
        Intrinsics.checkNotNullParameter(thumbBitmapHelper, "thumbBitmapHelper");
        ViewOnClickListenerC554810Lie viewOnClickListenerC554810Lie = this.i;
        viewOnClickListenerC554810Lie.getClass();
        viewOnClickListenerC554810Lie.b = thumbBitmapHelper;
    }

    public final void LJFF(final int i) {
        String strValueOf;
        this.k = i;
        DmtTextView dmtTextView = this.f;
        if (i == -1) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(i + 1);
        }
        dmtTextView.setText(strValueOf);
        float f = this.o;
        LinearLayoutManager linearLayoutManager = this.c;
        if ((linearLayoutManager instanceof LinearLayoutManager) && linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, (int) f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.b.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: X.0tAf
            public final /* synthetic */ C1659250tAe b;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int i2 = i;
                C1659250tAe c1659250tAe = this.b;
                int i3 = c1659250tAe.k;
                if (i2 != i3) {
                    return;
                }
                c1659250tAe.D = c1659250tAe.c.findViewByPosition(i3);
                C1659250tAe c1659250tAe2 = this.b;
                View view = c1659250tAe2.D;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                if ((view instanceof ViewGroup) && view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jp_);
                }
                c1659250tAe2.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                C1659250tAe c1659250tAe3 = this.b;
                View view2 = c1659250tAe3.C;
                if (view2 != null) {
                    C1044620dBJ.LJJJZ(view2, (int) UIUtils.dip2Px(c1659250tAe3.getContext(), 44.0f));
                }
                C1659250tAe c1659250tAe4 = this.b;
                View view3 = c1659250tAe4.D;
                if (view3 != null) {
                    C1044620dBJ.LJJJZ(view3, (int) UIUtils.dip2Px(c1659250tAe4.getContext(), 64.0f));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.b.getViewTreeObserver(), this);
            }

            {
                this.b = this;
            }
        });
    }

    public final void LJI(final int i) {
        if (this.k == i) {
            return;
        }
        final View viewFindViewByPosition = this.c.findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            LJIIIIZZ(i, viewFindViewByPosition, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.b.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0t8g
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    View view = viewFindViewByPosition;
                    if (view != null) {
                        this.LJIIIIZZ(i, view, true);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
                }
            });
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con7.pro35.ui.gal.GalleryLayout", "com_ss_android_ugc_aweme_control_progressbar_ui_gallery_GalleryLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setData(List<ImageUrlStruct> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.r = false;
        ViewOnClickListenerC554810Lie viewOnClickListenerC554810Lie = this.i;
        ((ArrayList) viewOnClickListenerC554810Lie.a).clear();
        viewOnClickListenerC554810Lie.c.clear();
        ((ArrayList) viewOnClickListenerC554810Lie.a).addAll(list);
        viewOnClickListenerC554810Lie.notifyDataSetChanged();
        this.h.setText(String.valueOf(list.size()));
        this.f3577J = (list.size() * this.K) / (this.L * 0.7f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1659250tAe(Context ctx) throws Throwable {
        super(ctx, null, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = ctx;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GalleryLayout_<init>_mainHandler");
        this.l = transmitHandler;
        this.f3577J = -1.0f;
        this.K = UIUtils.dip2Px(ctx, 37.0f);
        this.L = ScreenUtils.getScreenWidth(ctx);
        ASListenerS22S0100000_33 aSListenerS22S0100000_33 = new ASListenerS22S0100000_33(this, 3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d1070, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ufv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jqc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        GalleryRecyclerView galleryRecyclerView = (GalleryRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = galleryRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sgj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._00y_res_0x7f0aafb6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ufw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        dmtTextView.setText("");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewOnClickListenerC554810Lie viewOnClickListenerC554810Lie = new ViewOnClickListenerC554810Lie();
        this.i = viewOnClickListenerC554810Lie;
        galleryRecyclerView.setAdapter(viewOnClickListenerC554810Lie);
        galleryRecyclerView.addOnScrollListener(aSListenerS22S0100000_33);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ctx, 0, false);
        this.c = linearLayoutManager;
        galleryRecyclerView.setLayoutManager(linearLayoutManager);
    }

    public final void LIZ(int i, View view) {
        float fPx2dip;
        View view2 = this.j;
        this.j = view;
        if (view != null) {
            view.setTag(R.id.jp__res_0x7f0a425b, Long.valueOf(System.currentTimeMillis()));
        }
        LIZIZ();
        float fPx2dip2 = 44.0f;
        LJ(44.0f, i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if ((view2 instanceof ViewGroup) && view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jp_);
        }
        this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.B = view2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            fPx2dip2 = UIUtils.px2dip(getContext(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth());
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fPx2dip2, 33.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS217S0100000_33(this, 8));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0tAi
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.y = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659250tAe c1659250tAe = this.a;
                C1044620dBJ.LJJJZ(c1659250tAe.z, (int) UIUtils.dip2Px(c1659250tAe.getContext(), 33.0f));
                this.a.y = null;
            }
        });
        valueAnimatorOfFloat.start();
        this.y = valueAnimatorOfFloat;
        if (this.B != null) {
            fPx2dip = UIUtils.px2dip(getContext(), r0.getWidth());
        } else {
            fPx2dip = 53.0f;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fPx2dip, 37.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS217S0100000_33(this, 9));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0tAj
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.A = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659250tAe c1659250tAe = this.a;
                C1044620dBJ.LJJJZ(c1659250tAe.B, (int) UIUtils.dip2Px(c1659250tAe.getContext(), 37.0f));
                this.a.A = null;
            }
        });
        valueAnimatorOfFloat2.start();
        this.A = valueAnimatorOfFloat2;
    }

    public final void LJ(final float f, int i) {
        float fPx2dip;
        float fPx2dip2;
        float fFloatValue;
        Pair<Integer, Float> pair = this.M;
        if (pair != null && pair.getFirst().intValue() == i) {
            Pair<Integer, Float> pair2 = this.M;
            if (pair2 != null) {
                fFloatValue = pair2.getSecond().floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue > f) {
                return;
            }
        }
        this.M = new Pair<>(Integer.valueOf(i), Float.valueOf(f));
        View viewFindViewByPosition = this.c.findViewByPosition(i);
        this.x = viewFindViewByPosition;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if ((viewFindViewByPosition instanceof ViewGroup) && viewFindViewByPosition != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.jp_);
        }
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            fPx2dip = UIUtils.px2dip(getContext(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth());
        } else {
            fPx2dip = 33.0f;
        }
        View view = this.f3578m;
        if (view != null) {
            C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(getContext(), 33.0f));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fPx2dip, f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS217S0100000_33(this, 10));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0tAg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659250tAe c1659250tAe = this.a;
                c1659250tAe.u = null;
                c1659250tAe.G = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659250tAe c1659250tAe = this.a;
                C1044620dBJ.LJJJZ(c1659250tAe.v, (int) UIUtils.dip2Px(c1659250tAe.getContext(), f));
                C1659250tAe c1659250tAe2 = this.a;
                c1659250tAe2.u = null;
                c1659250tAe2.G = false;
            }
        });
        valueAnimatorOfFloat.start();
        this.u = valueAnimatorOfFloat;
        if (this.x != null) {
            fPx2dip2 = UIUtils.px2dip(getContext(), r0.getWidth());
        } else {
            fPx2dip2 = 37.0f;
        }
        C1044620dBJ.LJJJZ(this.n, (int) UIUtils.dip2Px(getContext(), 37.0f));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fPx2dip2, 20.0f + f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS217S0100000_33(this, 11));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0tAh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659250tAe c1659250tAe = this.a;
                c1659250tAe.w = null;
                c1659250tAe.G = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659250tAe c1659250tAe = this.a;
                C1044620dBJ.LJJJZ(c1659250tAe.x, (int) UIUtils.dip2Px(c1659250tAe.getContext(), f + 20.0f));
                C1659250tAe c1659250tAe2 = this.a;
                c1659250tAe2.w = null;
                c1659250tAe2.G = false;
            }
        });
        valueAnimatorOfFloat2.start();
        this.w = valueAnimatorOfFloat2;
        this.f3578m = this.v;
        this.n = this.x;
        if (f > 44.0f) {
            this.G = true;
        }
    }

    public final void LJII(Function1 function1, float f, float f2) {
        LJIIIZ(new ALambdaS917S0100000_33(function1, (Function1<? super InterfaceC1658140t8r, Unit>) 195), f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0tAk, java.lang.Runnable] */
    public final void LJIIIIZZ(final int i, final View selectItemView, boolean z) {
        boolean z2;
        String strValueOf;
        long jLongValue;
        Long l;
        Intrinsics.checkNotNullParameter(selectItemView, "selectItemView");
        if (!Intrinsics.areEqual(selectItemView, this.j)) {
            LIZLLL();
            RunnableC1659310tAk runnableC1659310tAk = this.H;
            if (runnableC1659310tAk != null) {
                QmiHandler.removeCallbacks2(this.l, runnableC1659310tAk);
            }
            View view = this.j;
            Object tag = null;
            if (view != null) {
                tag = view.getTag(R.id.jp__res_0x7f0a425b);
            }
            if ((tag instanceof Long) && (l = (Long) tag) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (Math.abs(jLongValue - System.currentTimeMillis()) < 200 && z) {
                LIZIZ();
                ?? r3 = new Runnable() { // from class: X.0tAk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.LIZ(i, selectItemView);
                    }
                };
                this.H = r3;
                this.l.postDelayed(r3, 200L);
            } else {
                LIZ(i, selectItemView);
            }
        }
        if (this.k != i || !this.r) {
            this.k = i;
            this.r = true;
            if (this.b.getTop() - this.p > UIUtils.dip2Px(getContext(), 100.0f)) {
                z2 = true;
            } else {
                z2 = false;
            }
            Function1<? super InterfaceC1657900t8T, Unit> function1 = this.q;
            if (function1 != null) {
                function1.invoke(new C1657910t8U(this.k, z2, z, false));
            }
            DmtTextView dmtTextView = this.f;
            if (i == -1) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(i + 1);
            }
            dmtTextView.setText(strValueOf);
        }
    }

    public final void LJIIIZ(Function1 function1, float f, float f2) {
        boolean z;
        int childAdapterPosition;
        this.I = f - this.o;
        this.q = function1;
        this.o = f;
        this.p = f2;
        if (LIZJ()) {
            if (!this.r) {
                int i = (int) (this.L * 0.15f);
                this.s = i;
                this.b.setPadding(i, 0, i, 0);
                this.r = true;
                Function1<? super InterfaceC1657900t8T, Unit> function12 = this.q;
                if (function12 != null) {
                    function12.invoke(new C1657910t8U(this.k, false, true, false));
                }
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0t8a
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1659250tAe c1659250tAe = this.a;
                        c1659250tAe.f.setText(String.valueOf(c1659250tAe.k + 1));
                    }
                });
            }
            int i2 = this.L;
            float f3 = this.o;
            int i3 = this.s;
            if (f3 >= i3 && f3 <= i2 - i3) {
                View viewFindChildViewUnder = this.b.findChildViewUnder(f3, UIUtils.dip2Px(getContext(), 25.0f));
                if (viewFindChildViewUnder != null) {
                    childAdapterPosition = this.b.getChildAdapterPosition(viewFindChildViewUnder);
                } else {
                    childAdapterPosition = 0;
                }
                if (this.k != childAdapterPosition) {
                    UIUtils.dip2Px(getContext(), 37.0f);
                    getScrollXDistance();
                    LJI(childAdapterPosition);
                }
                int i4 = this.L;
                float f4 = this.o;
                if (f4 >= this.s && f4 <= i4 - r1) {
                    GalleryRecyclerView galleryRecyclerView = this.b;
                    float f5 = this.I * this.f3577J;
                    if (f5 > 0.0f) {
                        f5 += 0.5f;
                    } else if (f5 < 0.0f) {
                        f5 -= 0.5f;
                    }
                    galleryRecyclerView.scrollBy((int) f5, 0);
                    return;
                }
                return;
            }
            if (f3 < i3) {
                this.b.smoothScrollToPosition(0);
                LJI(0);
                return;
            } else {
                this.b.smoothScrollToPosition(this.i.getItemCount() - 1);
                LJI(this.i.getItemCount() - 1);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.b, new int[2]);
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f - r7[0], 5.0f, RangesKt___RangesKt.coerceAtLeast(this.b.getWidth(), 5.0f));
        float[] fArr = {fCoerceIn, f2 - r7[1]};
        View viewFindChildViewUnder2 = this.b.findChildViewUnder(fCoerceIn, UIUtils.dip2Px(getContext(), 25.0f));
        if (viewFindChildViewUnder2 != null) {
            if (!Intrinsics.areEqual(viewFindChildViewUnder2, this.j)) {
                LIZLLL();
                int childAdapterPosition2 = this.b.getChildAdapterPosition(viewFindChildViewUnder2);
                LJIIIIZZ(childAdapterPosition2, viewFindChildViewUnder2, false);
                if (childAdapterPosition2 > -1 && this.d.getVisibility() == 0) {
                    C1225960htn<String> c1225960htn = SlidesPhotosLoader.LIZ;
                    SlidesPhotosLoader.LIZJ(this.a, (ImageUrlStruct) ((ArrayList) this.i.a).get(childAdapterPosition2), this.d, new ALambdaS133S0101000_33(this, childAdapterPosition2, 10));
                    return;
                }
                return;
            }
            return;
        }
        if ((this.b.getHeight() * 3) + fArr[1] < 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(new C1657910t8U(this.k, z, false, true));
    }
}
