package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C0E5W;
import X.C1643550slK;
import X.C1643700slZ;
import X.C1649250suW;
import X.C1651550syE;
import androidx.collection.RenamedLongSparseArray;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.model.IGiftSceneConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.sort.GiftStickerSortService;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftListSortDataStore extends BaseMVIDataStore<GiftCardDataStore> implements C07VH {
    public final C1643550slK e;
    public final C1649250suW f;
    public final GiftExtraRepo g;
    public Set<Long> h;
    public final RenamedLongSparseArray<Integer> i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f6480m;
    public String n;
    public String o;
    public String p;
    public long q;
    public JsonObject r;
    public List<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public C1643700slZ f6481t;
    public final Map<String, Map<Long, Boolean>> u;
    public final Lazy v;

    @Override // X.C07VH
    public final void onStop() {
    }

    public final IGiftSceneConfig LJIIIZ() {
        return this.g.LJIILLIIL(this.k);
    }

    public final boolean LJIIJJI() {
        boolean zContains;
        IGiftSceneConfig iGiftSceneConfigLJIILLIIL;
        IGiftMarketingInfo giftMarketingInfo;
        if (this.s.isEmpty()) {
            zContains = true;
        } else {
            zContains = this.s.contains(Integer.valueOf(this.f.i.getValue()));
        }
        if (!zContains || (iGiftSceneConfigLJIILLIIL = this.g.LJIILLIIL(this.k)) == null || (giftMarketingInfo = iGiftSceneConfigLJIILLIIL.getGiftMarketingInfo()) == null) {
            return false;
        }
        return C1651550syE.LJ(giftMarketingInfo);
    }

    @Override // X.C07VH
    public final void onStart() {
        Map<String, Object> immutableDelegatedMap;
        C1643550slK c1643550slK = this.e;
        this.j = c1643550slK.i;
        this.h = c1643550slK.p;
        this.s = c1643550slK.q;
        JSONObject jSONObject = c1643550slK.r;
        if (jSONObject != null && (immutableDelegatedMap = UtilsKt.toImmutableDelegatedMap(jSONObject)) != null) {
            this.r = (JsonObject) GsonProtectorUtils.fromJson(C0E5W.LIZJ, SerializeUtilKt.toJson(immutableDelegatedMap), JsonObject.class);
        }
        this.k = this.e.h;
        this.i.clear();
        this.i.putAll(this.e.e);
        C1643550slK c1643550slK2 = this.e;
        this.l = c1643550slK2.j;
        this.f6480m = c1643550slK2.k;
        this.n = c1643550slK2.l;
        this.q = c1643550slK2.f;
        this.o = c1643550slK2.f3531m;
        this.p = c1643550slK2.n;
    }

    public final boolean LJIIJ(long j) {
        return this.h.contains(Long.valueOf(j));
    }

    public final String LJIIIIZZ(long j) {
        if (LJIIJ(j) && LJIIJJI()) {
            return this.j;
        }
        return null;
    }

    public final void LJIILJJIL(long j) {
        String str = this.k;
        if (str == null) {
            return;
        }
        Map<Long, Boolean> linkedHashMap = (Map) ((LinkedHashMap) this.u).get(str);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put(Long.valueOf(j), Boolean.TRUE);
        String str2 = this.k;
        if (str2 != null) {
            this.u.put(str2, linkedHashMap);
        }
    }

    public final boolean LJIILIIL(int i, long j) {
        int iIntValue;
        boolean zBooleanValue = false;
        if (this.k == null || j <= 0 || !CollectionsKt___CollectionsKt.contains((List) this.v.getValue(), this.k)) {
            return false;
        }
        Integer num = this.i.get(j);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue != i || iIntValue == -1) {
            return false;
        }
        Map map = (Map) ((LinkedHashMap) this.u).get(this.k);
        if (map == null) {
            return true;
        }
        Boolean bool = (Boolean) map.get(Long.valueOf(j));
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        return !zBooleanValue;
    }

    public GiftListSortDataStore(C1643550slK listSortService, C1649250suW receiverService, GiftExtraRepo giftExtraRepo, GiftStickerSortService giftStickerSortService) {
        Intrinsics.checkNotNullParameter(listSortService, "listSortService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(giftStickerSortService, "giftStickerSortService");
        this.e = listSortService;
        this.f = receiverService;
        this.g = giftExtraRepo;
        this.h = SetsKt__SetsKt.emptySet();
        this.i = new RenamedLongSparseArray<>(10);
        this.p = "";
        this.s = CollectionsKt__CollectionsKt.emptyList();
        this.u = new LinkedHashMap();
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(NitaOptAB.OPEN_ALL));
        new LinkedHashMap();
    }
}
