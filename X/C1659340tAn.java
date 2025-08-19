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
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery.GalleryRecyclerView;
import com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery.IGalleryLayout;
import com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader;
import com.bytedance.ies.ugc.aweme.slides.ab.AWEPadAlbumDetailAdapt2;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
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

/* renamed from: X.0tAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659340tAn extends RelativeLayout implements IGalleryLayout {

    /* renamed from: O, reason: collision with root package name */
    public static int f3580O = -1;
    public ValueAnimator A;
    public View B;
    public ValueAnimator C;
    public View D;
    public View E;
    public View F;
    public InterfaceC1658160t8t G;
    public InterfaceC1658150t8s H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public RunnableC1659410tAu f3581J;
    public float K;
    public float L;
    public final float M;
    public Pair<Integer, Float> N;
    public final Context a;
    public final GalleryRecyclerView b;
    public final LinearLayoutManager c;
    public final SmartImageView d;
    public final View e;
    public final DmtTextView f;
    public final View g;
    public final DmtTextView h;
    public final ViewOnClickListenerC554840Lih i;
    public View j;
    public int k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public View f3582m;
    public View n;
    public float o;
    public float p;
    public float q;
    public float r;
    public Function1<? super InterfaceC1658140t8r, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3583t;
    public int u;
    public Boolean v;
    public ValueAnimator w;
    public View x;
    public ValueAnimator y;
    public View z;

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery.IGalleryLayout
    public View getRealView() {
        return this;
    }

    public final Context getCtx() {
        return this.a;
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery.IGalleryLayout
    public ViewParent getParentView() {
        return getParent();
    }

    private final int getScreenWidth() {
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Context context = getContext();
        duxWindowAdaptManager.getClass();
        return DuxWindowAdaptManager.LJII(context).LIZJ;
    }

    public final Set<Integer> getExposureItemSet() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.i.c);
        return linkedHashSet;
    }

    private final float getGestureRatio() {
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && AWEPadAlbumDetailAdapt2.LIZ()) {
            return 1.2f;
        }
        return 1.0f;
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.y;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.A;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.C;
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

    public final void LJFF() {
        View view = this.E;
        if (view != null) {
            C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(getContext(), 33.0f));
            View view2 = this.F;
            if (view2 != null) {
                C1044620dBJ.LJJJZ(view2, (int) UIUtils.dip2Px(getContext(), 37.0f));
            }
            this.E = null;
            this.F = null;
        }
    }

    public final boolean LIZLLL() {
        Boolean bool = this.v;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = true;
        if (f3580O > 0) {
            if (this.i.getItemCount() <= f3580O) {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.v = boolValueOf;
            return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        f3580O = (getScreenWidth() - ((int) UIUtils.dip2Px(getContext(), 49.0f))) / ((int) UIUtils.dip2Px(getContext(), 37.0f));
        if (this.i.getItemCount() <= f3580O) {
            z = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        this.v = boolValueOf2;
        return Intrinsics.areEqual(boolValueOf2, Boolean.TRUE);
    }

    public final void LJ() {
        ViewGroup viewGroup;
        View childAt;
        this.o = 0.0f;
        this.p = 0.0f;
        View view = this.j;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null && (childAt = viewGroup.getChildAt(0)) != null) {
            childAt.setBackgroundDrawable(null);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = childAt.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.scaleX(1.0f);
                viewPropertyAnimatorAnimate.scaleY(1.0f);
                viewPropertyAnimatorAnimate.setDuration(200L);
                viewPropertyAnimatorAnimate.start();
            }
        }
        this.j = null;
        this.k = 0;
        this.f.setText("");
        this.s = null;
        this.b.setPadding(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
        this.v = null;
        this.i.c.clear();
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery.IGalleryLayout
    public void setGalleryLayoutListener(InterfaceC1658160t8t interfaceC1658160t8t) {
        this.G = interfaceC1658160t8t;
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery.IGalleryLayout
    public void setPreviewDataCallback(InterfaceC1658150t8s callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.H = callback;
    }

    public void setThumbBitmap(Function1<? super Integer, Bitmap> thumbBitmapHelper) {
        Intrinsics.checkNotNullParameter(thumbBitmapHelper, "thumbBitmapHelper");
        ViewOnClickListenerC554840Lih viewOnClickListenerC554840Lih = this.i;
        viewOnClickListenerC554840Lih.getClass();
        viewOnClickListenerC554840Lih.b = thumbBitmapHelper;
    }

    public final void LJII(final int i) {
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.b.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: X.0tAo
            public final /* synthetic */ C1659340tAn b;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C1659340tAn c1659340tAn;
                View view;
                int i2 = i;
                C1659340tAn c1659340tAn2 = this.b;
                int i3 = c1659340tAn2.k;
                if (i2 != i3) {
                    return;
                }
                c1659340tAn2.F = c1659340tAn2.c.findViewByPosition(i3);
                C1659340tAn c1659340tAn3 = this.b;
                View view2 = c1659340tAn3.F;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                if ((view2 instanceof ViewGroup) && view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jp_);
                }
                c1659340tAn3.E = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (AWEPadAlbumDetailAdapt2.LIZ() && (view = (c1659340tAn = this.b).F) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
                    c1659340tAn.r = r1[0] - c1659340tAn.q;
                }
                C1659340tAn c1659340tAn4 = this.b;
                View view3 = c1659340tAn4.E;
                if (view3 != null) {
                    C1044620dBJ.LJJJZ(view3, (int) UIUtils.dip2Px(c1659340tAn4.getContext(), 44.0f));
                }
                C1659340tAn c1659340tAn5 = this.b;
                View view4 = c1659340tAn5.F;
                if (view4 != null) {
                    C1044620dBJ.LJJJZ(view4, (int) UIUtils.dip2Px(c1659340tAn5.getContext(), 64.0f));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.b.getViewTreeObserver(), this);
            }

            {
                this.b = this;
            }
        });
    }

    public final void LJIIIIZZ(final int i) {
        if (this.k == i) {
            return;
        }
        final View viewFindViewByPosition = this.c.findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            LJIIJ(i, viewFindViewByPosition, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.b.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0tAt
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    View view = viewFindViewByPosition;
                    if (view != null) {
                        this.LJIIJ(i, view, true);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.ui.gal.GalleryLayout", "com_bytedance_ies_ugc_aweme_horizon_feed_ui_gallery_GalleryLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery.IGalleryLayout
    public void setData(List<ImageUrlStruct> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f3583t = false;
        ViewOnClickListenerC554840Lih viewOnClickListenerC554840Lih = this.i;
        ((ArrayList) viewOnClickListenerC554840Lih.a).clear();
        viewOnClickListenerC554840Lih.c.clear();
        ((ArrayList) viewOnClickListenerC554840Lih.a).addAll(list);
        viewOnClickListenerC554840Lih.notifyDataSetChanged();
        this.h.setText(String.valueOf(list.size()));
        this.L = (list.size() * this.M) / (getScreenWidth() * 0.7f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1659340tAn(Context ctx) throws Throwable {
        super(ctx, null, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = ctx;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GalleryLayout_<init>_mainHandler");
        this.l = transmitHandler;
        this.L = -1.0f;
        this.M = UIUtils.dip2Px(ctx, 37.0f);
        ASListenerS22S0100000_33 aSListenerS22S0100000_33 = new ASListenerS22S0100000_33(this, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d27f6, this, true);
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
        ViewOnClickListenerC554840Lih viewOnClickListenerC554840Lih = new ViewOnClickListenerC554840Lih();
        this.i = viewOnClickListenerC554840Lih;
        galleryRecyclerView.setAdapter(viewOnClickListenerC554840Lih);
        galleryRecyclerView.addOnScrollListener(aSListenerS22S0100000_33);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ctx, 0, false);
        this.c = linearLayoutManager;
        galleryRecyclerView.setLayoutManager(linearLayoutManager);
    }

    public final void LIZJ(int i, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (LIZLLL()) {
            float rawX = ev.getRawX();
            this.o = rawX;
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(rawX - this.u, getScreenWidth() * 0.7f), 0.0f) / (getScreenWidth() * 0.7f);
            int iCoerceAtMost = 0;
            if (fCoerceAtLeast != 0.0f) {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) (this.i.getItemCount() * fCoerceAtLeast), this.i.getItemCount() - 1) + 1;
            }
            if (this.o >= getScreenWidth() * 0.75f) {
                LinearLayoutManager linearLayoutManager = this.c;
                if ((linearLayoutManager instanceof LinearLayoutManager) && linearLayoutManager != null) {
                    linearLayoutManager.setStackFromEnd(true);
                }
            }
            LJII(iCoerceAtMost);
        } else {
            LJII(i);
        }
        this.q = ev.getRawX();
        ev.getRawY();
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
        LJI(44.0f, i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if ((view2 instanceof ViewGroup) && view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jp_);
        }
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.D = view2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            fPx2dip2 = UIUtils.px2dip(getContext(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth());
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fPx2dip2, 33.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS217S0100000_33(this, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0tAr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.A = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659340tAn c1659340tAn = this.a;
                C1044620dBJ.LJJJZ(c1659340tAn.B, (int) UIUtils.dip2Px(c1659340tAn.getContext(), 33.0f));
                this.a.A = null;
            }
        });
        valueAnimatorOfFloat.start();
        this.A = valueAnimatorOfFloat;
        if (this.D != null) {
            fPx2dip = UIUtils.px2dip(getContext(), r0.getWidth());
        } else {
            fPx2dip = 53.0f;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fPx2dip, 37.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS217S0100000_33(this, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0tAs
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.C = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659340tAn c1659340tAn = this.a;
                C1044620dBJ.LJJJZ(c1659340tAn.D, (int) UIUtils.dip2Px(c1659340tAn.getContext(), 37.0f));
                this.a.C = null;
            }
        });
        valueAnimatorOfFloat2.start();
        this.C = valueAnimatorOfFloat2;
    }

    public final void LJI(final float f, int i) {
        float fPx2dip;
        float fPx2dip2;
        float fFloatValue;
        Pair<Integer, Float> pair = this.N;
        if (pair != null && pair.getFirst().intValue() == i) {
            Pair<Integer, Float> pair2 = this.N;
            if (pair2 != null) {
                fFloatValue = pair2.getSecond().floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue > f) {
                return;
            }
        }
        this.N = new Pair<>(Integer.valueOf(i), Float.valueOf(f));
        View viewFindViewByPosition = this.c.findViewByPosition(i);
        this.z = viewFindViewByPosition;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if ((viewFindViewByPosition instanceof ViewGroup) && viewFindViewByPosition != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.jp_);
        }
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            fPx2dip = UIUtils.px2dip(getContext(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth());
        } else {
            fPx2dip = 33.0f;
        }
        View view = this.f3582m;
        if (view != null) {
            C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(getContext(), 33.0f));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fPx2dip, f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS217S0100000_33(this, 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0tAp
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659340tAn c1659340tAn = this.a;
                c1659340tAn.w = null;
                c1659340tAn.I = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659340tAn c1659340tAn = this.a;
                C1044620dBJ.LJJJZ(c1659340tAn.x, (int) UIUtils.dip2Px(c1659340tAn.getContext(), f));
                C1659340tAn c1659340tAn2 = this.a;
                c1659340tAn2.w = null;
                c1659340tAn2.I = false;
            }
        });
        valueAnimatorOfFloat.start();
        this.w = valueAnimatorOfFloat;
        if (this.z != null) {
            fPx2dip2 = UIUtils.px2dip(getContext(), r0.getWidth());
        } else {
            fPx2dip2 = 37.0f;
        }
        C1044620dBJ.LJJJZ(this.n, (int) UIUtils.dip2Px(getContext(), 37.0f));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fPx2dip2, 20.0f + f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS217S0100000_33(this, 3));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0tAq
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659340tAn c1659340tAn = this.a;
                c1659340tAn.y = null;
                c1659340tAn.I = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1659340tAn c1659340tAn = this.a;
                C1044620dBJ.LJJJZ(c1659340tAn.z, (int) UIUtils.dip2Px(c1659340tAn.getContext(), f + 20.0f));
                C1659340tAn c1659340tAn2 = this.a;
                c1659340tAn2.y = null;
                c1659340tAn2.I = false;
            }
        });
        valueAnimatorOfFloat2.start();
        this.y = valueAnimatorOfFloat2;
        this.f3582m = this.x;
        this.n = this.z;
        if (f > 44.0f) {
            this.I = true;
        }
    }

    public final void LJIIIZ(Function1 function1, float f, float f2) {
        LJIIJJI(new ALambdaS917S0100000_33(function1, (Function1<? super InterfaceC1658140t8r, Unit>) 41), f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0tAu, java.lang.Runnable] */
    public final void LJIIJ(final int i, final View selectItemView, boolean z) {
        boolean z2;
        String strValueOf;
        long jLongValue;
        Long l;
        Intrinsics.checkNotNullParameter(selectItemView, "selectItemView");
        if (!Intrinsics.areEqual(selectItemView, this.j)) {
            LJFF();
            RunnableC1659410tAu runnableC1659410tAu = this.f3581J;
            if (runnableC1659410tAu != null) {
                QmiHandler.removeCallbacks2(this.l, runnableC1659410tAu);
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
                ?? r3 = new Runnable() { // from class: X.0tAu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.LIZ(i, selectItemView);
                    }
                };
                this.f3581J = r3;
                this.l.postDelayed(r3, 200L);
            } else {
                LIZ(i, selectItemView);
            }
        }
        if (this.k != i || !this.f3583t) {
            this.k = i;
            this.f3583t = true;
            if (this.b.getTop() - this.p > UIUtils.dip2Px(getContext(), 100.0f)) {
                z2 = true;
            } else {
                z2 = false;
            }
            Function1<? super InterfaceC1658140t8r, Unit> function1 = this.s;
            if (function1 != null) {
                function1.invoke(new C1658130t8q(this.k, z2, z, false));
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

    public final void LJIIJJI(Function1 function1, float f, float f2) {
        boolean z;
        int childAdapterPosition;
        this.K = f - this.o;
        this.s = function1;
        this.o = f;
        this.p = f2;
        if (LIZLLL()) {
            if (!this.f3583t) {
                int screenWidth = (int) (getScreenWidth() * 0.15f);
                this.u = screenWidth;
                this.b.setPadding(screenWidth, 0, screenWidth, 0);
                this.f3583t = true;
                Function1<? super InterfaceC1658140t8r, Unit> function12 = this.s;
                if (function12 != null) {
                    function12.invoke(new C1658130t8q(this.k, false, true, false));
                }
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0t90
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1659340tAn c1659340tAn = this.a;
                        c1659340tAn.f.setText(String.valueOf(c1659340tAn.k + 1));
                    }
                });
            }
            int screenWidth2 = getScreenWidth();
            float f3 = this.o;
            int i = this.u;
            if (f3 >= i && f3 <= screenWidth2 - i) {
                View viewFindChildViewUnder = this.b.findChildViewUnder(f3, UIUtils.dip2Px(getContext(), 25.0f));
                if (viewFindChildViewUnder != null) {
                    childAdapterPosition = this.b.getChildAdapterPosition(viewFindChildViewUnder);
                } else {
                    childAdapterPosition = 0;
                }
                if (this.k != childAdapterPosition) {
                    UIUtils.dip2Px(getContext(), 37.0f);
                    getScrollXDistance();
                    LJIIIIZZ(childAdapterPosition);
                }
                int screenWidth3 = getScreenWidth();
                float f4 = this.o;
                if (f4 >= this.u && f4 <= screenWidth3 - r1) {
                    GalleryRecyclerView galleryRecyclerView = this.b;
                    float f5 = this.K * this.L;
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
            if (f3 < i) {
                this.b.smoothScrollToPosition(0);
                LJIIIIZZ(0);
                return;
            } else {
                this.b.smoothScrollToPosition(this.i.getItemCount() - 1);
                LJIIIIZZ(this.i.getItemCount() - 1);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.b, new int[2]);
        float fCoerceIn = RangesKt___RangesKt.coerceIn(((f + this.r) - r7[0]) * getGestureRatio(), 5.0f, RangesKt___RangesKt.coerceAtLeast(this.b.getWidth(), 5.0f));
        float[] fArr = {fCoerceIn, f2 - r7[1]};
        View viewFindChildViewUnder2 = this.b.findChildViewUnder(fCoerceIn, UIUtils.dip2Px(getContext(), 25.0f));
        if (viewFindChildViewUnder2 != null) {
            if (!Intrinsics.areEqual(viewFindChildViewUnder2, this.j)) {
                LJFF();
                int childAdapterPosition2 = this.b.getChildAdapterPosition(viewFindChildViewUnder2);
                LJIIJ(childAdapterPosition2, viewFindChildViewUnder2, false);
                if (childAdapterPosition2 > -1 && this.d.getVisibility() == 0) {
                    SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
                    SlidesPhotosLoader.LIZJ(this.a, (ImageUrlStruct) ((ArrayList) this.i.a).get(childAdapterPosition2), this.d, new ALambdaS133S0101000_33(this, childAdapterPosition2, 0));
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
        function1.invoke(new C1658130t8q(this.k, z, false, true));
    }
}
