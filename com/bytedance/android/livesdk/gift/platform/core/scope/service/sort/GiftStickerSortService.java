package com.bytedance.android.livesdk.gift.platform.core.scope.service.sort;

import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1611370rvQ;
import X.C1641370sho;
import X.C1643550slK;
import X.C1643630slS;
import X.C1643770slg;
import X.C1646440spz;
import X.C20924216nd;
import X.C20936016pX;
import X.C21248617yr;
import X.C658270Pl8;
import X.C946800adX;
import X.InterfaceC1643320skx;
import X.InterfaceC1643650slU;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import Y.AConsumerS119S0100000_32;
import android.text.TextUtils;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.IGiftSortStrategy;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class GiftStickerSortService implements C07VH {
    public final C1643550slK a;
    public final InterfaceC1643320skx b;
    public final CompositeDisposable c;
    public final C1643630slS d;
    public final List<Long> e;
    public String f;
    public final Lazy g;

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        this.c.add(((InterfaceC1643650slU) this.g.getValue()).pt().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 427), 236), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(139), 236)));
    }

    public final void LIZIZ(String str) {
        boolean z;
        Object obj;
        Object obj2;
        Map<String, String> mapLIZJ;
        if (!this.d.LIZ()) {
            this.f = str;
            return;
        }
        if (str.length() == 0) {
            LIZ(str, new LinkedHashMap<>());
            return;
        }
        Map<String, Long> mapJ0 = this.b.j0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Map.Entry<String, Long> entry : mapJ0.entrySet()) {
            String key = entry.getKey();
            long jLongValue = entry.getValue().longValue();
            if (key.length() > 0 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) key, false, 2, (Object) null)) {
                linkedHashSet.add(Long.valueOf(jLongValue));
                linkedHashSet2.add(key);
            }
        }
        if (linkedHashSet.isEmpty() && (mapLIZJ = this.d.LIZJ()) != null) {
            z = false;
            for (Map.Entry<String, String> entry2 : mapLIZJ.entrySet()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) entry2.getKey(), false, 2, (Object) null)) {
                    Long l = mapJ0.get(entry2.getValue());
                    if (l != null) {
                        linkedHashSet.add(Long.valueOf(l.longValue()));
                        linkedHashSet2.add(entry2.getValue());
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sticker_content", str);
        if (!linkedHashSet.isEmpty()) {
            IGiftSortStrategy iGiftSortStrategy = (IGiftSortStrategy) ((FlexModel) C21248617yr.LIZLLL(IGiftSortStrategy.class));
            String strLJ = this.d.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            iGiftSortStrategy.setScene(strLJ);
            iGiftSortStrategy.setGiftIds(CollectionsKt___CollectionsKt.toList(linkedHashSet));
            long j = 1000;
            iGiftSortStrategy.setStartTime(C946800adX.LIZIZ() / j);
            iGiftSortStrategy.setEndTime((C946800adX.LIZIZ() / j) + this.d.LIZLLL());
            iGiftSortStrategy.setExtra("");
            iGiftSortStrategy.setEventTrack(linkedHashMap);
            this.a.LJFF(CollectionsKt__CollectionsKt.arrayListOf(iGiftSortStrategy));
        } else if (!((ArrayList) this.e).isEmpty()) {
            LIZ(str, linkedHashMap);
        }
        ((ArrayList) this.e).clear();
        ((ArrayList) this.e).addAll(linkedHashSet);
        if (!Intrinsics.areEqual(this.f, str)) {
            boolean z2 = !linkedHashSet.isEmpty();
            int size = mapJ0.size();
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("match_gift_id", TextUtils.join("_", linkedHashSet));
            String str2 = ProfileManager.VERSION;
            if (!z2) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("is_match", obj);
            pairArr[2] = TuplesKt.to("match_gift_name", TextUtils.join("_", linkedHashSet2));
            pairArr[3] = TuplesKt.to("sticker_content", str);
            if (!C1641370sho.LJ()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[4] = TuplesKt.to("is_anchor", obj2);
            if (!z) {
                str2 = "0";
            }
            pairArr[5] = TuplesKt.to("is_fuzzy_match", str2);
            pairArr[6] = TuplesKt.to("gift_size", String.valueOf(size));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            MapsKt__MapsKt.putAll(linkedHashMap2, pairArr);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap2);
            C20936016pX c20936016pX = new C20936016pX();
            C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
            new C20924216nd(c1611370rvQYP0);
            ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("live_sticker_match_gift", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        this.f = str;
    }

    public final void LIZ(String str, Map<String, String> map) {
        this.f = str;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.e);
        IGiftSortStrategy iGiftSortStrategy = (IGiftSortStrategy) ((FlexModel) C21248617yr.LIZLLL(IGiftSortStrategy.class));
        String strLJ = this.d.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        iGiftSortStrategy.setScene(strLJ);
        iGiftSortStrategy.setGiftIds(arrayList);
        long j = 1000;
        iGiftSortStrategy.setStartTime(C946800adX.LIZIZ() / j);
        iGiftSortStrategy.setEndTime((C946800adX.LIZIZ() / j) + this.d.LIZIZ());
        iGiftSortStrategy.setExtra("");
        iGiftSortStrategy.setEventTrack(map);
        ((ArrayList) this.e).clear();
        this.a.LJFF(CollectionsKt__CollectionsKt.arrayListOf(iGiftSortStrategy));
    }

    public GiftStickerSortService(C1643550slK giftListSortService, InterfaceC1643320skx giftListRepository, C1643770slg giftListService) {
        Intrinsics.checkNotNullParameter(giftListSortService, "giftListSortService");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        this.a = giftListSortService;
        this.b = giftListRepository;
        this.c = new CompositeDisposable();
        this.d = (C1643630slS) C1646440spz.LJJZ.getValue(null, C1646440spz.LIZ[71]);
        this.e = new ArrayList();
        this.f = "";
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(171));
    }
}
