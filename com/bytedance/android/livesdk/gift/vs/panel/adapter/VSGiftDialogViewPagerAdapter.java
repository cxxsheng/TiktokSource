package com.bytedance.android.livesdk.gift.vs.panel.adapter;

import X.AbstractC1652020syz;
import X.C1215210hcS;
import X.C1642540sjh;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1647940ssP;
import X.C1648290ssy;
import X.C1649000su7;
import X.C1649070suE;
import X.C1649910sva;
import X.C180R;
import X.InterfaceC1162204Zt;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS6S0211000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes39.dex */
public final class VSGiftDialogViewPagerAdapter extends PagerAdapter {
    public final C1647940ssP a;
    public final C1649910sva b;
    public final Map<Integer, Boolean> c;
    public final List<IGiftPage> d;
    public final Map<Integer, Integer> e;
    public final Map<Integer, C180R> f;
    public IntRange g;
    public IntRange h;
    public IntRange i;
    public final Map<Integer, IntRange> j;
    public long k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6559m;
    public boolean n;
    public final Map<Integer, Long> o;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.d).size();
    }

    public final void LJJI(RecyclerView recyclerView) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (recyclerView == null) {
            return;
        }
        Object tag = recyclerView.getTag();
        for (Map.Entry entry : ((LinkedHashMap) this.o).entrySet()) {
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            LJJII(recyclerView, ((Integer) tag).intValue(), ((Number) entry.getKey()).intValue(), ((Number) entry.getValue()).longValue(), jCurrentTimeMillis);
        }
        ((LinkedHashMap) this.o).clear();
    }

    public final void LJJIFFI(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<Integer> it = new IntRange(C1215210hcS.LIZ(linearLayoutManager, recyclerView, 66, false), C1215210hcS.LIZJ(linearLayoutManager, recyclerView, 66, false)).iterator();
            while (it.hasNext()) {
                this.o.put(Integer.valueOf(((IntIterator) it).nextInt()), Long.valueOf(jCurrentTimeMillis));
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (obj instanceof RecyclerView) {
            List<IGiftPage> list = this.d;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<IGiftPage> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getPageType()));
            }
            View view = (View) obj;
            if (!CollectionsKt___CollectionsKt.contains(arrayList, view.getTag())) {
                return -2;
            }
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                int pageType = ((IGiftPage) ((ArrayList) this.d).get(i)).getPageType();
                Object tag = view.getTag();
                if ((tag instanceof Integer) && pageType == ((Number) tag).intValue()) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View k, Object v) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        return Intrinsics.areEqual(k, v);
    }

    public VSGiftDialogViewPagerAdapter(C1647940ssP viewModel, C1649910sva c1649910sva) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = c1649910sva;
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.g = new IntRange(-1, -1);
        this.h = new IntRange(-1, -1);
        this.i = new IntRange(-1, -1);
        this.j = new LinkedHashMap();
        this.l = 50;
        this.o = new LinkedHashMap();
    }

    public final void LJJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = ((LinkedHashMap) this.c).get(Integer.valueOf(i));
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        this.c.put(Integer.valueOf(i), bool);
        if (!this.f.containsKey(Integer.valueOf(i))) {
            this.f.put(Integer.valueOf(i), new C180R(context, this.a, this.b));
        }
        C180R c180r = (C180R) ((LinkedHashMap) this.f).get(Integer.valueOf(i));
        if (c180r != null) {
            c180r.LLLLIL(C1648290ssy.LJIILLIIL(i));
        }
        notifyDataSetChanged();
    }

    public final void LJJIIZI(int i, int i2) {
        IntRange intRange;
        GiftContext giftContextLIZIZ;
        InterfaceC1162204Zt<C1642540sjh> interfaceC1162204ZtGl1;
        if (Intrinsics.areEqual(new IntRange(i, i2), new IntRange(0, 0))) {
            intRange = new IntRange(0, 0);
        } else {
            intRange = new IntRange((i / 4) + 1, (i2 / 4) + 1);
        }
        if (!Intrinsics.areEqual(intRange, this.i) && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162204ZtGl1 = giftContextLIZIZ.Gl1()) != null) {
            interfaceC1162204ZtGl1.setValue(new C1642540sjh((i / 4) + 1, (i2 / 4) + 1));
        }
        this.i = intRange;
    }

    public final void LJJIIJ(RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iLIZ = C1215210hcS.LIZ(linearLayoutManager, recyclerView, 50, false);
            int iLIZJ = C1215210hcS.LIZJ(linearLayoutManager, recyclerView, 50, false);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) this.o).entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                long jLongValue = ((Number) entry.getValue()).longValue();
                if (!new IntRange(iLIZ, iLIZJ).contains(iIntValue)) {
                    LJJII(recyclerView, i, iIntValue, jLongValue, jCurrentTimeMillis);
                } else {
                    linkedHashMap.put(Integer.valueOf(iIntValue), Long.valueOf(jLongValue));
                }
            }
            ((LinkedHashMap) this.o).clear();
            this.o.putAll(linkedHashMap);
            Iterator<Integer> it = new IntRange(C1215210hcS.LIZ(linearLayoutManager, recyclerView, 66, false), C1215210hcS.LIZJ(linearLayoutManager, recyclerView, 66, false)).iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if (!this.o.containsKey(Integer.valueOf(iNextInt))) {
                    this.o.put(Integer.valueOf(iNextInt), Long.valueOf(jCurrentTimeMillis));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c5  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object instantiateItem(android.view.ViewGroup r9, int r10) {
        /*
            r8 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            android.content.Context r2 = r9.getContext()
            java.util.List<com.bytedance.android.livesdk.gift.model.IGiftPage> r0 = r8.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r10)
            com.bytedance.android.livesdk.gift.model.IGiftPage r0 = (com.bytedance.android.livesdk.gift.model.IGiftPage) r0
            int r6 = r0.getPageType()
            java.util.Map<java.lang.Integer, X.180R> r1 = r8.f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r7 = r1.get(r0)
            androidx.recyclerview.widget.RecyclerView$Adapter r7 = (androidx.recyclerview.widget.RecyclerView.Adapter) r7
            if (r7 != 0) goto L30
            X.180R r7 = new X.180R
            X.0ssP r1 = r8.a
            X.0sva r0 = r8.b
            r7.<init>(r2, r1, r0)
        L30:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.util.Map<java.lang.Integer, X.180R> r0 = r8.f
            r0.put(r1, r7)
            X.C1648290ssy.LJIILLIIL(r6)
            java.util.Map<java.lang.Integer, X.180R> r1 = r8.f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = (androidx.recyclerview.widget.RecyclerView.Adapter) r0
            if (r0 == 0) goto L4f
            r0.notifyDataSetChanged()
        L4f:
            android.content.Context r3 = r9.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r3)
            r0 = 2131575588(0x7f0d4324, float:1.8776976E38)
            r2 = 0
            android.view.View r5 = r1.inflate(r0, r2)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            androidx.recyclerview.widget.RecyclerView$RecycledViewPool r1 = r5.getRecycledViewPool()
            r4 = 1
            r0 = 12
            r1.setMaxRecycledViews(r4, r0)
            r5.setAdapter(r7)
            r5.setItemAnimator(r2)
            com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager r1 = new com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager
            r0 = 4
            r1.<init>(r3, r0, r4)
            r5.setLayoutManager(r1)
            r3 = 0
            r5.setClipChildren(r3)
            r5.setClipToPadding(r3)
            Y.ASListenerS0S0302000_43 r1 = new Y.ASListenerS0S0302000_43
            r0 = 1
            r1.<init>(r5, r8, r6, r0)
            r5.addOnScrollListener(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r5.setTag(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r5.getLayoutManager()
            java.util.Map<java.lang.Integer, java.lang.Integer> r1 = r8.e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lf2
            int r1 = r0.intValue()
        Lb3:
            boolean r0 = r2 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto Lc5
            androidx.recyclerview.widget.LinearLayoutManager r2 = (androidx.recyclerview.widget.LinearLayoutManager) r2
            int r7 = r2.findFirstCompletelyVisibleItemPosition()
            int r0 = r2.findLastCompletelyVisibleItemPosition()
            if (r1 > r0) goto Lcc
            if (r7 > r1) goto Lcc
        Lc5:
            r5.scrollToPosition(r1)
        Lc8:
            r9.addView(r5)
            return r5
        Lcc:
            X.0ssP r0 = r8.a
            boolean r0 = r0.c
            if (r0 != 0) goto Lea
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 != 0) goto Lea
            boolean r0 = X.C1648180ssn.LIZ()
            if (r0 != 0) goto Lea
            r0 = 2
            int r0 = X.C1641050shI.LIZIZ(r0)
            r2.scrollToPositionWithOffset(r1, r0)
        Le6:
            r8.LJJIIZ(r5, r6, r3, r4)
            goto Lc8
        Lea:
            int r0 = X.C1641050shI.LIZIZ(r4)
            r2.scrollToPositionWithOffset(r1, r0)
            goto Le6
        Lf2:
            r1 = 0
            goto Lb3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.vs.panel.adapter.VSGiftDialogViewPagerAdapter.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (obj instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) obj;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                Object tag = recyclerView.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                this.e.put(Integer.valueOf(((Integer) tag).intValue()), Integer.valueOf(iFindFirstVisibleItemPosition));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007a A[LOOP:0: B:15:0x004f->B:26:0x007a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d A[EDGE_INSN: B:34:0x007d->B:27:0x007d BREAK  A[LOOP:0: B:15:0x004f->B:26:0x007a], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(androidx.recyclerview.widget.RecyclerView r10, boolean r11, int r12) {
        /*
            r9 = this;
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r10.getLayoutManager()
            boolean r0 = r3 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L97
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            if (r3 == 0) goto L97
            kotlin.ranges.IntRange r0 = r9.g
            int r5 = r0.getFirst()
            kotlin.ranges.IntRange r0 = r9.g
            int r2 = r0.getLast()
            int r0 = r9.l
            r1 = 0
            int r4 = X.C1215210hcS.LIZ(r3, r10, r0, r1)
            int r0 = r9.l
            int r3 = X.C1215210hcS.LIZJ(r3, r10, r0, r1)
            r7 = -1
            if (r5 == r7) goto L2a
            if (r5 <= r4) goto L2b
        L2a:
            r5 = r4
        L2b:
            if (r2 == r7) goto L2f
            if (r2 >= r3) goto L30
        L2f:
            r2 = r3
        L30:
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r0.<init>(r5, r2)
            r9.g = r0
            kotlin.ranges.IntRange r6 = r9.h
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            r1.<init>(r4, r3)
            kotlin.jvm.internal.ALambdaS969S0100000_32 r5 = new kotlin.jvm.internal.ALambdaS969S0100000_32
            r0 = 52
            r5.<init>(r10, r0)
            int r8 = r1.getFirst()
            int r2 = r1.getLast()
            if (r8 > r2) goto L7d
        L4f:
            if (r8 == r7) goto L7d
            boolean r0 = r6.contains(r8)
            if (r0 != 0) goto L78
            java.util.Map<java.lang.Integer, X.180R> r1 = r9.f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.180R r0 = (X.C180R) r0
            if (r0 == 0) goto L7d
            java.util.List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel<?>> r0 = r0.b
            if (r0 == 0) goto L7d
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r8)
            if (r1 == 0) goto L7d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r5.invoke(r0, r1)
        L78:
            if (r8 == r2) goto L7d
            int r8 = r8 + 1
            goto L4f
        L7d:
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r0.<init>(r4, r3)
            r9.h = r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r12)
            java.util.Map<java.lang.Integer, kotlin.ranges.IntRange> r1 = r9.j
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r0.<init>(r4, r3)
            r1.put(r2, r0)
            if (r11 == 0) goto L97
            r9.LJJIIZI(r4, r3)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.vs.panel.adapter.VSGiftDialogViewPagerAdapter.LJJIII(androidx.recyclerview.widget.RecyclerView, boolean, int):void");
    }

    public final void LJJIIZ(RecyclerView recyclerView, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        AbsPanel<?> absPanelLIZLLL = C1648290ssy.LIZLLL();
        if (absPanelLIZLLL != null) {
            C1649000su7 c1649000su7 = new C1649000su7(absPanelLIZLLL);
            c1649000su7.LIZ = false;
            C1644670sn8.LJFF(c1649000su7);
        }
        if (!this.n && !z2) {
            this.n = true;
            C1644670sn8.LJFF(new C1649070suE());
        }
        if (z) {
            this.h = new IntRange(-1, -1);
            this.g = new IntRange(-1, -1);
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            observableCompat.getClass();
            this.f6559m = ObservableCompat.LIZJ(200L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS6S0211000_43(this, recyclerView, i, z, 1), 208));
            return;
        }
        LJJIII(recyclerView, z, i);
        LJJIIJ(recyclerView, i);
    }

    public final void LJJII(RecyclerView recyclerView, int i, int i2, long j, long j2) throws NumberFormatException {
        List<AbsPanel<?>> list;
        AbsPanel absPanel;
        boolean zM2;
        AbstractC1652020syz abstractC1652020syz;
        C180R c180r = (C180R) ((LinkedHashMap) this.f).get(Integer.valueOf(i));
        if (c180r == null || (list = c180r.b) == null || (absPanel = (AbsPanel) CollectionsKt___CollectionsKt.getOrNull(list, i2)) == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
        }
        if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractC1652020syz) && (abstractC1652020syz = (AbstractC1652020syz) viewHolderFindViewHolderForAdapterPosition) != null) {
            zM2 = abstractC1652020syz.m2();
        } else {
            zM2 = false;
        }
        C1645650soi.LJJIIZI(i, i2, absPanel.LIZJ(), j, j2, absPanel.LJII instanceof IGift, zM2);
    }
}
