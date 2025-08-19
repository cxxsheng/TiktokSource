package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.LaunchListFixHelper;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.RecyclerViewItemAnimatorV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0xbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829840xbn extends AbstractC1829870xbq<RecyclerView> {
    public static final /* synthetic */ KProperty[] LJI;
    public C1829850xbo LJ;
    public final Lazy LJFF;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1829840xbn.class), "itemAnimator", "getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;");
        Reflection.property1(propertyReference1Impl);
        LJI = new KProperty[]{propertyReference1Impl};
    }

    public C1829840xbn() {
        super("body");
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 6));
    }

    public final void LJ(boolean z) {
        if (z) {
            if (LIZIZ().getItemAnimator() == null) {
                RecyclerView recyclerViewLIZIZ = LIZIZ();
                Lazy lazy = this.LJFF;
                KProperty[] kPropertyArr = LJI;
                recyclerViewLIZIZ.setItemAnimator((RecyclerView.ItemAnimator) lazy.getValue());
                return;
            }
            return;
        }
        LIZIZ().setItemAnimator(null);
    }

    @Override // X.AbstractC1829870xbq
    public final void LIZJ(ViewGroup viewGroup, InterfaceC1829970xc0 interfaceC1829970xc0, YaTaInstance yaTaInstance) {
        super.LIZJ(viewGroup, interfaceC1829970xc0, yaTaInstance);
        this.LJ = new C1829850xbo(yaTaInstance);
        RecyclerView recyclerViewLIZIZ = LIZIZ();
        C1829850xbo c1829850xbo = this.LJ;
        if (c1829850xbo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        recyclerViewLIZIZ.setAdapter(c1829850xbo);
        LIZIZ().setItemAnimator(null);
    }

    @Override // X.AbstractC1829870xbq
    public final void LIZLLL(YataStoreData yataStoreData, LinkedHashSet linkedHashSet, Function0 function0) {
        Lazy lazy = this.LJFF;
        KProperty[] kPropertyArr = LJI;
        RecyclerView.ItemAnimator itemAnimator = (RecyclerView.ItemAnimator) lazy.getValue();
        if (!(itemAnimator instanceof RecyclerViewItemAnimatorV2)) {
            itemAnimator = null;
        }
        RecyclerViewItemAnimatorV2 recyclerViewItemAnimatorV2 = (RecyclerViewItemAnimatorV2) itemAnimator;
        if (recyclerViewItemAnimatorV2 != null) {
            recyclerViewItemAnimatorV2.LIZ = yataStoreData;
        }
        Strategy strategy = yataStoreData.LIZJ;
        final List<? extends T> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet);
        boolean z = true;
        if (LIZ().LJIILJJIL.LJIIJ) {
            YaTaInstance yaTaInstanceLIZ = LIZ();
            C1829850xbo c1829850xbo = this.LJ;
            if (c1829850xbo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            List<? extends InterfaceC1829780xbh> list = c1829850xbo.a.LIZJ;
            RecyclerView.ItemAnimator itemAnimator2 = LIZIZ().getItemAnimator();
            if (itemAnimator2 == null || !itemAnimator2.isRunning()) {
                z = false;
            }
            LJ(C1829750xbe.LIZ(yaTaInstanceLIZ, yataStoreData, list, mutableList, z));
        } else if (LIZ().LJIILJJIL.LIZIZ && LIZ().LJIIZILJ && Intrinsics.areEqual(strategy, C0E6E.LIZIZ) && !C1829760xbf.LIZ(LIZ().LJI())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            C1829850xbo c1829850xbo2 = this.LJ;
            if (c1829850xbo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            for (InterfaceC1829780xbh interfaceC1829780xbh : c1829850xbo2.a.LIZJ) {
                String strLJIJJ = interfaceC1829780xbh.LIZJ().LJIJJ();
                arrayList.add(strLJIJJ);
                C0E5Z c0e5zLJIILJJIL = interfaceC1829780xbh.LIZJ().LJIILJJIL();
                if (c0e5zLJIILJJIL != null && c0e5zLJIILJJIL.LJIILJJIL(LIZ())) {
                    arrayList2.add(strLJIJJ);
                }
            }
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                InterfaceC1829780xbh interfaceC1829780xbh2 = (InterfaceC1829780xbh) it.next();
                String strLJIJJ2 = interfaceC1829780xbh2.LIZJ().LJIJJ();
                arrayList3.add(strLJIJJ2);
                C0E5Z c0e5zLJIILJJIL2 = interfaceC1829780xbh2.LIZJ().LJIILJJIL();
                if (c0e5zLJIILJJIL2 != null && c0e5zLJIILJJIL2.LJIIJJI(LIZ())) {
                    arrayList4.add(strLJIJJ2);
                }
            }
            Iterator it2 = arrayList4.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!arrayList.contains(it2.next())) {
                        break;
                    }
                } else {
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        if (!arrayList3.contains(it3.next())) {
                            break;
                        }
                    }
                }
            }
            LJ(z);
        } else {
            z = false;
            LJ(z);
        }
        C1829850xbo c1829850xbo3 = this.LJ;
        if (c1829850xbo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        RecyclerView recyclerViewLIZIZ = LIZIZ();
        RunnableC1829860xbp runnableC1829860xbp = new RunnableC1829860xbp(this, function0);
        final C1829910xbu<InterfaceC1829780xbh> c1829910xbu = c1829850xbo3.a;
        List<? extends InterfaceC1829780xbh> list2 = c1829910xbu.LIZIZ;
        if (mutableList == list2) {
            runnableC1829860xbp.run();
            return;
        }
        if (mutableList == 0) {
            if (list2 == null) {
                Intrinsics.throwNpe();
            }
            int size = list2.size();
            c1829910xbu.LIZIZ = null;
            c1829910xbu.LIZJ = CollectionsKt__CollectionsKt.emptyList();
            c1829910xbu.LIZLLL.onRemoved(0, size);
            runnableC1829860xbp.run();
            return;
        }
        if (list2 == null) {
            c1829910xbu.LIZIZ = mutableList;
            List<? extends T> listUnmodifiableList = Collections.unmodifiableList(mutableList);
            Intrinsics.checkExpressionValueIsNotNull(listUnmodifiableList, "Collections.unmodifiableList(newList)");
            c1829910xbu.LIZJ = listUnmodifiableList;
            c1829910xbu.LIZLLL.onInserted(0, mutableList.size());
            runnableC1829860xbp.run();
            return;
        }
        final List list3 = CollectionsKt___CollectionsKt.toList(list2);
        if (list3 == null) {
            list3 = new ArrayList();
        }
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0xbv
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return mutableList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return list3.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Object obj = list3.get(i);
                Object obj2 = mutableList.get(i2);
                if (obj != null) {
                    if (obj2 != null) {
                        return c1829910xbu.LJ.getDiffCallback().areContentsTheSame(obj, obj2);
                    }
                } else if (obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object obj = list3.get(i);
                Object obj2 = mutableList.get(i2);
                if (obj != null) {
                    if (obj2 != null) {
                        return c1829910xbu.LJ.getDiffCallback().areItemsTheSame(obj, obj2);
                    }
                    return false;
                }
                if (obj2 == null) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                Object obj = list3.get(i);
                Object obj2 = mutableList.get(i2);
                if (obj != null && obj2 != null) {
                    return c1829910xbu.LJ.getDiffCallback().getChangePayload(obj, obj2);
                }
                throw new AssertionError();
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(diffResultCalculateDiff, "DiffUtil.calculateDiff(o…\n            }\n        })");
        c1829910xbu.LIZIZ = mutableList;
        if (recyclerViewLIZIZ.isComputingLayout()) {
            LaunchListFixHelper launchListFixHelper = c1829910xbu.LIZ;
            ALambdaS155S0400000_36 aLambdaS155S0400000_36 = new ALambdaS155S0400000_36(c1829910xbu, mutableList, diffResultCalculateDiff, runnableC1829860xbp, 0);
            launchListFixHelper.LIZ = recyclerViewLIZIZ;
            launchListFixHelper.LIZIZ.offer(aLambdaS155S0400000_36);
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            yaTaLog.d("LaunchListFixHelper", new ALambdaS838S0100000_7(launchListFixHelper, 111));
            if (!launchListFixHelper.LIZJ) {
                yaTaLog.d("LaunchListFixHelper", AFLambdaS303S0000000_7.get$arr$(221));
                launchListFixHelper.LIZ();
                return;
            } else {
                yaTaLog.d("LaunchListFixHelper", AFLambdaS303S0000000_7.get$arr$(222));
                return;
            }
        }
        YaTaLog.INSTANCE.d("SyncListDiffer", AFLambdaS334S0000000_36.get$arr$(10));
        List<? extends T> listUnmodifiableList2 = Collections.unmodifiableList(mutableList);
        Intrinsics.checkExpressionValueIsNotNull(listUnmodifiableList2, "Collections.unmodifiableList(newList)");
        c1829910xbu.LIZJ = listUnmodifiableList2;
        diffResultCalculateDiff.dispatchUpdatesTo(c1829910xbu.LIZLLL);
        runnableC1829860xbp.run();
    }
}
