package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.SearchSquareAdapter;
import com.ss.android.ugc.aweme.discover.delegate.intermedaite.HotSearchDelegate;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gKX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1165660gKX extends SearchIntermediateFragment<Object> implements InterfaceC1320880kMt, InterfaceC1163780gHV {
    public ViewGroup E;
    public View F;

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SingleIntermediateFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SingleIntermediateFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void VV() {
        super.VV();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void initPresenter() {
        super.initPresenter();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void WV() {
        ViewGroup viewGroup = this.E;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        super.WV();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final String o2() {
        return C1164510gIg.LIZ(getPageIndex(), getActivity());
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final int getPageIndex() {
        Integer value = CV().tl1().getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final boolean ZV() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Integer value = CV().yl1().getValue();
        boolean z = false;
        if (value == null) {
            return false;
        }
        if ((value.intValue() == 2 || value.intValue() == 0) && (viewGroup = this.E) != null && viewGroup.getVisibility() == 0) {
            z = true;
        }
        boolean zZV = super.ZV();
        if (z && (viewGroup2 = this.E) != null) {
            viewGroup2.setVisibility(4);
        }
        return zZV;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public void initAdapter() {
        super.initAdapter();
        SearchSquareAdapter searchSquareAdapter = (SearchSquareAdapter) this.k.getValue();
        searchSquareAdapter.getClass();
        HotSearchDelegate hotSearchDelegate = searchSquareAdapter.h;
        hotSearchDelegate.getClass();
        hotSearchDelegate.LIZIZ = this;
        SearchSquareAdapter searchSquareAdapter2 = (SearchSquareAdapter) this.k.getValue();
        searchSquareAdapter2.getClass();
        C1165710gKc c1165710gKc = searchSquareAdapter2.g;
        c1165710gKc.getClass();
        c1165710gKc.LIZIZ = this;
    }

    @Override // X.InterfaceC1320880kMt
    public final void DO(HotSearchItem item, String enterFrom) {
        String itemIdList;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        HotSpotParam hotSpotParam = new HotSpotParam();
        hotSpotParam.setKeyword(item.getWord());
        hotSpotParam.setWordType(item.getHotSpotWordType());
        HotSearchAdData adData = item.getAdData();
        if (adData != null) {
            itemIdList = adData.getItemIdList();
        } else {
            itemIdList = null;
        }
        hotSpotParam.setItemIdList(itemIdList);
        hotSpotParam.setRealSearchWord(item.getRealSearchWord());
        hotSpotParam.setAd(item.isAd());
        hotSpotParam.setSearchFrom(2);
        hotSpotParam.setEnterFrom(enterFrom);
        hotSpotParam.setSource("hot_search_section");
        hotSpotParam.setOpenNewSearchContainer(true);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNull(hotSpotParam);
        Intrinsics.checkNotNullParameter(context, "context");
        C879910YXa.a.LIZLLL("unknown");
        HotSpotFeedService.LIZ().launchHotSpot(context, hotSpotParam);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView != null) {
            this.E = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.wel);
            this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.w_3_res_0x7f0a97f7);
        }
        return viewOnCreateView;
    }

    @Override // X.InterfaceC1163780gHV
    public final void Ua0(Word word, int i, String str, JSONObject jSONObject, String str2, C1168240gOh c1168240gOh) {
        Intrinsics.checkNotNullParameter(word, "word");
        CV().Ua0(word, i, null, jSONObject, "", null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, X.InterfaceC1164900gJJ
    public void Tp(SearchSugEntity entity, String requestId, int i, Function1<? super SearchResultParam, Unit> function1, long j, View view) {
        View view2;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (C1168140gOX.LJIIJ(getActivity())) {
            ContainerIntermediateFragment containerIntermediateFragmentGW = gW();
            if (containerIntermediateFragmentGW != null) {
                view2 = containerIntermediateFragmentGW.getView();
            } else {
                view2 = null;
            }
            BtmSDK.INSTANCE.createJumpSourceBtmToken("a1128.b6573.c55807", PageFinder.via(view2), null);
        }
        super.Tp(entity, requestId, i, function1, j, view);
    }
}
