package com.bytedance.android.live.profit.livepet;

import X.C02PC;
import X.C07VH;
import X.C1479300oUP;
import X.C1617006Er;
import X.C1637910scE;
import X.C1641610siC;
import X.C17P0;
import X.C21060017Mt;
import X.C21060217Mv;
import X.C21060317Mw;
import X.C21061117Ne;
import X.C21061217Nf;
import X.C21064617On;
import X.C21075617St;
import X.InterfaceC1530005s7;
import X.InterfaceC1605870rmY;
import X.InterfaceC1639840sfL;
import X.InterfaceC1642330sjM;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.profit.livepet.aio.AioLivePetServiceImpl;
import com.bytedance.android.live.profit.livepet.container.LivePetContainerScope;
import com.bytedance.android.live.profit.livepet.container.LivePetContainerWidget;
import com.bytedance.android.live.profit.livepet.container.LivePetMessageDispatcher;
import com.bytedance.android.live.revenue.common.JsonObjectAccessor;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.message.model.IPetEffectInfo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class LivePetService implements C07VH, InterfaceC1639840sfL {
    public final InterfaceC1530005s7 a;
    public final InterfaceC1605870rmY b;
    public final InterfaceC1642330sjM c;
    public LivePetContainerWidget d;
    public C21075617St e;
    public final boolean f;

    @Override // X.C07VH
    public final void onStop() {
        this.d = null;
    }

    @Override // X.C07VH
    public final void onStart() {
        if (!this.f) {
            return;
        }
        this.b.LIZJ(this.a, InterfaceC1639840sfL.class);
    }

    @Override // X.InterfaceC1639840sfL
    public final C1617006Er ZG() {
        if (!this.f) {
            return null;
        }
        if (!LiveFlavorUtils.isDouyinOrHuoshan && !LiveFlavorUtils.isDylite) {
            return null;
        }
        return C1617006Er.LIZJ;
    }

    @Override // X.InterfaceC1639840sfL
    public final void MJ(IPetEffectInfo petEffectInfo) {
        LivePetMessageDispatcher livePetMessageDispatcher;
        Intrinsics.checkNotNullParameter(petEffectInfo, "petEffectInfo");
        LivePetContainerWidget livePetContainerWidget = this.d;
        if (livePetContainerWidget != null && (livePetMessageDispatcher = (LivePetMessageDispatcher) livePetContainerWidget.Ig(LivePetMessageDispatcher.class)) != null) {
            livePetMessageDispatcher.LIZ(petEffectInfo, "SendGiftResponse");
        }
    }

    @Override // X.InterfaceC1639840sfL
    public final void MJ0(C1637910scE location) {
        ViewGroup viewGroup;
        LivePetContainerScope livePetContainerScope;
        Intrinsics.checkNotNullParameter(location, "location");
        LivePetContainerWidget livePetContainerWidget = this.d;
        if (livePetContainerWidget != null && (viewGroup = livePetContainerWidget.b) != null && (livePetContainerScope = livePetContainerWidget.c) != null) {
            ScopeManager.LIZ.getClass();
            AioLivePetServiceImpl aioLivePetServiceImpl = (AioLivePetServiceImpl) ScopeManager.LJFF(livePetContainerScope, AioLivePetServiceImpl.class);
            if (aioLivePetServiceImpl != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr);
                int i = -iArr[0];
                int i2 = -iArr[1];
                C21061117Ne c21061117Ne = aioLivePetServiceImpl.a.d;
                Rect rect = location.LIZIZ;
                C21060017Mt c21060017Mt = new C21060017Mt(c21061117Ne);
                c21060017Mt.LIZIZ = rect.left + i;
                c21060017Mt.LIZJ = rect.top + i2;
                c21060017Mt.LIZLLL = rect.width();
                c21060017Mt.LJ = rect.height();
                aioLivePetServiceImpl.d.LIZ(TuplesKt.to(Long.valueOf(location.LIZ), c21060017Mt));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007f A[PHI: r4
      0x007f: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:9:0x0030, B:11:0x003e, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1639840sfL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean FW(long r10) {
        /*
            r9 = this;
            java.lang.String r6 = ""
            boolean r0 = r9.f
            r5 = 0
            if (r0 != 0) goto L8
            return r5
        L8:
            X.17On r0 = X.C21064617On.LIZ
            X.17P0 r2 = r0.LIZIZ(r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "gift config for <id: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ">: "
            r1.append(r0)
            r4 = 0
            if (r2 == 0) goto L81
            com.google.gson.JsonObject r0 = r2.LIZ
        L24:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r7 = "LivePet/Service"
            X.C21223317um.LIZ(r7, r0)
            if (r2 == 0) goto L7f
            X.02PC r1 = r2.LIZIZ
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C17P0.LIZJ
            r0 = r0[r5]
            java.lang.Object r4 = r1.LIZ(r2, r0)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L7f
            int r0 = r4.length()
            r3 = 1
            if (r0 <= 0) goto L7f
        L47:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sendGift: giftId = "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", intercept = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", scheme = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21223317um.LIZLLL(r7, r0)
            if (r3 == 0) goto Ld5
            com.bytedance.android.live.profit.livepet.LivePetService$interceptSendGift$1 r8 = new com.bytedance.android.live.profit.livepet.LivePetService$interceptSendGift$1
            r8.<init>(r9)
            X.17St r2 = new X.17St
            r0 = 1000(0x3e8, double:4.94E-321)
            r2.<init>(r0)
            boolean r0 = X.C21075717Su.LIZ(r8, r2)
            if (r0 == 0) goto Ld5
            goto L83
        L7f:
            r3 = 0
            goto L47
        L81:
            r0 = r4
            goto L24
        L83:
            X.0siC r8 = new X.0siC     // Catch: java.lang.Throwable -> Lab
            r8.<init>(r4)     // Catch: java.lang.Throwable -> Lab
            r9.LIZ(r10, r8)     // Catch: java.lang.Throwable -> Lab
            java.lang.Class<X.0WEg> r0 = X.InterfaceC824070WEg.class
            X.06Cg r2 = X.C1486800ogV.LIZ(r0)     // Catch: java.lang.Throwable -> Lab
            X.0WEg r2 = (X.InterfaceC824070WEg) r2     // Catch: java.lang.Throwable -> Lab
            X.0sjM r0 = r9.c     // Catch: java.lang.Throwable -> Lab
            android.content.Context r1 = r0.getContext()     // Catch: java.lang.Throwable -> Lab
            android.net.Uri r0 = r8.LIZJ()     // Catch: java.lang.Throwable -> Lab
            boolean r1 = r2.LLZLLLL(r1, r0)     // Catch: java.lang.Throwable -> Lab
            if (r1 == 0) goto La5
            r0 = r6
            goto La7
        La5:
            java.lang.String r0 = "scheme not handled"
        La7:
            X.C1148740ftF.LIZIZ(r10, r4, r0, r1)     // Catch: java.lang.Throwable -> Lab
            return r3
        Lab:
            r8 = move-exception
            java.lang.String r3 = "c.b.a.l.pro9.livepet.LivePetService"
            java.lang.String r2 = "interceptSendGift"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fail to open send gift scheme: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21223317um.LIZIZ(r7, r0, r8)
            java.lang.String r0 = r8.getMessage()
            if (r0 == 0) goto Ld1
            r6 = r0
        Ld1:
            X.C1148740ftF.LIZIZ(r10, r4, r6, r5)
            return r5
        Ld5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.livepet.LivePetService.FW(long):boolean");
    }

    @Override // X.InterfaceC1639840sfL
    public final void t61(Long l, boolean z) {
        AioLivePetServiceImpl aioLivePetServiceImpl;
        LivePetContainerWidget livePetContainerWidget = this.d;
        if (livePetContainerWidget != null && (aioLivePetServiceImpl = (AioLivePetServiceImpl) livePetContainerWidget.Ig(AioLivePetServiceImpl.class)) != null) {
            Long l2 = aioLivePetServiceImpl.f;
            if (z) {
                if (l != null) {
                    if (l2 != null) {
                        aioLivePetServiceImpl.e.onNext(TuplesKt.to(Boolean.FALSE, l2));
                    }
                    aioLivePetServiceImpl.f = l;
                    aioLivePetServiceImpl.e.onNext(TuplesKt.to(Boolean.TRUE, l));
                    return;
                }
                return;
            }
            if (l2 != null) {
                aioLivePetServiceImpl.e.onNext(TuplesKt.to(Boolean.FALSE, l2));
            }
            aioLivePetServiceImpl.f = null;
        }
    }

    public final void LIZ(long j, C1641610siC c1641610siC) {
        C21061217Nf c21061217Nf;
        C21060317Mw c21060317Mw;
        C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
        C17P0 c17p0LIZIZ = C21064617On.LIZ.LIZIZ(j);
        if (c17p0LIZIZ != null) {
            LivePetService$processSendGiftScheme$giftConfig$1 factory = LivePetService$processSendGiftScheme$giftConfig$1.INSTANCE;
            Intrinsics.checkNotNullParameter(factory, "factory");
            JsonObject jsonObjectDeepCopy = c17p0LIZIZ.LIZ.deepCopy();
            Intrinsics.checkNotNullExpressionValue(jsonObjectDeepCopy, "deepCopy(...)");
            C17P0 c17p0 = (C17P0) ((JsonObjectAccessor) factory.invoke(jsonObjectDeepCopy));
            if (c17p0 != null) {
                C02PC c02pc = c17p0.LIZIZ;
                KProperty<Object> property = C17P0.LIZJ[0];
                c02pc.getClass();
                Intrinsics.checkNotNullParameter(property, "property");
                JsonObject jsonObject = c17p0.LIZ;
                String str = c02pc.LIZ;
                Gson gson = GsonHelper.get();
                Intrinsics.checkNotNullExpressionValue(gson, "get(...)");
                jsonObject.add(str, GsonProtectorUtils.toJsonTree(gson, null, c02pc.LIZIZ));
                Set<Map.Entry<String, JsonElement>> setEntrySet = c17p0.LIZ.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Intrinsics.checkNotNull(entry);
                    String str2 = (String) entry.getKey();
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    if (!jsonElement.isJsonNull()) {
                        Intrinsics.checkNotNull(str2);
                        c1641610siCLIZLLL.LIZIZ(str2, jsonElement.toString());
                    }
                }
            }
        }
        c1641610siCLIZLLL.LIZIZ("gift_id", String.valueOf(j));
        LivePetContainerWidget livePetContainerWidget = this.d;
        if (livePetContainerWidget != null && (c21061217Nf = (C21061217Nf) livePetContainerWidget.Ig(C21061217Nf.class)) != null && (c21060317Mw = c21061217Nf.e) != null) {
            RectF rectFLIZIZ = C21060217Mv.LIZIZ(c21060317Mw);
            c1641610siCLIZLLL.LIZIZ("content_x", String.valueOf(C1479300oUP.LIZ(rectFLIZIZ.left, 6)));
            c1641610siCLIZLLL.LIZIZ("content_y", String.valueOf(C1479300oUP.LIZ(rectFLIZIZ.top, 6)));
            c1641610siCLIZLLL.LIZIZ("content_width", String.valueOf(C1479300oUP.LIZ(rectFLIZIZ.width(), 6)));
            c1641610siCLIZLLL.LIZIZ("content_height", String.valueOf(C1479300oUP.LIZ(rectFLIZIZ.height(), 6)));
        }
    }

    public LivePetService(InterfaceC1530005s7 scope, InterfaceC1605870rmY revenueInstance, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(revenueInstance, "revenueInstance");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = scope;
        this.b = revenueInstance;
        this.c = roomDataService;
        this.e = C21075617St.g;
        this.f = C21064617On.LIZ.LIZ().LIZ();
    }
}
