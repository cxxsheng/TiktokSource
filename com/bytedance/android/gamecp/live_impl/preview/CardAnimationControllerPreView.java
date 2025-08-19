package com.bytedance.android.gamecp.live_impl.preview;

import X.C0AED;
import X.C11TE;
import X.C19597111f4;
import X.C19597611f9;
import X.C19598611fJ;
import X.C19650211nd;
import X.C19650311ne;
import X.C19650511ng;
import X.C19693211uZ;
import X.C19698711vS;
import X.C19698911vU;
import X.C19699111vW;
import X.C19699211vX;
import X.C19699711vc;
import X.C19699911ve;
import X.C19702911w8;
import X.C384701Us;
import X.C929920aCJ;
import X.InterfaceC1162204Zt;
import X.InterfaceC19693511uc;
import X.InterfaceC19700111vg;
import X.InterfaceC2344361Gj1;
import android.os.SystemClock;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.model.ShowCardResult;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardDisplayInfo;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.timer.GameCardShowTimer;
import com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CardAnimationControllerPreView {
    public final String LIZ;
    public final String LIZIZ;
    public final ILiveRoomControllerProvider.ProviderSource LIZJ;
    public final C19693211uZ LIZLLL;
    public final C19699111vW LJ;
    public final C19699711vc LJFF;
    public final GameCardShowTimer LJI;
    public final Lazy LJII;
    public WeakReference<AudienceToolbarView> LJIIIIZZ;
    public WeakReference<InterfaceC19700111vg> LJIIIZ;
    public C19699211vX LJIIJ;
    public Function2<? super Boolean, ? super Boolean, Unit> LJIIJJI;
    public WeakReference<InterfaceC2344361Gj1> LJIIL;
    public final LinkedList<CardAnimationEvent> LJIILIIL;
    public CardAnimationEvent LJIILJJIL;
    public CompositeDisposable LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public final Boolean LJIJ;
    public final Boolean LJIJI;
    public Disposable LJIJJ;
    public Disposable LJIJJLI;

    public final C19699111vW LJ() {
        return this.LJ;
    }

    public final InterfaceC19700111vg LIZJ() {
        WeakReference<InterfaceC19700111vg> weakReference = this.LJIIIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final InterfaceC2344361Gj1 LIZLLL() {
        WeakReference<InterfaceC2344361Gj1> weakReference = this.LJIIL;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void LJIIL() {
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(this, 164));
    }

    public final void LJIILJJIL() {
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(this, 165));
    }

    public final boolean LJFF() {
        if (C929920aCJ.LIZ.getValue().LIZIZ()) {
            return this.LJIIZILJ;
        }
        if (this.LJIILLIIL && this.LJIIZILJ) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        Boolean boolValueOf;
        GamePromoteRoomController gamePromoteRoomControllerLIZ = C19650311ne.LIZ(this.LIZ, this.LIZIZ, this.LIZJ);
        if (gamePromoteRoomControllerLIZ != null && (boolValueOf = Boolean.valueOf(gamePromoteRoomControllerLIZ.r)) != null) {
            return boolValueOf.booleanValue();
        }
        return true;
    }

    public final boolean LJIIIZ() {
        if (!this.LJIJI.booleanValue()) {
            return false;
        }
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        String strName = this.LIZJ.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ == null || !roomContextLIZIZ.F) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView.LJIIJ():void");
    }

    public final void LJIJJLI() {
        Boolean value;
        GameIntroduceCardItem value2;
        InterfaceC1162204Zt<GameIntroduceCardItem> interfaceC1162204ZtFl1;
        GameIntroduceCardItem gameIntroduceCardItem;
        InterfaceC19700111vg interfaceC19700111vg;
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        C19699211vX c19699211vX;
        InterfaceC1162204Zt<GameIntroduceCardItem> interfaceC1162204ZtFl12;
        GameIntroduceCardItem gameIntroduceCardItem2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl13;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl14;
        String str;
        CardAnimationEvent cardAnimationEvent = this.LJIILJJIL;
        if (cardAnimationEvent != null) {
            if (System.currentTimeMillis() - cardAnimationEvent.LJII < C19702911w8.LIZ.getValue().LIZ()) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (cardAnimationEvent.LJ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("show", str);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            GameCPLogger.LIZJ("explain_card_queue_event_timeout", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            LJIILIIL(true);
            return;
        }
        if (!this.LJIILIIL.isEmpty()) {
            CardAnimationEvent first = this.LJIILIIL.getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "getFirst(...)");
            if (first.LJ) {
                C19699211vX c19699211vX2 = this.LJIIJ;
                if (c19699211vX2 != null && (interfaceC1162204ZtGl14 = c19699211vX2.gl1()) != null && interfaceC1162204ZtGl14.getValue().booleanValue()) {
                    LinkedList<CardAnimationEvent> linkedList = this.LJIILIIL;
                    CardAnimationEvent cardAnimationEvent2 = new CardAnimationEvent(this);
                    cardAnimationEvent2.LJ = false;
                    linkedList.addFirst(cardAnimationEvent2);
                }
            } else {
                C19699211vX c19699211vX3 = this.LJIIJ;
                if (c19699211vX3 != null && (interfaceC1162204ZtGl13 = c19699211vX3.gl1()) != null && !interfaceC1162204ZtGl13.getValue().booleanValue()) {
                    CardAnimationEvent cardAnimationEventPollFirst = this.LJIILIIL.pollFirst();
                    if (cardAnimationEventPollFirst != null) {
                        cardAnimationEventPollFirst.LIZJ(CardAnimationEvent.State.EVENT_END);
                    }
                    LJIILLIIL(cardAnimationEventPollFirst, "explain_card_queue_poll", "hide event when hide");
                }
            }
        }
        CardAnimationEvent cardAnimationEventPollFirst2 = this.LJIILIIL.pollFirst();
        Object objValueOf = "";
        LJIILLIIL(cardAnimationEventPollFirst2, "explain_card_queue_poll", "");
        if (cardAnimationEventPollFirst2 == null) {
            return;
        }
        cardAnimationEventPollFirst2.LIZJ(CardAnimationEvent.State.DEQUEUE);
        this.LJIILJJIL = cardAnimationEventPollFirst2;
        cardAnimationEventPollFirst2.LJII = System.currentTimeMillis();
        LJIILLIIL(this.LJIILJJIL, "explain_card_queue_task_begin", "");
        C19699211vX c19699211vX4 = this.LJIIJ;
        String strLIZIZ = null;
        if (c19699211vX4 != null && (interfaceC1162204ZtGl12 = c19699211vX4.gl1()) != null) {
            value = interfaceC1162204ZtGl12.getValue();
        } else {
            value = null;
        }
        boolean z2 = cardAnimationEventPollFirst2.LJ;
        if (Intrinsics.areEqual(value, Boolean.FALSE) && !z2) {
            LJIILIIL(true);
            return;
        }
        CardAnimationEvent cardAnimationEvent3 = this.LJIILJJIL;
        if (cardAnimationEvent3 == null) {
            LJIILIIL(true);
            return;
        }
        if (cardAnimationEvent3.LJ) {
            WeakReference<InterfaceC19700111vg> weakReference = this.LJIIIZ;
            if (weakReference != null && (interfaceC19700111vg = weakReference.get()) != null) {
                if (C929920aCJ.LIZ.getValue().LIZIZ() && (gameIntroduceCardItem2 = cardAnimationEvent3.LJI) != null && gameIntroduceCardItem2.h && gameIntroduceCardItem2.g != IntroduceShowType.RULE) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("provideWidget need skip：");
                sb.append(z);
                GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
                if (!z) {
                    interfaceC19700111vg.LJIILJJIL();
                }
                GameIntroduceCardItem gameIntroduceCardItem3 = cardAnimationEvent3.LJI;
                if (gameIntroduceCardItem3 == null) {
                    LJIILIIL(true);
                } else {
                    C19699211vX c19699211vX5 = this.LJIIJ;
                    if (c19699211vX5 != null && !c19699211vX5.isCleared() && (c19699211vX = this.LJIIJ) != null && (interfaceC1162204ZtFl12 = c19699211vX.fl1()) != null) {
                        interfaceC1162204ZtFl12.setValue(gameIntroduceCardItem3);
                    }
                    String str2 = cardAnimationEvent3.LJIILJJIL;
                    JSONObject jSONObject2 = new JSONObject();
                    String str3 = gameIntroduceCardItem3.p;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject2.put("game_name", str3);
                    String str4 = gameIntroduceCardItem3.z;
                    if (str4 == null) {
                        str4 = "";
                    }
                    jSONObject2.put("game_id", str4);
                    jSONObject2.put("change_from", str2);
                    jSONObject2.put("card_type", gameIntroduceCardItem3.e);
                    C19699211vX c19699211vX6 = this.LJIIJ;
                    if (c19699211vX6 != null && (interfaceC1162204ZtGl1 = c19699211vX6.gl1()) != null) {
                        objValueOf = Boolean.valueOf(interfaceC1162204ZtGl1.getValue().booleanValue());
                    }
                    jSONObject2.put("card_visible", objValueOf);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                    GameCPLogger.LIZJ("explain_card_data_update", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                }
            } else {
                LJIILIIL(true);
            }
        } else {
            C19699211vX c19699211vX7 = this.LJIIJ;
            if (c19699211vX7 != null && (interfaceC1162204ZtFl1 = c19699211vX7.fl1()) != null) {
                value2 = interfaceC1162204ZtFl1.getValue();
            } else {
                value2 = null;
            }
            cardAnimationEvent3.LJI = value2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("讲解卡动画 动画开始执行 show = ");
        sb2.append(cardAnimationEvent3.LJ);
        sb2.append(" name = ");
        CardAnimationEvent cardAnimationEvent4 = this.LJIILJJIL;
        if (cardAnimationEvent4 != null && (gameIntroduceCardItem = cardAnimationEvent4.LJI) != null) {
            strLIZIZ = C19698711vS.LIZIZ(gameIntroduceCardItem);
        }
        sb2.append(strLIZIZ);
        Logger.i("game-promote", StringBuilderCache.release(sb2));
        CardAnimationEvent cardAnimationEvent5 = this.LJIILJJIL;
        if (cardAnimationEvent5 == null) {
            return;
        }
        cardAnimationEvent5.LIZJ(CardAnimationEvent.State.ANIMATION_TASK_START);
    }

    public final void LJIJI(boolean z) {
        CardAnimationEvent cardAnimationEvent = this.LJIILJJIL;
        if (cardAnimationEvent != null && cardAnimationEvent.LJ) {
            cardAnimationEvent.LJIIZILJ = z;
        }
    }

    public final void LJIILIIL(boolean z) {
        LJIILLIIL(this.LJIILJJIL, "explain_card_queue_task_end", "");
        CardAnimationEvent cardAnimationEvent = this.LJIILJJIL;
        if (cardAnimationEvent != null) {
            cardAnimationEvent.LIZJ(CardAnimationEvent.State.EVENT_END);
        }
        this.LJIILJJIL = null;
        if (z) {
            LJIJJLI();
        }
    }

    public final boolean LJIIIIZZ(String str) {
        InterfaceC1162204Zt<GameIntroduceCardItem> interfaceC1162204ZtFl1;
        GameIntroduceCardItem value;
        if (!Intrinsics.areEqual(str, "timeout")) {
            if (Intrinsics.areEqual(str, "manual_close")) {
                C19699211vX c19699211vX = this.LJIIJ;
                if (c19699211vX != null && (interfaceC1162204ZtFl1 = c19699211vX.fl1()) != null && (value = interfaceC1162204ZtFl1.getValue()) != null && value.g != IntroduceShowType.AUTO) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public final void LJIILL(final CardAnimationEvent cardAnimationEvent) {
        if (!LJFF() && !LJII()) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.LJIIJJI = new Function2<Boolean, Boolean, Unit>() { // from class: com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView$postAnimationEvent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                    boolean zBooleanValue = bool.booleanValue();
                    boolean zBooleanValue2 = bool2.booleanValue();
                    if (zBooleanValue && zBooleanValue2) {
                        cardAnimationEvent.LJIIJJI = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        this.LJIILL(cardAnimationEvent);
                    }
                    return Unit.INSTANCE;
                }
            };
        } else {
            this.LJIIJJI = null;
            cardAnimationEvent.LJIIIIZZ = SystemClock.elapsedRealtime();
            UtilityKotlinExtentionsKt.LJI(0L, true, false, new ALambdaS564S0200000_39(this, cardAnimationEvent, 47));
        }
    }

    public final ShowCardResult LIZ(GameIntroduceCardItem info) {
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(info, "info");
        int i = info.e;
        ArrayList<C0AED> value = null;
        try {
            Map<String, C384701Us> value2 = new SettingKey<Map<String, C384701Us>>() { // from class: X.0zz4
                {
                    new TypeToken<Map<String, C384701Us>>() { // from class: X.0zz3
                    }.getType();
                    new HashMap();
                }
            }.getValue();
            if (value2 != null) {
                C384701Us c384701Us = value2.get(String.valueOf(i));
                if (c384701Us != null && !Intrinsics.areEqual(c384701Us.LIZ(), Boolean.TRUE)) {
                    if (info.e == IntroduceCardType.MINIGAME.getType()) {
                        C19650511ng c19650511ng = RoomContext.g1;
                        String str = this.LIZ;
                        String str2 = this.LIZIZ;
                        String strName = this.LIZJ.name();
                        c19650511ng.getClass();
                        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
                        if (roomContextLIZIZ != null && (interfaceC1162204ZtCl1 = roomContextLIZIZ.cl1()) != null) {
                            value = interfaceC1162204ZtCl1.getValue();
                        }
                        if (C19650211nd.LJIIIZ(value)) {
                            return ShowCardResult.SETTGING_DISABLE;
                        }
                    } else {
                        return ShowCardResult.SETTGING_DISABLE;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.gam14", "gint15conbty", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("GameIntroduceCardItemExt", String.valueOf(e));
        }
        if (!HostProxy.getHostService().getLiveService().hasFullWatchRight()) {
            return ShowCardResult.PAID_LIVE_RIGHT;
        }
        return ShowCardResult.SUCCESS;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView.LIZIZ(com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem, boolean):void");
    }

    public static void LJIIZILJ(String str, GameIntroduceCardItem gameIntroduceCardItem, String str2) throws JSONException {
        String str3;
        JSONObject jSONObject = new JSONObject();
        if (gameIntroduceCardItem != null) {
            jSONObject.put("game_name", C19698711vS.LIZIZ(gameIntroduceCardItem));
            if (C19698711vS.LIZJ(gameIntroduceCardItem)) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject.put("reverse_status", str3);
            jSONObject.put("game_id", C19698711vS.LIZ(gameIntroduceCardItem));
            jSONObject.put("card_type", gameIntroduceCardItem.e);
        }
        if (str2 != null && str2.length() != 0) {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        GameCPLogger.LIZJ(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void LJIIJJI(InterfaceC19700111vg interfaceC19700111vg, C19699211vX c19699211vX, InterfaceC2344361Gj1 interfaceC2344361Gj1) {
        if (C929920aCJ.LIZ.getValue().LIZIZ() && this.LJIILL == null) {
            this.LJIILL = new CompositeDisposable();
        }
        this.LIZLLL.LIZ(true);
        this.LJIIIZ = new WeakReference<>(interfaceC19700111vg);
        this.LJIIJ = c19699211vX;
        this.LJIIL = new WeakReference<>(interfaceC2344361Gj1);
        this.LJIIZILJ = true;
        Function2<? super Boolean, ? super Boolean, Unit> function2 = this.LJIIJJI;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(this.LJIILLIIL), Boolean.TRUE);
        }
    }

    public static void LJIILLIIL(CardAnimationEvent cardAnimationEvent, String str, String str2) {
        String str3;
        int i;
        Object obj;
        String str4;
        if (cardAnimationEvent == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        GameIntroduceCardItem gameIntroduceCardItem = cardAnimationEvent.LJI;
        String str5 = "";
        if (gameIntroduceCardItem == null || (str3 = gameIntroduceCardItem.p) == null) {
            str3 = "";
        }
        jSONObject.put("game_name", str3);
        GameIntroduceCardItem gameIntroduceCardItem2 = cardAnimationEvent.LJI;
        if (gameIntroduceCardItem2 != null && (str4 = gameIntroduceCardItem2.z) != null) {
            str5 = str4;
        }
        jSONObject.put("game_id", str5);
        GameIntroduceCardItem gameIntroduceCardItem3 = cardAnimationEvent.LJI;
        if (gameIntroduceCardItem3 != null) {
            i = gameIntroduceCardItem3.e;
        } else {
            i = 0;
        }
        jSONObject.put("card_type", i);
        boolean z = cardAnimationEvent.LJ;
        String str6 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_show", obj);
        jSONObject.put("update_from", cardAnimationEvent.LJIILJJIL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cardAnimationEvent.LIZ.LIZIZ);
        sb.append('-');
        sb.append(cardAnimationEvent.LIZ.LIZJ);
        jSONObject.put("unique_key", StringBuilderCache.release(sb));
        if (str2 != null && str2.length() != 0) {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
        }
        if (cardAnimationEvent.LJFF != 11) {
            str6 = "0";
        }
        jSONObject.put("need_animation", str6);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        GameCPLogger.LIZJ(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.11vc] */
    public CardAnimationControllerPreView(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source, C19693211uZ observer) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ = roomId;
        this.LIZIZ = uniqueKey;
        this.LIZJ = source;
        this.LIZLLL = observer;
        this.LJ = new C19699111vW(this);
        this.LJFF = new InterfaceC19693511uc(this) { // from class: X.11vc
            public final CardAnimationControllerPreView LIZ;

            @Override // X.InterfaceC19693511uc
            public final void LIZ(boolean z) {
            }

            @Override // X.InterfaceC19693511uc
            public final void LIZJ(boolean z) {
            }

            {
                Intrinsics.checkNotNullParameter(this, "controllerPreView");
                this.LIZ = this;
            }

            @Override // X.InterfaceC19693511uc
            public final void LIZIZ(CardAnimationEvent event, CardAnimationEvent.State lastState, CardAnimationEvent.State curState) {
                InterfaceC1162204Zt<IntroduceCardDisplayInfo> interfaceC1162204ZtEl1;
                IntroduceCardDisplayInfo value;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(lastState, "lastState");
                Intrinsics.checkNotNullParameter(curState, "curState");
                if (curState == CardAnimationEvent.State.ENQUEUE) {
                    C19650511ng c19650511ng = RoomContext.g1;
                    CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZ;
                    String str = cardAnimationControllerPreView.LIZ;
                    String str2 = cardAnimationControllerPreView.LIZIZ;
                    String strName = cardAnimationControllerPreView.LIZJ.name();
                    c19650511ng.getClass();
                    RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
                    if (roomContextLIZIZ != null && (interfaceC1162204ZtEl1 = roomContextLIZIZ.el1()) != null && (value = interfaceC1162204ZtEl1.getValue()) != null && value.timerCardSwitchOpen) {
                        if (C19650311ne.LIZIZ(this.LIZ.LIZJ)) {
                            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                            if (iGameCPService != null) {
                                CardAnimationControllerPreView cardAnimationControllerPreView2 = this.LIZ;
                                iGameCPService.LLZLLLL(cardAnimationControllerPreView2.LIZ, cardAnimationControllerPreView2.LIZIZ, cardAnimationControllerPreView2.LIZJ.name());
                                return;
                            }
                            return;
                        }
                        IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                        if (iGameCPService2 == null) {
                            return;
                        }
                        iGameCPService2.u();
                    }
                }
            }
        };
        this.LJI = new GameCardShowTimer(this);
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(163));
        C19699111vW observer2 = this.LJ;
        Intrinsics.checkNotNullParameter(observer2, "observer");
        observer.LIZ.add(new WeakReference<>(observer2));
        C19699711vc observer3 = this.LJFF;
        Intrinsics.checkNotNullParameter(observer3, "observer");
        observer.LIZ.add(new WeakReference<>(observer3));
        this.LJIILIIL = new LinkedList<>();
        this.LJIJ = new SettingKey<Boolean>() { // from class: X.0Fqm
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        this.LJIJI = new SettingKey<Boolean>() { // from class: X.0Fqj
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static void LJIJJ(CardAnimationControllerPreView cardAnimationControllerPreView, GameIntroduceCardItem info, String updateFrom, Boolean bool, String str, int i) {
        String strOptString;
        String introduceCardNew;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString2;
        GamePromoteRoomController gamePromoteRoomController;
        InterfaceC19700111vg interfaceC19700111vg;
        if ((i & 4) != 0) {
            bool = Boolean.TRUE;
        }
        String str2 = "android";
        if ((i & 8) != 0) {
            str = "android";
        }
        cardAnimationControllerPreView.getClass();
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(updateFrom, "updateFrom");
        if (!cardAnimationControllerPreView.LJIIZILJ && Intrinsics.areEqual(updateFrom, "card_update_from_im")) {
            ILiveRoomController iLiveRoomControllerLJI = C19699911ve.LIZIZ.LJI(cardAnimationControllerPreView.LIZ, cardAnimationControllerPreView.LIZIZ, cardAnimationControllerPreView.LIZJ);
            if ((iLiveRoomControllerLJI instanceof GamePromoteRoomController) && (gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJI) != null && (interfaceC19700111vg = gamePromoteRoomController.n) != null) {
                interfaceC19700111vg.LJIIJ();
            }
        }
        C19699211vX c19699211vX = cardAnimationControllerPreView.LJIIJ;
        if (c19699211vX != null) {
            c19699211vX.f3993X = false;
            c19699211vX.W = "";
            ((LinkedHashMap) GamecpTracker.LIZLLL).clear();
        }
        CardAnimationEvent cardAnimationEvent = new CardAnimationEvent(cardAnimationControllerPreView);
        cardAnimationEvent.LJ = true;
        cardAnimationEvent.LIZLLL = info.e;
        String strLIZ = C19698711vS.LIZ(info);
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        cardAnimationEvent.LIZJ = strLIZ;
        if (str != null) {
            str2 = str;
        }
        cardAnimationEvent.LJIIL = str2;
        cardAnimationEvent.LJI = info;
        cardAnimationEvent.LJIILJJIL = updateFrom;
        int i2 = 12;
        if (C19698911vU.LJFF(updateFrom)) {
            cardAnimationEvent.LJFF = 12;
        } else if (C19598611fJ.LIZ.getValue().booleanValue()) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                i2 = 11;
            }
            cardAnimationEvent.LJFF = i2;
        }
        cardAnimationEvent.LJIILIIL = null;
        cardAnimationControllerPreView.LJIILL(cardAnimationEvent);
        boolean z = C19597111f4.LIZ;
        String str3 = cardAnimationControllerPreView.LIZ;
        String str4 = info.z;
        if (C19597111f4.LIZ && str3 != null && str3.length() != 0 && str4 != null && str4.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append('_');
            sb.append(str4);
            C19597611f9 c19597611f9LIZIZ = C19597111f4.LIZIZ(StringBuilderCache.release(sb));
            c19597611f9LIZIZ.LJII = true;
            c19597611f9LIZIZ.LJIIIIZZ = SystemClock.elapsedRealtime();
        }
        LruCache<String, String> lruCache = C11TE.LIZ;
        String str5 = info.z;
        try {
            introduceCardNew = info.getIntroduceCardNew();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.gam14", "ggapkna", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (introduceCardNew == null || (jSONObjectOptJSONObject = new JSONObject(introduceCardNew).optJSONObject("game_info")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("download_info")) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("android_info")) == null || (strOptString2 = jSONObjectOptJSONObject3.optString("download_extra")) == null) {
            strOptString = "";
        } else {
            strOptString = new JSONObject(strOptString2).optString("pkg_name");
            if (strOptString == null) {
                strOptString = "";
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("讲解卡设置gameId : ");
        sb2.append(info.z);
        sb2.append(", pkgName ");
        sb2.append(strOptString);
        GameCPLogger.LIZ("IncrementPkgUtils", StringBuilderCache.release(sb2));
        C11TE.LIZ(str5, strOptString, "");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r12, java.lang.String r13, java.lang.String r14, java.lang.Boolean r15, java.lang.Boolean r16, int r17) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView.LJI(com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean, int):void");
    }
}
