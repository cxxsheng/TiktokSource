package X;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.view.DitoPagerData;
import com.bytedance.ies.ugc.aweme.dito.view.DitoViewPagerData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913250zmK extends FragmentStateAdapter {
    public final Map<String, Function1<Map<String, ? extends Object>, Fragment>> a;
    public final DitoViewPagerData b;
    public final WeakHashMap<Integer, Fragment> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<DitoPagerData> pageData;
        DitoViewPagerData ditoViewPagerData = this.b;
        if (ditoViewPagerData != null && (pageData = ditoViewPagerData.getPageData()) != null) {
            return pageData.size();
        }
        return 0;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        Fragment fragment;
        List<DitoPagerData> pageData;
        DitoPagerData ditoPagerData;
        DitoViewPagerData ditoViewPagerData = this.b;
        if (ditoViewPagerData != null && (pageData = ditoViewPagerData.getPageData()) != null && (ditoPagerData = pageData.get(i)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> biz_query = ditoPagerData.getBiz_query();
            if (biz_query == null) {
                biz_query = new LinkedHashMap<>();
            }
            linkedHashMap.putAll(biz_query);
            Map<String, String> template = ditoPagerData.getTemplate();
            if (template == null) {
                template = new LinkedHashMap<>();
            }
            linkedHashMap.putAll(template);
            linkedHashMap.put("isDitoSubTab", Boolean.TRUE);
            Function1<Map<String, ? extends Object>, Fragment> function1 = this.a.get(ditoPagerData.getPage_key());
            if (function1 == null || (fragment = function1.invoke(linkedHashMap)) == null) {
                fragment = new Fragment();
            }
        } else {
            fragment = new Fragment();
        }
        this.c.put(Integer.valueOf(i), fragment);
        return fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1913250zmK(Map<String, ? extends Function1<? super Map<String, ? extends Object>, ? extends Fragment>> pageMap, DitoViewPagerData ditoViewPagerData, DitoFragment fragment) {
        super(fragment.getChildFragmentManager(), fragment.getLifecycle());
        Intrinsics.checkNotNullParameter(pageMap, "pageMap");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = pageMap;
        this.b = ditoViewPagerData;
        this.c = new WeakHashMap<>();
    }
}
