package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C1651860syj;
import X.C21201217rD;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftPanelAssetDownloadDataStore implements C07VH {
    public final GiftExtraRepo a;
    public final AssetsService b;
    public final List<Long> c;
    public final Map<Integer, Integer> d;
    public final int e;
    public final int f;
    public long g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final List<Long> LIZ(long j) {
        List<IGiftBuffInfo> giftBuffInfos;
        GiftExtraInfo giftExtraInfoLJIIJ = this.a.LJIIJ(j);
        if (giftExtraInfoLJIIJ != null) {
            giftBuffInfos = giftExtraInfoLJIIJ.getGiftBuffInfos();
        } else {
            giftBuffInfos = null;
        }
        ArrayList arrayList = new ArrayList();
        if (giftBuffInfos != null) {
            Iterator<T> it = giftBuffInfos.iterator();
            while (it.hasNext()) {
                IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(((IGiftBuffInfo) it.next()).getBuffGiftId(), null);
                if (iGiftLJIIIIZZ != null) {
                    arrayList.add(Long.valueOf(iGiftLJIIIIZZ.getPrimaryEffectId()));
                    arrayList.addAll(iGiftLJIIIIZZ.getAssetIds());
                }
            }
        }
        return arrayList;
    }

    public GiftPanelAssetDownloadDataStore(GiftExtraRepo giftExtraRepo, AssetsService assetService) {
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        this.a = giftExtraRepo;
        this.b = assetService;
        this.c = new ArrayList();
        this.d = C21201217rD.LIZLLL().getDownloadSpecialRowConfig();
        this.e = C21201217rD.LIZLLL().getDownloadSpecialRowDefaultSize();
        this.f = C21201217rD.LIZLLL().getDownloadInterval();
    }

    public final void LIZIZ(LinkedHashMap<Integer, List<C1651860syj>> giftMap, List<Long> notSupportShowNowList) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(giftMap, "giftMap");
        Intrinsics.checkNotNullParameter(notSupportShowNowList, "notSupportShowNowList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.g < this.f) {
            return;
        }
        this.g = jCurrentTimeMillis;
        if (C21201217rD.LIZLLL().getDownloadSpecialRowGiftEnable()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(notSupportShowNowList);
            for (Map.Entry<Integer, List<C1651860syj>> entry : giftMap.entrySet()) {
                int iIntValue2 = entry.getKey().intValue();
                List<C1651860syj> value = entry.getValue();
                Map<Integer, Integer> map = this.d;
                if (map != null && (num = map.get(Integer.valueOf(iIntValue2))) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = this.e;
                }
                int i = 0;
                for (C1651860syj c1651860syj : value) {
                    i++;
                    if (i < iIntValue) {
                        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(c1651860syj.LIZ.getPrimaryEffectId())), (Iterable) c1651860syj.LIZ.getAssetIds()), (Iterable) LIZ(c1651860syj.LIZIZ));
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : listPlus) {
                            if (((Number) obj).longValue() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        arrayList.addAll(arrayList2);
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((Number) next).longValue() > 0) {
                    arrayList3.add(next);
                }
            }
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS568S0200000_43(this, (GiftPanelAssetDownloadDataStore) CollectionsKt___CollectionsKt.distinct(arrayList3), (List<Long>) 22));
        }
        if (C21201217rD.LIZLLL().getDownloadShowGiftEnable()) {
            Collection<List<C1651860syj>> collectionValues = giftMap.values();
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                List<C1651860syj> list = (List) it2.next();
                ArrayList arrayList5 = new ArrayList();
                for (C1651860syj c1651860syj2 : list) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList5, CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(c1651860syj2.LIZ.getPrimaryEffectId())), (Iterable) c1651860syj2.LIZ.getAssetIds()), (Iterable) LIZ(c1651860syj2.LIZIZ)));
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList4, arrayList5);
            }
            List listPlus2 = CollectionsKt___CollectionsKt.plus((Collection) notSupportShowNowList, (Iterable) arrayList4);
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : listPlus2) {
                if (((Number) obj2).longValue() > 0) {
                    arrayList6.add(obj2);
                }
            }
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS568S0200000_43(this, (GiftPanelAssetDownloadDataStore) CollectionsKt___CollectionsKt.distinct(arrayList6), (List<Long>) 23));
        }
    }
}
