package com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar;

import X.AbstractC1465370o7w;
import X.C0B1Z;
import X.C1467810oBs;
import X.C1469530oEe;
import X.C1469540oEf;
import X.C1469660oEr;
import X.C1637570sbg;
import X.C1673506aA;
import X.C18537077s;
import X.C268930AZc;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS775S0100000_30;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformMgClient;
import com.bytedance.android.live.openplatform.impl.minigameaudience.api.MiniGameAudienceApi;
import com.bytedance.android.live.openplatform.impl.minigameaudience.applog.AudienceMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.applog.RoomWatchDurationContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.explaincard.AudienceExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.launch.AudienceLaunchMgContextService;
import com.bytedance.android.live.openplatform.impl.minigamecommon.utils.MiniGameLiveJsBridgeUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS65S0200100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class CandyToolbarContextService extends AbstractC1465370o7w {
    public final String a;
    public C1469540oEf b;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJI(getOpenPlatformContext().c, C18537077s.LJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CandyToolbarContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = "CandyToolbarContextService";
    }

    public final void LJI(final long j) {
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJ(getOpenPlatformContext().c, C18537077s.LJ, new ToolbarComponentCheckInterface() { // from class: com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.CandyToolbarContextService$initCandyToolbar$1
            @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
            public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) throws JSONException {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                String componentExtra = model.getComponentExtra();
                int source = model.getSource();
                if (source != 0) {
                    if (source == 1 && model.getComponentId() == 9) {
                        String str = this.LIZ.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("candy toolbar message from IM message, extras: ");
                        sb.append(componentExtra);
                        C268930AZc.LIZJ(str, StringBuilderCache.release(sb));
                        this.LIZ.LJIIIIZZ(loadButton, stopLoadCallback);
                    }
                    return true;
                }
                String str2 = this.LIZ.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("candy toolbar message from enter room, extras: ");
                sb2.append(componentExtra);
                C268930AZc.LIZJ(str2, StringBuilderCache.release(sb2));
                if (new SSettingKey<Boolean>() { // from class: X.0Oo2
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    try {
                        objCreateFailure = (C1469540oEf) GsonHelper.get().fromJson(componentExtra, C1469540oEf.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min39.to.CandyToolbarContextService$initCandyToolbar$1", "checkThenLoad", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    C1469540oEf c1469540oEf = (C1469540oEf) objCreateFailure;
                    if (c1469540oEf == null) {
                        CandyToolbarContextService candyToolbarContextService = this.LIZ;
                        candyToolbarContextService.LJIIIIZZ(new ALambdaS65S0200100_30(candyToolbarContextService, j, loadButton, 0), stopLoadCallback);
                        return true;
                    }
                    if (c1469540oEf.LIZLLL()) {
                        stopLoadCallback.invoke("candy disable entrance is true.");
                        this.LIZ.b = null;
                        return true;
                    }
                    this.LIZ.LJIIIZ(c1469540oEf, loadButton);
                    this.LIZ.LJII(j, true, true);
                    return true;
                }
                CandyToolbarContextService candyToolbarContextService2 = this.LIZ;
                candyToolbarContextService2.LJIIIIZZ(new ALambdaS65S0200100_30(candyToolbarContextService2, j, loadButton, 1), stopLoadCallback);
                return true;
            }
        });
        autoDispose(MiniGameLiveJsBridgeUtils.LIZ("lottery_open_game", new ALambdaS914S0100000_30(this, 981)));
    }

    public final void LJIIIIZZ(Function0<Unit> function0, Function1<? super String, Unit> function1) throws JSONException {
        String strOptString;
        String str = "";
        try {
            strOptString = new JSONObject(LiveAdLog.inst().getLogExtra()).optString("micro_app_scheme");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min39.to.can4", "reenti", "org/json/JSONException", ProfileManager.VERSION);
            strOptString = "";
        }
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_schema", strOptString);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.min39.to.can4", "reenti", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        Lazy<LiveOpenPlatformMgClient> lazy = LiveOpenPlatformMgClient.LIZJ;
        Observable<C941030aUE<C1469530oEe>> entranceInfo = ((MiniGameAudienceApi) C1467810oBs.LIZ().LIZ(MiniGameAudienceApi.class)).getEntranceInfo(getOpenPlatformContext().f, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = entranceInfo.compose(new C945080aal()).retry(3L).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30((Function1) function1, (Function1<? super String, Unit>) this, (CandyToolbarContextService) function0, (Function0<Unit>) 39), 428), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (CandyToolbarContextService) function1, (Function1<? super String, Unit>) 116), 428));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    public final void LJIIIZ(C1469540oEf c1469540oEf, Function0<Unit> function0) {
        this.b = c1469540oEf;
        if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.LITTLE_GAME)) {
            C268930AZc.LIZJ(this.a, "candy button isShowing, don't load again");
            return;
        }
        ((AudienceExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceExplainCardContextService.class)).LJI();
        ((RoomWatchDurationContextService) getOpenPlatformContext().LIZIZ(RoomWatchDurationContextService.class)).LJI();
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS775S0100000_30(c1469540oEf, 6)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        KtExtensionKt.LJFF(observableSubscribeOn, null);
        C268930AZc.LIZJ(this.a, "load candy button.");
        function0.invoke();
        Room room = getOpenPlatformContext().g;
        if (room != null) {
            room.init();
        }
        AudienceMiniGameAppLogContextService audienceMiniGameAppLogContextService = (AudienceMiniGameAppLogContextService) getOpenPlatformContext().LIZIZ(AudienceMiniGameAppLogContextService.class);
        HashMap<String, String> map = new HashMap<>();
        map.put("location", C0B1Z.LIZ("mg_link"));
        C1469660oEr.LJFF(map);
        if (((AudienceLaunchMgContextService) getOpenPlatformContext().LIZIZ(AudienceLaunchMgContextService.class)).d) {
            map.put("is_mg_dail_page", ProfileManager.VERSION);
        } else {
            map.put("is_mg_dail_page", "0");
        }
        audienceMiniGameAppLogContextService.LJIIIIZZ("mp_show", map);
    }

    public final void LJII(long j, boolean z, boolean z2) throws JSONException {
        Object obj;
        Object obj2;
        try {
            JSONObject jSONObject = new JSONObject();
            String str = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("opt_group", obj);
            if (!z2) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            jSONObject.put("validity", obj2);
            if (j > 0) {
                str = ProfileManager.VERSION;
            }
            jSONObject.put("has_start_timestamp", str);
            JSONObject jSONObject2 = new JSONObject();
            if (j > 0) {
                jSONObject2.put("duration", System.currentTimeMillis() - j);
            }
            String str2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportToolbarPerformance, category: ");
            sb.append(jSONObject);
            sb.append(", metric: ");
            sb.append(jSONObject2);
            C268930AZc.LIZJ(str2, StringBuilderCache.release(sb));
            LiveTracingMonitor.LJ("ttlive_minigame_entrance_info", LiveTracingMonitor.EventModule.OPEN_PLATFORM, jSONObject, jSONObject2, new JSONObject());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min39.to.can4", "reportToolbarPerformance", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
