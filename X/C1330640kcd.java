package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import java.util.List;

/* renamed from: X.0kcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330640kcd<T extends AmeBaseFragment> extends FragmentPagerAdapter {
    public final List<T> a;
    public final List<Integer> b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        return this.a.get(i);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        return this.b.get(i).intValue();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        if (this.a.contains(obj)) {
            return this.a.indexOf(obj);
        }
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        Integer num = this.b.get(i);
        if (this.a.get(i) instanceof InterfaceC1331000kdD) {
            return ((InterfaceC1331000kdD) this.a.get(i)).getTitle();
        }
        if (this.a.get(i) instanceof InterfaceC1330880kd1) {
            String title = ((InterfaceC1330880kd1) this.a.get(i)).getTitle();
            if (!TextUtils.isEmpty(title)) {
                return title;
            }
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue != 16) {
                            if (iIntValue != 19) {
                                if (iIntValue != 21) {
                                    if (iIntValue != 22) {
                                        switch (iIntValue) {
                                            case 8:
                                                return C817760Vvn.LJFF(R.string.__res_0x7f1115cf);
                                            case 9:
                                                return C817760Vvn.LJFF(R.string.__res_0x7f116862);
                                            case 10:
                                                return C817760Vvn.LJFF(R.string.__res_0x7f11158c);
                                            case 11:
                                                return C817760Vvn.LJFF(R.string.__res_0x7f1115c1);
                                            case 12:
                                                return C817760Vvn.LJFF(R.string.__res_0x7f113061);
                                            default:
                                                return "";
                                        }
                                    }
                                    return C817760Vvn.LJFF(R.string.__res_0x7f11586e);
                                }
                                return C817760Vvn.LJFF(R.string.__res_0x7f115786);
                            }
                            return C817760Vvn.LJFF(R.string.__res_0x7f113795);
                        }
                        return C817760Vvn.LJFF(R.string.__res_0x7f111586);
                    }
                    if (this.a.get(i) != null && this.a.get(i).isCommerce()) {
                        return C817760Vvn.LJFF(R.string.__res_0x7f111868);
                    }
                }
            }
            return C817760Vvn.LJFF(R.string.__res_0x7f113339);
        }
        if (this.a.get(i) != null && this.a.get(i).isCommerce()) {
            return C817760Vvn.LJFF(R.string.__res_0x7f111868);
        }
        if (num.intValue() == 0) {
            return C817760Vvn.LJFF(R.string.__res_0x7f11b8d7);
        }
        return C817760Vvn.LJFF(R.string.__res_0x7f113967);
    }

    public C1330640kcd(FragmentManager fragmentManager, List<T> list, List<Integer> list2) {
        super(fragmentManager);
        this.a = list;
        this.b = list2;
    }
}
