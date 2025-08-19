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
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019220cWL extends PagerAdapter implements ViewPager.OnPageChangeListener {
    public final Context a;
    public final ViewPager b;
    public final ArrayList<Function2<Integer, InterfaceC1019240cWN, Unit>> c;
    public final HashMap<Integer, InterfaceC1019260cWP> d;
    public int e;
    public int f;
    public final List<InterfaceC1019240cWN> g;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.e = i;
        LJJ(i);
    }

    public final void LJJ(int i) {
        Iterator<Function2<Integer, InterfaceC1019240cWN, Unit>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().invoke(Integer.valueOf(i), ((ArrayList) this.g).get(i));
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        if (p1 instanceof InterfaceC1019260cWP) {
            return Intrinsics.areEqual(p0, ((InterfaceC1019260cWP) p1).getRootView());
        }
        return false;
    }

    public C1019220cWL(Context context, SSViewPager viewPager) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.a = context;
        this.b = viewPager;
        viewPager.setAdapter(this);
        viewPager.addOnPageChangeListener(this);
        this.c = new ArrayList<>();
        this.d = new HashMap<>();
        this.g = new ArrayList();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        InterfaceC1019240cWN interfaceC1019240cWN = (InterfaceC1019240cWN) ((ArrayList) this.g).get(i);
        InterfaceC1019260cWP interfaceC1019260cWPLIZ = interfaceC1019240cWN.LIZ(this.a, interfaceC1019240cWN.LIZJ(this.a));
        interfaceC1019260cWPLIZ.bind();
        container.addView(interfaceC1019260cWPLIZ.getRootView(), -1, new ViewGroup.LayoutParams(-1, -1));
        this.d.put(Integer.valueOf(i), interfaceC1019260cWPLIZ);
        return interfaceC1019260cWPLIZ;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object sectionPage) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(sectionPage, "sectionPage");
        if (sectionPage instanceof InterfaceC1019260cWP) {
            InterfaceC1019260cWP interfaceC1019260cWP = (InterfaceC1019260cWP) sectionPage;
            interfaceC1019260cWP.unbind();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, interfaceC1019260cWP.getRootView());
            this.d.remove(Integer.valueOf(i));
        }
    }
}
