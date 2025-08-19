package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.viewpager.PagerItemWidget;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19660011pD extends PagerAdapter {
    public final List<PagerItemWidget<?>> a;
    public int b;
    public final List<InterfaceC19663211pj> c;
    public final PureWidget<?> d;
    public final Function1<String, PagerItemWidget<?>> e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.c.get(i).getTabName();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return Intrinsics.areEqual(view, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        PagerItemWidget<?> pagerItemWidgetInvoke = this.e.invoke(this.c.get(i).getTabId());
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        viewGroup.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        pagerItemWidgetInvoke.load(this.d, null, frameLayout);
        ((ArrayList) this.a).set(i, pagerItemWidgetInvoke);
        return frameLayout;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) obj);
        PureWidget pureWidget = (PureWidget) ((ArrayList) this.a).get(i);
        if (pureWidget != null) {
            pureWidget.unLoad();
        }
        ((ArrayList) this.a).set(i, null);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.b != i) {
            this.b = i;
            PagerItemWidget pagerItemWidget = (PagerItemWidget) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
            if (pagerItemWidget != null) {
                pagerItemWidget.uh();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19660011pD(List<? extends InterfaceC19663211pj> list, PureWidget<?> pureWidget, Function1<? super String, ? extends PagerItemWidget<?>> function1) {
        this.c = list;
        this.d = pureWidget;
        this.e = function1;
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(null);
        }
        this.a = arrayList;
        this.b = -1;
    }
}
