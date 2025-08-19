package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.bytedance.android.shopping.store.tabkit.TabKitTabFragment;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610960Nr1 extends FragmentPagerAdapter {
    public final LinkedList<TabKitTabFragment> a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C610960Nr1(FragmentManager fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.a = new LinkedList<>();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        TabKitTabFragment tabKitTabFragment = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(tabKitTabFragment, "get(...)");
        return tabKitTabFragment;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        return this.a.get(i).hashCode();
    }
}
