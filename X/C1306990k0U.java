package X;

import android.util.SparseIntArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1306990k0U extends FragmentPagerAdapter {
    public final FragmentManager a;
    public List<TeenAmeBaseFragment> b;
    public final SparseIntArray c;
    public final SparseIntArray d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.b.size();
    }

    @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        return this.b.get(i);
    }

    @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
    public long getItemId(int i) {
        return this.b.get(i).hashCode();
    }

    public final void LJJ(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            sparseIntArray.put((int) getItemId(i), i);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        int iHashCode = object.hashCode();
        int i = this.d.get(iHashCode, -1);
        if (i != -1 && this.c.get(iHashCode, -1) == i) {
            return -1;
        }
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306990k0U(FragmentManager fm, List<TeenAmeBaseFragment> fragments) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        this.a = fm;
        this.b = fragments;
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.c = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        this.d = sparseIntArray2;
        LJJ(sparseIntArray);
        LJJ(sparseIntArray2);
    }
}
