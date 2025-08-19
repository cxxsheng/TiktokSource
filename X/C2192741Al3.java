package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Al3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192741Al3 extends PagerAdapter {
    public final Context a;
    public final C2193351Am2[] b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 3;
    }

    public final C2193351Am2 LJJI() {
        C2193351Am2 c2193351Am2 = this.b[2];
        Intrinsics.checkNotNull(c2193351Am2);
        return c2193351Am2;
    }

    public final C2193351Am2 LJJIFFI() {
        C2193351Am2 c2193351Am2 = this.b[0];
        Intrinsics.checkNotNull(c2193351Am2);
        return c2193351Am2;
    }

    public static void LJJ(C2193351Am2 view, C2194581Ao1 c2194581Ao1) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDataSource(c2194581Ao1);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    public C2192741Al3(Context context, InterfaceC2193541AmL playPage) {
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.a = context;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            Context context2 = this.a;
            Intrinsics.checkNotNull(context2);
            C2193351Am2 c2193351Am2 = new C2193351Am2(context2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2193351Am2, new ViewGroup.LayoutParams(-1, -1));
            c2193351Am2.setPlayPage(playPage);
            c2193351Am2.setPageIndex(i);
            arrayList.add(c2193351Am2);
            i++;
        } while (i < 3);
        this.b = (C2193351Am2[]) arrayList.toArray(new C2193351Am2[0]);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        C2193351Am2 c2193351Am2 = this.b[i];
        if (c2193351Am2.getParent() != null) {
            ViewParent parent = c2193351Am2.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c2193351Am2);
        }
        container.addView(c2193351Am2);
        return c2193351Am2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }
}
