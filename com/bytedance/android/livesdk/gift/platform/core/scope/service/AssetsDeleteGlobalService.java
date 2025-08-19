package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C0PPS;
import X.C1486800ogV;
import X.C1635470sYI;
import X.C1635670sYc;
import X.C1639390sec;
import X.C1641370sho;
import X.C1641790siU;
import X.C1642030sis;
import X.C1643170ski;
import X.C1646420spx;
import X.C1646960sqp;
import X.C1651220sxh;
import X.C1651230sxi;
import X.C17HY;
import X.C20470614wf;
import X.C21126817fD;
import X.C21128117fQ;
import X.C21201217rD;
import X.C658270Pl8;
import X.InterfaceC1610706Cg;
import X.InterfaceC1649470sus;
import X.InterfaceC1651240sxj;
import X.InterfaceC21097617aV;
import Y.AComparatorS791S0100000_4;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.util.Pair;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.model.AssetsListResult;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.CleanDataSource;
import com.bytedance.android.livesdk.revenue.service.feature.IRevFeatureService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes27.dex */
public final class AssetsDeleteGlobalService implements C07VH, InterfaceC1610706Cg {
    public final AssetsService a;
    public final C1646960sqp b;
    public final InterfaceC1651240sxj c;
    public final Lazy d;
    public final CompositeDisposable e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.e.clear();
    }

    public final void LIZLLL() throws NumberFormatException {
        String str;
        if (this.c.getEnableClean()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.a.w);
            if (linkedHashMap.isEmpty()) {
                String str2 = new SimpleDateFormat("HH", Locale.getDefault()).format(new Date(((InterfaceC1649470sus) C658270Pl8.LIZ(InterfaceC1649470sus.class)).Ds()));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                int i = Integer.parseInt(str2);
                if ((i < this.c.getPeakPeriodStartTime() || i > this.c.getPeakPeriodEndTime()) && this.c.getEnableDeleteFromNet()) {
                    CompositeDisposable compositeDisposable = this.e;
                    AssetsService assetsService = this.a;
                    assetsService.getClass();
                    if (C20470614wf.LIZIZ()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    Pair<String, String> pairLJIIJ = assetsService.LJIIJ();
                    C17HY c17hy = C17HY.LIZ;
                    C1643170ski c1643170ski = new C1643170ski();
                    c17hy.getClass();
                    C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
                    Integer num = 13;
                    c1635670sYc.LIZ("download_assets_from", num.toString());
                    c1635670sYc.LIZ("asset_265_supported", str);
                    c1635670sYc.LIZ("is_living", String.valueOf(C1641370sho.LJ()));
                    if (pairLJIIJ != null) {
                        C1639390sec c1639390sec = new C1639390sec(c1643170ski.LIZ);
                        Object first = pairLJIIJ.first;
                        Intrinsics.checkNotNullExpressionValue(first, "first");
                        Object second = pairLJIIJ.second;
                        Intrinsics.checkNotNullExpressionValue(second, "second");
                        c1639390sec.LIZ((String) first, (String) second);
                    }
                    Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(c17hy.LIZIZ(), "/webcast/assets/effects/", TypesJVMKt.getJavaType(Reflection.typeOf(AssetsListResult.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).map(new AFunctionS464S0100000_32(assetsService, 19));
                    Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                    compositeDisposable.add(map.observeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 418), 233)));
                    return;
                }
                return;
            }
            LIZ(linkedHashMap, CleanDataSource.LOCAL);
        }
    }

    public AssetsDeleteGlobalService(AssetsService globalAssetsService) {
        Intrinsics.checkNotNullParameter(globalAssetsService, "globalAssetsService");
        this.a = globalAssetsService;
        this.b = (C1646960sqp) C1646420spx.LJIJJ.getValue(null, C1646420spx.LIZ[19]);
        this.c = (InterfaceC1651240sxj) C21201217rD.LJIIJJI.getValue(null, C21201217rD.LIZ[10]);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(166));
        this.e = new CompositeDisposable();
    }

    public final void LIZ(Map<Long, C1651230sxi> map, CleanDataSource cleanDataSource) {
        File[] fileArrListFiles;
        String str;
        String str2;
        String str3;
        long jLIZJ;
        long jLIZJ2;
        long jLIZJ3;
        String portrait;
        File file = new File(new C1642030sis().LIZJ());
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (((Boolean) this.d.getValue()).booleanValue() && (portrait = ((IRevFeatureService) C658270Pl8.LIZ(IRevFeatureService.class)).getPortrait("live_not_clean_assets")) != null) {
            List listLIZ = GsonHelper.LIZ(Long.TYPE, portrait);
            Intrinsics.checkNotNullExpressionValue(listLIZ, "fromJsonArray(...)");
            arrayList.addAll(listLIZ);
        }
        PriorityQueue priorityQueue = new PriorityQueue(20, new AComparatorS791S0100000_4(AFLambdaS445S0000000_32.get$arr$(15), 0));
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            C1651230sxi c1651230sxi = (C1651230sxi) entry.getValue();
            if (!arrayList.contains(Long.valueOf(jLongValue))) {
                Intrinsics.checkNotNullParameter(c1651230sxi, "<this>");
                String str4 = c1651230sxi.LIZ;
                if (str4 != null) {
                    jLIZJ = C21126817fD.LIZJ(str4);
                } else {
                    jLIZJ = 0;
                }
                String str5 = c1651230sxi.LIZIZ;
                if (str5 != null) {
                    jLIZJ2 = C21126817fD.LIZJ(str5);
                } else {
                    jLIZJ2 = 0;
                }
                String str6 = c1651230sxi.LIZJ;
                if (str6 != null) {
                    jLIZJ3 = C21126817fD.LIZJ(str6);
                } else {
                    jLIZJ3 = 0;
                }
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(jLIZJ, jLIZJ2), jLIZJ3);
                long j = jCurrentTimeMillis - jCoerceAtLeast;
                if (jCoerceAtLeast == 0) {
                    j = Long.MAX_VALUE;
                }
                if (j >= this.b.LIZ()) {
                    String str7 = c1651230sxi.LIZ;
                    if (str7 == null) {
                        str7 = "";
                    }
                    priorityQueue.add(new C1651220sxh(jLongValue, str7, c1651230sxi, null, j, 17));
                }
            }
        }
        if (priorityQueue.isEmpty()) {
            return;
        }
        Iterator it = priorityQueue.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 0;
        while (it.hasNext()) {
            C1651220sxh c1651220sxh = (C1651220sxh) it.next();
            if (i >= this.b.LIZIZ()) {
                break;
            }
            boolean z = false;
            for (File file2 : fileArrListFiles) {
                String md5 = file2.getName();
                C1651230sxi c1651230sxi2 = c1651220sxh.LIZLLL;
                if (c1651230sxi2 != null) {
                    Intrinsics.checkNotNull(md5);
                    Intrinsics.checkNotNullParameter(md5, "targetMd5");
                    if (md5.length() != 0 && (((str = c1651230sxi2.LIZ) != null && str.length() > 0 && str.equals(md5)) || (((str2 = c1651230sxi2.LIZIZ) != null && str2.length() > 0 && str2.equals(md5)) || ((str3 = c1651230sxi2.LIZJ) != null && str3.length() > 0 && str3.equals(md5))))) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        C21128117fQ c21128117fQ = (C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class);
                        if (name.length() != 0) {
                            c21128117fQ.c.remove(name);
                        }
                        Intrinsics.checkNotNull(file2);
                        if (C0PPS.LIZIZ(file2)) {
                            InterfaceC21097617aV interfaceC21097617aV = C21126817fD.LIZ;
                            Intrinsics.checkNotNull(md5);
                            Intrinsics.checkNotNullParameter(md5, "md5");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("last_use_time_");
                            sb.append(md5);
                            C21126817fD.LIZ.LJII(StringBuilderCache.release(sb));
                            C1635470sYI.LIZ(c1651220sxh.LIZIZ, c1651220sxh.LJFF, md5, "strategy_clean", cleanDataSource, null, null, 96);
                        }
                        z = true;
                    }
                }
            }
            if (z) {
                i++;
            }
        }
        if (i > 0) {
            C1641790siU.LJII(i, 4);
        }
    }
}
