package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.C2FullLinkFmpComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedSaasUpdateInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedUpdateInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedUpdateItemStruct;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2PartlyRefreshResponse;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977870bRe extends AbstractC982660bZN implements InterfaceC977860bRd {
    @Override // X.InterfaceC977860bRd
    public final boolean LJJIJIIJIL() {
        return true;
    }

    @Override // X.InterfaceC977860bRd
    public final void LJJJIL() {
    }

    @Override // X.InterfaceC977860bRd
    public final List<NearbyC2CardData> LJIIL() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC977860bRd
    public final void LJJIII() {
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.e);
        if (nearbyC2FmpManagerLIZIZ != null) {
            C972830bJW<C2FullLinkFmpComponent> c972830bJW2 = C2FullLinkFmpComponent.LJLJL;
            C2FullLinkFmpComponent c2FullLinkFmpComponentLIZIZ = C976990bQE.LIZIZ(nearbyC2FmpManagerLIZIZ.LIZ);
            if (c2FullLinkFmpComponentLIZIZ != null) {
                c2FullLinkFmpComponentLIZIZ.LJLJJI = true;
            }
        }
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ = C976300bP7.LIZ(this.a.LIZIZ.getFragment());
        if (nearbyC2PartlyRefreshViewModelLIZ != null) {
            nearbyC2PartlyRefreshViewModelLIZ.c.put(Integer.valueOf(this.a.LJFF), this);
        }
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void onDestroy() {
        NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ = C976300bP7.LIZ(this.a.LIZIZ.getFragment());
        if (nearbyC2PartlyRefreshViewModelLIZ != null) {
            nearbyC2PartlyRefreshViewModelLIZ.c.remove(Integer.valueOf(this.a.LJFF));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C977870bRe(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC977860bRd
    public final String LJIILJJIL(List<String> list) {
        List<C992170boi> bodyViewModelList;
        String feedCardUpdateReq;
        String feedCardUpdateReq2;
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc == null || (bodyViewModelList = interfaceC982810bZc.getBodyViewModelList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : bodyViewModelList) {
            GuessLikeBizData guessLikeBizDataLJJI = ((C992170boi) obj).LJJI();
            if (guessLikeBizDataLJJI != null) {
                feedCardUpdateReq2 = guessLikeBizDataLJJI.getFeedCardUpdateReq();
            } else {
                feedCardUpdateReq2 = null;
            }
            if (true ^ TextUtils.isEmpty(feedCardUpdateReq2)) {
                arrayList.add(obj);
            }
        }
        boolean z = false;
        if (C1748690vUu.LIZIZ(list)) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C992170boi c992170boi = (C992170boi) next;
                if (list != null && CollectionsKt___CollectionsKt.contains(list, c992170boi.LJJIFFI())) {
                    arrayList2.add(next);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder("[");
        int size = arrayList.size();
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GuessLikeBizData guessLikeBizDataLJJI2 = ((C992170boi) next2).LJJI();
            if (guessLikeBizDataLJJI2 != null) {
                feedCardUpdateReq = guessLikeBizDataLJJI2.getFeedCardUpdateReq();
            } else {
                feedCardUpdateReq = null;
            }
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(feedCardUpdateReq)) {
                sb.append(C021S.LJIIIIZZ(feedCardUpdateReq));
                if (i != size - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                z = true;
            }
            i = i2;
        }
        if (!z) {
            return null;
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // X.InterfaceC977860bRd
    public final void LJIJ(NearbyC2PartlyRefreshResponse response) throws JSONException {
        List<FeedUpdateInfo> listLJJLIIIJLLLLLLLZ;
        FeedUpdateItemStruct feedItemUpdateStruct;
        String cardData;
        String strOptString;
        Intrinsics.checkNotNullParameter(response, "response");
        if (C1748690vUu.LIZIZ(response.LJJLIIIJLJLI())) {
            List<FeedSaasUpdateInfo> listLJJLIIIJLJLI = response.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                HashMap<String, String> map = new HashMap<>();
                for (FeedSaasUpdateInfo feedSaasUpdateInfo : listLJJLIIIJLJLI) {
                    LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                    if (loaderUtil.isNotNullOrEmpty(feedSaasUpdateInfo.getCardId()) && loaderUtil.isNotNullOrEmpty(feedSaasUpdateInfo.getFeedSaasItemUpdateStruct())) {
                        String cardId = feedSaasUpdateInfo.getCardId();
                        if (cardId == null) {
                            cardId = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        String feedSaasItemUpdateStruct = feedSaasUpdateInfo.getFeedSaasItemUpdateStruct();
                        if (feedSaasItemUpdateStruct == null) {
                            feedSaasItemUpdateStruct = "";
                        }
                        map.put(cardId, feedSaasItemUpdateStruct);
                    }
                }
                InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
                if (interfaceC982810bZc != null) {
                    interfaceC982810bZc.LJII(map);
                    return;
                }
                return;
            }
            return;
        }
        if (C1748690vUu.LIZIZ(response.LJJLIIIJLLLLLLLZ()) && (listLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ()) != null) {
            HashMap<String, JSONObject> map2 = new HashMap<>();
            for (FeedUpdateInfo feedUpdateInfo : listLJJLIIIJLLLLLLLZ) {
                String cardId2 = feedUpdateInfo.getCardId();
                if (cardId2 != null && (feedItemUpdateStruct = feedUpdateInfo.getFeedItemUpdateStruct()) != null) {
                    try {
                        NearbyC2DynamicCard dynamicInfo = feedItemUpdateStruct.getDynamicInfo();
                        if (dynamicInfo == null || (cardData = dynamicInfo.getCardData()) == null) {
                            cardData = "";
                        }
                        JSONObject jSONObject = new JSONObject(cardData);
                        if (!jSONObject.isNull("data")) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                            JSONObject jSONObjectOptJSONObject2 = null;
                            if (jSONObjectOptJSONObject != null) {
                                strOptString = jSONObjectOptJSONObject.optString("price_info");
                            } else {
                                strOptString = null;
                            }
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("price_info_vo");
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("price_info", strOptString);
                            jSONObject2.put("price_info_vo", jSONObjectOptJSONObject2);
                            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strOptString) || (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() != 0)) {
                                map2.put(cardId2, jSONObject2);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.mul.com3.gue.gue16", "handleFeedUpdateInfoData", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", e.toString());
                    }
                }
            }
            InterfaceC982810bZc interfaceC982810bZc2 = this.a.LJIIL;
            if (interfaceC982810bZc2 != null) {
                interfaceC982810bZc2.LJIIL(map2);
            }
            C977720bRP c977720bRP = new C977720bRP();
            c977720bRP.LIZIZ("result", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
            ArrayList arrayList = new ArrayList(map2.size());
            Iterator<Map.Entry<String, JSONObject>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getKey());
            }
            c977720bRP.LIZIZ("feed_update_list", arrayList.toString(), NearbyMonitorParameterType.METRIC);
            c977720bRP.report();
        }
    }
}
