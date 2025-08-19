package X;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS76S0201000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0huY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226430huY extends C0BKZ<Fragment> {
    public List<? extends InterfaceC1226460hub> c;
    public final HashMap<String, InterfaceC1226460hub> d;
    public List<? extends InterfaceC1226460hub> e;
    public int f;
    public final FragmentManager g;
    public InterfaceC1226470huc h;
    public InterfaceC1226420huX i;
    public InterfaceC1226490hue j;

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // X.C0BKZ
    public final void LJJII(int i) {
        InterfaceC1226420huX interfaceC1226420huX = this.i;
        if (interfaceC1226420huX != null) {
            interfaceC1226420huX.LIZ();
        }
    }

    @Override // X.C0BKZ
    public final void LJJIFFI(HashMap<Integer, Fragment> fragments) {
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        InterfaceC1226420huX interfaceC1226420huX = this.i;
        if (interfaceC1226420huX != null) {
            interfaceC1226420huX.LIZJ(fragments);
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        List<? extends InterfaceC1226460hub> list;
        Long lValueOf;
        if (this.e != null && (list = this.c) != null && (lValueOf = Long.valueOf(list.indexOf(r0.get(i)))) != null) {
            return lValueOf.longValue();
        }
        return i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i) {
        InterfaceC1226460hub interfaceC1226460hub;
        InterfaceC1226490hue interfaceC1226490hue;
        List<? extends InterfaceC1226460hub> list = this.e;
        if (list != null && (interfaceC1226460hub = (InterfaceC1226460hub) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (interfaceC1226490hue = this.j) != null) {
            Intrinsics.checkNotNull(interfaceC1226490hue);
            return interfaceC1226490hue.LIZ(interfaceC1226460hub);
        }
        return 1.0f;
    }

    @Override // X.C0BKZ
    public final Fragment LJJI(int i) {
        InterfaceC1226460hub interfaceC1226460hub;
        Fragment fragmentLJJIJIL;
        InterfaceC1226470huc interfaceC1226470huc;
        try {
            List<? extends InterfaceC1226460hub> list = this.e;
            if (list != null) {
                interfaceC1226460hub = list.get(i);
            } else {
                interfaceC1226460hub = null;
            }
            if (interfaceC1226460hub != null) {
                interfaceC1226460hub.getName();
            }
            if (interfaceC1226460hub != null) {
                fragmentLJJIJIL = interfaceC1226460hub.LJJIJIL();
            } else {
                fragmentLJJIJIL = null;
            }
            if (fragmentLJJIJIL != null && (interfaceC1226470huc = this.h) != null) {
                interfaceC1226470huc.LIZJ(fragmentLJJIJIL);
            }
            return fragmentLJJIJIL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.vie4.SearchFragmentPagerAdapter", "cfr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final String LJJIII(InterfaceC1226460hub interfaceC1226460hub) {
        long jLongValue;
        List<? extends InterfaceC1226460hub> list;
        Long lValueOf;
        if (interfaceC1226460hub != null && (list = this.c) != null && (lValueOf = Long.valueOf(list.indexOf(interfaceC1226460hub))) != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(this.f);
        sb.append(':');
        sb.append(jLongValue);
        return StringBuilderCache.release(sb);
    }

    public final void LJJIIJ(String pageName) {
        InterfaceC1226460hub interfaceC1226460hub;
        List<? extends InterfaceC1226460hub> list;
        List<? extends InterfaceC1226460hub> mutableList;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (!CollectionUtils.isEmpty(this.c) && !CollectionUtils.isEmpty(this.e) && !TextUtils.isEmpty(pageName) && (interfaceC1226460hub = this.d.get(pageName)) != null && (list = this.e) != null && list.size() > interfaceC1226460hub.getIndex() && !Intrinsics.areEqual(pageName, list.get(interfaceC1226460hub.getIndex()).getName())) {
            InterfaceC1226460hub interfaceC1226460hub2 = list.get(interfaceC1226460hub.getIndex());
            FragmentTransaction fragmentTransactionBeginTransaction = this.g.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            Fragment fragmentFindFragmentByTag = this.g.findFragmentByTag(LJJIII(interfaceC1226460hub2));
            if (fragmentFindFragmentByTag != null) {
                fragmentTransactionBeginTransaction.hide(fragmentFindFragmentByTag);
            }
            Fragment fragmentFindFragmentByTag2 = this.g.findFragmentByTag(LJJIII(interfaceC1226460hub));
            if (fragmentFindFragmentByTag2 != null && fragmentFindFragmentByTag2.isAdded()) {
                fragmentTransactionBeginTransaction.show(fragmentFindFragmentByTag2);
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            List<? extends InterfaceC1226460hub> list2 = this.e;
            if (list2 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) != null) {
                mutableList.remove(interfaceC1226460hub.getIndex());
                mutableList.add(interfaceC1226460hub.getIndex(), interfaceC1226460hub);
                this.e = mutableList;
                InterfaceC1226420huX interfaceC1226420huX = this.i;
                if (interfaceC1226420huX != null) {
                    interfaceC1226420huX.LIZIZ(mutableList);
                }
                notifyDataSetChanged();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1226430huY(FragmentManager fm, int i) {
        super(fm, i);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.d = new HashMap<>();
        this.g = fm;
    }

    @Override // X.C0BKZ
    public final void LJJ(int i, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC1226470huc interfaceC1226470huc = this.h;
        if (interfaceC1226470huc != null) {
            interfaceC1226470huc.LIZIZ(fragment);
        }
        fragment.getViewLifecycleOwnerLiveData().observeForever(new C513280Jxr(new ALambdaS76S0201000_26(this, fragment, i, 4)));
    }

    @Override // X.C0BKZ, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f = container.getId();
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        return objInstantiateItem;
    }
}
