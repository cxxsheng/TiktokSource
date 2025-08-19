package X;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DOR, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DOR extends RecyclerView.ViewHolder implements C1DOB {
    public final ChooseMusicGeneralViewHolder.StyleConfig a;
    public final InterfaceC2259411DOu b;
    public C532600Knv c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public final Space j;
    public final DmtTextView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4695m;
    public int n;
    public float o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final SmartImageView f4696t;

    public final void h2(boolean z) {
        this.i.clearAnimation();
        if (z) {
            this.i.setVisibility(0);
            this.i.setImageResource(R.drawable.__res_0x7f0829d4);
        } else {
            this.i.setVisibility(0);
            this.i.setImageResource(R.drawable.__res_0x7f082948);
        }
    }

    public final void i2(boolean z) {
        if (z) {
            this.itemView.setClickable(false);
            ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            this.n = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            this.o = this.k.getAlpha();
            Object value = this.r.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ValueAnimator) value).cancel();
            Object value2 = this.s.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((ValueAnimator) value2).cancel();
            if (this.a.getHasCut()) {
                this.h.setVisibility(8);
            }
            Object value3 = this.s.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((ValueAnimator) value3).start();
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        if (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin != ((Number) this.q.getValue()).intValue()) {
            ViewGroup.LayoutParams layoutParams3 = this.j.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = ((Number) this.q.getValue()).intValue();
            this.j.requestLayout();
        }
        if (this.a.getHasCut()) {
            this.h.setVisibility(8);
        }
        this.k.setAlpha(0.0f);
    }

    public final void j2(boolean z) {
        if (z) {
            this.itemView.setClickable(false);
            ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            this.n = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            this.o = this.k.getAlpha();
            Object value = this.r.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ValueAnimator) value).cancel();
            Object value2 = this.s.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((ValueAnimator) value2).cancel();
            if (this.a.getHasCut()) {
                this.h.setVisibility(0);
            }
            Object value3 = this.r.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((ValueAnimator) value3).start();
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        if (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin != ((Number) this.p.getValue()).intValue()) {
            ViewGroup.LayoutParams layoutParams3 = this.j.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = ((Number) this.p.getValue()).intValue();
            this.j.requestLayout();
        }
        if (this.a.getHasCut()) {
            this.h.setVisibility(0);
        }
        this.k.setAlpha(1.0f);
    }

    @Override // X.C1DOB
    public final void O(boolean z, boolean z2) throws Resources.NotFoundException {
        if (z) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.itemView.getContext(), R.anim.rotate_anim);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            this.i.setImageResource(R.drawable.__res_0x7f084977);
            this.i.startAnimation(animationLoadAnimation);
            return;
        }
        this.i.clearAnimation();
        h2(z2);
        boolean z3 = !z2;
        if (this.f4695m) {
            return;
        }
        if (z3) {
            i2(true);
        } else {
            j2(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DOR(View itemView, ChooseMusicGeneralViewHolder.StyleConfig style, C2259301DOj listener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = style;
        this.b = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a82);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a8c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._47s_res_0x7f0ac9ff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (Space) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3im_res_0x7f0abfb3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2___res_0x7f0abe15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.l = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 361));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 360));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS529S0200000_4(this, itemView, 90));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS529S0200000_4(this, itemView, 89));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        smartImageView.setPlaceholderImage(R.drawable.__res_0x7f08295d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "apply(...)");
        this.f4696t = smartImageView;
    }
}
