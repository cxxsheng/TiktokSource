package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307780k1l extends FragmentPagerAdapter {
    public final List<C1307820k1p> a;
    public TeenUserSelf b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        return this.a.get(i).LIZIZ.LIZIZ;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        String secUid;
        TeenAwemeListFragment teenAwemeListFragment = this.a.get(i).LIZ;
        TeenUserSelf teenUserSelf = this.b;
        if (teenUserSelf != null) {
            secUid = teenUserSelf.getSecUid();
        } else {
            secUid = null;
        }
        teenAwemeListFragment.MV(secUid);
        return teenAwemeListFragment;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        C1307800k1n c1307800k1n;
        String str;
        C1307820k1p c1307820k1p = (C1307820k1p) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (c1307820k1p != null && (c1307800k1n = c1307820k1p.LIZIZ) != null && (str = c1307800k1n.LIZLLL) != null) {
            return str;
        }
        return "";
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Iterator<C1307820k1p> it = this.a.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), obj)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0) {
            return numValueOf.intValue();
        }
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307780k1l(FragmentManager fm, List<C1307820k1p> fragmentModelList) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(fragmentModelList, "fragmentModelList");
        this.a = fragmentModelList;
    }
}
