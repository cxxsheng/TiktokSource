package X;

import android.os.Bundle;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabItemData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallSubChannelFragment;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7H, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N7H extends LazyFragmentPagerAdapter {
    public final Fragment a;
    public final C592500N5p b;
    public final C592830N6w c;
    public final SparseArray<Fragment> d;
    public final SparseArray<String> e;
    public final long f;
    public final List<TabItemData> g;
    public final Lifecycle h;
    public final C0N7I i;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.g).size();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final long getItemId(int i) {
        String tabId;
        TabItemData tabItemData = (TabItemData) CollectionsKt___CollectionsKt.getOrNull(this.g, i);
        if (tabItemData != null && (tabId = tabItemData.getTabId()) != null) {
            return tabId.hashCode();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final /* bridge */ /* synthetic */ Fragment addLazyItem(ViewGroup viewGroup, int i) {
        return addLazyItem(viewGroup, i);
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final Fragment getItem(int i, ViewGroup container) {
        ECMallSubChannelFragment eCMallSubChannelFragment;
        Intrinsics.checkNotNullParameter(container, "container");
        String strDl1 = this.b.dl1(i);
        int iCl1 = this.b.cl1(i);
        if (Intrinsics.areEqual(strDl1, "mall_tab_shopping")) {
            WeakReference<ECMallSubChannelFragment> weakReference = this.b.z;
            if (weakReference != null && (eCMallSubChannelFragment = weakReference.get()) != null) {
                return eCMallSubChannelFragment;
            }
            return C0N95.LIZ(iCl1, strDl1);
        }
        return C0N95.LIZ(iCl1, strDl1);
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.beginTransaction();
        }
        String strMakeFragmentName = LazyFragmentPagerAdapter.makeFragmentName(container.getId(), getItemId(i));
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(strMakeFragmentName);
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransaction = this.mCurTransaction;
            fragmentTransaction.attach(fragmentFindFragmentByTag);
            Intrinsics.checkNotNull(fragmentTransaction);
        } else {
            fragmentFindFragmentByTag = getItem(i, container);
            if (!(fragmentFindFragmentByTag instanceof LazyFragmentPagerAdapter.Laziable) && !(fragmentFindFragmentByTag instanceof IECMultiTabPage)) {
                FragmentTransaction fragmentTransaction2 = this.mCurTransaction;
                fragmentTransaction2.add(container.getId(), fragmentFindFragmentByTag, strMakeFragmentName);
                Intrinsics.checkNotNull(fragmentTransaction2);
            } else {
                this.mLazyItems.put(i, fragmentFindFragmentByTag);
            }
        }
        this.d.put(i, fragmentFindFragmentByTag);
        if (fragmentFindFragmentByTag.getTag() != null) {
            this.e.put(i, fragmentFindFragmentByTag.getTag());
        }
        return fragmentFindFragmentByTag;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment addLazyItem(ViewGroup viewGroup, int i) {
        Fragment fragment;
        String str;
        Object next;
        String templateUrl;
        HashMap<String, Object> mapRa;
        String strEl1;
        String str2;
        String str3;
        C592830N6w c592830N6w;
        T t2;
        if (viewGroup == null || (fragment = (Fragment) this.mLazyItems.get(i)) == null) {
            return null;
        }
        String strMakeFragmentName = LazyFragmentPagerAdapter.makeFragmentName(viewGroup.getId(), getItemId(i));
        if (this.mFragmentManager.findFragmentByTag(strMakeFragmentName) == null) {
            if (this.mCurTransaction == null) {
                this.mCurTransaction = this.mFragmentManager.beginTransaction();
            }
            this.mCurTransaction.add(viewGroup.getId(), fragment, strMakeFragmentName);
            if (C010A.LIZ() && (t2 = this.mCurrentItem) != 0 && fragment != t2 && fragment.isAdded()) {
                fragment.setMenuVisibility(false);
                FragmentTransaction fragmentTransaction = this.mCurTransaction;
                if (fragmentTransaction != null) {
                    fragmentTransaction.setMaxLifecycle(fragment, Lifecycle.State.STARTED);
                }
            }
            this.mLazyItems.remove(i);
        }
        if (fragment.getTag() != null) {
            this.e.put(i, fragment.getTag());
        }
        String tabId = this.b.dl1(i);
        boolean zAreEqual = Intrinsics.areEqual(this.b.l, tabId);
        if (zAreEqual && (c592830N6w = this.c) != null) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            c592830N6w.i = fragment;
            c592830N6w.f.put(tabId, Boolean.TRUE);
        }
        String tabId2 = this.b.dl1(i);
        String strBl1 = this.b.bl1(tabId2);
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        String strZk1 = this.b.Zk1(tabId2);
        Map<String, String> map = this.b.i;
        map.put("previous_page", strZk1);
        map.put("enter_from", strZk1);
        map.put("history_path", strZk1);
        if (Intrinsics.areEqual(tabId2, "mall_tab_shopping")) {
            if (Intrinsics.areEqual(((LinkedHashMap) this.b.j).get("landing_tab_id"), tabId2)) {
                for (Map.Entry entry : ((LinkedHashMap) this.b.j).entrySet()) {
                    String str4 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        str3 = (String) value;
                    } else {
                        str3 = null;
                    }
                    arguments.putString(str4, str3);
                }
            }
        } else {
            for (Map.Entry entry2 : ((LinkedHashMap) this.b.j).entrySet()) {
                String str5 = (String) entry2.getKey();
                Object value2 = entry2.getValue();
                if (value2 instanceof String) {
                    str = (String) value2;
                } else {
                    str = null;
                }
                arguments.putString(str5, str);
            }
        }
        for (Map.Entry entry3 : ((LinkedHashMap) this.b.i).entrySet()) {
            String str6 = (String) entry3.getKey();
            Object value3 = entry3.getValue();
            if (value3 instanceof String) {
                str2 = (String) value3;
            } else {
                str2 = null;
            }
            arguments.putString(str6, str2);
        }
        C592580N5x c592580N5x = (C592580N5x) ((LinkedHashMap) this.b.q).get(tabId2);
        if (c592580N5x != null && (strEl1 = this.b.el1(c592580N5x.LJ)) != null && strEl1.length() != 0) {
            arguments.putString("routerParams", strEl1);
        }
        int iCl1 = this.b.cl1(i);
        arguments.putString("btm_key", strBl1);
        arguments.putString("tab_id", tabId2);
        arguments.putInt("tab_page_type", iCl1);
        arguments.putString("tab_order", String.valueOf(i));
        arguments.putString("mall_scene_id", this.b.e);
        C592500N5p c592500N5p = this.b;
        c592500N5p.getClass();
        Intrinsics.checkNotNullParameter(tabId2, "tabId");
        Iterator it = ((ArrayList) c592500N5p.k).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((TabItemData) next).getTabId(), tabId2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TabItemData tabItemData = (TabItemData) next;
        if (tabItemData == null || (templateUrl = tabItemData.getTemplateUrl()) == null) {
            templateUrl = "";
        }
        arguments.putString("webcast_schema", templateUrl);
        if (zAreEqual) {
            arguments.putLong("multi_tab_open_time", this.b.f);
        }
        arguments.putBoolean("is_landing_tab", zAreEqual);
        arguments.putBoolean("load_mall_tab_only", false);
        arguments.putLong("t_mall_frame_time", this.f);
        Long l = (Long) ((LinkedHashMap) this.b.g).get(tabId2);
        if (l != null) {
            arguments.putLong("t_tab_click_time", l.longValue());
        }
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC584600Mpb interfaceC584600MpbLJII = EzMallMultiTab.LJII();
        if (interfaceC584600MpbLJII != null && (mapRa = interfaceC584600MpbLJII.ra(tabId2)) != null && !mapRa.isEmpty()) {
            arguments.putSerializable("skin_info", mapRa);
        }
        fragment.setArguments(arguments);
        C592830N6w c592830N6w2 = this.c;
        if (c592830N6w2 != null) {
            fragment.getLifecycle().addObserver(c592830N6w2);
            c592830N6w2.c.put(tabId2, fragment);
            c592830N6w2.f.put(tabId2, Boolean.FALSE);
        }
        this.b.h.put(tabId, Long.valueOf(System.currentTimeMillis()));
        return fragment;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        Fragment fragmentFindFragmentByTag;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        super.destroyItem(container, i, item);
        String strMakeFragmentName = LazyFragmentPagerAdapter.makeFragmentName(container.getId(), getItemId(i));
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(strMakeFragmentName);
        } else {
            fragmentFindFragmentByTag = null;
        }
        if ((item instanceof Fragment) && fragmentFindFragmentByTag == null) {
            this.d.remove(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N7H(Fragment fragment, C592500N5p viewModel, C592830N6w c592830N6w) {
        Lifecycle lifecycle;
        super(fragment.getChildFragmentManager());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = fragment;
        this.b = viewModel;
        this.c = c592830N6w;
        this.d = new SparseArray<>();
        this.e = new SparseArray<>();
        this.f = System.currentTimeMillis();
        this.g = new ArrayList();
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            lifecycle = activity.getLifecycle();
        } else {
            lifecycle = null;
        }
        this.h = lifecycle;
        this.i = new C0N7I(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        ?? r6;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (isLazyItem(i)) {
            startUpdate(container);
            addLazyItem(container, i);
            finishUpdate(container);
        }
        if (object instanceof Fragment) {
            r6 = (Fragment) object;
        } else {
            r6 = 0;
        }
        if (r6 != this.mCurrentItem) {
            if (C010A.LIZ()) {
                startUpdate(container);
                Fragment fragment = (Fragment) this.mCurrentItem;
                if (fragment != null) {
                    fragment.setMenuVisibility(false);
                }
                T t2 = this.mCurrentItem;
                if (t2 != 0 && ((Fragment) t2).isAdded()) {
                    if (this.mCurTransaction == null) {
                        this.mCurTransaction = this.mFragmentManager.beginTransaction();
                    }
                    FragmentTransaction fragmentTransaction = this.mCurTransaction;
                    if (fragmentTransaction != null) {
                        fragmentTransaction.setMaxLifecycle((Fragment) this.mCurrentItem, Lifecycle.State.STARTED);
                    }
                }
                if (r6 != 0 && r6.isAdded()) {
                    r6.setMenuVisibility(true);
                    if (this.mCurTransaction == null) {
                        this.mCurTransaction = this.mFragmentManager.beginTransaction();
                    }
                    FragmentTransaction fragmentTransaction2 = this.mCurTransaction;
                    if (fragmentTransaction2 != 0) {
                        fragmentTransaction2.setMaxLifecycle(r6, Lifecycle.State.RESUMED);
                    }
                }
                finishUpdate(container);
            }
            this.mCurrentItem = r6;
        }
    }
}
