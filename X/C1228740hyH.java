package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228740hyH {
    public final Function1<Map<String, ? extends Object>, Fragment> LIZ;
    public List<? extends Map<String, ? extends Object>> LIZIZ;
    public ViewPager2 LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1228740hyH(Function1<? super Map<String, ? extends Object>, ? extends Fragment> dcFactory) {
        Intrinsics.checkNotNullParameter(dcFactory, "dcFactory");
        this.LIZ = dcFactory;
        this.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LIZ(ViewGroup viewGroup, final FragmentManager fragmentManager, final Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        ViewPager2 viewPager2 = new ViewPager2(viewGroup.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager2, new ViewGroup.LayoutParams(-1, -1));
        this.LIZJ = viewPager2;
        viewPager2.setOffscreenPageLimit(-1);
        viewPager2.setAdapter(new FragmentStateAdapter(this, fragmentManager, lifecycle) { // from class: X.0hyI
            public final C1228740hyH a;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.LIZIZ.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public final Fragment createFragment(int i) {
                C1228740hyH c1228740hyH = this.a;
                return c1228740hyH.LIZ.invoke(c1228740hyH.LIZIZ.get(i));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragmentManager, lifecycle);
                Intrinsics.checkNotNullParameter(this, "composer");
                Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                this.a = this;
            }
        });
        viewGroup.addView(viewPager2);
    }
}
