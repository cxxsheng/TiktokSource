package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O61, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O61 extends LazyPagerAdapter<View> {
    public final List<View> a = new ArrayList();

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a).size();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final View getItem(ViewGroup viewGroup, int i) {
        return ((ArrayList) this.a).get(i);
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
        Object obj = ((ArrayList) this.a).get(i);
        this.mLazyItems.put(i, obj);
        return obj;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final View addLazyItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        String str = String.format("Attach #%d to ViewPager", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        View viewFindViewWithTag = container.findViewWithTag(str);
        if (viewFindViewWithTag == null) {
            viewFindViewWithTag = (View) this.mLazyItems.get(i);
            String str2 = String.format("Attach #%d to ViewPager", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            viewFindViewWithTag.setTag(str2);
            container.addView(viewFindViewWithTag);
            this.mLazyItems.remove(i);
        }
        Intrinsics.checkNotNull(viewFindViewWithTag);
        return viewFindViewWithTag;
    }
}
