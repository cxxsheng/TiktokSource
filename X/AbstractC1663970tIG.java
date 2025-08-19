package X;

import X.AbstractC1664180tIb;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.ugc.aweme.PhotoModel;
import java.util.List;

/* renamed from: X.0tIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1663970tIG<VH extends AbstractC1664180tIb> extends PagerAdapter implements ViewPager.OnPageChangeListener {
    public VH LJJ() {
        return null;
    }

    public abstract int LJJI();

    public VH LJJIFFI() {
        return null;
    }

    public abstract void LJJII(VH vh, int i);

    public abstract AbstractC1664180tIb LJJIII(int i, ViewGroup viewGroup);

    public abstract void LJJIIJ(AbstractC1664180tIb abstractC1664180tIb);

    public void LJJIIZ(List<PhotoModel> list, boolean z) {
    }

    public abstract void onDestroy();

    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public void onPageSelected(int i) {
    }
}
