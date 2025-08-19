package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZDk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C900290ZDk extends ModuleFeedFragment<C898510Z6o, C0Z2H> implements InterfaceC1176160gbT, InterfaceC1163690gHM {
    public final C1183050gma g = new C1183050gma(hashCode());

    @Override // X.InterfaceC1176160gbT
    public final void Cy() {
    }

    @Override // X.InterfaceC1176160gbT
    public final void ae() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/page/SearchModuleFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchModuleFeedFragment";
    }

    @Override // X.InterfaceC1163690gHM
    public void uu(SearchResultParam searchResultParam, FilterOption filterOption) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    @Override // X.InterfaceC1176160gbT
    public final String o2() {
        String str;
        C0Z2H c0z2h = (C0Z2H) this.d;
        if (c0z2h == null || (str = c0z2h.LIZJ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1176160gbT
    public final void LJJJJI() {
        InterfaceC900300ZDl interfaceC900300ZDl;
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof InterfaceC900300ZDl) && (interfaceC900300ZDl = (InterfaceC900300ZDl) iModule) != null) {
                interfaceC900300ZDl.LJJJJI();
            }
        }
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        BtmViewPagerUtils.INSTANCE.setUserVisibleHint(this, z);
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.g);
        searchResultShowEventLJIIIZ.getClass();
        SearchResultShowEvent searchResultShowEvent = C1178380gf3.LIZIZ;
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ, searchResultShowEvent) && searchResultShowEventLJIIIZ.LJJIIJZLJL == 0) {
            searchResultShowEventLJIIIZ.LJJIIJZLJL = System.currentTimeMillis();
        }
        super.onCreate(bundle);
        SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(this.g);
        searchResultShowEventLJIIIZ2.getClass();
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ2, searchResultShowEvent) && searchResultShowEventLJIIIZ2.LJJIIZ == 0) {
            searchResultShowEventLJIIIZ2.LJJIIZ = System.currentTimeMillis();
        }
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.g);
        searchResultShowEventLJIIIZ.getClass();
        SearchResultShowEvent searchResultShowEvent = C1178380gf3.LIZIZ;
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ, searchResultShowEvent) && searchResultShowEventLJIIIZ.LJJIJIIJI == 0) {
            searchResultShowEventLJIIIZ.LJJIJIIJI = System.currentTimeMillis();
        }
        super.onViewCreated(view, bundle);
        SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(this.g);
        searchResultShowEventLJIIIZ2.getClass();
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ2, searchResultShowEvent) && searchResultShowEventLJIIIZ2.LJJIJIIJIL == 0) {
            searchResultShowEventLJIIIZ2.LJJIJIIJIL = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.g);
        searchResultShowEventLJIIIZ.getClass();
        SearchResultShowEvent searchResultShowEvent = C1178380gf3.LIZIZ;
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ, searchResultShowEvent) && searchResultShowEventLJIIIZ.LJJIIZI == 0) {
            searchResultShowEventLJIIIZ.LJJIIZI = System.currentTimeMillis();
        }
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(this.g);
        searchResultShowEventLJIIIZ2.getClass();
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ2, searchResultShowEvent) && searchResultShowEventLJIIIZ2.LJJIJ == 0) {
            searchResultShowEventLJIIIZ2.LJJIJ = System.currentTimeMillis();
        }
        return viewOnCreateView;
    }
}
