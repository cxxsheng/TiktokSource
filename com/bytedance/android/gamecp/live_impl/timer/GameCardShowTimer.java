package com.bytedance.android.gamecp.live_impl.timer;

import X.C19610911hI;
import X.C19650311ne;
import X.C19650511ng;
import X.C19698711vS;
import X.C646030PFm;
import X.InterfaceC1162204Zt;
import X.InterfaceC19606011gV;
import Y.AActionS599S0100000_39;
import Y.AConsumerS126S0100000_39;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardDisplayInfo;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardLogger;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCardShowTimer {
    public final CardAnimationControllerPreView LIZ;
    public boolean LIZIZ;
    public Disposable LIZJ;
    public final CompositeDisposable LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TimerIntroFailReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TimerIntroFailReason[] $VALUES;
        public static final TimerIntroFailReason APP_DOWNLOADED;
        public static final TimerIntroFailReason APP_INSTALLED;
        public static final TimerIntroFailReason CAN_SHOW;
        public static final TimerIntroFailReason CARD_CLOSE_BY_MANUAL;
        public static final TimerIntroFailReason CARD_REQUEST_ERROR_1037;
        public static final TimerIntroFailReason CARD_REVERSE_ARCHITECTURE_OLD_INTERCEPTED;
        public static final TimerIntroFailReason CARD_REVERSE_ORDER;
        public static final TimerIntroFailReason CARD_SHOWING;
        public static final TimerIntroFailReason CARD_SMART_NOT_SUPPORT;
        public static final TimerIntroFailReason CARD_TYPE_NOT_GAME;
        public static final TimerIntroFailReason TIMES_LIMIT;
        public final String msg;

        public static EnumEntries<TimerIntroFailReason> getEntries() {
            return $ENTRIES;
        }

        public final String getMsg() {
            return this.msg;
        }

        public static TimerIntroFailReason[] values() {
            return (TimerIntroFailReason[]) $VALUES.clone();
        }

        static {
            TimerIntroFailReason timerIntroFailReason = new TimerIntroFailReason("CAN_SHOW", 0, "can_show");
            CAN_SHOW = timerIntroFailReason;
            TimerIntroFailReason timerIntroFailReason2 = new TimerIntroFailReason("CARD_SHOWING", 1, "card_showing");
            CARD_SHOWING = timerIntroFailReason2;
            TimerIntroFailReason timerIntroFailReason3 = new TimerIntroFailReason("CARD_TYPE_NOT_GAME", 2, "card_type_not_game");
            CARD_TYPE_NOT_GAME = timerIntroFailReason3;
            TimerIntroFailReason timerIntroFailReason4 = new TimerIntroFailReason("TIMES_LIMIT", 3, "times_limit");
            TIMES_LIMIT = timerIntroFailReason4;
            TimerIntroFailReason timerIntroFailReason5 = new TimerIntroFailReason("CARD_REVERSE_ORDER", 4, "has_reversed");
            CARD_REVERSE_ORDER = timerIntroFailReason5;
            TimerIntroFailReason timerIntroFailReason6 = new TimerIntroFailReason("CARD_REVERSE_ARCHITECTURE_OLD_INTERCEPTED", 5, "card_reverse_architecture_old_intercepted");
            CARD_REVERSE_ARCHITECTURE_OLD_INTERCEPTED = timerIntroFailReason6;
            TimerIntroFailReason timerIntroFailReason7 = new TimerIntroFailReason("CARD_SMART_NOT_SUPPORT", 6, "smart_card_not_support");
            CARD_SMART_NOT_SUPPORT = timerIntroFailReason7;
            TimerIntroFailReason timerIntroFailReason8 = new TimerIntroFailReason("CARD_CLOSE_BY_MANUAL", 7, "card_close_by_manual");
            CARD_CLOSE_BY_MANUAL = timerIntroFailReason8;
            TimerIntroFailReason timerIntroFailReason9 = new TimerIntroFailReason("CARD_REQUEST_ERROR_1037", 8, "card_request_error_1037");
            CARD_REQUEST_ERROR_1037 = timerIntroFailReason9;
            TimerIntroFailReason timerIntroFailReason10 = new TimerIntroFailReason("APP_INSTALLED", 9, "app_installed");
            APP_INSTALLED = timerIntroFailReason10;
            TimerIntroFailReason timerIntroFailReason11 = new TimerIntroFailReason("APP_DOWNLOADED", 10, "app_downloaded");
            APP_DOWNLOADED = timerIntroFailReason11;
            TimerIntroFailReason[] timerIntroFailReasonArr = {timerIntroFailReason, timerIntroFailReason2, timerIntroFailReason3, timerIntroFailReason4, timerIntroFailReason5, timerIntroFailReason6, timerIntroFailReason7, timerIntroFailReason8, timerIntroFailReason9, timerIntroFailReason10, timerIntroFailReason11};
            $VALUES = timerIntroFailReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(timerIntroFailReasonArr);
        }

        public static TimerIntroFailReason valueOf(String str) {
            return (TimerIntroFailReason) Enum.valueOf(TimerIntroFailReason.class, str);
        }

        public TimerIntroFailReason(String str, int i, String str2) {
            this.msg = str2;
        }
    }

    public final void LJI() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL.clear();
        this.LIZIZ = false;
    }

    public final RoomContext LIZIZ() {
        C19650511ng c19650511ng = RoomContext.g1;
        CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZ;
        String str = cardAnimationControllerPreView.LIZ;
        String str2 = cardAnimationControllerPreView.LIZIZ;
        String strName = cardAnimationControllerPreView.LIZJ.name();
        c19650511ng.getClass();
        return C19650511ng.LIZIZ(str, str2, strName);
    }

    public final String LIZ() {
        String str;
        Object obj = null;
        if (C19650311ne.LIZIZ(this.LIZ.LIZJ)) {
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null) {
                CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZ;
                Map<String, Object> previewTrackParams = interfaceC19606011gV.getPreviewTrackParams(cardAnimationControllerPreView.LIZ, cardAnimationControllerPreView.LIZIZ, cardAnimationControllerPreView.LIZJ.name());
                if (previewTrackParams != null) {
                    obj = previewTrackParams.get("adId");
                }
            }
            if ((obj instanceof String) && (str = (String) obj) != null) {
                return str;
            }
        } else {
            Map<String, Object> adLogExtra = HostProxy.getHostService().getLogService().getAdLogExtra();
            if (adLogExtra != null) {
                obj = adLogExtra.get("adId");
            }
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return "";
    }

    public GameCardShowTimer(CardAnimationControllerPreView controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        this.LIZLLL = new CompositeDisposable();
    }

    public final void LJFF(GameIntroduceCardItem info) {
        long j;
        InterfaceC1162204Zt<IntroduceCardDisplayInfo> interfaceC1162204ZtEl1;
        IntroduceCardDisplayInfo value;
        InterfaceC1162204Zt<IntroduceCardDisplayInfo> interfaceC1162204ZtEl12;
        IntroduceCardDisplayInfo value2;
        long j2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.g == IntroduceShowType.AUTO) {
            LIZJ(this, "explain_card_timer_show_failed", info, TimerIntroFailReason.CARD_SMART_NOT_SUPPORT, null, 8);
            return;
        }
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ != null && (interfaceC1162204ZtBl1 = roomContextLIZIZ.bl1()) != null && interfaceC1162204ZtBl1.getValue().booleanValue()) {
            LIZJ(this, "explain_card_timer_show_failed", info, TimerIntroFailReason.CARD_CLOSE_BY_MANUAL, null, 8);
            return;
        }
        if (C19698711vS.LIZJ(info)) {
            LIZJ(this, "explain_card_timer_show_failed", info, TimerIntroFailReason.CARD_REVERSE_ORDER, null, 8);
            return;
        }
        if (info.isTimerIntercepted()) {
            LIZJ(this, "explain_card_timer_show_failed", info, TimerIntroFailReason.CARD_REVERSE_ARCHITECTURE_OLD_INTERCEPTED, null, 8);
            return;
        }
        RoomContext roomContextLIZIZ2 = LIZIZ();
        if (roomContextLIZIZ2 != null && (interfaceC1162204ZtEl12 = roomContextLIZIZ2.el1()) != null && (value2 = interfaceC1162204ZtEl12.getValue()) != null) {
            long j3 = value2.timerLoopCnt;
            if (j3 != -1) {
                RoomContext roomContextLIZIZ3 = LIZIZ();
                if (roomContextLIZIZ3 != null) {
                    j2 = roomContextLIZIZ3.y;
                } else {
                    j2 = 0;
                }
                if (j2 >= j3) {
                    TimerIntroFailReason timerIntroFailReason = TimerIntroFailReason.TIMES_LIMIT;
                    LIZLLL(1604, info, timerIntroFailReason);
                    LIZJ(this, "explain_card_timer_show_failed", info, timerIntroFailReason, null, 8);
                    LJ(info, timerIntroFailReason);
                    return;
                }
            }
        }
        this.LIZIZ = true;
        LIZJ(this, "explain_card_timer_show", info, null, null, 12);
        RoomContext roomContextLIZIZ4 = LIZIZ();
        if (roomContextLIZIZ4 != null && (interfaceC1162204ZtEl1 = roomContextLIZIZ4.el1()) != null && (value = interfaceC1162204ZtEl1.getValue()) != null) {
            j = value.timerSpan;
        } else {
            j = 100;
        }
        Observable<Long> observableObserveOn = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.LIZJ = observableObserveOn.doFinally(new AActionS599S0100000_39(this, 9)).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, info, 128), 83));
    }

    public static void LJ(GameIntroduceCardItem gameIntroduceCardItem, TimerIntroFailReason timerIntroFailReason) throws JSONException {
        ITrackService iTrackServiceLLLILZ;
        ITrackService iTrackServiceLLLILZ2;
        IntroduceShowType introduceShowType;
        String type;
        if (timerIntroFailReason == TimerIntroFailReason.CAN_SHOW) {
            return;
        }
        GamePromoteCardLogger.LIZIZ(gameIntroduceCardItem, timerIntroFailReason.getMsg());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("previous_page", "start_page");
        String str = "";
        jSONObject.put("previous_page_attr", "");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("current_page", "live_detail");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("show_time", "live");
        if (gameIntroduceCardItem != null && (introduceShowType = gameIntroduceCardItem.g) != null && (type = introduceShowType.getType()) != null) {
            str = type;
        }
        jSONObject3.put("show_type", str);
        jSONObject3.put("status", "fail");
        jSONObject3.put(MiPushCommandMessage.KEY_REASON, timerIntroFailReason);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iTrackServiceLLLILZ2 = iGameCPService.LLLILZ()) != null) {
            iTrackServiceLLLILZ2.sendLog("dygame_result_show", MapsKt__MapsKt.mapOf(TuplesKt.to("route", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), TuplesKt.to("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)), TuplesKt.to("module_name", "game_ad"), TuplesKt.to("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3))));
        }
        IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService2 != null && (iTrackServiceLLLILZ = iGameCPService2.LLLILZ()) != null) {
            iTrackServiceLLLILZ.sendLog("dygame_result_show", MapsKt__MapsKt.mapOf(TuplesKt.to("route", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), TuplesKt.to("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)), TuplesKt.to("product_type", "game_ad_request_result"), TuplesKt.to("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3))));
        }
    }

    public final void LIZLLL(int i, GameIntroduceCardItem gameIntroduceCardItem, TimerIntroFailReason timerIntroFailReason) throws JSONException {
        long j;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("game_id", C19698711vS.LIZ(gameIntroduceCardItem));
        jSONObject.put("game_name", C19698711vS.LIZIZ(gameIntroduceCardItem));
        if (timerIntroFailReason != null && timerIntroFailReason != TimerIntroFailReason.CAN_SHOW) {
            jSONObject.put("fail_reason", timerIntroFailReason.getMsg());
        }
        JSONObject jSONObject2 = new JSONObject();
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ != null) {
            j = roomContextLIZIZ.y;
        } else {
            j = 0;
        }
        jSONObject2.put("show_times", j);
        jSONObject2.put("ad_plan_id", LIZ());
        C19610911hI.LIZJ(i, jSONObject, jSONObject2);
    }

    public static void LIZJ(GameCardShowTimer gameCardShowTimer, String str, GameIntroduceCardItem gameIntroduceCardItem, TimerIntroFailReason timerIntroFailReason, String str2, int i) {
        long j;
        if ((i & 4) != 0) {
            timerIntroFailReason = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        gameCardShowTimer.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("game_id", C19698711vS.LIZ(gameIntroduceCardItem));
        jSONObject.put("game_name", C19698711vS.LIZIZ(gameIntroduceCardItem));
        if (timerIntroFailReason != null && timerIntroFailReason != TimerIntroFailReason.CAN_SHOW) {
            jSONObject.put("fail_reason", timerIntroFailReason.getMsg());
        } else if (UtilsKt.LIZIZ(str2)) {
            jSONObject.put("fail_reason", str2);
        }
        RoomContext roomContextLIZIZ = gameCardShowTimer.LIZIZ();
        if (roomContextLIZIZ != null) {
            j = roomContextLIZIZ.y;
        } else {
            j = 0;
        }
        jSONObject.put("show_times", j);
        jSONObject.put("ad_plan_id", gameCardShowTimer.LIZ());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        GameCPLogger.LIZJ(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
