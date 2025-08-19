package X;

import Y.AActionS1S0201100_43;
import Y.AComparatorS819S0100000_43;
import Y.AObjectS752S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17tF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21213817tF implements InterfaceC21213117t8 {
    public static boolean i;
    public static boolean j;
    public final InterfaceC1641570si8 a;
    public final Map<Long, Long> b;
    public final Map<Long, Integer> c;
    public boolean d;
    public final MutableLiveData<List<Pair<IAssetsModel, Boolean>>> e;
    public final boolean f;
    public final List<String> g;
    public final ConcurrentHashMap<String, Long> h;

    @Override // X.InterfaceC21213117t8
    public final void LIZ(List list, boolean z) {
    }

    public C21213817tF(InterfaceC1641570si8 assetsManager) {
        Intrinsics.checkNotNullParameter(assetsManager, "assetsManager");
        this.a = assetsManager;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        MutableLiveData<List<Pair<IAssetsModel, Boolean>>> mutableLiveData = new MutableLiveData<>();
        this.e = mutableLiveData;
        this.g = new ArrayList();
        this.h = new ConcurrentHashMap<>();
        boolean zLIZ = C0Q6U.LIZ();
        this.f = zLIZ;
        if (zLIZ) {
            mutableLiveData.postValue(new ArrayList());
        }
        C20470614wf.LIZ();
        i = C21201217rD.LJI();
        j = ((Boolean) C21201217rD.LJII.getValue(null, C21201217rD.LIZ[6])).booleanValue();
    }

    @Override // X.InterfaceC21213117t8
    public final void LJIIIZ(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        Iterator<Map.Entry<String, Long>> it = this.h.entrySet().iterator();
        while (it.hasNext()) {
            try {
                Map.Entry<String, Long> next = it.next();
                if (jSONObject.length() < 500) {
                    if (next.getValue() != null) {
                        jSONObject.put(next.getKey(), next.getValue());
                        it.remove();
                    }
                } else {
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.ass7.pol3.ass20", "copdowca", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
    }

    public final void LIZIZ(IAssetsModel iAssetsModel, boolean z) {
        if (z) {
            this.h.put(String.valueOf(iAssetsModel.getId()), Long.valueOf(iAssetsModel.getModifyVersion()));
        }
        if (this.f) {
            List<Pair<IAssetsModel, Boolean>> value = this.e.getValue();
            Intrinsics.checkNotNull(value);
            value.add(new Pair<>(iAssetsModel, Boolean.valueOf(z)));
        }
    }

    public static void LIZJ(String str, List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            IAssetsModel iAssetsModel = (IAssetsModel) it.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iAssetsModel.getId());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append((Object) sb);
        C21223317um.LIZ("AssetsDefaultDownloadPolicy", StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC21213117t8
    public final void LIZLLL(int i2, List list, boolean z) {
        long jLongValue;
        InterfaceC21212917t6 interfaceC21212917t6;
        long jLongValue2;
        long jLongValue3;
        boolean z2;
        C07VH c07vh;
        List<List<IGift>> listVo;
        if (list == null) {
            return;
        }
        int i3 = 1;
        if (this.d) {
            ((LinkedHashMap) this.c).clear();
            if (this.f) {
                ((ArrayList) this.g).clear();
            }
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                c07vh = (C07VH) ScopeManager.LJFF(giftScopeLIZIZ, InterfaceC1643850slo.class);
            } else {
                c07vh = null;
            }
            InterfaceC1643850slo interfaceC1643850slo = (InterfaceC1643850slo) c07vh;
            if (interfaceC1643850slo != null) {
                listVo = interfaceC1643850slo.vo();
            } else {
                listVo = null;
            }
            if (C21201217rD.LJIIIZ().getAllAssets()) {
                if (this.d && listVo != null) {
                    int i4 = 0;
                    for (List<IGift> list2 : listVo) {
                        if (list2 != null) {
                            for (IGift iGift : list2) {
                                if (iGift != null) {
                                    int i5 = i4 + 1;
                                    this.c.put(Long.valueOf(iGift.getPrimaryEffectId()), Integer.valueOf(i4));
                                    if (iGift.getAssetIds() != null && iGift.getAssetIds().size() > 1) {
                                        int i6 = 0;
                                        for (Object obj : iGift.getAssetIds()) {
                                            int i7 = i6 + 1;
                                            if (i6 < 0) {
                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                            }
                                            long jLongValue4 = ((Number) obj).longValue();
                                            if (jLongValue4 != iGift.getPrimaryEffectId()) {
                                                this.c.put(Long.valueOf(jLongValue4), Integer.valueOf(i6 + i5));
                                            }
                                            i6 = i7;
                                        }
                                    }
                                    i4 = i5;
                                }
                            }
                        }
                    }
                    if (this.f) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("observeState update SortIndex ");
                        sb.append(this.c);
                        C21223317um.LIZ("AssetsDefaultDownloadPolicy", StringBuilderCache.release(sb));
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setSortIndexOnlyPrimaryEffectId : needSort ");
                    sb2.append(this.d);
                    sb2.append("panelListList ");
                    sb2.append(listVo);
                    C21223317um.LIZ("AssetsDefaultDownloadPolicy", StringBuilderCache.release(sb2));
                }
            } else if (this.d && listVo != null) {
                int i8 = 0;
                for (List<IGift> list3 : listVo) {
                    if (list3 != null) {
                        for (IGift iGift2 : list3) {
                            if (iGift2 != null) {
                                this.c.put(Long.valueOf(iGift2.getPrimaryEffectId()), Integer.valueOf(i8));
                                i8++;
                            }
                        }
                    }
                }
                if (this.f) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("observeState update SortIndex ");
                    sb3.append(this.c);
                    C21223317um.LIZ("AssetsDefaultDownloadPolicy", StringBuilderCache.release(sb3));
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setSortIndexOnlyPrimaryEffectId : needSort ");
                sb4.append(this.d);
                sb4.append("panelListList ");
                sb4.append(listVo);
                C21223317um.LIZ("AssetsDefaultDownloadPolicy", StringBuilderCache.release(sb4));
            }
            if (this.c.size() == 0) {
                C21223317um.LIZ("AssetsDefaultDownloadPolicy", "[sortIfNeed]-mSortIndexMap size is 0,no need sort");
            } else {
                if (this.f) {
                    LIZJ("before sort:", list);
                }
                try {
                    ArrayList arrayList = new ArrayList(list);
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS819S0100000_43(new AObjectS752S0100000_43(this, 65), 2));
                    ArrayList arrayList2 = (ArrayList) list;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.ass7.pol3.ass20", "sorifnee", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (this.f) {
                    LIZJ("after sort:", list);
                    C21223317um.LIZ("AssetsDefaultDownloadPolicy", "sort target:" + this.g);
                }
            }
        }
        if (this.f) {
            List<Pair<IAssetsModel, Boolean>> value = this.e.getValue();
            Intrinsics.checkNotNull(value);
            value.clear();
        }
        int i9 = 2;
        if (!C21201217rD.LJIIIZ().getCancelNotGift()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                IAssetsModel iAssetsModel = (IAssetsModel) it.next();
                Long l = (Long) ((LinkedHashMap) this.b).get(Long.valueOf(iAssetsModel.getId()));
                if (l != null) {
                    jLongValue3 = l.longValue();
                } else {
                    jLongValue3 = 0;
                }
                if (jCurrentTimeMillis - jLongValue3 > 150000.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (iAssetsModel.getResourceType() == i3 || iAssetsModel.getResourceType() == 6 || iAssetsModel.getResourceType() == 7 || iAssetsModel.getResourceType() == 2) {
                    if (z2 && (!j || (iAssetsModel.getDownloadType() != 2 && iAssetsModel.getDownloadType() != 3))) {
                        if (i) {
                            boolean zGU = this.a.gU(iAssetsModel, i2);
                            this.b.put(Long.valueOf(iAssetsModel.getId()), Long.valueOf(jCurrentTimeMillis));
                            LIZIZ(iAssetsModel, zGU);
                        } else {
                            Completable completableComplete = Completable.complete();
                            Intrinsics.checkNotNullExpressionValue(completableComplete, "complete()");
                            Scheduler schedulerSingle = Schedulers.single();
                            Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
                            Intrinsics.checkNotNullExpressionValue(completableComplete.observeOn(schedulerSingle).subscribe(new AActionS1S0201100_43(this, iAssetsModel, i2, jCurrentTimeMillis, 2)), "subscribe(...)");
                        }
                        i3 = 1;
                    }
                }
            }
        }
        int i10 = 4;
        int i11 = 1007;
        int i12 = 5;
        if (z) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                IAssetsModel iAssetsModel2 = (IAssetsModel) it2.next();
                Long l2 = (Long) ((LinkedHashMap) this.b).get(Long.valueOf(iAssetsModel2.getId()));
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                if (jCurrentTimeMillis2 - jLongValue2 > 150000.0d && iAssetsModel2.getResourceType() == i12 && (!j || ((iAssetsModel2.getDownloadType() != 2 && iAssetsModel2.getDownloadType() != 3) || i2 == 1007 || i2 == i10))) {
                    if (i) {
                        boolean zU60 = this.a.u60(iAssetsModel2, null, i2, AssetDownloadPriority.NORMAL);
                        this.b.put(Long.valueOf(iAssetsModel2.getId()), Long.valueOf(jCurrentTimeMillis2));
                        LIZIZ(iAssetsModel2, zU60);
                    } else {
                        Completable completableComplete2 = Completable.complete();
                        Intrinsics.checkNotNullExpressionValue(completableComplete2, "complete()");
                        Scheduler schedulerSingle2 = Schedulers.single();
                        Intrinsics.checkNotNullExpressionValue(schedulerSingle2, "single()");
                        Intrinsics.checkNotNullExpressionValue(completableComplete2.observeOn(schedulerSingle2).subscribe(new AActionS1S0201100_43(this, iAssetsModel2, i2, jCurrentTimeMillis2, 1)), "subscribe(...)");
                    }
                    if (iAssetsModel2.getModelRequirements() != null) {
                        List<String> modelRequirements = iAssetsModel2.getModelRequirements();
                        Intrinsics.checkNotNull(modelRequirements);
                        if (!modelRequirements.isEmpty()) {
                            IRevBroadcastService iRevBroadcastService = (IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class);
                            List<String> modelRequirements2 = iAssetsModel2.getModelRequirements();
                            Intrinsics.checkNotNull(modelRequirements2);
                            iRevBroadcastService.downloadRequirements(modelRequirements2);
                        }
                    }
                    C0AKR lokiExtraModel = iAssetsModel2.getLokiExtraModel();
                    if (lokiExtraModel != null) {
                        ((InterfaceC1480300oW1) C658270Pl8.LIZ(InterfaceC1480300oW1.class)).EL0(lokiExtraModel.getRequirements(), C0QF3.LIZ(lokiExtraModel), null);
                    }
                    i10 = 4;
                    i12 = 5;
                }
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        int size = list.size();
        int i13 = 0;
        while (i13 < size) {
            IAssetsModel iAssetsModel3 = (IAssetsModel) ((ArrayList) list).get(i13);
            Long l3 = (Long) ((LinkedHashMap) this.b).get(Long.valueOf(iAssetsModel3.getId()));
            if (l3 != null) {
                jLongValue = l3.longValue();
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis3 - jLongValue > 150000.0d) {
                if ((iAssetsModel3.getDownloadType() == i9 || iAssetsModel3.getDownloadType() == 3) && ((j || !z) && i2 != i11 && i2 != 4)) {
                    if (i2 == 3 || i2 == 1006) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("打开礼物面板跳过下载，资源id：");
                        sb5.append(iAssetsModel3.getId());
                        sb5.append("，type：");
                        sb5.append(iAssetsModel3.getDownloadType());
                        C21223317um.LIZ("AssetsDefaultDownloadPolicy", StringBuilderCache.release(sb5));
                    }
                } else if (iAssetsModel3.getResourceType() != 5) {
                    C0AKR lokiExtraModel2 = iAssetsModel3.getLokiExtraModel();
                    if (lokiExtraModel2 != null) {
                        InterfaceC1480300oW1 interfaceC1480300oW1 = (InterfaceC1480300oW1) C658270Pl8.LIZ(InterfaceC1480300oW1.class);
                        List<String> requirements = lokiExtraModel2.getRequirements();
                        Map<String, List<String>> mapLIZ = C0QF3.LIZ(lokiExtraModel2);
                        interfaceC21212917t6 = null;
                        interfaceC1480300oW1.EL0(requirements, mapLIZ, null);
                    } else {
                        interfaceC21212917t6 = null;
                    }
                    if (i) {
                        boolean zU602 = this.a.u60(iAssetsModel3, interfaceC21212917t6, i2, AssetDownloadPriority.NORMAL);
                        this.b.put(Long.valueOf(iAssetsModel3.getId()), Long.valueOf(jCurrentTimeMillis3));
                        LIZIZ(iAssetsModel3, zU602);
                    } else {
                        Completable completableComplete3 = Completable.complete();
                        Intrinsics.checkNotNullExpressionValue(completableComplete3, "complete()");
                        Scheduler schedulerSingle3 = Schedulers.single();
                        Intrinsics.checkNotNullExpressionValue(schedulerSingle3, "single()");
                        Intrinsics.checkNotNullExpressionValue(completableComplete3.observeOn(schedulerSingle3).subscribe(new AActionS1S0201100_43(this, iAssetsModel3, i2, jCurrentTimeMillis3, 0)), "subscribe(...)");
                    }
                }
            }
            i13++;
            i11 = 1007;
            i9 = 2;
        }
        if (this.f) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("DownloadSort:");
            sb6.append(this.e.getValue());
            C21223317um.LIZ("AssetsDefaultDownloadPolicy", StringBuilderCache.release(sb6));
            MutableLiveData<List<Pair<IAssetsModel, Boolean>>> mutableLiveData = this.e;
            mutableLiveData.postValue(mutableLiveData.getValue());
        }
    }
}
