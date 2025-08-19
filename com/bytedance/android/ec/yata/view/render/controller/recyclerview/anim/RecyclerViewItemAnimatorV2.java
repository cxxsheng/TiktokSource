package com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim;

import X.AbstractC1829700xbZ;
import X.AbstractC1829710xba;
import X.AbstractC1829720xbb;
import X.AbstractC1829730xbc;
import X.C0E5Z;
import X.C0E77;
import X.C1829600xbP;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class RecyclerViewItemAnimatorV2 extends SimpleItemAnimator {
    public static final /* synthetic */ KProperty[] LJI;
    public YataStoreData LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 19));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 22));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 21));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 20));
    public final YaTaInstance LJFF;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RecyclerViewItemAnimatorV2.class), "addAnimator", "getAddAnimator()Lcom/bytedance/android/ec/yata/view/render/controller/recyclerview/anim/AbsAddAnimator;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RecyclerViewItemAnimatorV2.class), "removeAnimator", "getRemoveAnimator()Lcom/bytedance/android/ec/yata/view/render/controller/recyclerview/anim/AbsRemoveAnimator;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RecyclerViewItemAnimatorV2.class), "moveAnimator", "getMoveAnimator()Lcom/bytedance/android/ec/yata/view/render/controller/recyclerview/anim/AbsMoveAnimator;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RecyclerViewItemAnimatorV2.class), "changeAnimator", "getChangeAnimator()Lcom/bytedance/android/ec/yata/view/render/controller/recyclerview/anim/AbsChangeAnimator;");
        Reflection.property1(propertyReference1Impl4);
        LJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final AbstractC1829710xba LIZ() {
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LJI;
        return (AbstractC1829710xba) lazy.getValue();
    }

    public final AbstractC1829700xbZ LIZIZ() {
        Lazy lazy = this.LJ;
        KProperty[] kPropertyArr = LJI;
        return (AbstractC1829700xbZ) lazy.getValue();
    }

    public final AbstractC1829720xbb LIZJ() {
        Lazy lazy = this.LIZLLL;
        KProperty[] kPropertyArr = LJI;
        return (AbstractC1829720xbb) lazy.getValue();
    }

    public final AbstractC1829730xbc LIZLLL() {
        Lazy lazy = this.LIZJ;
        KProperty[] kPropertyArr = LJI;
        return (AbstractC1829730xbc) lazy.getValue();
    }

    public final void LJ() {
        if (!isRunning()) {
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-Main", AFLambdaS334S0000000_36.get$arr$(17));
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        LIZJ().LIZLLL();
        LIZLLL().LIZLLL();
        LIZ().LIZLLL();
        LIZIZ().LIZJ();
        dispatchAnimationsFinished();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        LIZLLL().LJI();
        LIZJ().LJI();
        LIZIZ().LJ();
        LIZ().LJI();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if (!LIZLLL().LJFF() && !LIZ().LJFF() && !LIZJ().LJFF() && !LIZIZ().LIZLLL()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        return LIZ().LJIIIIZZ(viewHolder);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        return LIZLLL().LJIIIIZZ(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        LIZJ().LIZJ(viewHolder);
        LIZ().LIZJ(viewHolder);
        LIZLLL().LIZJ(viewHolder);
        LIZIZ().LIZIZ(viewHolder);
        LJ();
    }

    public RecyclerViewItemAnimatorV2(YaTaInstance yaTaInstance) {
        this.LJFF = yaTaInstance;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<? extends Object> list) {
        boolean zLJIILIIL;
        C0E5Z c0e5zLJIILJJIL;
        Strategy strategy;
        C0E77 c0e77LIZ = C1829600xbP.LIZ(viewHolder);
        if (c0e77LIZ != null && (c0e5zLJIILJJIL = c0e77LIZ.LJIILJJIL()) != null) {
            YaTaInstance yaTaInstance = this.LJFF;
            YataStoreData yataStoreData = this.LIZ;
            String str = null;
            if (yataStoreData != null) {
                strategy = yataStoreData.LIZJ;
                str = yataStoreData.LJ;
            } else {
                strategy = null;
            }
            zLJIILIIL = c0e5zLJIILJJIL.LJIILIIL(yaTaInstance, strategy, str);
        } else {
            zLJIILIIL = false;
        }
        return !zLJIILIIL;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        return LIZJ().LJIIIIZZ(viewHolder, i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        LIZIZ().LIZ(viewHolder, viewHolder2, i, i2, i3, i4);
        return true;
    }
}
