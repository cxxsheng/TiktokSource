package X;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.PoiFlippedRestaurantFeedPagerAdapter;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiFlippedRestaurantBottomWidget;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.08gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2223808gj extends C1351240l9r {
    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/ui/PoiFlippedRestaurantPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiFlippedRestaurantPageFragment";
    }

    @Override // X.C1351240l9r
    public final C0LMC xV() {
        return new C0LMC() { // from class: X.08gi
            public LinearLayout C2;
            public View G2;

            @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                C1024360ced.LIZ(this, j, j2, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1978907iK
            public final void onAdapterFinish() {
                super.onAdapterFinish();
                u();
            }

            public final void u() {
                LinearLayout linearLayout;
                Aweme currentAweme;
                LinearLayout linearLayout2;
                if (C14HE.LJIJ <= 0 || (linearLayout = this.C2) == null || linearLayout.getVisibility() != 8 || (currentAweme = getCurrentAweme()) == null || (linearLayout2 = this.C2) == null) {
                    return;
                }
                linearLayout2.setVisibility(0);
                IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FeedParam param = this.param;
                Intrinsics.checkNotNullExpressionValue(param, "param");
                PoiFlippedRestaurantBottomWidget poiFlippedRestaurantBottomWidgetLJIIJJI = iPoiCreateInstanceServiceLJJJJIZL.LJIIJJI(context, param);
                LinearLayout linearLayout3 = this.C2;
                if (linearLayout3 != null) {
                    linearLayout3.addView(poiFlippedRestaurantBottomWidgetLJIIJJI, new ViewGroup.LayoutParams(-1, -2));
                }
                this.G2 = poiFlippedRestaurantBottomWidgetLJIIJJI;
                if ((poiFlippedRestaurantBottomWidgetLJIIJJI instanceof InterfaceC2223508gg) && poiFlippedRestaurantBottomWidgetLJIIJJI != null) {
                    poiFlippedRestaurantBottomWidgetLJIIJJI.setupContent(currentAweme);
                }
            }

            @Override // X.C0LMC
            public final void LLLF(View view) {
                super.LLLF(view);
                if (view == null) {
                    return;
                }
                this.C2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t1j);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onEvent(C20744015zf event) {
                Aweme currentAweme;
                PoiStruct poiStruct;
                InterfaceC2223508gg interfaceC2223508gg;
                C1318760kJT c1318760kJT;
                Intrinsics.checkNotNullParameter(event, "event");
                PoiStruct poiStruct2 = event.LIZIZ;
                if (poiStruct2 == null || (currentAweme = getCurrentAweme()) == null || (poiStruct = currentAweme.getPoiStruct()) == null) {
                    return;
                }
                if (Intrinsics.areEqual(poiStruct.getPoiId(), poiStruct2.getPoiId())) {
                    poiStruct.setCollectStatus(poiStruct2.getCollectStatus());
                    IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
                    if ((curFeedViewHolder instanceof VideoViewHolder) && (c1318760kJT = ((BaseFeedViewHolder) curFeedViewHolder).a) != null) {
                        c1318760kJT.bl1(Boolean.TRUE, "update_collect_status");
                    }
                    KeyEvent.Callback callback = this.G2;
                    if ((callback instanceof InterfaceC2223508gg) && (interfaceC2223508gg = (InterfaceC2223508gg) callback) != null) {
                        interfaceC2223508gg.setupContent(currentAweme);
                    }
                }
                List<Aweme> listLLLJL = LLLJL();
                if (listLLLJL != null && !listLLLJL.isEmpty()) {
                    Iterator<Aweme> it = listLLLJL.iterator();
                    while (it.hasNext()) {
                        PoiStruct poiStruct3 = it.next().getPoiStruct();
                        if (poiStruct3 != null && Intrinsics.areEqual(poiStruct3.getPoiId(), poiStruct2.getPoiId())) {
                            poiStruct3.setCollectStatus(poiStruct2.getCollectStatus());
                        }
                    }
                }
            }

            @Override // X.C0LMC, X.C0XH9
            public final void onRefreshResult(List<Object> list, boolean z) throws NumberFormatException {
                super.onRefreshResult(list, z);
                u();
            }

            @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            public final void handlePageChange(Aweme aweme, int i) {
                InterfaceC2223508gg interfaceC2223508gg;
                super.handlePageChange(aweme, i);
                if (aweme == null) {
                    return;
                }
                KeyEvent.Callback callback = this.G2;
                if ((callback instanceof InterfaceC2223508gg) && (interfaceC2223508gg = (InterfaceC2223508gg) callback) != null) {
                    interfaceC2223508gg.setupContent(aweme);
                }
            }

            @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            public final AbstractFeedAdapter createFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
                Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
                Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
                return new PoiFlippedRestaurantFeedPagerAdapter(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
            }
        };
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b2c, viewGroup, false);
    }
}
