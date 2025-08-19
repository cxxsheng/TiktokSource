package X;

import Y.ACListenerS17S0200000_3;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.message.model.RoomTicketMessage;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket.PaidLiveTicketSaleCardWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1877607Gx {
    public final View LIZ;
    public InterfaceC1877807Gz LIZIZ;
    public final View LIZJ;
    public final AutoFallbackHybridComponentContainer LIZLLL;

    public C1877607Gx(DataCenter dataCenter, final RoomTicketMessage cardInfo, View cardView, PaidLiveTicketSaleCardWidget paidLiveTicketSaleCardWidget) {
        Room room;
        boolean z;
        String str;
        Object obj;
        Map<String, String> map;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        String ownerUserIdString;
        String string;
        String ownerUserIdString2;
        String string2;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.LIZ = cardView;
        this.LIZIZ = paidLiveTicketSaleCardWidget;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.mre);
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = (AutoFallbackHybridComponentContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.kwq);
        this.LIZLLL = autoFallbackHybridComponentContainer;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS17S0200000_3(this, cardInfo, 49));
        }
        if (autoFallbackHybridComponentContainer != null) {
            autoFallbackHybridComponentContainer.setListener(new InterfaceC1876807Gp() { // from class: X.07Gy
                @Override // X.InterfaceC1876807Gp
                public final void onTouchDown() {
                    InterfaceC1877807Gz interfaceC1877807Gz = this.LIZ.LIZIZ;
                    if (interfaceC1877807Gz != null) {
                        interfaceC1877807Gz.N1(cardInfo);
                    }
                }
            });
        }
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        } else {
            room = null;
        }
        Pair[] pairArr = new Pair[12];
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        Intrinsics.checkNotNullExpressionValue(filter, "getFilter(...)");
        Map<String, String> map2 = filter.getMap();
        String creativeId = LiveAdLog.inst().getCreativeId();
        if (creativeId != null && creativeId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z || !map2.containsKey("enter_from_ad_type") || TextUtils.isEmpty(map2.get("enter_from_ad_type")) ? (str = map2.get("enter_from_merge")) == null : !((str = map2.get("enter_from_ad_type")) != null || (str = map2.get("enter_from_merge")) != null)) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from_merge", str);
        pairArr[1] = TuplesKt.to("enter_method", Mob.CC.getValue("enter_method", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class)));
        pairArr[2] = TuplesKt.to("action_type", Mob.CC.getValue("action_type", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class)));
        pairArr[3] = TuplesKt.to("room_id", (room == null || (string2 = Long.valueOf(room.getRoomId()).toString()) == null) ? "" : string2);
        pairArr[4] = TuplesKt.to("anchor_id", (room == null || (ownerUserIdString2 = room.getOwnerUserIdString()) == null) ? "" : ownerUserIdString2);
        pairArr[5] = TuplesKt.to("from_content_id", (room == null || (string = Long.valueOf(room.getRoomId()).toString()) == null) ? "" : string);
        if (room != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            str2 = ownerUserIdString;
        }
        pairArr[6] = TuplesKt.to("from_author_id", str2);
        pairArr[7] = TuplesKt.to("from_content_type", "live");
        String str3 = ProfileManager.VERSION;
        pairArr[8] = TuplesKt.to("is_carry_paidlive", ProfileManager.VERSION);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (!((roomContextLIZLLL == null || (interfaceC1162204ZtLJI = roomContextLIZLLL.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) ? false : true)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[9] = TuplesKt.to("if_clear_mode", obj);
        pairArr[10] = TuplesKt.to("is_paidlive", C07NN.LIZLLL(dataCenter).ch() ? str3 : "0");
        pairArr[11] = TuplesKt.to("live_reason", Mob.CC.getValue("live_reason", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class)));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1704906fE.LJI().LJJ(dataCenter, mapMutableMapOf);
        C07U5 c07u5Rg = C07NN.LIZLLL(dataCenter).rg(PaidSceneEnum.PAID_ROOM);
        if (c07u5Rg != null && (map = c07u5Rg.f1259t) != null) {
            mapMutableMapOf.putAll(map);
        }
        if (autoFallbackHybridComponentContainer != null) {
            autoFallbackHybridComponentContainer.setParams(mapMutableMapOf);
            autoFallbackHybridComponentContainer.LIZ(cardInfo.cardUrl);
        }
    }
}
