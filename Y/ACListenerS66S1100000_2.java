package Y;

import X.C04YG;
import X.C1162004Zr;
import X.C1298460jmj;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C639220OvV;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.BroadcastCastManager;
import com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.teen.profile.editprofile.TeenProfileCompletedActivity;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ACListenerS66S1100000_2 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS66S1100000_2(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$1(ACListenerS66S1100000_2 aCListenerS66S1100000_2, DialogInterface dialogInterface, int i) {
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        Context context = ((StartLiveWidgetBase) aCListenerS66S1100000_2.l1).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        iBaseBrowserService.buildFullScreenWebPage(context, aCListenerS66S1100000_2.s0).setTitle(((StartLiveWidgetBase) aCListenerS66S1100000_2.l1).getContext().getResources().getString(R.string.__res_0x7f1190ec)).setHideNavBar(true).jump();
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS66S1100000_2 aCListenerS66S1100000_2, DialogInterface dialogInterface, int i) {
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("if_back", 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_profile_collection_cancel_check", mapBuilder);
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("if_select_gender", ((TeenProfileCompletedActivity) aCListenerS66S1100000_2.l1).s);
        eventMapBuilderNewBuilder2.appendParam("if_select_age", ((TeenProfileCompletedActivity) aCListenerS66S1100000_2.l1).v4());
        eventMapBuilderNewBuilder2.appendParam("cancel_method", aCListenerS66S1100000_2.s0);
        ((TeenProfileCompletedActivity) aCListenerS66S1100000_2.l1).getClass();
        eventMapBuilderNewBuilder2.appendParam("page_type", 1);
        eventMapBuilderNewBuilder2.appendParam("enter_from", ((TeenProfileCompletedActivity) aCListenerS66S1100000_2.l1).q);
        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
        Intrinsics.checkNotNull(mapBuilder2);
        c1298460jmj.onEvent("teen_profile_collection_cancel", mapBuilder2);
        ((TeenProfileCompletedActivity) aCListenerS66S1100000_2.l1).finish();
    }

    public static final void onClick$0(ACListenerS66S1100000_2 aCListenerS66S1100000_2, DialogInterface dialogInterface, int i) {
        Room value;
        String idString;
        String idStr;
        String str;
        int i2;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        User owner;
        InterfaceC1162204Zt<Room> room;
        dialogInterface.dismiss();
        ((BroadcastCastManager) aCListenerS66S1100000_2.l1).LJI();
        BroadcastCastManager broadcastCastManager = (BroadcastCastManager) aCListenerS66S1100000_2.l1;
        String str2 = aCListenerS66S1100000_2.s0;
        broadcastCastManager.getClass();
        C04YG c04yg = RoomContext.R9;
        LiveMode value2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[6];
        if (value != null && (owner = value.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(idString));
        if (value != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(idStr));
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL2.Yl1()) != null) {
            value2 = interfaceC1702306eoYl1.getValue();
        }
        pairArr[2] = TuplesKt.to("live_type", C1162004Zr.LIZ(value2));
        if (currentScene == 0) {
            str = "single";
        } else {
            str = "multi";
        }
        pairArr[3] = TuplesKt.to("cast_scene", str);
        pairArr[4] = TuplesKt.to("close_from", str2);
        C639220OvV c639220OvV = broadcastCastManager.b;
        if (c639220OvV != null) {
            i2 = c639220OvV.LIZ;
        } else {
            i2 = 0;
        }
        pairArr[5] = TuplesKt.to("cast_biz_value", C1162004Zr.LIZIZ(i2));
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_screenprojection_end_popup_click", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class);
    }
}
