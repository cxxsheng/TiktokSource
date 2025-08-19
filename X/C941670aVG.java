package X;

import Y.ASListenerS13S0100000_22;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeCoverRoomData;
import com.ss.android.ugc.aweme.discover.model.ChallengeCoverShopData;
import com.ss.android.ugc.aweme.discover.model.ChallengeECLiveCard;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941670aVG extends Fragment implements SceneInterface {
    public View c;
    public Challenge d;
    public WrapLinearLayoutManager e;
    public C941640aVD f;
    public final Set<Integer> g = new LinkedHashSet();
    public final C05SD h = new RecyclerView.ItemDecoration() { // from class: X.05SD
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            int itemCount;
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition == 0) {
                outRect.left = UnitUtils.dp2px(0.0d);
            }
            RecyclerView.Adapter adapter = parent.getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount() - 1;
            } else {
                itemCount = -1;
            }
            if (childAdapterPosition == itemCount) {
                outRect.left = UnitUtils.dp2px(0.0d);
            } else {
                outRect.right = UnitUtils.dp2px(6.0d);
            }
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce_challenge_impl/view/CommerceChallengeECLiveCardsFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommerceChallengeECLiveCardsFragment";
    }

    public final void uV(int i) {
        List<ChallengeECLiveCard> challengeECLiveCardList;
        int iFindLastVisibleItemPosition;
        String cid;
        String id;
        String roomId;
        ChallengeCoverShopData shopData;
        String shopId;
        Integer coverLinkType;
        String shopId2;
        ChallengeCoverRoomData roomData;
        CommerceChallengeTask commerceChallengeTask;
        Challenge challenge = this.d;
        if (challenge != null && (challengeECLiveCardList = challenge.getChallengeECLiveCardList()) != null && !challengeECLiveCardList.isEmpty() && i == 0) {
            WrapLinearLayoutManager wrapLinearLayoutManager = this.e;
            int iFindFirstVisibleItemPosition = -1;
            if (wrapLinearLayoutManager != null) {
                iFindLastVisibleItemPosition = wrapLinearLayoutManager.findLastVisibleItemPosition();
            } else {
                iFindLastVisibleItemPosition = -1;
            }
            WrapLinearLayoutManager wrapLinearLayoutManager2 = this.e;
            if (wrapLinearLayoutManager2 != null) {
                iFindFirstVisibleItemPosition = wrapLinearLayoutManager2.findFirstVisibleItemPosition();
            }
            if (iFindLastVisibleItemPosition < 0 || iFindFirstVisibleItemPosition < 0 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                if (!this.g.contains(Integer.valueOf(iFindFirstVisibleItemPosition))) {
                    this.g.add(Integer.valueOf(iFindFirstVisibleItemPosition));
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Challenge challenge2 = this.d;
                    String str = "";
                    if (challenge2 == null || (cid = challenge2.getCid()) == null) {
                        cid = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("challenge_id", cid);
                    Challenge challenge3 = this.d;
                    if (challenge3 == null || (commerceChallengeTask = challenge3.getCommerceChallengeTask()) == null || (id = commerceChallengeTask.getId()) == null) {
                        id = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("task_id", id);
                    if (iFindFirstVisibleItemPosition >= challengeECLiveCardList.size() || (roomData = challengeECLiveCardList.get(iFindFirstVisibleItemPosition).getRoomData()) == null || (roomId = roomData.getRoomId()) == null) {
                        roomId = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("room_id", roomId);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_challenge_room_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeECLiveCardsFragment", "com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeECLiveCardsFragment", "filterVisible", "(I)V", "0");
                    if (iFindFirstVisibleItemPosition < challengeECLiveCardList.size() && (shopData = challengeECLiveCardList.get(iFindFirstVisibleItemPosition).getShopData()) != null && (shopId = shopData.getShopId()) != null && shopId.length() != 0 && (coverLinkType = challengeECLiveCardList.get(iFindFirstVisibleItemPosition).getCoverLinkType()) != null && coverLinkType.intValue() == 2) {
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
                        eventMapBuilderNewBuilder2.appendParam("store_type", "shop");
                        ChallengeCoverShopData shopData2 = challengeECLiveCardList.get(iFindFirstVisibleItemPosition).getShopData();
                        if (shopData2 != null && (shopId2 = shopData2.getShopId()) != null) {
                            str = shopId2;
                        }
                        eventMapBuilderNewBuilder2.appendParam("shop_id", str);
                        eventMapBuilderNewBuilder2.appendParam("entrance_location", "challenge_shop_card");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_store_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeECLiveCardsFragment", "com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeECLiveCardsFragment", "tryMobShop", "(ILjava/util/List;)V", "0");
                    }
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = this.c;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z1m)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        RecyclerView recyclerView;
        List<ChallengeECLiveCard> challengeECLiveCardList;
        String cid;
        CommerceChallengeTask commerceChallengeTask;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.c == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d071c, viewGroup, false);
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z1m)) != null) {
                WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(recyclerView.getContext(), 0);
                this.e = wrapLinearLayoutManager;
                recyclerView.setLayoutManager(wrapLinearLayoutManager);
                recyclerView.removeItemDecoration(this.h);
                recyclerView.addItemDecoration(this.h);
                C941640aVD c941640aVD = new C941640aVD();
                this.f = c941640aVD;
                recyclerView.setAdapter(c941640aVD);
                C941640aVD c941640aVD2 = this.f;
                if (c941640aVD2 != null) {
                    Challenge challenge = this.d;
                    String id = null;
                    if (challenge != null) {
                        challengeECLiveCardList = challenge.getChallengeECLiveCardList();
                    } else {
                        challengeECLiveCardList = null;
                    }
                    Challenge challenge2 = this.d;
                    if (challenge2 != null) {
                        cid = challenge2.getCid();
                    } else {
                        cid = null;
                    }
                    Challenge challenge3 = this.d;
                    if (challenge3 != null && (commerceChallengeTask = challenge3.getCommerceChallengeTask()) != null) {
                        id = commerceChallengeTask.getId();
                    }
                    if (challengeECLiveCardList != null && !challengeECLiveCardList.isEmpty()) {
                        c941640aVD2.b = cid;
                        c941640aVD2.c = id;
                        ((ArrayList) c941640aVD2.a).clear();
                        ((ArrayList) c941640aVD2.a).addAll(challengeECLiveCardList);
                        c941640aVD2.notifyDataSetChanged();
                    }
                }
                recyclerView.addOnScrollListener(new ASListenerS13S0100000_22(this, 2));
            }
        }
        return this.c;
    }
}
