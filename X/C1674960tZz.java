package X;

import Y.AUListenerS217S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.view.galleryview.GalleryRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674960tZz extends RelativeLayout {
    public final Context a;
    public final GalleryRecyclerView b;
    public final LinearLayoutManager c;
    public final C1438005dH d;
    public int e;
    public Function1<? super Integer, Unit> f;
    public boolean g;
    public final int h;
    public int i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f3628m;
    public ValueAnimator n;
    public View o;
    public ValueAnimator p;
    public View q;
    public ValueAnimator r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f3629t;
    public View u;
    public View v;
    public View w;
    public View x;

    public final Context getCtx() {
        return this.a;
    }

    public final void setOnGallerySwitchListener(Function1<? super Integer, Unit> ls) {
        Intrinsics.checkNotNullParameter(ls, "ls");
        this.f = ls;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.v.galleryview.GalleryLayout", "com_ss_android_ugc_aweme_im_sdk_view_galleryview_GalleryLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(List<? extends UrlModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C1438005dH c1438005dH = this.d;
        ((ArrayList) c1438005dH.a).clear();
        ((ArrayList) c1438005dH.a).addAll(list);
        c1438005dH.notifyDataSetChanged();
        this.g = false;
        this.l = (list.size() * this.f3628m) / (this.h * 0.7f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1674960tZz(Context ctx) throws Throwable {
        super(ctx, null, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = ctx;
        this.e = -1;
        this.h = ScreenUtils.getScreenWidth(getContext());
        this.l = -1.0f;
        this.f3628m = UIUtils.dip2Px(ctx, 37.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d186b, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jqc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GalleryRecyclerView galleryRecyclerView = (GalleryRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = galleryRecyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ctx, 0, false);
        this.c = linearLayoutManager;
        galleryRecyclerView.setLayoutManager(linearLayoutManager);
        C1438005dH c1438005dH = new C1438005dH();
        this.d = c1438005dH;
        galleryRecyclerView.setAdapter(c1438005dH);
    }

    public final void LIZ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        float fPx2dip;
        float fPx2dip2;
        float fPx2dip3;
        if (this.e == i) {
            return;
        }
        Function1<? super Integer, Unit> function1 = this.f;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        this.e = i;
        View viewFindViewByPosition = this.c.findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            View view = this.x;
            this.x = viewFindViewByPosition;
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.p;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimator3 = this.r;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            ValueAnimator valueAnimator4 = this.f3629t;
            if (valueAnimator4 != null) {
                valueAnimator4.cancel();
            }
            View viewFindViewByPosition2 = this.c.findViewByPosition(i);
            this.q = viewFindViewByPosition2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            if (!(viewFindViewByPosition2 instanceof ViewGroup)) {
                viewFindViewByPosition2 = null;
            }
            if (viewFindViewByPosition2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition2, R.id.jp_);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                fPx2dip = UIUtils.px2dip(getContext(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth());
            } else {
                fPx2dip = 33.0f;
            }
            final float fPx2dip4 = 44.0f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fPx2dip, 44.0f);
            valueAnimatorOfFloat.setDuration(200L);
            View view2 = this.v;
            if (view2 != null) {
                ViewExtensionKt.LJIIIIZZ(view2, (int) UIUtils.dip2Px(getContext(), 33.0f));
            }
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS217S0100000_33(this, 25));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0ta2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.n = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1674960tZz c1674960tZz = this.a;
                    ViewExtensionKt.LJIIIIZZ(c1674960tZz.o, (int) UIUtils.dip2Px(c1674960tZz.getContext(), fPx2dip4));
                    this.a.n = null;
                }
            });
            valueAnimatorOfFloat.start();
            this.n = valueAnimatorOfFloat;
            if (this.q != null) {
                fPx2dip2 = UIUtils.px2dip(getContext(), r0.getWidth());
            } else {
                fPx2dip2 = 37.0f;
            }
            ViewExtensionKt.LJIIIIZZ(this.w, (int) UIUtils.dip2Px(getContext(), 37.0f));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fPx2dip2, 64.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS217S0100000_33(this, 26));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0ta3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.p = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1674960tZz c1674960tZz = this.a;
                    ViewExtensionKt.LJIIIIZZ(c1674960tZz.q, (int) UIUtils.dip2Px(c1674960tZz.getContext(), fPx2dip4 + 20.0f));
                    this.a.p = null;
                }
            });
            valueAnimatorOfFloat2.start();
            this.p = valueAnimatorOfFloat2;
            this.v = this.o;
            this.w = this.q;
            if ((view instanceof ViewGroup) && view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jp_);
            }
            this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.u = view;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                fPx2dip4 = UIUtils.px2dip(getContext(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth());
            }
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(fPx2dip4, 33.0f);
            valueAnimatorOfFloat3.setDuration(200L);
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS217S0100000_33(this, 23));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.0ta0
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.r = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1674960tZz c1674960tZz = this.a;
                    ViewExtensionKt.LJIIIIZZ(c1674960tZz.s, (int) UIUtils.dip2Px(c1674960tZz.getContext(), 33.0f));
                    this.a.r = null;
                }
            });
            valueAnimatorOfFloat3.start();
            this.r = valueAnimatorOfFloat3;
            if (this.u != null) {
                fPx2dip3 = UIUtils.px2dip(getContext(), r0.getWidth());
            } else {
                fPx2dip3 = 53.0f;
            }
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(fPx2dip3, 37.0f);
            valueAnimatorOfFloat4.setDuration(200L);
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS217S0100000_33(this, 24));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.0ta1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.f3629t = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1674960tZz c1674960tZz = this.a;
                    ViewExtensionKt.LJIIIIZZ(c1674960tZz.u, (int) UIUtils.dip2Px(c1674960tZz.getContext(), 37.0f));
                    this.a.f3629t = null;
                }
            });
            valueAnimatorOfFloat4.start();
            this.f3629t = valueAnimatorOfFloat4;
        }
    }
}
