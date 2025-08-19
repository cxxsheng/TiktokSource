package X;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.model.ShowCardResult;
import com.bytedance.android.gamecp.common.utils.GameOrderMonitor;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.utils.GamePromoteCardMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19699111vW implements InterfaceC19693511uc {
    public final CardAnimationControllerPreView LIZ;
    public CardAnimationEvent LIZIZ;
    public boolean LIZJ;

    public final void LJFF() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardShowSuccess skipShow: ");
        sb.append(this.LIZJ);
        sb.append("  event: ");
        sb.append(this.LIZIZ);
        GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
        C1627510sLS c1627510sLS = null;
        if (this.LIZJ && this.LIZIZ == null) {
            C19650511ng c19650511ng = RoomContext.g1;
            CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZ;
            String str2 = cardAnimationControllerPreView.LIZ;
            String str3 = cardAnimationControllerPreView.LIZIZ;
            String strName = cardAnimationControllerPreView.LIZJ.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str2, str3, strName);
            if (roomContextLIZIZ != null) {
                if (roomContextLIZIZ.e) {
                    CardAnimationEvent cardAnimationEvent = new CardAnimationEvent(this.LIZ);
                    C19647211n9 c19647211n9 = C19699211vX.P0;
                    CardAnimationControllerPreView cardAnimationControllerPreView2 = this.LIZ;
                    String str4 = cardAnimationControllerPreView2.LIZ;
                    String str5 = cardAnimationControllerPreView2.LIZIZ;
                    c19647211n9.getClass();
                    C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19647211n9.LIZ(str4, str5));
                    if (c1627510sLSLJFF instanceof C19699211vX) {
                        c1627510sLS = c1627510sLSLJFF;
                    }
                    C19699211vX c19699211vX = (C19699211vX) c1627510sLS;
                    if (c19699211vX == null || (str = c19699211vX.r) == null) {
                        str = "";
                    }
                    cardAnimationEvent.LIZJ = str;
                    cardAnimationEvent.LJIILJJIL = "card_update_from_enter";
                    cardAnimationEvent.LJ = true;
                    LJIIIZ(cardAnimationEvent);
                    roomContextLIZIZ.j = false;
                    return;
                }
                roomContextLIZIZ.j = true;
                return;
            }
            return;
        }
        CardAnimationEvent cardAnimationEvent2 = this.LIZIZ;
        if (cardAnimationEvent2 != null) {
            LJIIIZ(cardAnimationEvent2);
        }
        this.LIZIZ = null;
    }

    public C19699111vW(CardAnimationControllerPreView controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
    }

    @Override // X.InterfaceC19693511uc
    public final void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toolbarViewStatusChange skipShow: ");
        sb.append(this.LIZJ);
        sb.append("  event: ");
        sb.append(this.LIZIZ);
        GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
        if (!z && !this.LIZJ) {
            CardAnimationEvent cardAnimationEvent = this.LIZIZ;
            if (cardAnimationEvent != null) {
                LJIIIIZZ(this, cardAnimationEvent, GamePromoteCardMonitor.Status.CANCEL, "toolbar_or_card_widget_unload", null, null, null, null, 120);
            }
            this.LIZIZ = null;
        }
    }

    @Override // X.InterfaceC19693511uc
    public final void LIZJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardWidgetStatusChange skipShow: ");
        sb.append(this.LIZJ);
        sb.append("  event: ");
        sb.append(this.LIZIZ);
        GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
        if (!z && !this.LIZJ) {
            CardAnimationEvent cardAnimationEvent = this.LIZIZ;
            if (cardAnimationEvent != null) {
                LJIIIIZZ(this, cardAnimationEvent, GamePromoteCardMonitor.Status.CANCEL, "toolbar_or_card_widget_unload", null, null, null, null, 120);
            }
            this.LIZIZ = null;
        }
    }

    public static String LJI(Rect rect) {
        int i;
        int i2;
        int i3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        int i4 = 0;
        if (rect != null) {
            i = rect.left;
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append(',');
        if (rect != null) {
            i2 = rect.top;
        } else {
            i2 = 0;
        }
        sb.append(i2);
        sb.append(',');
        if (rect != null) {
            i3 = rect.right;
        } else {
            i3 = 0;
        }
        sb.append(i3);
        sb.append(',');
        if (rect != null) {
            i4 = rect.bottom;
        }
        sb.append(i4);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LIZJ = zBooleanValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beforeTheCardRequestShow skipShow: ");
        sb.append(bool);
        sb.append("  event: ");
        sb.append(this.LIZIZ);
        GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
        CardAnimationEvent cardAnimationEvent = this.LIZ.LJIILJJIL;
        if (cardAnimationEvent == null) {
            return;
        }
        CardAnimationEvent cardAnimationEvent2 = this.LIZIZ;
        if (cardAnimationEvent2 != null) {
            LJIIIIZZ(this, cardAnimationEvent2, GamePromoteCardMonitor.Status.WILL_NOT_SHOW, "last_event_not_callback", null, null, null, null, 120);
        }
        this.LIZIZ = cardAnimationEvent;
    }

    public final void LJIIIZ(CardAnimationEvent cardAnimationEvent) {
        C19647211n9 c19647211n9 = C19699211vX.P0;
        CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZ;
        String str = cardAnimationControllerPreView.LIZ;
        String str2 = cardAnimationControllerPreView.LIZIZ;
        c19647211n9.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19647211n9.LIZ(str, str2));
        if (!(c1627510sLSLJFF instanceof C19699211vX)) {
            c1627510sLSLJFF = null;
        }
        C19699211vX c19699211vX = (C19699211vX) c1627510sLSLJFF;
        if (c19699211vX != null) {
            c19699211vX.H0 = SystemClock.elapsedRealtime();
        }
        LJIIIIZZ(this, cardAnimationEvent, GamePromoteCardMonitor.Status.WILL_SHOW, null, null, null, null, null, 124);
        LJII(cardAnimationEvent, "tech will show", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportWillShowEvent skipShow: ");
        sb.append(this.LIZJ);
        sb.append("  event: ");
        sb.append(this.LIZIZ);
        GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
    }

    public final void LJ(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CardAnimationEvent cardAnimationEvent = this.LIZIZ;
        if (cardAnimationEvent != null) {
            LJIIIIZZ(this, cardAnimationEvent, GamePromoteCardMonitor.Status.WILL_NOT_SHOW, msg, Integer.valueOf(i), null, null, null, 112);
            LJII(cardAnimationEvent, "tech will not show", msg);
        }
        this.LIZIZ = null;
    }

    public static void LJII(CardAnimationEvent cardAnimationEvent, String str, String str2) {
        String type;
        String string;
        IntroduceShowType introduceShowType;
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            HashMap map = new HashMap();
            map.put("status", str);
            map.put("from", cardAnimationEvent.LJIIL);
            map.put(MiPushCommandMessage.KEY_REASON, str2);
            GameIntroduceCardItem gameIntroduceCardItem = cardAnimationEvent.LJI;
            String str3 = "";
            if (gameIntroduceCardItem == null || (introduceShowType = gameIntroduceCardItem.g) == null || (type = introduceShowType.getType()) == null) {
                type = "";
            }
            map.put("show_type", type);
            GameIntroduceCardItem gameIntroduceCardItem2 = cardAnimationEvent.LJI;
            if (gameIntroduceCardItem2 != null && (string = Integer.valueOf(gameIntroduceCardItem2.e).toString()) != null) {
                str3 = string;
            }
            map.put("introduce_type", str3);
            interfaceC19606011gV.reportFullLinkEvent(map);
        }
    }

    public static void LJIIJ(CardAnimationEvent cardAnimationEvent, String str, String str2) throws JSONException {
        ITrackService iTrackServiceLLLILZ;
        IntroduceShowType introduceShowType;
        String type;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("previous_page", "start_page");
        String str3 = "";
        jSONObject.put("previous_page_attr", "");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("current_page", "live_detail");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("show_time", cardAnimationEvent.LIZ());
        GameIntroduceCardItem gameIntroduceCardItem = cardAnimationEvent.LJI;
        if (gameIntroduceCardItem != null && (introduceShowType = gameIntroduceCardItem.g) != null && (type = introduceShowType.getType()) != null) {
            str3 = type;
        }
        jSONObject3.put("show_type", str3);
        jSONObject3.put("status", str);
        jSONObject3.put(MiPushCommandMessage.KEY_REASON, str2);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iTrackServiceLLLILZ = iGameCPService.LLLILZ()) != null) {
            iTrackServiceLLLILZ.sendLog("dygame_result_show", MapsKt__MapsKt.mapOf(TuplesKt.to("route", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), TuplesKt.to("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)), TuplesKt.to("product_type", "game_ad_request_result"), TuplesKt.to("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3))));
        }
    }

    @Override // X.InterfaceC19693511uc
    public final void LIZIZ(CardAnimationEvent event, CardAnimationEvent.State lastState, CardAnimationEvent.State curState) throws JSONException {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(lastState, "lastState");
        Intrinsics.checkNotNullParameter(curState, "curState");
        if (lastState.compareTo(curState) >= 0 || curState.ordinal() - lastState.ordinal() > 1) {
            if (!event.LJ) {
                return;
            }
            if (curState == CardAnimationEvent.State.EVENT_END) {
                if (!this.LIZ.LJFF()) {
                    LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.CANCEL, "toolbar_or_card_widget_unload", null, null, null, null, 120);
                    LJII(event, "tech cancel", "toolbar_or_card_widget_unload");
                    return;
                }
                GameIntroduceCardItem gameIntroduceCardItem = event.LJI;
                if (gameIntroduceCardItem != null && this.LIZ.LIZ(gameIntroduceCardItem) != ShowCardResult.SUCCESS) {
                    ShowCardResult showCardResultLIZ = this.LIZ.LIZ(gameIntroduceCardItem);
                    if (gameIntroduceCardItem.e == IntroduceCardType.RESERVE.getType()) {
                        GameOrderMonitor.LIZ.LJ(GameOrderMonitor.OrderCardSource.ENTER_ROOM, showCardResultLIZ);
                    }
                    LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.CANCEL, showCardResultLIZ.getMsg(), null, null, null, null, 120);
                    LJII(event, "tech cancel", showCardResultLIZ.getMsg());
                    LJIIJ(event, "fail", "other");
                    return;
                }
                if (this.LIZ.LJIJ.booleanValue() && !C11TX.LIZ()) {
                    LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.CANCEL, "app_not_in_the_foreground", null, null, null, null, 120);
                    LJII(event, "tech cancel", "app_not_in_the_foreground");
                    return;
                }
                if (this.LIZ.LJIIIZ()) {
                    LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.CANCEL, "user_clear_screen", null, null, null, null, 120);
                    LJII(event, "tech cancel", "user_clear_screen");
                    return;
                }
                if (event.LJIJI) {
                    LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.CANCEL, "user_room_change", null, null, null, null, 120);
                    LJII(event, "tech cancel", "user_room_change");
                    return;
                }
                if (System.currentTimeMillis() - event.LJII >= C19702911w8.LIZ.getValue().LIZ()) {
                    if (!event.LJIIZILJ) {
                        LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.FAIL, "height_callback_failed", null, null, null, null, 120);
                        LJII(event, "tech fail", "height_callback_failed");
                        LJIIJ(event, "fail", "height_callback_failed");
                        return;
                    } else {
                        LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.CANCEL, "last_event_execute_time_too_long", null, null, null, null, 120);
                        LJII(event, "tech cancel", "last_event_execute_time_too_long");
                        return;
                    }
                }
                if (event.LJIJ) {
                    LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.CANCEL, "user_exit_room_status_exception", null, null, null, null, 120);
                    LJII(event, "tech cancel", "user_exit_room_status_exception");
                    return;
                } else if (this.LIZ.LIZJ() == null || event.LJI == null) {
                    LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.FAIL, "other", null, null, null, null, 120);
                    LJII(event, "tech fail", "other");
                    LJIIJ(event, "fail", "other");
                    return;
                }
            }
        }
        int i = C19701111vq.LIZ[curState.ordinal()];
        if (i != 1) {
            if (i == 2 && event.LJ) {
                LJIIJ(event, "success", "");
                return;
            }
            return;
        }
        if (!event.LJ) {
            return;
        }
        LJIIIIZZ(this, event, GamePromoteCardMonitor.Status.END, null, null, null, null, null, 124);
        InterfaceC19700111vg interfaceC19700111vgLIZJ = this.LIZ.LIZJ();
        if (interfaceC19700111vgLIZJ == null || (view = interfaceC19700111vgLIZJ.getView()) == null) {
            return;
        }
        C19699311vY.LJ(view, this.LIZ, new ALambdaS262S0300000_39(view, this, event, 16));
    }

    public static void LJIIIIZZ(C19699111vW c19699111vW, CardAnimationEvent cardAnimationEvent, GamePromoteCardMonitor.Status status, String str, Integer num, String str2, String str3, String str4, int i) {
        IntroduceShowType introduceShowType;
        String type;
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        Integer num2 = num;
        String str8 = str;
        String str9 = "";
        if ((i & 4) != 0) {
            str8 = "";
        }
        if ((i & 8) != 0) {
            num2 = -1;
        }
        if ((i & 16) != 0) {
            str7 = "";
        }
        if ((i & 32) != 0) {
            str6 = "";
        }
        if ((i & 64) != 0) {
            str5 = "";
        }
        c19699111vW.getClass();
        String str10 = cardAnimationEvent.LIZJ;
        int i2 = cardAnimationEvent.LIZLLL;
        String strLIZ = cardAnimationEvent.LIZ();
        GameIntroduceCardItem gameIntroduceCardItem = cardAnimationEvent.LJI;
        if (gameIntroduceCardItem != null && (introduceShowType = gameIntroduceCardItem.g) != null && (type = introduceShowType.getType()) != null) {
            str9 = type;
        }
        CardAnimationControllerPreView cardAnimationControllerPreView = c19699111vW.LIZ;
        GamePromoteCardMonitor.LIZ(str10, i2, strLIZ, str9, status, str8, num2, str7, str6, str5, cardAnimationControllerPreView.LIZJ, cardAnimationControllerPreView.LIZ, cardAnimationControllerPreView.LIZIZ);
    }
}
