package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.view.ScanViewPager;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gi9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343821Gi9 extends FragmentPagerAdapter {
    public final List<AbstractScanFragment> a;
    public final FragmentManager b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        AbstractScanFragment abstractScanFragment;
        AbstractScanFragment abstractScanFragment2 = this.a.get(i);
        if (!(abstractScanFragment2 instanceof Fragment) || (abstractScanFragment = abstractScanFragment2) == null) {
            return new Fragment();
        }
        return abstractScanFragment;
    }

    public final void LJJ(ScanViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        FragmentManager fragmentManager = this.b;
        if (fragmentManager != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            Iterator<T> it = this.a.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(makeFragmentName(viewPager.getId(), getItemId(i)));
                if (fragmentFindFragmentByTag != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                }
                i = i2;
            }
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2343821Gi9(FragmentManager fm, List<AbstractScanFragment> fragments) {
        super(fm, 0);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        this.a = fragments;
        this.b = fm;
    }

    public final String makeFragmentName(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(i);
        sb.append(':');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    public final void LJJI(int i, ScanViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        FragmentManager fragmentManager = this.b;
        if (fragmentManager != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            String strMakeFragmentName = makeFragmentName(viewPager.getId(), getItemId(i));
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(strMakeFragmentName);
            if (fragmentFindFragmentByTag instanceof AbstractScanFragment) {
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment removed, fragment: ");
                AbstractScanFragment abstractScanFragment = (AbstractScanFragment) fragmentFindFragmentByTag;
                sb.append(abstractScanFragment.getFragmentTag());
                sb.append(" hashCode: ");
                sb.append(abstractScanFragment.hashCode());
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZ("SwitchFragment", strRelease);
            } else {
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fragment not found: ");
                sb2.append(strMakeFragmentName);
                String strRelease2 = StringBuilderCache.release(sb2);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZ("SwitchFragment", strRelease2);
            }
            if (fragmentFindFragmentByTag != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            }
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
    }
}
