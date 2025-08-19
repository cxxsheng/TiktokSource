package X;

import androidx.fragment.app.FragmentManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304580jwb extends C1306990k0U {
    public final List<String> e;

    @Override // X.C1306990k0U, com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (this.e.size() > i) {
            return this.e.get(i);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1304580jwb(FragmentManager fm, List titles, List mFragments) {
        super(fm, mFragments);
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(mFragments, "mFragments");
        this.e = titles;
    }
}
