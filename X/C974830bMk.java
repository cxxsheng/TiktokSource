package X;

import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.GrouponCacheSaasData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974830bMk {
    public final Map<NearbyPageType, List<NearbyC2CardData>> LIZ = new LinkedHashMap();
    public final Map<NearbyPageType, NearbyC2FeedData<NearbyC2CardData>> LIZIZ = new LinkedHashMap();

    public static NearbyC2CardData LIZ(GuessLikeNode guessLikeNode) {
        String str;
        Object obj;
        String str2;
        List<String> listLIZIZ;
        NearbyC2CardData nearbyC2CardData = new NearbyC2CardData();
        NearbyC2DynamicCard nearbyC2DynamicCard = new NearbyC2DynamicCard();
        Map<String, String> mapLJI = guessLikeNode.LJI();
        ArrayList arrayList = null;
        if (mapLJI != null) {
            str = mapLJI.get("url");
        } else {
            str = null;
        }
        nearbyC2DynamicCard.setSchema(str);
        Map<String, Object> mapLIZIZ = guessLikeNode.LIZIZ();
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("card_rawdata");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        nearbyC2DynamicCard.setCardData(str2);
        C319570CXw c319570CXwLIZ = guessLikeNode.LIZ();
        if (c319570CXwLIZ != null && (listLIZIZ = c319570CXwLIZ.LIZIZ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            for (Object obj2 : listLIZIZ) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(obj2));
                arrayList.add(urlModel);
            }
        }
        nearbyC2DynamicCard.setPreloadCovers(arrayList);
        nearbyC2CardData.setNearbyC2DynamicCard(nearbyC2DynamicCard);
        nearbyC2CardData.setCardSubType(NearbyC2CardSubType.FeedLynxCard.getSubType());
        return nearbyC2CardData;
    }

    public final List<NearbyC2CardData> LIZIZ(NearbyPageType nearbyPageType) {
        GrouponCacheSaasData grouponCacheSaasDataLJFF;
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (!this.LIZ.containsKey(nearbyPageType)) {
            C972830bJW<NearbyC2FeedPreloadManager> c972830bJW = NearbyC2FeedPreloadManager.f8721O;
            NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(nearbyPageType);
            List<NearbyC2CardData> diamondCacheList = null;
            if (nearbyC2FeedPreloadManagerLIZ == null) {
                return null;
            }
            C972830bJW<NearbyC2SaasFeedCacheManager> c972830bJW2 = NearbyC2SaasFeedCacheManager.LJIJ;
            NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ = C974610bMO.LIZ(nearbyPageType);
            if (C974780bMf.LIZ && nearbyC2FeedPreloadManagerLIZ.LJII(false)) {
                List<C976630bPe> list = nearbyC2FeedPreloadManagerLIZ.LJ().LJIILJJIL;
                if (list != null) {
                    NearbyExtensionUtils.LIZ.getClass();
                    diamondCacheList = NearbyExtensionUtils.LJIILL(0, list);
                }
                Lazy lazy = UtilsKt.LIZ;
                this.LIZ.put(nearbyPageType, diamondCacheList);
            } else {
                Lazy lazy2 = UtilsKt.LIZ;
                if (GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType) && nearbyC2SaasFeedCacheManagerLIZ != null && nearbyC2SaasFeedCacheManagerLIZ.LJI()) {
                    Map<NearbyPageType, List<NearbyC2CardData>> map = this.LIZ;
                    NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ2 = C974610bMO.LIZ(nearbyPageType);
                    if (nearbyC2SaasFeedCacheManagerLIZ2 != null && (grouponCacheSaasDataLJFF = nearbyC2SaasFeedCacheManagerLIZ2.LJFF(false)) != null) {
                        diamondCacheList = grouponCacheSaasDataLJFF.getDiamondCacheList();
                    }
                    map.put(nearbyPageType, diamondCacheList);
                }
            }
        }
        return (List) ((LinkedHashMap) this.LIZ).get(nearbyPageType);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData<com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData> LIZJ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r19) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C974830bMk.LIZJ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData");
    }
}
