package com.bytedance.android.horizon.adapter;

import X.C1664120tIV;
import X.RunnableC1663980tIH;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.android.horizon.view.HorizonViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonBreakUpPagerAdapter extends HorizonPagerAdapter implements ViewPager.OnPageChangeListener {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList<Runnable> f5536m;
    public final Lazy n;

    @Override // com.bytedance.android.horizon.adapter.HorizonPagerAdapter
    public final void LJJI() {
        super.LJJI();
        if (this.i) {
            return;
        }
        Iterator<Runnable> it = this.f5536m.iterator();
        while (it.hasNext()) {
            QmiHandler.removeCallbacks2((Handler) this.n.getValue(), it.next());
        }
        this.f5536m.clear();
        this.l = false;
    }

    public static final class Entry {
        public HorizonPagerAdapter.Holder LIZ;
        public Runnable LIZIZ;
        public final HorizonBreakUpPagerAdapter LIZJ;
        public final ViewGroup LIZLLL;
        public final int LJ;
        public final int LJFF;

        public final HorizonPagerAdapter.Holder LIZIZ() {
            HorizonBreakUpPagerAdapter horizonBreakUpPagerAdapter = this.LIZJ;
            int iLIZ = horizonBreakUpPagerAdapter.e.LIZ(this.LJ, horizonBreakUpPagerAdapter.d);
            LinkedList<HorizonPagerAdapter.Holder> linkedList = this.LIZJ.b.get(iLIZ);
            HorizonPagerAdapter.Holder holderLJ = this.LIZJ.h;
            if (linkedList != null && !linkedList.isEmpty()) {
                holderLJ = linkedList.pollLast();
                if (holderLJ == null) {
                    holderLJ = this.LIZJ.e.LJ(iLIZ, this.LIZLLL);
                    holderLJ.d = iLIZ;
                    holderLJ.a.setTag(this.LIZJ.a, holderLJ);
                }
            } else if (holderLJ != null && holderLJ.d == iLIZ) {
                this.LIZJ.h = null;
            } else {
                holderLJ = this.LIZJ.e.LJ(iLIZ, this.LIZLLL);
                holderLJ.d = iLIZ;
                holderLJ.a.setTag(this.LIZJ.a, holderLJ);
            }
            holderLJ.f = this.LJ;
            holderLJ.e = this.LJFF;
            return holderLJ;
        }

        public final void LIZJ(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            ((Handler) this.LIZJ.n.getValue()).post(runnable);
            this.LIZJ.f5536m.add(runnable);
        }

        public final void LIZ(HorizonPagerAdapter.Holder holder) {
            View view = holder.a;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("the specified child already has a parent: ");
                sb.append(parent);
                c1664120tIV.LIZIZ("horizon_kit", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
            this.LIZLLL.addView(view);
            holder.g = (HorizonStruct) ((ArrayList) this.LIZJ.d).get(this.LJ);
            int i = this.LJ;
            holder.f = i;
            holder.e = this.LJFF;
            HorizonBreakUpPagerAdapter horizonBreakUpPagerAdapter = this.LIZJ;
            horizonBreakUpPagerAdapter.e.LIZLLL(holder, horizonBreakUpPagerAdapter.d, i);
            ((ArrayList) this.LIZJ.c).add(holder);
        }

        public Entry(HorizonBreakUpPagerAdapter adapter, ViewGroup container, int i, int i2) throws Throwable {
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            Intrinsics.checkNotNullParameter(container, "container");
            this.LIZJ = adapter;
            this.LIZLLL = container;
            this.LJ = i;
            this.LJFF = i2;
            if (adapter.l) {
                RunnableC1663980tIH runnableC1663980tIH = new RunnableC1663980tIH(this);
                this.LIZIZ = runnableC1663980tIH;
                if (adapter.k.LIZIZ().LJJIIJZLJL && !adapter.j.hasWindowFocus()) {
                    final HandyViewPager doOnWindowFocus = adapter.j;
                    final ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(this, 8);
                    Intrinsics.checkNotNullParameter(doOnWindowFocus, "$this$doOnWindowFocus");
                    if (doOnWindowFocus.hasWindowFocus()) {
                        aLambdaS864S0100000_33.invoke();
                        return;
                    }
                    ViewTreeObserver viewTreeObserver = doOnWindowFocus.getViewTreeObserver();
                    Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "viewTreeObserver");
                    if (!viewTreeObserver.isAlive()) {
                        return;
                    }
                    doOnWindowFocus.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0tIO
                        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                        public final void onWindowFocusChanged(boolean z) {
                            if (z) {
                                aLambdaS864S0100000_33.invoke();
                                ViewTreeObserver viewTreeObserver2 = doOnWindowFocus.getViewTreeObserver();
                                Intrinsics.checkNotNullExpressionValue(viewTreeObserver2, "viewTreeObserver");
                                if (viewTreeObserver2.isAlive()) {
                                    doOnWindowFocus.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
                                }
                            }
                        }
                    });
                    return;
                }
                LIZJ(runnableC1663980tIH);
                return;
            }
            HorizonPagerAdapter.Holder holderLIZIZ = LIZIZ();
            LIZ(holderLIZIZ);
            adapter.l = true;
            this.LIZ = holderLIZIZ;
        }
    }

    @Override // com.bytedance.android.horizon.adapter.HorizonPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.i) {
            return super.instantiateItem(container, i);
        }
        return new Entry(this, container, LJJII(i), i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HorizonBreakUpPagerAdapter(HorizonViewPager viewPager, HorizonParams horizonParams) {
        horizonParams.LIZIZ().LJJIJ.getClass();
        List<IHorizonProvider<?>> providers = horizonParams.LIZIZ().LJJIJ.LIZ;
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(providers, "providers");
        super(viewPager, horizonParams, null, providers);
        this.f5536m = new LinkedList<>();
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Handler>() { // from class: com.bytedance.android.horizon.adapter.HorizonBreakUpPagerAdapter$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "HorizonBreakUpPagerAdapter$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // com.bytedance.android.horizon.adapter.HorizonPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (this.i) {
            return super.isViewFromObject(view, obj);
        }
        HorizonPagerAdapter.Holder holder = ((Entry) obj).LIZ;
        if (holder != null && view == holder.a) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.horizon.adapter.HorizonPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (this.i) {
            super.setPrimaryItem(container, i, obj);
            return;
        }
        Entry entry = (Entry) obj;
        HorizonPagerAdapter.Holder holderLIZIZ = entry.LIZ;
        if (holderLIZIZ == null) {
            holderLIZIZ = entry.LIZIZ();
            entry.LIZ(holderLIZIZ);
            entry.LIZ = holderLIZIZ;
        } else if (holderLIZIZ.a.getParent() == null) {
            entry.LIZ(holderLIZIZ);
        }
        entry.LIZJ.LJJIFFI(holderLIZIZ);
        Runnable runnable = entry.LIZIZ;
        if (runnable != null) {
            entry.LIZIZ = null;
            QmiHandler.removeCallbacks2((Handler) entry.LIZJ.n.getValue(), runnable);
            entry.LIZJ.f5536m.remove(runnable);
        }
    }

    @Override // com.bytedance.android.horizon.adapter.HorizonPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (this.i) {
            super.destroyItem(container, i, obj);
            return;
        }
        Entry entry = (Entry) obj;
        Runnable runnable = entry.LIZIZ;
        if (runnable != null) {
            entry.LIZIZ = null;
            QmiHandler.removeCallbacks2((Handler) entry.LIZJ.n.getValue(), runnable);
            entry.LIZJ.f5536m.remove(runnable);
        }
        HorizonPagerAdapter.Holder holder = entry.LIZ;
        if (holder == null) {
            C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destroyItem, get tag as holder is invalid, position: ");
            sb.append(entry.LJ);
            c1664120tIV.LIZIZ("horizon_kit", StringBuilderCache.release(sb));
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(entry.LIZLLL, holder.a);
        ((ArrayList) entry.LIZJ.c).remove(holder);
        entry.LIZJ.e.LJFF(holder, false);
        holder.g = null;
        int i2 = holder.d;
        LinkedList<HorizonPagerAdapter.Holder> linkedList = entry.LIZJ.b.get(i2);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            entry.LIZJ.b.put(i2, linkedList);
        }
        linkedList.push(holder);
    }
}
