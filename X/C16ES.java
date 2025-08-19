package X;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ES, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ES extends LazyFragmentPagerAdapter {
    public final List<C1365220lWP> a;
    public final SparseArray<Fragment> b;
    public InterfaceC19333810dh c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    public final String LJJ(int i) {
        C1365220lWP c1365220lWP = (C1365220lWP) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (c1365220lWP != null) {
            return c1365220lWP.LIZIZ;
        }
        return null;
    }

    public final Fragment getFragment(int i) {
        return this.b.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        String str;
        C1365220lWP c1365220lWP = (C1365220lWP) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (c1365220lWP != null && (str = c1365220lWP.LIZ) != null) {
            return str;
        }
        return "";
    }

    public final int LJJI(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<C1365220lWP> it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(it.next().LIZIZ, type)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16ES(Context context, FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C20639115ik.LIZIZ.buildFamiliarPageTab(context);
        this.b = new SparseArray<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        this.b.put(i, objInstantiateItem);
        return objInstantiateItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        Fragment fragment;
        String str = this.a.get(i).LIZIZ;
        int iHashCode = str.hashCode();
        Context context = null;
        if (iHashCode != -1825315135) {
            if (iHashCode != -1652006453) {
                if (iHashCode == -77666213 && str.equals("friend_recommend")) {
                    Fragment fragmentLJJIJIIJI = C19391710n2.LIZIZ.LJJIJIIJI();
                    Bundle bundle = new Bundle();
                    bundle.putInt("top_space", ScreenUtils.getStatusBarHeight() + ((int) FunctoolsKt.LIZJ(48)));
                    int i2 = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    if (viewGroup != null) {
                        context = viewGroup.getContext();
                    }
                    c14he.getClass();
                    bundle.putInt("bottom_space", C14HE.LJFF(context));
                    fragmentLJJIJIIJI.setArguments(bundle);
                    fragment = fragmentLJJIJIIJI;
                }
                return fragment;
            }
            if (str.equals("friends_story")) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("top_space", ScreenUtils.getStatusBarHeight());
                bundle2.putInt("familiar_page_top_bar_space", (int) FunctoolsKt.LIZJ(48));
                int i3 = C14HE.LJIIL;
                C14HE c14he2 = C920003bv.LIZ;
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                c14he2.getClass();
                bundle2.putInt("bottom_space", C14HE.LJFF(context));
                StoryFlowFragment storyFlowFragment = new StoryFlowFragment();
                storyFlowFragment.setArguments(bundle2);
                return storyFlowFragment;
            }
        } else if (str.equals("friend_moment")) {
            C700290RSe.LIZIZ("on Feed Tab Created");
            return new FeedFamiliarFragment();
        }
        C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
        Bundle bundle3 = new Bundle();
        bundle3.putInt("top_space", ScreenUtils.getStatusBarHeight());
        bundle3.putInt("familiar_page_top_bar_space", (int) FunctoolsKt.LIZJ(48));
        int i4 = C14HE.LJIIL;
        C14HE c14he3 = C920003bv.LIZ;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        c14he3.getClass();
        bundle3.putInt("bottom_space", C14HE.LJFF(context));
        bundle3.putBoolean("open_keyboard_auto", false);
        bundle3.putInt("familiar_friends_page_type", 2);
        Fragment fragmentLIZLLL = c19391710n2.LIZLLL(bundle3);
        InterfaceC19333810dh interfaceC19333810dh = this.c;
        fragment = fragmentLIZLLL;
        if (interfaceC19333810dh != null) {
            boolean z = fragmentLIZLLL instanceof AnonymousClass1133;
            fragment = fragmentLIZLLL;
            if (z) {
                AnonymousClass1133 anonymousClass1133 = (AnonymousClass1133) fragmentLIZLLL;
                fragment = fragmentLIZLLL;
                if (anonymousClass1133 != null) {
                    anonymousClass1133.jt(interfaceC19333810dh);
                    return fragmentLIZLLL;
                }
            }
        }
        return fragment;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        super.destroyItem(container, i, item);
        if (item instanceof Fragment) {
            this.b.remove(i);
        }
    }
}
