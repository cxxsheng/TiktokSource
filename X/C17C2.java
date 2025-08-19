package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17C2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17C2 extends FragmentPagerAdapter {
    public final List<C210171176g> a;
    public final InterfaceC293720BWl b;
    public final List<C210171176g> c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        return (Fragment) ((ArrayList) this.c).get(i);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        return ((Fragment) ((ArrayList) this.c).get(i)).hashCode();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        if (CollectionsKt___CollectionsKt.contains(this.c, object)) {
            return CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) this.c, object);
        }
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17C2(FragmentManager fm, List<C210171176g> tabFragmentCache, InterfaceC293720BWl typePool) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(tabFragmentCache, "tabFragmentCache");
        Intrinsics.checkNotNullParameter(typePool, "typePool");
        this.a = tabFragmentCache;
        this.b = typePool;
        this.c = new ArrayList();
    }
}
