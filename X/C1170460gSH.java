package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.search.mob.SearchBasicStrategyAbnormalFlowEvent;
import java.util.HashMap;

/* renamed from: X.0gSH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170460gSH<T extends Fragment> extends AbstractC283610AxI<T> implements InterfaceC1170480gSJ {
    public T g;
    public final InterfaceC1170470gSI h;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.h.getPageSize();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        InterfaceC1170470gSI interfaceC1170470gSI = this.h;
        if (interfaceC1170470gSI == null) {
            return null;
        }
        return interfaceC1170470gSI.LIZ(i);
    }

    public final Fragment LJJII(int i) {
        HashMap<Integer, T> map = this.e;
        if (map != null && map.size() != 0) {
            return this.e.get(Integer.valueOf(i));
        }
        return null;
    }

    @Override // X.AbstractC1175210gZw
    public final long getItemId(int i) {
        InterfaceC1170470gSI interfaceC1170470gSI = this.h;
        if (interfaceC1170470gSI != null) {
            long itemId = interfaceC1170470gSI.getItemId(i);
            if (itemId != -1) {
                return itemId;
            }
        }
        return i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        int iLIZIZ;
        InterfaceC1170470gSI interfaceC1170470gSI = this.h;
        if (interfaceC1170470gSI != null && (iLIZIZ = interfaceC1170470gSI.LIZIZ(obj)) != -1) {
            return iLIZIZ;
        }
        return super.getItemPosition(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC283610AxI
    public final Fragment LJJI(int i) {
        InterfaceC1170470gSI interfaceC1170470gSI = this.h;
        if (interfaceC1170470gSI == null) {
            SearchBasicStrategyAbnormalFlowEvent searchBasicStrategyAbnormalFlowEvent = new SearchBasicStrategyAbnormalFlowEvent();
            searchBasicStrategyAbnormalFlowEvent.LJLL(Integer.valueOf(i));
            searchBasicStrategyAbnormalFlowEvent.LJLJLLL();
            searchBasicStrategyAbnormalFlowEvent.LJLJLJ("mPageProvider is null");
            searchBasicStrategyAbnormalFlowEvent.LJLJL("10001");
            searchBasicStrategyAbnormalFlowEvent.post();
            return null;
        }
        Fragment fragmentLIZLLL = interfaceC1170470gSI.LIZLLL(i);
        if (fragmentLIZLLL instanceof InterfaceC897950Z4k) {
            InterfaceC897950Z4k interfaceC897950Z4k = (InterfaceC897950Z4k) fragmentLIZLLL;
            interfaceC897950Z4k.setPageIndex(i);
            interfaceC897950Z4k.sJ(i);
            return fragmentLIZLLL;
        }
        if (fragmentLIZLLL != 0) {
            SearchBasicStrategyAbnormalFlowEvent searchBasicStrategyAbnormalFlowEvent2 = new SearchBasicStrategyAbnormalFlowEvent();
            searchBasicStrategyAbnormalFlowEvent2.LJLL(Integer.valueOf(i));
            searchBasicStrategyAbnormalFlowEvent2.LIZLLL("instance_type", fragmentLIZLLL.getClass().getSimpleName());
            InterfaceC1170470gSI interfaceC1170470gSI2 = this.h;
            if (interfaceC1170470gSI2 != null) {
                searchBasicStrategyAbnormalFlowEvent2.LIZLLL("page_provider", interfaceC1170470gSI2.getClass().getSimpleName());
            }
            searchBasicStrategyAbnormalFlowEvent2.LJLJLLL();
            searchBasicStrategyAbnormalFlowEvent2.LJLJLJ("fragment  instance is invalid");
            searchBasicStrategyAbnormalFlowEvent2.LJLJL("10002");
            searchBasicStrategyAbnormalFlowEvent2.post();
            return fragmentLIZLLL;
        }
        SearchBasicStrategyAbnormalFlowEvent searchBasicStrategyAbnormalFlowEvent3 = new SearchBasicStrategyAbnormalFlowEvent();
        searchBasicStrategyAbnormalFlowEvent3.LJLL(Integer.valueOf(i));
        InterfaceC1170470gSI interfaceC1170470gSI3 = this.h;
        if (interfaceC1170470gSI3 != null) {
            searchBasicStrategyAbnormalFlowEvent3.LIZLLL("page_provider", interfaceC1170470gSI3.getClass().getSimpleName());
        }
        searchBasicStrategyAbnormalFlowEvent3.LJLJLLL();
        searchBasicStrategyAbnormalFlowEvent3.LJLJLJ("fragment  instance is null");
        searchBasicStrategyAbnormalFlowEvent3.LJLJL("10003");
        searchBasicStrategyAbnormalFlowEvent3.post();
        return fragmentLIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1170460gSH(FragmentManager fragmentManager, InterfaceC1170470gSI interfaceC1170470gSI) {
        super(fragmentManager);
        interfaceC1170470gSI.getPageSize();
        this.h = interfaceC1170470gSI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC283610AxI
    public final void LJJ(int i, Fragment fragment) {
        InterfaceC1170470gSI interfaceC1170470gSI = this.h;
        if (interfaceC1170470gSI != null) {
            interfaceC1170470gSI.LJ(i, fragment);
        }
        if (fragment instanceof InterfaceC897950Z4k) {
            InterfaceC897950Z4k interfaceC897950Z4k = (InterfaceC897950Z4k) fragment;
            interfaceC897950Z4k.setPageIndex(i);
            interfaceC897950Z4k.sJ(i);
        }
    }

    @Override // X.AbstractC1175210gZw, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.g = (T) obj;
        super.setPrimaryItem(viewGroup, i, obj);
    }

    @Override // X.AbstractC1175210gZw, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        super.destroyItem(viewGroup, i, obj);
        InterfaceC1170470gSI interfaceC1170470gSI = this.h;
        if (interfaceC1170470gSI != null && (obj instanceof Fragment)) {
            interfaceC1170470gSI.LJFF(i, viewGroup, (Fragment) obj);
        }
    }
}
