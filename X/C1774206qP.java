package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06qP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1774206qP extends C1904207Rd {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1774206qP() {
        Boolean boolLIZ = LivePluginProperties.LIVE_SETTING_ANCHOR_GIFT_OPEN_VALUE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        super(boolLIZ.booleanValue(), false, true, "主播侧展示礼物特效", null, null, 106);
    }

    @Override // X.C1904207Rd
    public final void LJ() {
        String idStr;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        InterfaceC1162204Zt<Room> room;
        Room value;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        C04YG c04yg = RoomContext.R9;
        LiveMode value2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[1] = TuplesKt.to("room_id", idStr);
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL2.Yl1()) != null) {
            value2 = interfaceC1702306eoYl1.getValue();
        }
        pairArr[2] = TuplesKt.to("live_type", C0C7G.LIZ(value2));
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_gift_effect_setting_show", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        String idStr;
        String str;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        C04YG c04yg = RoomContext.R9;
        LiveMode value3 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value2 = interfaceC1162704ZyYl1.getValue()) != null) {
            value2.lambda$put$1("cmd_toggle_gift_video_view", Boolean.valueOf(z));
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SETTING_ANCHOR_GIFT_OPEN_VALUE;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[1] = TuplesKt.to("room_id", idStr);
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL3.Yl1()) != null) {
            value3 = interfaceC1702306eoYl1.getValue();
        }
        pairArr[2] = TuplesKt.to("live_type", C0C7G.LIZ(value3));
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        pairArr[3] = TuplesKt.to("selection", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_gift_effect_setting_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }
}
