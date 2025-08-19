package com.bytedance.android.livesdk.gift.platform.core.interceptor;

import X.C07VH;
import X.C1640450sgK;
import X.C1640460sgL;
import X.C1644670sn8;
import X.C1646440spz;
import X.C17PT;
import X.C1989807k5;
import X.C951570alE;
import X.InterfaceC1638720sdX;
import X.InterfaceC1640970shA;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1702506eq;
import android.util.LongSparseArray;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.interceptor.AssetsInterceptorNew;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class AssetsInterceptorNew implements IInterceptor, C07VH {
    public final InterfaceC1641580si9 a;
    public final InterfaceC1642330sjM b;
    public final AssetsService c;
    public final C17PT d;
    public C1640460sgL e;
    public final LongSparseArray<List<InterfaceC1638720sdX>> f;
    public final List<Long> g;
    public final Lazy h;
    public final C1640450sgK i;

    public final boolean LIZJ() {
        return this.b.isAnchor();
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a.addInterceptor(this);
        this.e = new C1640460sgL();
        this.c.jb(this.i);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.jd(this.i);
        this.f.clear();
        ((ArrayList) this.g).clear();
    }

    public final boolean LIZIZ(long j) {
        GiftContext giftContextLIZIZ;
        AssetsService assetsService;
        if ((!C1646440spz.LJ() || ((assetsService = this.c) != null && assetsService.Wa(j) != null)) && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null) {
            C951570alE c951570alE = giftContextLIZIZ.D;
            KProperty<?>[] kPropertyArr = GiftContext.p2;
            C1989807k5 c1989807k5 = (C1989807k5) ((Map) ((InterfaceC1702506eq) c951570alE.LIZ(giftContextLIZIZ, kPropertyArr[32])).getValue()).get(Long.valueOf(j));
            if (c1989807k5 != null) {
                if (c1989807k5.LIZ >= ((Number) C1646440spz.LJIILLIIL.getValue(null, C1646440spz.LIZ[15])).intValue() || System.currentTimeMillis() - c1989807k5.LIZIZ < ((Number) C1646440spz.LJIIZILJ.getValue(null, r9[16])).intValue() * 1000) {
                    return false;
                }
                ((Map) ((InterfaceC1702506eq) giftContextLIZIZ.D.LIZ(giftContextLIZIZ, kPropertyArr[32])).getValue()).put(Long.valueOf(j), new C1989807k5(c1989807k5.LIZ + 1, System.currentTimeMillis()));
            } else {
                ((Map) ((InterfaceC1702506eq) giftContextLIZIZ.D.LIZ(giftContextLIZIZ, kPropertyArr[32])).getValue()).put(Long.valueOf(j), new C1989807k5(1, System.currentTimeMillis()));
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.bytedance.android.livesdk.message.model.IAssetMessage r11) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.interceptor.AssetsInterceptorNew.LIZLLL(com.bytedance.android.livesdk.message.model.IAssetMessage):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onMessage(com.ss.ugc.live.sdk.message.data.IMessage r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.interceptor.AssetsInterceptorNew.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):boolean");
    }

    public final void LIZ(InterfaceC1638720sdX interfaceC1638720sdX, long j) {
        List<InterfaceC1638720sdX> arrayList = this.f.get(j);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f.put(j, arrayList);
        }
        arrayList.add(interfaceC1638720sdX);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0sgK] */
    public AssetsInterceptorNew(InterfaceC1641580si9 messageService, InterfaceC1642330sjM roomDataService, AssetsService assetsService, C17PT userService) {
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(assetsService, "assetsService");
        Intrinsics.checkNotNullParameter(userService, "userService");
        this.a = messageService;
        this.b = roomDataService;
        this.c = assetsService;
        this.d = userService;
        this.f = new LongSparseArray<>();
        this.g = new ArrayList();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(139));
        this.i = new InterfaceC1640970shA() { // from class: X.0sgK
            @Override // X.InterfaceC1640970shA
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1640970shA
            public final void LIZ(List<? extends IAssetsModel> assetsModels) {
                Intrinsics.checkNotNullParameter(assetsModels, "assetsModels");
                Iterator it = ((ArrayList) this.LIZ.g).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    long jLongValue = ((Number) next).longValue();
                    if (this.LIZ.c.Wa(jLongValue) != null) {
                        List<InterfaceC1638720sdX> listEmptyList = this.LIZ.f.get(jLongValue);
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (!Lists.isEmpty(listEmptyList)) {
                            Iterator<InterfaceC1638720sdX> it2 = listEmptyList.iterator();
                            while (it2.hasNext()) {
                                this.LIZ.a.n6(it2.next(), true);
                            }
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("拉不到该特效资源  assetId = ");
                        sb.append(jLongValue);
                        C21223317um.LIZJ(4, "AssetsInterceptor", StringBuilderCache.release(sb), null);
                        boolean z = C1641790siU.LIZ;
                        boolean zLIZJ = this.LIZ.LIZJ();
                        String strLIZ = C1640780sgr.LIZ("ttlive_gift_find_more_error");
                        C1640980shB c1640980shB = new C1640980shB();
                        c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
                        new C406200FpX(c1640980shB.LIZ).LIZ("is_anchor", Boolean.valueOf(zLIZJ));
                        new C406200FpX(c1640980shB.LIZIZ).LIZ("asset_id", Long.valueOf(jLongValue));
                        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                        C1641780siT c1641780siT = c1640980shB.LIZLLL;
                        interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
                    }
                    List<InterfaceC1638720sdX> list = this.LIZ.f.get(jLongValue);
                    if (list != null) {
                        list.clear();
                    }
                    it.remove();
                }
                C1640460sgL c1640460sgL = this.LIZ.e;
                if (c1640460sgL == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAssetChecker");
                    c1640460sgL = null;
                }
                AssetsInterceptorNew assetsInterceptorNew = this.LIZ;
                AssetsService assetsService2 = assetsInterceptorNew.c;
                InterfaceC1641580si9 interfaceC1641580si9 = assetsInterceptorNew.a;
                c1640460sgL.getClass();
                try {
                    Iterator it3 = ((ArrayList) c1640460sgL.LIZ).iterator();
                    HashSet hashSet = new HashSet();
                    while (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        Object obj = pair.first;
                        if (obj != null && pair.second != null) {
                            Iterator it4 = ((List) obj).iterator();
                            while (it4.hasNext()) {
                                long jLongValue2 = ((Number) it4.next()).longValue();
                                if (!hashSet.contains(Long.valueOf(jLongValue2))) {
                                    if (assetsService2 != null && assetsService2.Wa(jLongValue2) != null) {
                                        hashSet.add(Long.valueOf(jLongValue2));
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("拉不到该特效资源  assetId = ");
                                        sb2.append(jLongValue2);
                                        C21223317um.LIZJ(4, "AssetsInterceptor", StringBuilderCache.release(sb2), null);
                                        break;
                                    }
                                }
                            }
                            if (interfaceC1641580si9 != null) {
                                Object second = pair.second;
                                Intrinsics.checkNotNullExpressionValue(second, "second");
                                interfaceC1641580si9.n6((InterfaceC1638720sdX) second, true);
                                it3.remove();
                            }
                        } else {
                            it3.remove();
                        }
                    }
                } catch (Error e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.int2.ass25", "chsyres", "java/lang/Error", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
