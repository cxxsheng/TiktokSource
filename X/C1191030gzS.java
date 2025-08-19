package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractFragment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191030gzS extends AbstractC1175210gZw {
    public final List<C0ZIC> e;
    public final Bundle f;
    public final String g;
    public final C1201090hFg h;
    public final boolean i;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.e.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View LJJ() {
        Fragment fragment = (Fragment) this.mCurrentItem;
        if (fragment != null) {
            return fragment.getView();
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.e.get(i).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        Object obj;
        boolean zBooleanValue;
        Integer num;
        String string;
        Integer num2;
        Boolean bool;
        SearchGeneralAbstractFragment searchGeneralAbstractFragment = new SearchGeneralAbstractFragment();
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f;
        Object obj2 = null;
        if (bundle2 != null) {
            obj = bundle2.get("abstract_panel_is_injection_model");
        } else {
            obj = null;
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        bundle.putBoolean("abstract_panel_is_injection_model", zBooleanValue);
        bundle.putString("abstract_panel_tab_type", this.e.get(i).LIZJ());
        if (zBooleanValue) {
            Bundle bundle3 = this.f;
            if (bundle3 == null || (string = bundle3.getString("search_key")) == null) {
                string = "";
            }
            bundle.putSerializable("search_key", string);
            Bundle bundle4 = this.f;
            if (bundle4 != null) {
                obj2 = bundle4.get("container_width");
            }
            if ((obj2 instanceof Integer) && (num2 = (Integer) obj2) != null) {
                bundle.putSerializable("container_width", Integer.valueOf(num2.intValue()));
            }
        } else {
            Bundle bundle5 = this.f;
            if (bundle5 != null) {
                obj2 = bundle5.get("scroll_to_rank");
            }
            if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
                bundle.putInt("scroll_to_rank", num.intValue());
            }
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.setSearchFrom("detail_panel_general_abstract");
            bundle.putSerializable("search_key", searchResultParam);
        }
        searchGeneralAbstractFragment.setArguments(bundle);
        String str = this.g;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        searchGeneralAbstractFragment.H = str;
        searchGeneralAbstractFragment.I = this.h;
        searchGeneralAbstractFragment.G = this.i;
        return searchGeneralAbstractFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1191030gzS(FragmentManager fragmentManager, List<C0ZIC> tabList, Bundle bundle, String mSearchScene, C1201090hFg c1201090hFg, boolean z) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(mSearchScene, "mSearchScene");
        this.e = tabList;
        this.f = bundle;
        this.g = mSearchScene;
        this.h = c1201090hFg;
        this.i = z;
    }
}
