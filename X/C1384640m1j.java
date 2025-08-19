package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384640m1j extends PagerAdapter {
    public final Context a;
    public final ArrayList<C1384590m1e> b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 3;
    }

    public final C1384590m1e LJJI() {
        C1384590m1e c1384590m1e = this.b.get(2);
        Intrinsics.checkNotNullExpressionValue(c1384590m1e, "get(...)");
        return c1384590m1e;
    }

    public final C1384590m1e LJJIFFI() {
        C1384590m1e c1384590m1e = this.b.get(0);
        Intrinsics.checkNotNullExpressionValue(c1384590m1e, "get(...)");
        return c1384590m1e;
    }

    public static void LJJ(C1384590m1e view, C2194581Ao1 c2194581Ao1) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof C1384590m1e) {
            view.setDataSource(c2194581Ao1);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    public C1384640m1j(Context context, InterfaceC2193541AmL playPage) {
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.a = context;
        this.b = new ArrayList<>();
        int i = 0;
        do {
            Context context2 = this.a;
            Intrinsics.checkNotNull(context2);
            C1384590m1e c1384590m1e = new C1384590m1e(context2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1384590m1e, new ViewGroup.LayoutParams(-1, -1));
            c1384590m1e.setPlayPage(playPage);
            c1384590m1e.setPageIndex(i);
            this.b.add(c1384590m1e);
            i++;
        } while (i < 3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        C1384590m1e c1384590m1e = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(c1384590m1e, "get(...)");
        C1384590m1e c1384590m1e2 = c1384590m1e;
        if (c1384590m1e2.getParent() != null) {
            ViewParent parent = c1384590m1e2.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c1384590m1e2);
        }
        container.addView(c1384590m1e2);
        return c1384590m1e2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }
}
