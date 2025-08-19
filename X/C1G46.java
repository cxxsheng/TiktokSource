package X;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G46, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G46 extends PagerAdapter implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ C1G45 a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a.LIZJ().LIZ).size();
    }

    public C1G46(C1G45 c1g45) {
        this.a = c1g45;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return ((C1919460zwL) ((ArrayList) this.a.LIZJ().LIZ).get(i)).LIZIZ;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        List<? extends View> list = this.a.q;
        List<? extends View> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageList");
            list = null;
        }
        KeyEvent.Callback callback = (View) list.get(i);
        if (callback instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) callback).onPageSelected(i);
        }
        List<? extends View> list3 = this.a.q;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageList");
            list3 = null;
        }
        KeyEvent.Callback callback2 = (View) list3.get(i);
        if (callback2 instanceof C1G48) {
            C1G48 c1g48 = (C1G48) callback2;
            if (c1g48.LJJJZ()) {
                c1g48.LJIILLIIL();
            }
        }
        List<? extends View> list4 = this.a.q;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageList");
        } else {
            list2 = list4;
        }
        Object tag = list2.get(i).getTag(R.id.bb2);
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
        String str = (String) tag;
        C1G45 c1g45 = this.a;
        if (!c1g45.j) {
            c1g45.d.LJII(str);
        }
        C1G45 c1g452 = this.a;
        c1g452.getClass();
        if (c1g452.c && i != c1g452.LIZLLL(1)) {
            this.a.d.LIZLLL();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return Intrinsics.areEqual(view, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        List<? extends View> list = this.a.q;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageList");
            list = null;
        }
        View view = list.get(i);
        container.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) obj);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        C1G45 c1g45 = this.a;
        if (!c1g45.c) {
            c1g45.d.LIZLLL();
        }
    }
}
