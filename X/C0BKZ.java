package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* renamed from: X.0BKZ, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BKZ<T extends Fragment> extends FragmentPagerAdapter {
    public final int a;
    public final HashMap<Integer, T> b;

    public abstract void LJJ(int i, Fragment fragment);

    public abstract T LJJI(int i);

    public abstract void LJJIFFI(HashMap<Integer, T> map);

    public abstract void LJJII(int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        HashMap<Integer, T> map = this.b;
        if (map != null) {
            map.clear();
            LJJIFFI(this.b);
        }
        super.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        Fragment fragmentLJJI = LJJI(i);
        if (fragmentLJJI != null) {
            return fragmentLJJI;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createFragment(position=");
        sb.append(i);
        sb.append(" does not return a Fragment),check the code to be sure that method createFragment has override all position");
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }

    public C0BKZ(FragmentManager fragmentManager, int i) {
        super(fragmentManager);
        this.a = i;
        LJJII(i);
        LinkedHashMap linkedHashMap = new LinkedHashMap(i);
        this.b = linkedHashMap;
        LJJIFFI(linkedHashMap);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Object objInstantiateItem = super.instantiateItem(viewGroup, i);
        Fragment fragment = (Fragment) objInstantiateItem;
        LJJ(i, fragment);
        this.b.put(Integer.valueOf(i), fragment);
        LJJIFFI(this.b);
        return objInstantiateItem;
    }
}
