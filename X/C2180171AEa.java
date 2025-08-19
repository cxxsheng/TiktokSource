package X;

import Y.ARunnableS177S0200000_46;
import Y.ARunnableS41S0400000_46;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.cache.ChangeEvent;
import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.1AEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2180171AEa<Item> extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC2180281AEl {
    public final LifecycleOwner a;
    public final LogConfig<Item> b;
    public final InterfaceC2180411AEy<Item> c;
    public final C2180061ADp<Item, ?, ?> d;
    public final C1AEP<Item> e;
    public final C2180301AEn<Item> f;
    public RecyclerView g;
    public Function1<? super List<? extends Item>, C01FC> h;
    public boolean i;
    public final Set<Integer> j;
    public InterfaceC2180291AEm k;
    public final C1AFA l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public final void LLLLJI() {
        final Function1<? super List<? extends Item>, C01FC> function1 = this.h;
        if (function1 == null) {
            return;
        }
        if (this.c.size() > 0) {
            if (this.g != null) {
                LLLLIL(function1);
                return;
            }
            return;
        }
        this.c.LIZLLL().LIZLLL(C1AE2.LIZIZ).LJFF(this.a, new C1AFQ() { // from class: X.1AEi
            @Override // X.C1AFQ
            public final void update(Object obj) {
                C2180171AEa this$0 = this.LIZ;
                Function1 initialPos = function1;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(initialPos, "$initialPos");
                if (this$0.g != null && this$0.h != null) {
                    this$0.LLLLIL(initialPos);
                }
            }
        });
    }

    @Override // X.InterfaceC2180281AEl
    public final void LLLLIIIILLL(C1EQH provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.k = provider;
        C2180301AEn<Item> c2180301AEn = this.f;
        c2180301AEn.getClass();
        c2180301AEn.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C2180301AEn<Item> c2180301AEn = this.f;
        c2180301AEn.getClass();
        c2180301AEn.LJ = null;
        recyclerView.removeOnScrollListener(c2180301AEn.LJII);
        this.e.getClass();
        this.l.LIZJ(recyclerView);
        this.g = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.g = recyclerView;
        LLLLJI();
        this.e.getClass();
        C2180301AEn<Item> c2180301AEn = this.f;
        c2180301AEn.getClass();
        c2180301AEn.LJ = recyclerView;
        recyclerView.addOnScrollListener(c2180301AEn.LJII);
        C1AFA c1afa = this.l;
        c1afa.getClass();
        c1afa.LIZJ = recyclerView;
        if (!c1afa.LIZLLL) {
            c1afa.LIZ(recyclerView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getItemViewType(int r9) {
        /*
            r8 = this;
            X.1AEP<Item> r7 = r8.e
            X.1AEy<Item> r0 = r8.c
            java.util.List r1 = r0.get()
            r7.getClass()
            java.lang.String r0 = "items"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.Map<java.lang.Integer, X.1AEf<Item, ?>> r6 = r7.LIZJ
            java.lang.String r0 = "providers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r5 = r6.size()
            r4 = 0
            java.lang.Object r3 = r1.get(r9)
            if (r5 <= 0) goto L49
        L22:
            int r2 = r4 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r0 = r6
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.1AEf r0 = (X.InterfaceC2180221AEf) r0
            boolean r0 = r0.LIZIZ(r9, r3)
            if (r0 == 0) goto L45
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
        L3e:
            if (r0 == 0) goto L55
            int r0 = r0.intValue()
            return r0
        L45:
            if (r2 >= r5) goto L49
            r4 = r2
            goto L22
        L49:
            X.1AEf<Item, ?> r0 = r7.LIZIZ
            if (r0 == 0) goto L55
            r0 = 2147483646(0x7ffffffe, float:NaN)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L3e
        L55:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "No FluentHolderProvider added that matches position="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = " in data source"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2180171AEa.getItemViewType(int):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1AEP<Item> c1aep = this.e;
        c1aep.getClass();
        InterfaceC2180221AEf interfaceC2180221AEfLIZ = c1aep.LIZ(holder.getItemViewType());
        if (interfaceC2180221AEfLIZ != null) {
            return interfaceC2180221AEfLIZ.LJII(holder);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" and viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1AEP<Item> c1aep = this.e;
        c1aep.getClass();
        InterfaceC2180221AEf interfaceC2180221AEfLIZ = c1aep.LIZ(holder.getItemViewType());
        if (interfaceC2180221AEfLIZ != null) {
            interfaceC2180221AEfLIZ.LJI(holder);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" and viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1AEP<Item> c1aep = this.e;
        c1aep.getClass();
        InterfaceC2180221AEf interfaceC2180221AEfLIZ = c1aep.LIZ(holder.getItemViewType());
        if (interfaceC2180221AEfLIZ != null) {
            interfaceC2180221AEfLIZ.onViewRecycled(holder);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" and viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    public final void LLLLIL(Function1<? super List<? extends Item>, C01FC> function1) {
        RecyclerView recyclerView = this.g;
        if (recyclerView == null) {
            return;
        }
        function1.invoke(this.c.get()).getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
            LogConfig<Item> logConfig = this.b;
            if (logConfig != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("设置初始位置 —— pos: ");
                sb.append(0);
                sb.append(", offset: ");
                sb.append(0);
                sb.append(", linearLayoutManager");
                logConfig.LIZ("FluentRecyclerAdapter", StringBuilderCache.release(sb));
            }
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
            LogConfig<Item> logConfig2 = this.b;
            if (logConfig2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("设置初始位置 —— pos: ");
                sb2.append(0);
                sb2.append(", offset: ");
                sb2.append(0);
                sb2.append(", staggeredLayoutManager");
                logConfig2.LIZ("FluentRecyclerAdapter", StringBuilderCache.release(sb2));
            }
        } else {
            LogConfig<Item> logConfig3 = this.b;
            if (logConfig3 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("设置初始位置 —— pos: ");
                sb3.append(0);
                sb3.append(", offset: ");
                sb3.append(0);
                sb3.append(", unknown manager: ");
                sb3.append(layoutManager);
                logConfig3.LIZ("FluentRecyclerAdapter", StringBuilderCache.release(sb3));
            }
        }
        this.h = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView.ViewHolder r7) {
        /*
            r6 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.1AEP<Item> r1 = r6.e
            r1.getClass()
            int r0 = r7.getItemViewType()
            X.1AEf r0 = r1.LIZ(r0)
            if (r0 == 0) goto L97
            r0.LJFF(r7)
            X.1AEm r3 = r6.k
            int r4 = r7.getAdapterPosition()
            r5 = 0
            if (r3 == 0) goto L96
            boolean r0 = r6.i
            if (r0 == 0) goto L58
            X.1ADp<Item, ?, ?> r0 = r6.d
            X.1AFJ<java.lang.Boolean> r0 = r0.LIZJ
            Data r1 = r0.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L58
            java.util.Set<java.lang.Integer> r1 = r6.j
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L58
            java.util.Set<java.lang.Integer> r1 = r6.j
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.add(r0)
            X.1ADp<Item, ?, ?> r2 = r6.d
            int r1 = r3.LJ(r4)
            X.1ADl<Item, Response, RequestParam> r0 = r2.LIZ
            boolean r0 = r0.LJIILJJIL
            if (r0 != 0) goto L58
            X.1ADo<Item, Response, RequestParam> r0 = r2.LIZIZ
            r0.LIZ(r1, r5)
        L58:
            X.1AEn<Item> r1 = r6.f
            int r3 = r3.LJ(r4)
            r1.getClass()
            androidx.recyclerview.widget.RecyclerView r0 = r1.LJ
            if (r0 == 0) goto L96
            java.util.Map<java.lang.Integer, X.1AEn<Item>$b> r0 = r1.LIZLLL
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L71:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getKey()
            java.lang.Number r0 = (java.lang.Number) r0
            r0.intValue()
            java.lang.Object r0 = r1.getValue()
            r0.getClass()
            r0.getClass()
            r0.getClass()
            if (r3 >= 0) goto L71
            goto L71
        L96:
            return
        L97:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "No provider found for "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " for item at position = "
            r1.append(r0)
            int r0 = r7.getAdapterPosition()
            r1.append(r0)
            java.lang.String r0 = " and viewType = "
            r1.append(r0)
            android.view.View r0 = r7.itemView
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2180171AEa.onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1AFA c1afa = this.l;
        c1afa.getClass();
        RecyclerView recyclerView = c1afa.LIZJ;
        if (!c1afa.LIZLLL && recyclerView != null) {
            c1afa.LIZ(recyclerView);
        }
        this.e.LIZIZ(holder, i, this.c.get());
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C2180301AEn<Item> c2180301AEn = this.f;
        int itemViewType = holder.getItemViewType();
        C14SG c14sg = (C14SG) ((LinkedHashMap) c2180301AEn.LJI).get(Integer.valueOf(itemViewType));
        if (c14sg != null) {
            Iterator it = ((LinkedHashMap) c14sg.LIZIZ).keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                Map map = (Map) ((LinkedHashMap) c14sg.LIZIZ).get(Integer.valueOf(iIntValue));
                if (map != null && !map.isEmpty()) {
                    Map<Integer, List<Long>> map2 = c14sg.LIZLLL;
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
                    Object arrayList = linkedHashMap.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList);
                    }
                    ((List) arrayList).add(Long.valueOf(jCurrentTimeMillis2));
                }
            }
        }
        LogConfig<Item> logConfig = this.b;
        if (logConfig != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("绑定 ViewHolder，ViewHolder 类型为 ");
            sb.append((Object) holder.getClass().getSimpleName());
            sb.append("，绑定数据为 ");
            sb.append(C2180161ADz.LIZ(this.b, this.c.get(i)));
            sb.append("，耗时 ");
            sb.append(jCurrentTimeMillis2);
            sb.append(" 毫秒");
            logConfig.LIZ("FluentRecyclerAdapter", StringBuilderCache.release(sb));
        }
        C2180061ADp<Item, ?, ?> c2180061ADp = this.d;
        if (!c2180061ADp.LIZ.LJIILJJIL) {
            c2180061ADp.LIZIZ.LIZ(i, false);
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1AEP<Item> c1aep = this.e;
        c1aep.getClass();
        InterfaceC2180221AEf interfaceC2180221AEfLIZ = c1aep.LIZ(i);
        if (interfaceC2180221AEfLIZ != null) {
            ?? LJIIIIZZ = interfaceC2180221AEfLIZ.LJIIIIZZ(parent, c1aep.LIZ);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            C14SG c14sg = (C14SG) ((LinkedHashMap) this.f.LJI).get(Integer.valueOf(i));
            if (c14sg != null) {
                Iterator it = ((LinkedHashMap) c14sg.LIZIZ).keySet().iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Map map = (Map) ((LinkedHashMap) c14sg.LIZIZ).get(Integer.valueOf(iIntValue));
                    if (map != null && !map.isEmpty()) {
                        Map<Integer, List<Long>> map2 = c14sg.LIZJ;
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
                        Object arrayList = linkedHashMap.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(numValueOf, arrayList);
                        }
                        ((List) arrayList).add(Long.valueOf(jCurrentTimeMillis2));
                    }
                }
            }
            LogConfig<Item> logConfig = this.b;
            if (logConfig != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("创建 ViewHolder，ViewHolder 类型为 ");
                sb.append((Object) LJIIIIZZ.getClass().getSimpleName());
                sb.append("，耗时 ");
                sb.append(jCurrentTimeMillis2);
                sb.append(" 毫秒");
                logConfig.LIZ("FluentRecyclerAdapter", StringBuilderCache.release(sb));
            }
            return LJIIIIZZ;
        }
        throw new NullPointerException(Intrinsics.stringPlus("No FluentHolderProvider added for ViewType ", Integer.valueOf(i)));
    }

    public C2180171AEa(LifecycleOwner lifecycleOwner, LogConfig logConfig, ListCache cache, C2180061ADp eventDispatcher, C1AE8 fluentUIConfig, C1AEP holderManager, C2180301AEn renderManager) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        Intrinsics.checkNotNullParameter(fluentUIConfig, "fluentUIConfig");
        Intrinsics.checkNotNullParameter(holderManager, "holderManager");
        Intrinsics.checkNotNullParameter(renderManager, "renderManager");
        this.a = lifecycleOwner;
        this.b = logConfig;
        this.c = cache;
        this.d = eventDispatcher;
        this.e = holderManager;
        this.f = renderManager;
        this.j = new LinkedHashSet();
        this.l = new C1AFA(fluentUIConfig, cache);
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.getItemAnimator();
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final boolean z = fluentUIConfig.LJII;
        C1AFJ<C1AFH> c1afj = cache.LJFF;
        Executor executor = C1AE2.LIZIZ;
        c1afj.LIZLLL(executor).LJFF(lifecycleOwner, new C1AFQ() { // from class: X.1AEj
            /* JADX WARN: Type inference failed for: r1v1, types: [T, Y.ARunnableS41S0400000_46] */
            @Override // X.C1AFQ
            public final void update(Object obj) {
                RecyclerView recyclerView2;
                Ref.BooleanRef notifyAll = booleanRef;
                C2180171AEa this$0 = this;
                boolean z2 = z;
                Intrinsics.checkNotNullParameter(notifyAll, "$notifyAll");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (notifyAll.element) {
                    this$0.notifyDataSetChanged();
                    notifyAll.element = false;
                    if (z2 && (recyclerView2 = this$0.g) != null) {
                        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                        if (layoutManager instanceof LinearLayoutManager) {
                            TimonTransmit.android_view_View_postOnAnimation(recyclerView2, new ARunnableS177S0200000_46(layoutManager, this$0, 8));
                        } else {
                            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                                return;
                            }
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            ?? aRunnableS41S0400000_46 = new ARunnableS41S0400000_46(recyclerView2, layoutManager, this$0, objectRef, 1);
                            objectRef.element = aRunnableS41S0400000_46;
                            aRunnableS41S0400000_46.run();
                        }
                    }
                }
            }
        });
        cache.LJIIJ(AFLambdaS405S0000000_46.get$arr$(6)).LIZLLL(executor).LJFF(lifecycleOwner, new C1AFQ() { // from class: X.1AEu
            @Override // X.C1AFQ
            public final void update(Object obj) {
                Ref.BooleanRef notifyAll = booleanRef;
                C2180171AEa this$0 = this;
                ChangeEvent changeEvent = (ChangeEvent) obj;
                Intrinsics.checkNotNullParameter(notifyAll, "$notifyAll");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (changeEvent != null && !notifyAll.element) {
                    int i = changeEvent.LIZIZ;
                    int i2 = changeEvent.LJ;
                    int i3 = changeEvent.LIZ;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 4) {
                                if (i3 != 8) {
                                    if (i3 == 16) {
                                        int i4 = changeEvent.LJFF;
                                        if (i2 > 1) {
                                            if (i > i4) {
                                                Iterator<Integer> it = RangesKt___RangesKt.until(0, i2).iterator();
                                                while (it.hasNext()) {
                                                    int iNextInt = ((IntIterator) it).nextInt();
                                                    this$0.notifyItemMoved(i + iNextInt, iNextInt + i4);
                                                }
                                                return;
                                            }
                                            Iterator<Integer> it2 = RangesKt___RangesKt.reversed(RangesKt___RangesKt.until(0, i2)).iterator();
                                            while (it2.hasNext()) {
                                                int iNextInt2 = ((IntIterator) it2).nextInt();
                                                this$0.notifyItemMoved(i + iNextInt2, iNextInt2 + i4);
                                            }
                                            return;
                                        }
                                        this$0.notifyItemMoved(i, i4);
                                        return;
                                    }
                                    return;
                                }
                                this$0.notifyItemRangeChanged(i, i2);
                                return;
                            }
                            notifyAll.element = true;
                            return;
                        }
                        this$0.notifyItemRangeRemoved(i, i2);
                        return;
                    }
                    this$0.notifyItemRangeInserted(i, i2);
                }
            }
        });
        C1AFD.LIZ(this, logConfig, "FluentRecyclerAdapter");
        this.h = fluentUIConfig.LIZ;
        LLLLJI();
        eventDispatcher.LIZJ.LIZLLL(executor).LJFF(lifecycleOwner, new C1AFQ() { // from class: X.1AEb
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1AFQ
            public final void update(Object obj) {
                RecyclerView recyclerView2;
                C2180171AEa this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    this$0.i = true;
                    this$0.j.clear();
                    return;
                }
                InterfaceC2180291AEm interfaceC2180291AEm = this$0.k;
                if (interfaceC2180291AEm == null || (recyclerView2 = this$0.g) == null || this$0.d.LIZ.LJIILJJIL) {
                    return;
                }
                Iterator<Integer> it = RangesKt___RangesKt.until(0, recyclerView2.getChildCount()).iterator();
                while (it.hasNext()) {
                    int iLJ = interfaceC2180291AEm.LJ(recyclerView2.getChildAdapterPosition(recyclerView2.getChildAt(((IntIterator) it).nextInt())));
                    if (iLJ >= 0 && iLJ < this$0.c.size()) {
                        C2180061ADp<Item, ?, ?> c2180061ADp = this$0.d;
                        if (!c2180061ADp.LIZ.LJIILJJIL) {
                            c2180061ADp.LIZIZ.LIZ(iLJ, false);
                        }
                    }
                }
            }
        });
    }
}
