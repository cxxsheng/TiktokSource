package com.bytedance.android.ec.hybrid.list.prebind;

import X.C5643021u;
import X.C589380MxJ;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybridSettings;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECHybridRecyclerViewPreBindHelper {
    public final ECHybridRecyclerView LIZ;
    public VirtualLayoutManager LIZJ;
    public RecyclerView.RecycledViewPool LIZLLL;
    public RecyclerView.Recycler LJ;
    public List<? extends RecyclerView.ViewHolder> LJFF;
    public List<Integer> LJI;
    public Field LJII;
    public Field LJIIIIZZ;
    public Field LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIILIIL;
    public Boolean LJIILL;
    public final Map<Integer, RecyclerView.ViewHolder> LIZIZ = new HashMap();
    public final boolean LJIIL = true;
    public int LJIILJJIL = 2;

    public final void LIZ() {
        ECHybridRecyclerView eCHybridRecyclerView;
        ECHybridListAdapter adapter;
        if (this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = true;
        if (ECHybridSettings.LIZIZ() && (eCHybridRecyclerView = this.LIZ) != null && (adapter = eCHybridRecyclerView.getAdapter()) != null) {
            Set<RecyclerView.ViewHolder> holders = CollectionsKt___CollectionsKt.toSet(((HashMap) this.LIZIZ).values());
            Intrinsics.checkNotNullParameter(holders, "holders");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (RecyclerView.ViewHolder viewHolder : holders) {
                if (viewHolder instanceof BaseViewHolder) {
                    linkedHashSet.add(viewHolder);
                    ((BaseViewHolder) viewHolder).onRelease();
                }
            }
            adapter.g.removeAll(linkedHashSet);
        }
        ((HashMap) this.LIZIZ).clear();
        this.LJIIJJI = false;
    }

    public final void setInterrupted(boolean z) {
        this.LJIIJ = z;
    }

    public final void setPreBindCount(int i) {
        this.LJIILJJIL = i;
    }

    public ECHybridRecyclerViewPreBindHelper(ECHybridRecyclerView eCHybridRecyclerView) {
        this.LIZ = eCHybridRecyclerView;
    }

    public final void LIZIZ(final int i, final ECHybridListAdapter eCHybridListAdapter) {
        if (this.LIZ == null) {
            return;
        }
        if (this.LJIIJ && this.LJIIL) {
            return;
        }
        if (!((HashMap) this.LIZIZ).containsKey(Integer.valueOf(i))) {
            List<Integer> list = this.LJI;
            if (list != null) {
                if (((ArrayList) list).contains(Integer.valueOf(i))) {
                    return;
                }
            }
            final int itemViewType = eCHybridListAdapter.getItemViewType(i);
            if (itemViewType == ECHybridListItemType.INVALID.getType()) {
                return;
            }
            C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.ec.hybrid.list.prebind.ECHybridRecyclerViewPreBindHelper$handlePreBindInternal$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    RecyclerView.ViewHolder viewHolderOnCreateViewHolder;
                    boolean z;
                    ViewGroup.LayoutParams layoutParams;
                    ECHybridRecyclerViewPreBindHelper eCHybridRecyclerViewPreBindHelper = this.this$0;
                    if (eCHybridRecyclerViewPreBindHelper.LIZLLL == null) {
                        eCHybridRecyclerViewPreBindHelper.LIZLLL = eCHybridRecyclerViewPreBindHelper.LIZ.getRecycledViewPool();
                    }
                    RecyclerView.RecycledViewPool recycledViewPool = this.this$0.LIZLLL;
                    if (recycledViewPool != null) {
                        viewHolderOnCreateViewHolder = recycledViewPool.getRecycledView(itemViewType);
                    } else {
                        viewHolderOnCreateViewHolder = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#preBind#: vh type=");
                    sb.append(itemViewType);
                    sb.append(", From pool=");
                    if (viewHolderOnCreateViewHolder != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.d("NaMallPreBind", StringBuilderCache.release(sb));
                    if (viewHolderOnCreateViewHolder == null) {
                        viewHolderOnCreateViewHolder = eCHybridListAdapter.onCreateViewHolder(itemViewType, this.this$0.LIZ);
                    }
                    ECHybridRecyclerViewPreBindHelper eCHybridRecyclerViewPreBindHelper2 = this.this$0;
                    if (eCHybridRecyclerViewPreBindHelper2.LJIIIIZZ == null) {
                        eCHybridRecyclerViewPreBindHelper2.LJIIIIZZ = RecyclerView.ViewHolder.class.getDeclaredField("mItemViewType");
                        Field field = this.this$0.LJIIIIZZ;
                        if (field != null) {
                            field.setAccessible(true);
                        }
                    }
                    ECHybridRecyclerViewPreBindHelper eCHybridRecyclerViewPreBindHelper3 = this.this$0;
                    if (eCHybridRecyclerViewPreBindHelper3.LJII == null) {
                        eCHybridRecyclerViewPreBindHelper3.LJII = RecyclerView.ViewHolder.class.getDeclaredField("mPosition");
                        Field field2 = this.this$0.LJII;
                        if (field2 != null) {
                            field2.setAccessible(true);
                        }
                    }
                    Field field3 = this.this$0.LJIIIIZZ;
                    if (field3 != null) {
                        field3.set(viewHolderOnCreateViewHolder, Integer.valueOf(itemViewType));
                    }
                    Field field4 = this.this$0.LJII;
                    if (field4 != null) {
                        field4.set(viewHolderOnCreateViewHolder, Integer.valueOf(i));
                    }
                    ECHybridRecyclerViewPreBindHelper eCHybridRecyclerViewPreBindHelper4 = this.this$0;
                    View itemView = viewHolderOnCreateViewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    int i2 = i;
                    eCHybridRecyclerViewPreBindHelper4.getClass();
                    if (itemView.getLayoutParams() != null) {
                        if (itemView.getLayoutParams() instanceof RecyclerView.LayoutParams) {
                            layoutParams = itemView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        } else {
                            layoutParams = new RecyclerView.LayoutParams(itemView.getLayoutParams());
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
                        try {
                            if (eCHybridRecyclerViewPreBindHelper4.LJIIIZ == null) {
                                Field declaredField = RecyclerView.LayoutParams.class.getDeclaredField("mViewHolder");
                                eCHybridRecyclerViewPreBindHelper4.LJIIIZ = declaredField;
                                if (declaredField != null) {
                                    declaredField.setAccessible(true);
                                }
                            }
                            Field field5 = eCHybridRecyclerViewPreBindHelper4.LJIIIZ;
                            if (field5 != null) {
                                field5.set(layoutParams, viewHolderOnCreateViewHolder);
                            }
                            RecyclerView.Recycler recycler = eCHybridRecyclerViewPreBindHelper4.LJ;
                            if (recycler != null) {
                                recycler.bindViewToPosition(itemView, i2);
                            }
                            ((HashMap) eCHybridRecyclerViewPreBindHelper4.LIZIZ).put(Integer.valueOf(i2), viewHolderOnCreateViewHolder);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.pre28.ech8", "hitv", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LIZJ(Boolean bool, Integer num, Integer num2, Long l, boolean z) throws Throwable {
        boolean zBooleanValue;
        long jLongValue;
        int iIntValue;
        int iIntValue2;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        int itemCount;
        final ECHybridListAdapter adapter;
        Boolean bool2;
        ECHybridRecyclerView eCHybridRecyclerView;
        ECHybridListAdapter adapter2;
        Object objCreateFailure;
        RecyclerView.Recycler recycler;
        VirtualLayoutManager layoutManager;
        RecyclerView.Recycler recycler2;
        List<? extends RecyclerView.ViewHolder> list;
        Integer numValueOf;
        ECHybridListAdapter adapter3;
        List<?> list2 = null;
        if (this.LIZJ == null) {
            ECHybridRecyclerView eCHybridRecyclerView2 = this.LIZ;
            if (eCHybridRecyclerView2 != null) {
                layoutManager = eCHybridRecyclerView2.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (!(layoutManager instanceof VirtualLayoutManager)) {
                layoutManager = null;
            }
            this.LIZJ = layoutManager;
            try {
                Field declaredField = RecyclerView.class.getDeclaredField("mRecycler");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this.LIZ);
                if (obj instanceof RecyclerView.Recycler) {
                    recycler2 = (RecyclerView.Recycler) obj;
                } else {
                    recycler2 = null;
                }
                this.LJ = recycler2;
                Field declaredField2 = RecyclerView.Recycler.class.getDeclaredField("mCachedViews");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(this.LJ);
                if (obj2 instanceof List) {
                    list = (List) obj2;
                } else {
                    list = null;
                }
                this.LJFF = list;
                StringBuilder sb = new StringBuilder("#preBind#:initSuccess recycler=");
                sb.append(this.LJ);
                sb.append(", cachedViews=");
                List<? extends RecyclerView.ViewHolder> list3 = this.LJFF;
                if (list3 != null) {
                    numValueOf = Integer.valueOf(list3.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                Logger.d("NaMallPreBind", sb.toString());
                this.LJI = new ArrayList();
                ECHybridRecyclerView eCHybridRecyclerView3 = this.LIZ;
                if (eCHybridRecyclerView3 != null && (adapter3 = eCHybridRecyclerView3.getAdapter()) != null) {
                    adapter3.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Mz2
                        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                        public final void onChanged() {
                            this.LIZ.LIZ();
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                        public final void onItemRangeChanged(int i, int i2) {
                            this.LIZ.LIZ();
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                        public final void onItemRangeInserted(int i, int i2) {
                            this.LIZ.LIZ();
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                        public final void onItemRangeRemoved(int i, int i2) {
                            this.LIZ.LIZ();
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                        public final void onItemRangeMoved(int i, int i2, int i3) {
                            this.LIZ.LIZ();
                        }
                    });
                }
                this.LJIILIIL = true;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.pre28.ech8", "incad", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (!this.LJIILIIL) {
            return;
        }
        List<Integer> list4 = this.LJI;
        if (list4 != null) {
            ((ArrayList) list4).clear();
        }
        List<? extends RecyclerView.ViewHolder> list5 = this.LJFF;
        if (list5 != null) {
            for (RecyclerView.ViewHolder viewHolder : list5) {
                List<Integer> list6 = this.LJI;
                if (list6 != null) {
                    ((ArrayList) list6).add(Integer.valueOf(viewHolder.getLayoutPosition()));
                }
            }
        }
        if (ECHybridSettings.LIZIZ() && (bool2 = this.LJIILL) != null && !Intrinsics.areEqual(bool2, Boolean.valueOf(z)) && (eCHybridRecyclerView = this.LIZ) != null && (adapter2 = eCHybridRecyclerView.getAdapter()) != null) {
            ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 21);
            HashSet<BaseViewHolder> hashSet = adapter2.g;
            ArrayList arrayList = new ArrayList();
            Iterator<BaseViewHolder> it = hashSet.iterator();
            while (it.hasNext()) {
                BaseViewHolder next = it.next();
                if (next.itemView.getParent() == null) {
                    arrayList.add(next);
                }
            }
            Set<RecyclerView.ViewHolder> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
            if (adapter2.f == null) {
                try {
                    Field declaredField3 = RecyclerView.class.getDeclaredField("mRecycler");
                    declaredField3.setAccessible(true);
                    Object obj3 = declaredField3.get(adapter2.b.getRecyclerView());
                    if (obj3 instanceof RecyclerView.Recycler) {
                        recycler = (RecyclerView.Recycler) obj3;
                    } else {
                        recycler = null;
                    }
                    Field declaredField4 = RecyclerView.Recycler.class.getDeclaredField("mCachedViews");
                    declaredField4.setAccessible(true);
                    Object obj4 = declaredField4.get(recycler);
                    if (obj4 instanceof List) {
                        list2 = (List) obj4;
                    }
                    adapter2.f = list2;
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.e.hy.lis.ech4", "inrec8cacvieifnee", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZIZ(C589380MxJ.LIZIZ, "reflect recyclerView#mRecycler#mCachedViews failed");
                    if (HybridAppInfoService.INSTANCE.isLocalTest()) {
                        throw thM1869exceptionOrNullimpl;
                    }
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            RecyclerView.RecycledViewPool recycledViewPool = adapter2.b.getRecyclerView().getRecycledViewPool();
            Intrinsics.checkNotNullExpressionValue(recycledViewPool, "getRecycledViewPool(...)");
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            for (RecyclerView.ViewHolder viewHolder2 : mutableSet) {
                List<?> list7 = adapter2.f;
                if (list7 != null && list7.contains(viewHolder2)) {
                    linkedHashSet.add(viewHolder2);
                }
                for (RecyclerView.ViewHolder recycledView = recycledViewPool.getRecycledView(viewHolder2.getItemViewType()); recycledView != null; recycledView = recycledViewPool.getRecycledView(viewHolder2.getItemViewType())) {
                    linkedHashSet2.add(recycledView);
                }
            }
            Iterator it2 = linkedHashSet2.iterator();
            while (it2.hasNext()) {
                recycledViewPool.putRecycledView((RecyclerView.ViewHolder) it2.next());
            }
            TypeIntrinsics.asMutableCollection(mutableSet).removeAll(linkedHashSet);
            TypeIntrinsics.asMutableCollection(mutableSet).removeAll(linkedHashSet2);
            if (!mutableSet.isEmpty()) {
                adapter2.g.removeAll(mutableSet);
                Iterator it3 = mutableSet.iterator();
                while (it3.hasNext()) {
                    BaseViewHolder baseViewHolder = (BaseViewHolder) it3.next();
                    baseViewHolder.onRelease();
                    aLambdaS898S0100000_14.invoke(baseViewHolder);
                }
            }
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 20;
        }
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        if (num != null) {
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = this.LJIILJJIL;
        }
        VirtualLayoutManager virtualLayoutManager = this.LIZJ;
        if (virtualLayoutManager != null) {
            iFindFirstVisibleItemPosition = virtualLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        int i = iFindFirstVisibleItemPosition + iIntValue;
        VirtualLayoutManager virtualLayoutManager2 = this.LIZJ;
        if (virtualLayoutManager2 != null) {
            iFindLastVisibleItemPosition = virtualLayoutManager2.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = 0;
        }
        int i2 = iFindLastVisibleItemPosition + iIntValue;
        VirtualLayoutManager virtualLayoutManager3 = this.LIZJ;
        if (virtualLayoutManager3 != null) {
            itemCount = virtualLayoutManager3.getItemCount();
        } else {
            itemCount = 0;
        }
        ECHybridRecyclerView eCHybridRecyclerView4 = this.LIZ;
        if (eCHybridRecyclerView4 != null && (adapter = eCHybridRecyclerView4.getAdapter()) != null) {
            if (z) {
                if (zBooleanValue) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2 + iIntValue2 + 1, itemCount);
                    for (final int i3 = i2 + 1; i3 < iCoerceAtMost; i3++) {
                        TimonTransmit.android_view_View_postDelayed(this.LIZ, new Runnable() { // from class: X.0Mz0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZIZ(i3, adapter);
                            }
                        }, (i3 - r6) * jLongValue);
                    }
                } else {
                    int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(i2 + iIntValue2 + 1, itemCount);
                    for (int i4 = i2 + 1; i4 < iCoerceAtMost2; i4++) {
                        LIZIZ(i4, adapter);
                    }
                }
            } else if (zBooleanValue) {
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i, 0);
                for (final int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(i - iIntValue2, 0); iCoerceAtLeast2 < iCoerceAtLeast; iCoerceAtLeast2++) {
                    LIZIZ(iCoerceAtLeast2, adapter);
                    TimonTransmit.android_view_View_postDelayed(this.LIZ, new Runnable() { // from class: X.0Mz1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZIZ(iCoerceAtLeast2, adapter);
                        }
                    }, (iCoerceAtLeast2 - RangesKt___RangesKt.coerceAtLeast(r7, 0)) * jLongValue);
                }
            } else {
                int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(i, 0);
                for (int iCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast(i - iIntValue2, 0); iCoerceAtLeast4 < iCoerceAtLeast3; iCoerceAtLeast4++) {
                    LIZIZ(iCoerceAtLeast4, adapter);
                }
            }
        }
        this.LJIILL = Boolean.valueOf(z);
    }
}
