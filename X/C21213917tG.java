package X;

import Y.AComparatorS819S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS752S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21213917tG implements C07VH, InterfaceC1610706Cg, InterfaceC21213117t8 {
    public final boolean a = ((Boolean) C21201217rD.LJII.getValue(null, C21201217rD.LIZ[6])).booleanValue();
    public final boolean b = C21201217rD.LJI();
    public final boolean c;
    public final Map<Long, Long> d;
    public final ConcurrentHashMap<String, Long> e;
    public final MutableLiveData<List<Pair<IAssetsModel, Boolean>>> f;
    public final Map<Long, Integer> g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21213917tG() {
        C20470614wf.LIZ();
        this.c = C0Q6U.LIZ();
        this.d = new LinkedHashMap();
        this.e = new ConcurrentHashMap<>();
        this.f = new MutableLiveData<>();
        this.g = new LinkedHashMap();
    }

    @Override // X.InterfaceC21213117t8
    public final void LJIIIZ(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            Set<String> setKeySet = this.e.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (String str : setKeySet) {
                if (jSONObject.length() < 500) {
                    Long l = this.e.get(str);
                    if (l != null) {
                        jSONObject.put(str, l.longValue());
                    }
                } else {
                    return;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.ass7.pol3.ass33", "copdowca", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC21213117t8
    public final void LIZ(List list, boolean z) {
        if (list == null) {
            return;
        }
        LJIILIIL(3, list, z);
    }

    public final void LJIIJ(IAssetsModel iAssetsModel, boolean z) {
        List<Pair<IAssetsModel, Boolean>> value;
        if (z) {
            this.e.put(String.valueOf(iAssetsModel.getId()), Long.valueOf(iAssetsModel.getModifyVersion()));
        }
        if (this.c && (value = this.f.getValue()) != null) {
            value.add(new Pair<>(iAssetsModel, Boolean.valueOf(z)));
        }
    }

    public final void LJIILIIL(final int i, List list, boolean z) {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final InterfaceC1641570si8 interfaceC1641570si8 = (InterfaceC1641570si8) C1486800ogV.LIZ(InterfaceC1641570si8.class);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final IAssetsModel iAssetsModel = (IAssetsModel) it.next();
            Long l = (Long) ((LinkedHashMap) this.d).get(Long.valueOf(iAssetsModel.getId()));
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis - jLongValue > 150000.0d && (iAssetsModel.getResourceType() != 5 || z)) {
                if ((iAssetsModel.getDownloadType() != 2 && iAssetsModel.getDownloadType() != 3) || ((z && !this.a) || i == 1007 || i == 4)) {
                    if (this.b) {
                        boolean zU60 = interfaceC1641570si8.u60(iAssetsModel, null, i, AssetDownloadPriority.NORMAL);
                        this.d.put(Long.valueOf(iAssetsModel.getId()), Long.valueOf(jCurrentTimeMillis));
                        LJIIJ(iAssetsModel, zU60);
                    } else {
                        Completable completableComplete = Completable.complete();
                        Intrinsics.checkNotNullExpressionValue(completableComplete, "complete()");
                        Scheduler schedulerSingle = Schedulers.single();
                        Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
                        Intrinsics.checkNotNullExpressionValue(completableComplete.observeOn(schedulerSingle).subscribe(new Action() { // from class: X.17tM
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                                InterfaceC1641570si8 interfaceC1641570si82 = interfaceC1641570si8;
                                IAssetsModel iAssetsModel2 = iAssetsModel;
                                this.LJIIJ(iAssetsModel2, interfaceC1641570si82.u60(iAssetsModel2, null, i, AssetDownloadPriority.NORMAL));
                            }
                        }, new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(224), 810)), "subscribe(...)");
                        this.d.put(Long.valueOf(iAssetsModel.getId()), Long.valueOf(jCurrentTimeMillis));
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC21213117t8
    public final void LIZLLL(int i, List list, boolean z) {
        List<Long> listLA0;
        List<List<IGift>> listVo;
        if (list == null) {
            return;
        }
        int i2 = 0;
        C07VH c07vh = null;
        if (i != 3 && i != 5 && i != 1006) {
            ((LinkedHashMap) this.g).clear();
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                c07vh = (C07VH) ScopeManager.LJFF(giftScopeLIZIZ, InterfaceC1643850slo.class);
            }
            InterfaceC1643850slo interfaceC1643850slo = (InterfaceC1643850slo) c07vh;
            if (interfaceC1643850slo != null && (listVo = interfaceC1643850slo.vo()) != null) {
                if (C21201217rD.LJIIIZ().getAllAssets()) {
                    Iterator<T> it = listVo.iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        for (IGift iGift : (List) it.next()) {
                            if (iGift.getPrimaryEffectId() > 0) {
                                this.g.put(Long.valueOf(iGift.getPrimaryEffectId()), Integer.valueOf(i3));
                                i3++;
                            }
                            List<Long> assetIds = iGift.getAssetIds();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : assetIds) {
                                long jLongValue = ((Number) obj).longValue();
                                if (jLongValue != iGift.getPrimaryEffectId() && jLongValue > 0) {
                                    arrayList.add(obj);
                                }
                            }
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                this.g.put(Long.valueOf(((Number) it2.next()).longValue()), Integer.valueOf(i3));
                                i3++;
                            }
                        }
                    }
                } else {
                    Iterator<T> it3 = listVo.iterator();
                    while (it3.hasNext()) {
                        for (IGift iGift2 : (List) it3.next()) {
                            if (iGift2.getPrimaryEffectId() > 0) {
                                this.g.put(Long.valueOf(iGift2.getPrimaryEffectId()), Integer.valueOf(i2));
                                i2++;
                            }
                        }
                    }
                }
            }
            if (!this.g.isEmpty()) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS819S0100000_43(new AObjectS752S0100000_43(this, 66), 3));
            }
            LJIILIIL(i, list, z);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(list);
        ArrayList arrayList3 = new ArrayList();
        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ2 != null) {
            ScopeManager.LIZ.getClass();
            c07vh = (C07VH) ScopeManager.LJFF(giftScopeLIZIZ2, InterfaceC1650810sx2.class);
        }
        InterfaceC1650810sx2 interfaceC1650810sx2 = (InterfaceC1650810sx2) c07vh;
        if (interfaceC1650810sx2 != null && (listLA0 = interfaceC1650810sx2.lA0()) != null) {
            arrayList3.addAll(listLA0);
        }
        ArrayList arrayList4 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            Object next = it4.next();
            linkedHashMap.put(Long.valueOf(((IAssetsModel) next).getId()), next);
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            long jLongValue2 = ((Number) it5.next()).longValue();
            Object obj2 = mutableMap.get(Long.valueOf(jLongValue2));
            if (obj2 != null) {
                arrayList4.add(obj2);
            }
            mutableMap.remove(Long.valueOf(jLongValue2));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : mutableMap.entrySet()) {
            if (((IAssetsModel) entry.getValue()).getDownloadType() == 1) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        arrayList4.addAll(linkedHashMap2.values());
        LJIILIIL(i, arrayList4, z);
    }
}
