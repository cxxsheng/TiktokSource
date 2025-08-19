package X;

import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;

/* renamed from: X.1BS2, reason: invalid class name */
/* loaded from: classes42.dex */
public interface C1BS2 extends IAbility {
    MutableLiveData<SparseArray<Fragment>> BM0();

    boolean I40();

    PagerAdapter S4();

    int U30();

    InterfaceC2209201BRr UE();

    void Z1();

    boolean ah1();

    int getCount();

    FlippableViewPager getViewPager();

    void m90(boolean z);

    void requestLayout();
}
