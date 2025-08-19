package com.bytedance.android.horizon.adapter;

import X.AbstractC1664000tIJ;
import X.C1662890tGW;
import X.C1663960tIF;
import X.C1664120tIV;
import X.InterfaceC1660220tCD;
import X.InterfaceC1660870tDG;
import X.InterfaceC1661020tDV;
import X.InterfaceC1661330tE0;
import X.InterfaceC1664060tIP;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.android.horizon.view.HorizonViewPager;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class HorizonPagerAdapter extends PagerAdapter implements InterfaceC1661020tDV {
    public final int a;
    public final SparseArray<LinkedList<Holder>> b;
    public final List<Holder> c;
    public final List<HorizonStruct> d;
    public final C1663960tIF e;
    public Holder f;
    public final AbstractC1664000tIJ g;
    public Holder h;
    public boolean i;
    public final HandyViewPager j;
    public final HorizonParams k;
    public Holder primary;

    @Override // X.InterfaceC1661020tDV
    public final /* synthetic */ void LJLILLLLZI(int i) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return view == obj;
    }

    public static class Holder {
        public final View a;
        public final InterfaceC1660220tCD b;
        public final HorizonVHOwner c;
        public int d;
        public int e;
        public int f;
        public HorizonStruct g;
        public InterfaceC1660870tDG h;
        public String i;
        public final C1662890tGW j;

        public HorizonVHOwner getInnerOwner() {
            return this.c;
        }

        public Holder(C1662890tGW vhContext) {
            Intrinsics.checkNotNullParameter(vhContext, "vhContext");
            this.j = vhContext;
            View view = vhContext.LIZIZ;
            this.a = view;
            view.getContext();
            this.b = vhContext.LIZJ;
            this.c = vhContext.LJ;
        }
    }

    public final Holder LJJ() {
        return this.primary;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        if (((ArrayList) this.d).size() > 1 && this.k.LIZIZ().LJIJI) {
            return 10000;
        }
        return ((ArrayList) this.d).size();
    }

    public void LJJI() {
        AbstractC1664000tIJ abstractC1664000tIJ = this.g;
        if (abstractC1664000tIJ != null) {
            abstractC1664000tIJ.LIZ();
        }
        SparseArray<LinkedList<Holder>> sparseArray = this.b;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            sparseArray.keyAt(i);
            Iterator<Holder> it = sparseArray.valueAt(i).iterator();
            while (it.hasNext()) {
                this.e.LJFF(it.next(), true);
            }
        }
        if (this.k.LIZIZ().LJJIL) {
            for (Object obj : this.c.toArray(new Holder[0])) {
                this.e.LJFF((Holder) obj, true);
            }
        }
        this.primary = null;
        this.f = null;
        this.i = false;
    }

    public final int LJJII(int i) {
        if (((ArrayList) this.d).size() > 0) {
            return i % ((ArrayList) this.d).size();
        }
        return i;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        AbstractC1664000tIJ abstractC1664000tIJ = this.g;
        if (abstractC1664000tIJ != null) {
            abstractC1664000tIJ.LIZIZ();
        }
        for (Object obj : ((ArrayList) this.c).toArray(new Holder[0])) {
            Holder holder = (Holder) obj;
            C1663960tIF c1663960tIF = this.e;
            c1663960tIF.getClass();
            Intrinsics.checkNotNullParameter(holder, "holder");
            IHorizonProvider<?> iHorizonProviderLIZIZ = c1663960tIF.LIZIZ(holder.d);
            if (iHorizonProviderLIZIZ != null) {
                iHorizonProviderLIZIZ.LJIIJJI(holder, i);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No provider found for ");
                sb.append(holder);
                sb.append(" for item at position = ");
                sb.append(holder.f);
                sb.append(" and viewType = ");
                sb.append(holder.d);
                throw new NullPointerException(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int i2;
        Holder next;
        int iLJJII = LJJII(i);
        Iterator<Holder> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.e == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Holder holder = next;
        if (holder != null) {
            LJJIFFI(holder);
        }
        AbstractC1664000tIJ abstractC1664000tIJ = this.g;
        if (abstractC1664000tIJ != null) {
            abstractC1664000tIJ.LIZLLL(i);
        }
        for (Object obj : this.c.toArray(new Holder[0])) {
            Holder holder2 = (Holder) obj;
            C1663960tIF c1663960tIF = this.e;
            c1663960tIF.getClass();
            Intrinsics.checkNotNullParameter(holder2, "holder");
            IHorizonProvider<?> iHorizonProviderLIZIZ = c1663960tIF.LIZIZ(holder2.d);
            if (iHorizonProviderLIZIZ != null) {
                iHorizonProviderLIZIZ.LJIILL(holder2, iLJJII);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No provider found for ");
                sb.append(holder2);
                sb.append(" for item at position = ");
                sb.append(holder2.f);
                sb.append(" and viewType = ");
                sb.append(holder2.d);
                throw new NullPointerException(StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJJIFFI(Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (Intrinsics.areEqual(holder, this.primary)) {
            return;
        }
        Holder holder2 = this.primary;
        if (holder2 != null) {
            C1663960tIF c1663960tIF = this.e;
            c1663960tIF.getClass();
            IHorizonProvider<?> iHorizonProviderLIZIZ = c1663960tIF.LIZIZ(holder2.d);
            if (iHorizonProviderLIZIZ != null) {
                iHorizonProviderLIZIZ.LJIIIIZZ(holder2);
                Iterator it = ((ArrayList) c1663960tIF.LIZJ()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1661330tE0) it.next()).LJIIIIZZ(holder2);
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No provider found for ");
                sb.append(holder2);
                sb.append(" for item at position = ");
                sb.append(holder2.f);
                sb.append(" and viewType = ");
                sb.append(holder2.d);
                throw new NullPointerException(StringBuilderCache.release(sb));
            }
        }
        this.f = this.primary;
        C1663960tIF c1663960tIF2 = this.e;
        c1663960tIF2.getClass();
        IHorizonProvider<?> iHorizonProviderLIZIZ2 = c1663960tIF2.LIZIZ(holder.d);
        if (iHorizonProviderLIZIZ2 != null) {
            Iterator it2 = ((ArrayList) c1663960tIF2.LIZJ()).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1661330tE0) it2.next()).LIZ(holder);
            }
            iHorizonProviderLIZIZ2.LIZ(holder);
            this.primary = holder;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("No provider found for ");
        sb2.append(holder);
        sb2.append(" for item at position = ");
        sb2.append(holder.f);
        sb2.append(" and viewType = ");
        sb2.append(holder.d);
        throw new NullPointerException(StringBuilderCache.release(sb2));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(container, "container");
        int iLJJII = LJJII(i);
        int iLIZ = this.e.LIZ(iLJJII, this.d);
        LinkedList<Holder> linkedList = this.b.get(iLIZ);
        Holder holderLJ = this.h;
        if (linkedList != null && !linkedList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Integer numValueOf = null;
        if (!z) {
            holderLJ = linkedList.pop();
            if (holderLJ == null) {
                holderLJ = this.e.LJ(iLIZ, container);
                holderLJ.d = iLIZ;
                holderLJ.a.setTag(this.a, holderLJ);
            }
        } else if (holderLJ != null && holderLJ.d == iLIZ) {
            this.h = null;
        } else {
            holderLJ = this.e.LJ(iLIZ, container);
            holderLJ.d = iLIZ;
            holderLJ.a.setTag(this.a, holderLJ);
        }
        View view = holderLJ.a;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("instantiateItem, the specified child already has a parent: ");
            sb.append(parent);
            sb.append(", ");
            sb.append("holderList's size: ");
            if (linkedList != null) {
                numValueOf = Integer.valueOf(linkedList.size());
            }
            sb.append(numValueOf);
            c1664120tIV.LIZIZ("horizon_kit", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        holderLJ.e = i;
        holderLJ.f = iLJJII;
        container.addView(view);
        holderLJ.g = (HorizonStruct) ((ArrayList) this.d).get(iLJJII);
        this.e.LIZLLL(holderLJ, this.d, iLJJII);
        ((ArrayList) this.c).add(holderLJ);
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (this.i) {
            return;
        }
        Object tag = ((View) obj).getTag(this.a);
        if (!(tag instanceof Holder)) {
            tag = null;
        }
        Holder holder = (Holder) tag;
        if (holder == null) {
            C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPrimaryItem, get tag as holder is invalid, position: ");
            sb.append(i);
            c1664120tIV.LIZIZ("horizon_kit", StringBuilderCache.release(sb));
            return;
        }
        LJJIFFI(holder);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        View view = (View) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
        Object tag = view.getTag(this.a);
        if (!(tag instanceof Holder)) {
            tag = null;
        }
        Holder holder = (Holder) tag;
        if (holder == null) {
            C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destroyItem, get tag as holder is invalid, position: ");
            sb.append(i);
            c1664120tIV.LIZIZ("horizon_kit", StringBuilderCache.release(sb));
            return;
        }
        ((ArrayList) this.c).remove(holder);
        this.e.LJFF(holder, false);
        holder.g = null;
        int i2 = holder.d;
        LinkedList<Holder> linkedList = this.b.get(i2);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.b.put(i2, linkedList);
        }
        linkedList.push(holder);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        AbstractC1664000tIJ abstractC1664000tIJ = this.g;
        if (abstractC1664000tIJ != null) {
            abstractC1664000tIJ.LIZJ();
        }
        for (Object obj : ((ArrayList) this.c).toArray(new Holder[0])) {
            Holder holder = (Holder) obj;
            C1663960tIF c1663960tIF = this.e;
            int iLJJII = LJJII(i);
            c1663960tIF.getClass();
            Intrinsics.checkNotNullParameter(holder, "holder");
            IHorizonProvider<?> iHorizonProviderLIZIZ = c1663960tIF.LIZIZ(holder.d);
            if (iHorizonProviderLIZIZ != null) {
                iHorizonProviderLIZIZ.LJIILJJIL(holder, iLJJII, f, i2);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No provider found for ");
                sb.append(holder);
                sb.append(" for item at position = ");
                sb.append(holder.f);
                sb.append(" and viewType = ");
                sb.append(holder.d);
                throw new NullPointerException(StringBuilderCache.release(sb));
            }
        }
    }

    public HorizonPagerAdapter(HorizonViewPager viewPager, HorizonParams horizonParams, IHorizonProvider iHorizonProvider, List providers) {
        AbstractC1664000tIJ abstractC1664000tIJInvoke;
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(horizonParams, "horizonParams");
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.j = viewPager;
        this.k = horizonParams;
        this.a = horizonParams.LIZIZ().LJJIJ.LIZLLL;
        this.b = new SparseArray<>(1);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new C1663960tIF(horizonParams, iHorizonProvider, providers);
        Function2<? super HorizonParams, ? super List<? extends InterfaceC1664060tIP>, ? extends AbstractC1664000tIJ> function2 = horizonParams.LIZIZ().LJJIJIIJIL;
        if (function2 != null) {
            abstractC1664000tIJInvoke = function2.invoke(horizonParams, providers);
        } else {
            abstractC1664000tIJInvoke = null;
        }
        this.g = abstractC1664000tIJInvoke;
    }
}
