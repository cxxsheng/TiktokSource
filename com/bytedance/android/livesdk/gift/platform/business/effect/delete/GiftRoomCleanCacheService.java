package com.bytedance.android.livesdk.gift.platform.business.effect.delete;

import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1641740siP;
import X.C17W3;
import X.C20936016pX;
import X.C21201217rD;
import X.InterfaceC1458510nws;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641730siO;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftRoomCleanCacheService implements InterfaceC1458510nws, C07VH, C17W3 {
    public final C1641740siP a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1487320ohL c;
    public AssetCacheCleaningDialog d;
    public LivePushInfo.Controller e;
    public final Function1<LivePushInfo.ReportAction, Unit> f;
    public Disposable g;
    public final CompositeDisposable h;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.h.clear();
        AssetCacheCleaningDialog assetCacheCleaningDialog = this.d;
        if (assetCacheCleaningDialog != null) {
            assetCacheCleaningDialog.dismiss();
        }
        this.d = null;
        LivePushInfo.Controller controller = this.e;
        if (controller != null) {
            LivePushInfo.Controller.DefaultImpls.dismiss$default(controller, false, false, null, 7, null);
        }
        Iterator it = ((ArrayList) this.a.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC1641730siO) it.next()).LIZLLL(CleanOpportunity.MANUAL_CLEAN_IN_ROOM);
        }
    }

    @Override // X.C17W3
    public final void LJIILL() {
        if (!C21201217rD.LIZIZ().getEnable() || this.b.isAnchor()) {
            return;
        }
        RxUtilKt.LIZIZ(Observable.timer(C21201217rD.LIZIZ().getEnterRoomWaitPushDurationSecond(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 367), 202)), this.h);
    }

    public GiftRoomCleanCacheService(C1641740siP cleanGlobalManagerService, InterfaceC1642330sjM roomDataService, InterfaceC1487320ohL revRoomService) {
        Intrinsics.checkNotNullParameter(cleanGlobalManagerService, "cleanGlobalManagerService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        this.a = cleanGlobalManagerService;
        this.b = roomDataService;
        this.c = revRoomService;
        this.f = new ALambdaS916S0100000_32(this, 372);
        this.h = new CompositeDisposable();
    }

    public static void LIZIZ(LiveCommonPushMessage liveCommonPushMessage, String str, Map map) {
        HashMap map2 = new HashMap();
        String str2 = liveCommonPushMessage.l;
        if (str2 == null) {
            str2 = "";
        }
        map2.put("business_scene", str2);
        map2.put("action_type", str);
        map2.put(MiPushMessage.KEY_CONTENT, String.valueOf(liveCommonPushMessage.getContent()));
        map2.put("push_reason", "cache_optimize");
        map2.putAll(map);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_live_common_inner_push", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
