package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.0AxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC283610AxI<T extends Fragment> extends AbstractC1175210gZw {
    public final HashMap<Integer, T> e;
    public final HashSet<T> f;

    public abstract void LJJ(int i, Fragment fragment);

    public abstract Fragment LJJI(int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    public final List<T> LJJIFFI() {
        return new ArrayList(this.f);
    }

    public AbstractC283610AxI(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.e = new LinkedHashMap();
        this.f = new HashSet<>();
    }

    @Override // X.AbstractC1175210gZw, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        Object objInstantiateItem = super.instantiateItem(viewGroup, i);
        Fragment fragment = (Fragment) objInstantiateItem;
        LJJ(i, fragment);
        this.e.put(Integer.valueOf(i), fragment);
        this.f.add(fragment);
        return objInstantiateItem;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        Fragment fragmentLJJI = LJJI(i);
        if (fragmentLJJI != null) {
            return fragmentLJJI;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createFragment(position=");
        sb.append(i);
        sb.append(" No Fragment instance returned),Check the code to ensure that the createFragment method covers all positions");
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }
}
