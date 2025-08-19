package com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim;

import X.AbstractC1829720xbb;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS17S0102000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class DefaultMoveAnimator extends AbstractC1829720xbb {
    public static final /* synthetic */ KProperty[] LJII;
    public final long LJ;
    public final Lazy LJFF;
    public final RecyclerViewItemAnimatorV2 LJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DefaultMoveAnimator.class), "interpolator", "getInterpolator()Landroid/animation/TimeInterpolator;");
        Reflection.property1(propertyReference1Impl);
        LJII = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.AbsAnimator
    public final void LJII(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public DefaultMoveAnimator(RecyclerViewItemAnimatorV2 recyclerViewItemAnimatorV2) {
        super(recyclerViewItemAnimatorV2);
        this.LJI = recyclerViewItemAnimatorV2;
        this.LJ = 200L;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(13));
    }

    @Override // com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.AbsAnimator
    public final ViewPropertyAnimator LJ(RecyclerView.ViewHolder viewHolder) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewHolder.itemView.animate();
        Lazy lazy = this.LJFF;
        KProperty[] kPropertyArr = LJII;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.setInterpolator((TimeInterpolator) lazy.getValue()).translationX(0.0f).translationY(0.0f);
        if (!this.LJI.LIZ().LJFF() && !this.LJI.LIZLLL().LJFF()) {
            viewPropertyAnimatorTranslationY.setDuration(0L);
            return viewPropertyAnimatorTranslationY;
        }
        viewPropertyAnimatorTranslationY.setDuration(this.LJ);
        return viewPropertyAnimatorTranslationY;
    }

    @Override // X.AbstractC1829720xbb
    public final boolean LJIIIIZZ(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        int translationX = i3 - (i + ((int) view.getTranslationX()));
        View view2 = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view2, "holder.itemView");
        int translationY = i4 - (i2 + ((int) view2.getTranslationY()));
        if (translationX == 0 && translationY == 0) {
            return LIZ(viewHolder, false, AFLambdaS334S0000000_36.get$arr$(12));
        }
        return LIZ(viewHolder, true, new ALambdaS17S0102000_20(viewHolder, translationX, translationY, 0));
    }
}
