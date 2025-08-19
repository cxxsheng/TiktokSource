package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponC2FeedsCommonSettings;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2RefreshFeedToppingExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide.RecommendCardDynamicInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983830bbG extends AbstractC982700bZR implements InterfaceC983730bb6 {
    public int j;

    @Override // X.InterfaceC983730bb6
    public final boolean Ti() {
        return false;
    }

    @Override // X.InterfaceC983730bb6
    public final int Ui() {
        return 0;
    }

    @Override // X.InterfaceC983730bb6
    public final void Vi() {
        this.j++;
    }

    @Override // X.InterfaceC983730bb6
    public final RecyclerView Wi() {
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null) {
            return c2Feed.getRecyclerView();
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final String G7() {
        InterfaceC985880beZ interfaceC985880beZ;
        C985910bec c985910bec = this.a.LJIJ;
        if (c985910bec != null && (interfaceC985880beZ = c985910bec.LIZIZ) != null) {
            return interfaceC985880beZ.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final Integer LJII() {
        RecyclerView recyclerView;
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            return Integer.valueOf(recyclerView.getScrollState());
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final int getScrollOffset() {
        RecyclerView recyclerView;
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            return recyclerView.computeVerticalScrollOffset();
        }
        return -1;
    }

    @Override // X.InterfaceC983730bb6
    public final C978060bRx ta() {
        NearbyC2FeedData<NearbyC2CardData> value = this.a.LIZIZ.LJIIJJI.getValue();
        if (value != null) {
            return value.getFeedControlInfo();
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final Pair<Integer, Integer> Ri() {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int spanCount = staggeredGridLayoutManager.getSpanCount();
                int[] iArr = new int[spanCount];
                int spanCount2 = staggeredGridLayoutManager.getSpanCount();
                int[] iArr2 = new int[spanCount2];
                staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
                staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
                iFindFirstVisibleItemPosition = iArr[0];
                iFindLastVisibleItemPosition = iArr2[0];
                for (int i = 1; i < spanCount; i++) {
                    int i2 = iArr[i];
                    if (iFindFirstVisibleItemPosition > i2) {
                        iFindFirstVisibleItemPosition = i2;
                    }
                }
                for (int i3 = 1; i3 < spanCount2; i3++) {
                    int i4 = iArr2[i3];
                    if (iFindLastVisibleItemPosition < i4) {
                        iFindLastVisibleItemPosition = i4;
                    }
                }
            }
            return TuplesKt.to(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition));
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final boolean Si() {
        int iLIZJ;
        NearbyHalfDialogManager nearbyHalfDialogManager;
        if (!((Boolean) NearbyC2RefreshFeedToppingExperiment.LIZ.getValue()).booleanValue()) {
            return false;
        }
        C08DK c08dk = (C08DK) GrouponC2FeedsCommonSettings.LIZ.getValue();
        if (c08dk != null) {
            iLIZJ = c08dk.LIZJ();
        } else {
            iLIZJ = 1;
        }
        if (iLIZJ > this.j) {
            return false;
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.f.LIZ();
        NearbyC2DialogHelper nearbyC2DialogHelperLJIIIZ = null;
        if (interfaceC981650bXkLIZ != null) {
            nearbyC2DialogHelperLJIIIZ = interfaceC981650bXkLIZ.LJIIIZ();
        }
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.f.getPageType());
        if ((nearbyBottomDialogStructLJIIIZ != null && nearbyBottomDialogStructLJIIIZ.getHalfScreen() != null) || (nearbyC2DialogHelperLJIIIZ != null && (nearbyHalfDialogManager = nearbyC2DialogHelperLJIIIZ.LIZIZ) != null && nearbyHalfDialogManager.LJFF())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C983830bbG(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC983730bb6
    public final boolean Jd(String poiId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        if (LJJLIIIJILLIZJL(3, poiId) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC983730bb6
    public final boolean eb(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        if (LJJLIIIJILLIZJL(4, productId) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC983730bb6
    public final boolean bj(final String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        BulletContainerView bulletContainerViewLJJLIIIJILLIZJL = LJJLIIIJILLIZJL(4, productId);
        if ((bulletContainerViewLJJLIIIJILLIZJL instanceof BulletContainerView) && bulletContainerViewLJJLIIIJILLIZJL != null) {
            bulletContainerViewLJJLIIIJILLIZJL.onEvent(new IEvent(productId) { // from class: X.0bbH
                public final JSONObject LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "grouponPrefetchFeedCardData";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("product_id", productId);
                    this.LIZ = jSONObject;
                }
            });
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC983730bb6
    public final View F5(String aid) {
        int iIntValue;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Integer numLJJLIIIJJI = LJJLIIIJJI(aid);
        if (numLJJLIIIJJI != null) {
            iIntValue = numLJJLIIIJJI.intValue();
        } else {
            iIntValue = -1;
        }
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            return layoutManager.findViewByPosition(iIntValue);
        }
        return null;
    }

    public final Integer LJJLIIIJJI(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Iterator<T> it = this.c.iterator();
        int i = 0;
        while (true) {
            String aid2 = null;
            if (!it.hasNext()) {
                return null;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = ((NearbyC2CardData) next).getAweme();
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                return Integer.valueOf(i);
            }
            i = i2;
        }
    }

    @Override // X.InterfaceC983730bb6
    public final boolean i5(String aid) {
        int iIntValue;
        RecyclerView.LayoutManager layoutManager;
        InterfaceC981650bXk interfaceC981650bXkLIZ;
        InterfaceC981130bWu interfaceC981130bWuLJ;
        ViewGroup viewGroupLIZLLL;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Integer numLJJLIIIJJI = LJJLIIIJJI(aid);
        if (numLJJLIIIJJI != null) {
            iIntValue = numLJJLIIIJJI.intValue();
        } else {
            iIntValue = -1;
        }
        C2Feed c2Feed = this.a.LJIILJJIL;
        Pair pair = null;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            pair = TuplesKt.to(Integer.valueOf(linearLayoutManager.findFirstCompletelyVisibleItemPosition()), Integer.valueOf(linearLayoutManager.findLastCompletelyVisibleItemPosition()));
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArrFindFirstCompletelyVisibleItemPositions = staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstCompletelyVisibleItemPositions, "findFirstCompletelyVisibleItemPositions(...)");
            int iLIZIZ = C547560LSt.LIZIZ(-1, ArraysKt___ArraysKt.minOrNull(iArrFindFirstCompletelyVisibleItemPositions));
            int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastCompletelyVisibleItemPositions, "findLastCompletelyVisibleItemPositions(...)");
            pair = TuplesKt.to(Integer.valueOf(iLIZIZ), Integer.valueOf(C547560LSt.LIZIZ(-1, ArraysKt___ArraysKt.maxOrNull(iArrFindLastCompletelyVisibleItemPositions))));
        }
        if (pair == null || iIntValue < 0) {
            return false;
        }
        int iIntValue2 = ((Number) pair.getFirst()).intValue();
        if (iIntValue > ((Number) pair.getSecond()).intValue() || iIntValue2 > iIntValue || (interfaceC981650bXkLIZ = this.f.LIZ()) == null || (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) == null || (viewGroupLIZLLL = interfaceC981130bWuLJ.LIZLLL()) == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroupLIZLLL, iArr);
        View viewF5 = F5(aid);
        if (viewF5 == null) {
            return false;
        }
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewF5, iArr2);
        if (iArr2[1] + viewF5.getHeight() >= iArr[1] + viewGroupLIZLLL.getHeight()) {
            return false;
        }
        return true;
    }

    public final BulletContainerView LJJLIIIJILLIZJL(int i, String str) {
        ArrayList<AbstractC988070bi6> arrayList;
        C991940boL c991940boL;
        NearbyC2CardData nearbyC2CardData;
        String poiId;
        String poiId2;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        String poiId3;
        RecommendCardDynamicInfo recommendAfterClickDynamicCard;
        NearbyC2DynamicCard c2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        String productId;
        String productId2;
        NearbyC2DynamicCard nearbyC2DynamicCard3;
        String productId3;
        RecommendCardDynamicInfo recommendAfterClickDynamicCard2;
        NearbyC2DynamicCard c2DynamicCard2;
        NearbyC2DynamicCard nearbyC2DynamicCard4;
        C985910bec c985910bec = this.a.LJIJ;
        if (c985910bec != null && (arrayList = c985910bec.LJII) != null) {
            Iterator<AbstractC988070bi6> it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC988070bi6 next = it.next();
                if ((next instanceof C991940boL) && (c991940boL = (C991940boL) next) != null) {
                    C2Model mCurrentData = c991940boL.getMCurrentData();
                    if (mCurrentData instanceof NearbyC2CardData) {
                        nearbyC2CardData = (NearbyC2CardData) mCurrentData;
                    } else {
                        nearbyC2CardData = null;
                    }
                    if (i == 3) {
                        if (nearbyC2CardData != null && (nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                            poiId = nearbyC2DynamicCard2.getPoiId();
                        } else {
                            poiId = null;
                        }
                        if (!TextUtils.equals(poiId, str)) {
                            if (nearbyC2CardData != null && (recommendAfterClickDynamicCard = nearbyC2CardData.getRecommendAfterClickDynamicCard()) != null && (c2DynamicCard = recommendAfterClickDynamicCard.getC2DynamicCard()) != null) {
                                poiId3 = c2DynamicCard.getPoiId();
                            } else {
                                poiId3 = null;
                            }
                            if (TextUtils.equals(poiId3, str)) {
                            }
                        }
                        Log log = Log.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("findVisibleFeedCard: truepoi_id ");
                        if (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                            poiId2 = nearbyC2DynamicCard.getPoiId();
                        } else {
                            poiId2 = null;
                        }
                        sb.append(poiId2);
                        log.d("GrouponAiPreloadMsg", StringBuilderCache.release(sb));
                        NearbyC2LynxPresenter nearbyC2LynxPresenter = c991940boL.s;
                        if (nearbyC2LynxPresenter == null) {
                            return null;
                        }
                        NearbyC2BulletCard nearbyC2BulletCard = nearbyC2LynxPresenter.r;
                        if (nearbyC2BulletCard != null) {
                            nearbyC2BulletCard.getClass();
                        }
                        NearbyC2BulletCard nearbyC2BulletCard2 = nearbyC2LynxPresenter.r;
                        if (nearbyC2BulletCard2 == null) {
                            return null;
                        }
                        return nearbyC2BulletCard2.h;
                    }
                    if (i != 4) {
                        continue;
                    } else {
                        if (nearbyC2CardData != null && (nearbyC2DynamicCard4 = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                            productId = nearbyC2DynamicCard4.getProductId();
                        } else {
                            productId = null;
                        }
                        if (!TextUtils.equals(productId, str)) {
                            if (nearbyC2CardData != null && (recommendAfterClickDynamicCard2 = nearbyC2CardData.getRecommendAfterClickDynamicCard()) != null && (c2DynamicCard2 = recommendAfterClickDynamicCard2.getC2DynamicCard()) != null) {
                                productId3 = c2DynamicCard2.getProductId();
                            } else {
                                productId3 = null;
                            }
                            if (TextUtils.equals(productId3, str)) {
                            }
                        }
                        Log log2 = Log.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("findVisibleFeedCard: trueproduct_id ");
                        if (nearbyC2CardData != null && (nearbyC2DynamicCard3 = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                            productId2 = nearbyC2DynamicCard3.getProductId();
                        } else {
                            productId2 = null;
                        }
                        sb2.append(productId2);
                        log2.d("GrouponAiPreloadMsg", StringBuilderCache.release(sb2));
                        NearbyC2LynxPresenter nearbyC2LynxPresenter2 = c991940boL.s;
                        if (nearbyC2LynxPresenter2 != null) {
                            NearbyC2BulletCard nearbyC2BulletCard3 = nearbyC2LynxPresenter2.r;
                            if (nearbyC2BulletCard3 != null) {
                                nearbyC2BulletCard3.getClass();
                            }
                            NearbyC2BulletCard nearbyC2BulletCard4 = nearbyC2LynxPresenter2.r;
                            if (nearbyC2BulletCard4 != null) {
                                return nearbyC2BulletCard4.h;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
