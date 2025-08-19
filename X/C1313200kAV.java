package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kAV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313200kAV extends FragmentPagerAdapter {
    public final List<C04YA> a;
    public final List<String> b;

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
        return ((Fragment) ((ArrayList) this.a).get(i)).hashCode();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return (CharSequence) ((ArrayList) this.b).get(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1313200kAV(FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        if (object instanceof Fragment) {
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) this.a, object);
            if (iIndexOf == -1) {
                return -2;
            }
            return iIndexOf;
        }
        return super.getItemPosition(object);
    }

    public final void LJJ(C04YA c04ya, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (c04ya != null) {
            ((ArrayList) this.a).add(c04ya);
            ((ArrayList) this.b).add(title);
        }
    }
}
