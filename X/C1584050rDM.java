package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584050rDM extends PagerAdapter implements ViewPager.OnPageChangeListener {
    public final Context a;
    public final ViewPager b;
    public final C297770Bf2 c;
    public final ArrayList<Function3<Integer, Integer, InterfaceC1584040rDL, Unit>> d;
    public final HashMap<Integer, InterfaceC1584060rDN> e;
    public final HashMap<Pair<Integer, Integer>, Integer> f;
    public final ArrayList<Integer> g;
    public int h;
    public int i;
    public final List<InterfaceC1584040rDL> j;
    public int k;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.k;
    }

    public final void LJJIFFI() {
        Iterator<Map.Entry<Integer, InterfaceC1584060rDN>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().unbind();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return super.getItemPosition(object);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int iLJJ = LJJ(i);
        this.i = i;
        this.h = iLJJ;
        LJJI(iLJJ, i);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        Iterator<Map.Entry<Integer, InterfaceC1584060rDN>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ();
        }
    }

    public final int LJJ(int i) {
        for (Map.Entry<Pair<Integer, Integer>, Integer> entry : this.f.entrySet()) {
            Pair<Integer, Integer> key = entry.getKey();
            int iIntValue = key.getFirst().intValue();
            if (i <= key.getSecond().intValue() && iIntValue <= i) {
                return entry.getValue().intValue();
            }
        }
        return 0;
    }

    public final void setData(List<InterfaceC1584040rDL> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((ArrayList) this.j).clear();
        ((ArrayList) this.j).addAll(value);
        this.k = 0;
        this.f.clear();
        this.g.clear();
        int i = 0;
        for (InterfaceC1584040rDL interfaceC1584040rDL : value) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC1584040rDL interfaceC1584040rDL2 = interfaceC1584040rDL;
            Integer numValueOf = Integer.valueOf(i);
            HashMap<Pair<Integer, Integer>, Integer> map = this.f;
            Integer numValueOf2 = Integer.valueOf(this.k);
            int i3 = this.k;
            interfaceC1584040rDL2.getPageCount();
            map.put(TuplesKt.to(numValueOf2, Integer.valueOf((i3 + 1) - 1)), numValueOf);
            this.g.add(Integer.valueOf(this.k));
            int i4 = this.k;
            interfaceC1584040rDL2.getPageCount();
            this.k = i4 + 1;
            i = i2;
        }
        this.h = 0;
        this.i = 0;
        notifyDataSetChanged();
        if (!((ArrayList) this.j).isEmpty()) {
            LJJI(this.h, this.i);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        if (object instanceof InterfaceC1584060rDN) {
            return Intrinsics.areEqual(view, ((InterfaceC1584060rDN) object).getRootView());
        }
        return false;
    }

    public final void LJJI(int i, int i2) {
        Iterator<Function3<Integer, Integer, InterfaceC1584040rDL, Unit>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().invoke(Integer.valueOf(i), Integer.valueOf(i2), ((ArrayList) this.j).get(i));
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        InterfaceC1584040rDL interfaceC1584040rDL = (InterfaceC1584040rDL) ((ArrayList) this.j).get(LJJ(i));
        View rootView = interfaceC1584040rDL.LIZ(this.a).getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        InterfaceC1584060rDN interfaceC1584060rDNLIZJ = interfaceC1584040rDL.LIZJ(this.a, rootView);
        interfaceC1584060rDNLIZJ.LIZIZ(this.c);
        container.addView(interfaceC1584060rDNLIZJ.getRootView(), -1, new ViewGroup.LayoutParams(-1, -1));
        this.e.put(Integer.valueOf(i), interfaceC1584060rDNLIZJ);
        return interfaceC1584060rDNLIZJ;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object sectionPage) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(sectionPage, "sectionPage");
        if (sectionPage instanceof InterfaceC1584060rDN) {
            InterfaceC1584060rDN interfaceC1584060rDN = (InterfaceC1584060rDN) sectionPage;
            interfaceC1584060rDN.unbind();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, interfaceC1584060rDN.getRootView());
            this.e.remove(Integer.valueOf(i));
        }
    }

    public C1584050rDM(Context context, SSViewPager viewPager, C297770Bf2 expressionContext) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(expressionContext, "expressionContext");
        this.a = context;
        this.b = viewPager;
        this.c = expressionContext;
        viewPager.setAdapter(this);
        viewPager.addOnPageChangeListener(this);
        this.d = new ArrayList<>();
        this.e = new HashMap<>();
        this.f = new HashMap<>();
        this.g = new ArrayList<>();
        this.j = new ArrayList();
    }
}
