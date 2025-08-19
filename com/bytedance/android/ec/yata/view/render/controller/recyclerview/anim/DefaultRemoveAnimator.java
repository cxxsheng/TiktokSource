package com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim;

import X.AbstractC1829730xbc;
import X.C0E5Z;
import X.C0E77;
import X.C1829600xbP;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class DefaultRemoveAnimator extends AbstractC1829730xbc {
    public static final /* synthetic */ KProperty[] LJIIIIZZ;
    public final long LJ;
    public final Lazy LJFF;
    public final YaTaInstance LJI;
    public final RecyclerViewItemAnimatorV2 LJII;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DefaultRemoveAnimator.class), "interpolator", "getInterpolator()Landroid/animation/TimeInterpolator;");
        Reflection.property1(propertyReference1Impl);
        LJIIIIZZ = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.AbsAnimator
    public final void LJII(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        view.setAlpha(1.0f);
    }

    @Override // com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.AbsAnimator
    public final ViewPropertyAnimator LJ(RecyclerView.ViewHolder viewHolder) {
        ViewPropertyAnimator duration = viewHolder.itemView.animate().setDuration(this.LJ);
        Lazy lazy = this.LJFF;
        KProperty[] kPropertyArr = LJIIIIZZ;
        ViewPropertyAnimator viewPropertyAnimatorAlpha = duration.setInterpolator((TimeInterpolator) lazy.getValue()).alpha(0.0f);
        Intrinsics.checkExpressionValueIsNotNull(viewPropertyAnimatorAlpha, "holder.itemView.animate(…r)\n            .alpha(0f)");
        return viewPropertyAnimatorAlpha;
    }

    @Override // X.AbstractC1829730xbc
    public final boolean LJIIIIZZ(RecyclerView.ViewHolder viewHolder) {
        boolean zLJIILL;
        C0E5Z c0e5zLJIILJJIL;
        Strategy strategy;
        final View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        final float alpha = view.getAlpha();
        C0E77 c0e77LIZ = C1829600xbP.LIZ(viewHolder);
        if (c0e77LIZ != null && (c0e5zLJIILJJIL = c0e77LIZ.LJIILJJIL()) != null) {
            YaTaInstance yaTaInstance = this.LJI;
            YataStoreData yataStoreData = this.LJII.LIZ;
            String str = null;
            if (yataStoreData != null) {
                strategy = yataStoreData.LIZJ;
                str = yataStoreData.LJ;
            } else {
                strategy = null;
            }
            zLJIILL = c0e5zLJIILJJIL.LJIILL(yaTaInstance, strategy, str);
        } else {
            zLJIILL = false;
        }
        return LIZ(viewHolder, zLJIILL, new Function0<Unit>() { // from class: com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.DefaultRemoveAnimator$animateRemove$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                view.setAlpha(alpha);
                return Unit.INSTANCE;
            }
        });
    }

    public DefaultRemoveAnimator(YaTaInstance yaTaInstance, RecyclerViewItemAnimatorV2 recyclerViewItemAnimatorV2) {
        super(recyclerViewItemAnimatorV2);
        this.LJI = yaTaInstance;
        this.LJII = recyclerViewItemAnimatorV2;
        this.LJ = 200L;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(14));
    }
}
