package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656610PiS extends PagerAdapter {
    public List<String> a;
    public final ArrayList<C656560PiN> b = new ArrayList<>();
    public C656630PiU c = new C656630PiU((IMVTab) null, 3);

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<String> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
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
        if (i >= 0 && i < this.b.size()) {
            C656560PiN c656560PiN = this.b.get(i);
            Intrinsics.checkNotNullExpressionValue(c656560PiN, "get(...)");
            C656560PiN c656560PiN2 = c656560PiN;
            if (i < this.b.size()) {
                C656630PiU c656630PiU = this.c;
                c656560PiN2.LIZ(c656630PiU.LIZIZ, c656630PiU.LIZ.getName(), false, null);
            }
            container.addView(c656560PiN2);
            return c656560PiN2;
        }
        return new Object();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (obj instanceof View) {
            View view = (View) obj;
            if (container.indexOfChild(view) >= 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
            }
        }
    }

    public final void LJJ(C656630PiU tabBean, int i, boolean z, Function0<Unit> refreshCB) {
        Intrinsics.checkNotNullParameter(tabBean, "tabBean");
        Intrinsics.checkNotNullParameter(refreshCB, "refreshCB");
        if (i >= 0 && i <= this.b.size() - 1) {
            this.c = tabBean;
            C656560PiN c656560PiN = this.b.get(i);
            Intrinsics.checkNotNullExpressionValue(c656560PiN, "get(...)");
            C656560PiN c656560PiN2 = c656560PiN;
            if (i < this.b.size() && !this.b.isEmpty()) {
                c656560PiN2.LIZ(tabBean.LIZIZ, tabBean.LIZ.getName(), z, refreshCB);
            }
        }
    }
}
