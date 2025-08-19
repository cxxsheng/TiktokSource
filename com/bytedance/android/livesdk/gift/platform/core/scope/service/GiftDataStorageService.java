package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C0PPT;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1611370rvQ;
import X.C1649330sue;
import X.C1649460sur;
import X.C20924216nd;
import X.C20936016pX;
import X.C658270Pl8;
import X.C960680azv;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftDataStorageService implements C07VH {
    public final SendGiftRelationService a;
    public int b;
    public int c;
    public long d;
    public long e;
    public long f;
    public long g;
    public final Map<Integer, Integer> h;
    public final Map<Integer, Integer> i;
    public int j;
    public final LinkedHashSet<String> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashSet<Long> f6551m;
    public long n;
    public final Lazy o;
    public int p;
    public int q;

    @Override // X.C07VH
    public final void onStart() throws Throwable {
        final SendGiftRelationService sendGiftRelationService = this.a;
        if (!sendGiftRelationService.b) {
            Single.create(new C0PPT(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftRelationService$loadCacheData$1
                {
                    super(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    ArrayList arrayList = (ArrayList) C1649330sue.LJJJJJ.getValue(null, C1649330sue.LIZ[45]);
                    C1649460sur c1649460sur = SendGiftRelationService.c;
                    c1649460sur.getClass();
                    int iIntValue = SendGiftRelationService.e.getValue(c1649460sur, C1649460sur.LIZ[1]).intValue();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (System.currentTimeMillis() - ((C960680azv) next).LIZ() > 86400 * iIntValue * 1000) {
                            arrayList2.add(next);
                        }
                    }
                    arrayList.removeAll(arrayList2);
                    sendGiftRelationService.a.addAll(arrayList);
                    sendGiftRelationService.b = true;
                    return Unit.INSTANCE;
                }
            })).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        Pair[] pairArr = {TuplesKt.to("predict_value", String.valueOf(this.p)), TuplesKt.to("open_panel_count", String.valueOf(this.q))};
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        LogCommon logCommon = LogCommon.ROOM;
        c20936016pX.LIZIZ(logCommon);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_revenue_open_gift_panel_predict_tracking", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            long j = this.f;
            long j2 = this.g;
            if (j != 0) {
                Pair[] pairArr2 = {TuplesKt.to("send_big_gift_count", String.valueOf(j)), TuplesKt.to("my_effect_show_count", String.valueOf(j2))};
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                MapsKt__MapsKt.putAll(linkedHashMap2, pairArr2);
                if (j == j2) {
                    TuplesKt.to("success", ProfileManager.VERSION);
                } else {
                    TuplesKt.to("success", "0");
                }
                C1148580fsz c1148580fsz2 = new C1148580fsz();
                new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(linkedHashMap2);
                C20936016pX c20936016pX2 = new C20936016pX();
                c20936016pX2.LIZIZ(logCommon);
                C1611370rvQ c1611370rvQYP02 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
                new C20924216nd(c1611370rvQYP02);
                ((ArrayList) c20936016pX2.LIZ).add(c1611370rvQYP02.LIZ);
                ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
                Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF2 != null) {
                    ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_effect_show_local_data", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public GiftDataStorageService(SendGiftRelationService sendGiftRelationService) {
        Intrinsics.checkNotNullParameter(sendGiftRelationService, "sendGiftRelationService");
        this.a = sendGiftRelationService;
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.k = new LinkedHashSet<>();
        this.f6551m = new LinkedHashSet<>();
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(168));
        this.p = -1;
    }
}
