package com.bytedance.android.gamecp.business.card;

import X.C0X5B;
import X.C12BW;
import X.C637502Ty;
import X.C646030PFm;
import X.InterfaceC19606011gV;
import X.InterfaceC19641011m9;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.host_api.model.introducecard.AtmosphereContent;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamePromoteCardV2 implements IGamePromoteCard, C12BW, ByteXGenericLifecycleObserver {
    public final /* synthetic */ C0X5B a;
    public final Context b;
    public final String c;
    public final String d;
    public final String e;
    public final View f;
    public View g;
    public boolean h;
    public Pair<Boolean, String> i;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.autoDispose(disposable);
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final void onCardShow(GameIntroduceCardItem gameIntroduceCardItem, boolean z) {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final void updateAtmosphereContent(AtmosphereContent atmosphereContent) {
        Intrinsics.checkNotNullParameter(atmosphereContent, "atmosphereContent");
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final Pair<Boolean, String> isHookSuccess() {
        return this.i;
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final boolean isLynxReuse() {
        return this.h;
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final View getView() {
        View view = this.f;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final void onViewDetached() {
        InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m9 != null) {
            interfaceC19641011m9.resetHybridCardStatus(this.c, this.d, this.e);
        }
        this.a.LIZ();
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final void LIZ(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m9 != null) {
            interfaceC19641011m9.sendJsEventToEventCenter("gameAudienceEntranceVisibleStatus", params);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final void LIZJ(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m9 != null) {
            interfaceC19641011m9.sendJsEventToEventCenter("gameDetailPageClosed", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("gameID", gameId)));
        }
    }

    public final JSONArray LJ(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONArray(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.car.gam24", "con1tjar", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONArray) objCreateFailure;
    }

    public final JSONObject LJFF(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.car.gam24", "con1tjob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public final boolean LJI(Map<String, ? extends Object> map) {
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null && interfaceC19606011gV.isPreviewMergeInteract()) {
            Object obj = map.get("roomId");
            Object obj2 = map.get("unique_key");
            if (!Intrinsics.areEqual(obj, this.c) || !Intrinsics.areEqual(obj2, this.d)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final void LIZIZ(GameIntroduceCardItem info) {
        HybridCard hybridCard;
        Intrinsics.checkNotNullParameter(info, "info");
        Map map = (Map) C637502Ty.LJFF(info.getIntroduceCardNew(), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sa
        }.getType());
        if (map != null) {
            View view = this.g;
            if (view instanceof AnnieXLynxView) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.anniex.ui.AnnieXLynxView");
                ((AnnieXLynxView) view).sendEvent("updateExplainCardData", new JSONObject(map), true);
            } else {
                if (!(view instanceof HybridCard) || (hybridCard = (HybridCard) view) == null) {
                    return;
                }
                hybridCard.sendJsEvent("updateExplainCardData", map);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    public final void shouldCloseExplainCard(int i) {
        HybridCard hybridCard;
        View view = this.g;
        if (view instanceof AnnieXLynxView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.anniex.ui.AnnieXLynxView");
            ((AnnieXLynxView) view).sendEvent("shouldCloseExplainCard", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i)))), true);
        } else {
            if (!(view instanceof HybridCard) || (hybridCard = (HybridCard) view) == null) {
                return;
            }
            hybridCard.sendJsEvent("shouldCloseExplainCard", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i))));
        }
    }

    public GamePromoteCardV2(Context context, String roomId, String uniqueKey, String source) {
        String str;
        Map<String, Object> mapMutableMapOf;
        JSONObject jumpExtra;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = new C0X5B();
        this.b = context;
        this.c = roomId;
        this.d = uniqueKey;
        this.e = source;
        new CompositeDisposable();
        JSONObject jSONObject = null;
        this.f = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1459, (ViewGroup) null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null && interfaceC19606011gV.isPreviewMergeInteract() && Intrinsics.areEqual(source, "PREVIEW")) {
            linkedHashMap.put("unique_key", uniqueKey);
            str = "live_window_interact_area";
        } else {
            str = "live_detail";
        }
        try {
            InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV2 != null && (jumpExtra = interfaceC19606011gV2.getJumpExtra(roomId, uniqueKey, source)) != null) {
                jSONObject = JSONObjectProtectorUtils.getJSONObject(jumpExtra, "route");
            }
            mapMutableMapOf = C637502Ty.LIZLLL(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.car.gam24", "getRouteDataFromJumpExtra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        mapMutableMapOf = (mapMutableMapOf == null || mapMutableMapOf.isEmpty()) ? MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previous_page", "start_page")) : mapMutableMapOf;
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View view = this.f;
        Intrinsics.checkNotNull(view);
        GamecpTracker.LJIJJLI(this, view, str, linkedHashMap, mapMutableMapOf, false, true);
        GameCPLogger.LIZJ("CardLoadOpt", "GamePromoteCardV2 init");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:372|321|(17:323|368|326|(0)|328|376|329|(1:331)|332|(1:334)(1:336)|335|339|(1:341)|342|(1:344)|345|(6:347|(1:349)|350|(1:352)|353|(1:355)))(1:324)|325|328|376|329|(0)|332|(0)(0)|335|339|(0)|342|(0)|345|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x06fc, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x06fd, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.a.g.bu.do.uti.gam55", "gdowsta1bdowex", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = kotlin.ResultKt.createFailure(r1);
        kotlin.Result.m1866constructorimpl(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0404 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06d9 A[Catch: all -> 0x06fc, TryCatch #6 {all -> 0x06fc, blocks: (B:329:0x06cd, B:331:0x06d9, B:332:0x06df, B:334:0x06e5, B:335:0x06f6), top: B:376:0x06cd, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06e5 A[Catch: all -> 0x06fc, TryCatch #6 {all -> 0x06fc, blocks: (B:329:0x06cd, B:331:0x06d9, B:332:0x06df, B:334:0x06e5, B:335:0x06f6), top: B:376:0x06cd, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0714 A[Catch: Exception -> 0x0759, TryCatch #2 {Exception -> 0x0759, blocks: (B:326:0x06b5, B:325:0x06ae, B:328:0x06bb, B:339:0x0709, B:342:0x0710, B:344:0x0714, B:345:0x0719, B:338:0x06fd, B:329:0x06cd, B:331:0x06d9, B:332:0x06df, B:334:0x06e5, B:335:0x06f6), top: B:368:0x06b5, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0768  */
    @Override // com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.view.View r31, final com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem r32, final com.bytedance.android.gamecp.host_api.model.introducecard.ICloseClickCallback r33, final com.bytedance.android.gamecp.host_api.model.introducecard.IGameCardIconCallBack r34) {
        /*
            Method dump skipped, instructions count: 1900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.card.GamePromoteCardV2.LIZLLL(android.view.View, com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem, com.bytedance.android.gamecp.host_api.model.introducecard.ICloseClickCallback, com.bytedance.android.gamecp.host_api.model.introducecard.IGameCardIconCallBack):void");
    }
}
