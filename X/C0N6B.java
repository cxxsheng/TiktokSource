package X;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;

/* renamed from: X.0N6B, reason: invalid class name */
/* loaded from: classes7.dex */
public interface C0N6B extends InterfaceC583340MnZ {
    void Jj(EnterPageType enterPageType, String str);

    Fragment L();

    Fragment LJLLL(String str);

    void Wu(int i, EnterPageType enterPageType);

    Fragment Wy();

    void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener);

    void cB();

    Fragment getFragment(int i);

    MallCategoryTab je();

    void qI(Object obj, String str);

    Integer tn();
}
