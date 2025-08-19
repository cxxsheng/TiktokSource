package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10LM, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10LM extends FragmentPagerAdapter {
    public final List<Fragment> a;
    public final List<FlsFragmentTab> b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        return (Fragment) ((ArrayList) this.a).get(i);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        return ((FlsFragmentTab) ((ArrayList) this.b).get(i)).getId();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return ((FlsFragmentTab) ((ArrayList) this.b).get(i)).getTitle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10LM(FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void LJJ(List<? extends Fragment> fragments, List<? extends FlsFragmentTab> fragmentTabs) {
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        Intrinsics.checkNotNullParameter(fragmentTabs, "fragmentTabs");
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(fragments);
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(fragmentTabs);
    }
}
