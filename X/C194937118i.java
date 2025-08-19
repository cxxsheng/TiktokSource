package X;

import android.os.Bundle;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.managepage.MateManagePageActivity;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.118i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194937118i extends FragmentStateAdapter {
    public final List<C194935118g> a;
    public final MateManagePageActivity b;
    public final RenamedSparseArrayCompat<Fragment> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        Fragment fragment = this.c.get(i);
        if (fragment == null) {
            return LLLLIL(i);
        }
        return fragment;
    }

    public final synchronized AbsFragment LLLLIL(int i) {
        AbsFragment absFragmentInvoke;
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", this.b.X3());
        bundle.putString("enter_method", this.b.Y3());
        bundle.putInt("enter_with_notice", this.b.Z3());
        absFragmentInvoke = this.a.get(i).LIZLLL.invoke(bundle);
        this.c.put(i, absFragmentInvoke);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pos:");
        sb.append(i);
        sb.append(", tab generateFragment, ");
        sb.append(absFragmentInvoke.hashCode());
        MateListUtils.LJI("mate_list_life", StringBuilderCache.release(sb));
        return absFragmentInvoke;
    }

    public final Fragment LLLLJI(int i) {
        if (i >= 0 && i < this.a.size()) {
            FragmentManager supportFragmentManager = this.b.getSupportFragmentManager();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('f');
            sb.append(i);
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
            if (fragmentFindFragmentByTag == null) {
                Fragment fragment = this.c.get(i);
                if (fragment == null) {
                    return LLLLIL(i);
                }
                return fragment;
            }
            return fragmentFindFragmentByTag;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getFragmentByPosition param ");
        sb2.append(i);
        sb2.append(" illegal");
        C19393210nH.LIZ(StringBuilderCache.release(sb2));
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C194937118i(List<C194935118g> tabItemList, MateManagePageActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(tabItemList, "tabItemList");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.a = tabItemList;
        this.b = fragmentActivity;
        this.c = new RenamedSparseArrayCompat<>(10);
    }
}
