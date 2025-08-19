package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1174810gZI<T extends Fragment> extends AbstractC1175200gZv {
    public final HashMap<Integer, T> e;
    public final HashSet<T> f;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    public AbstractC1174810gZI(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.e = new LinkedHashMap();
        this.f = new HashSet<>();
    }

    @Override // X.AbstractC1175200gZv, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        TabFeedModel tabFeedModelYk1;
        ECTabFeedManager eCTabFeedManager;
        if (C014H.LJFF() == 2 && this.e.containsKey(Integer.valueOf(i))) {
            T t2 = this.e.get(Integer.valueOf(i));
            if (this.f.contains(t2)) {
                this.f.remove(t2);
            }
        }
        Object objInstantiateItem = super.instantiateItem(viewGroup, i);
        Object fragment = (Fragment) objInstantiateItem;
        C1174840gZL c1174840gZL = ((C1174820gZJ) this).h;
        if (c1174840gZL != null) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            ECTabFeedManager eCTabFeedManager2 = c1174840gZL.LIZ;
            String tabType = null;
            if (eCTabFeedManager2 != null) {
                tabFeedModelYk1 = eCTabFeedManager2.Yk1(i);
                if (tabFeedModelYk1 != null && (eCTabFeedManager = c1174840gZL.LIZ) != null) {
                    C1174230gYM c1174230gYM = (C1174230gYM) eCTabFeedManager.b.getValue();
                    c1174230gYM.getClass();
                    Integer num = tabFeedModelYk1.feedType;
                    if (num != null) {
                        num.intValue();
                        Map<String, ITabFeed> map = c1174230gYM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(tabFeedModelYk1.tabType);
                        sb.append('_');
                        sb.append(tabFeedModelYk1.feedType);
                        ITabFeed iTabFeed = (ITabFeed) ((ConcurrentHashMap) map).get(StringBuilderCache.release(sb));
                        if (iTabFeed != null) {
                            iTabFeed.z5(tabFeedModelYk1);
                        }
                    }
                }
            } else {
                tabFeedModelYk1 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bindSearchFragment: position -> ");
            sb2.append(i);
            sb2.append(" tabtype -> ");
            if (tabFeedModelYk1 != null) {
                tabType = tabFeedModelYk1.getTabType();
            }
            sb2.append(tabType);
            sb2.append("  fragment -> ");
            sb2.append(fragment);
            StringBuilderCache.release(sb2);
        }
        if (fragment instanceof InterfaceC1175140gZp) {
            ((InterfaceC1175140gZp) fragment).setPageIndex(i);
        }
        this.e.put(Integer.valueOf(i), fragment);
        this.f.add(fragment);
        return objInstantiateItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014e  */
    /* JADX WARN: Type inference failed for: r4v8, types: [androidx.fragment.app.Fragment] */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment getItem(android.view.ViewGroup r10, int r11) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1174810gZI.getItem(android.view.ViewGroup, int):java.lang.Object");
    }
}
