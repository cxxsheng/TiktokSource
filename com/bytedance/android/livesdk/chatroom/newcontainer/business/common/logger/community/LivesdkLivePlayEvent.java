package com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.community;

import X.C1124404Lf;
import X.C1756906nc;
import X.C1884107Jk;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C277790Anu;
import X.C281260AtV;
import X.C920930Zxo;
import X.C921040Zxz;
import X.InterfaceC1876707Go;
import X.InterfaceC281700AuD;
import android.text.TextUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivesdkLivePlayEvent extends AbsLiveRoomLoggerEvent {
    public static String LJIIJ = "";
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public int LJI;
    public C281260AtV LJII;
    public String LJIIIIZZ;
    public final Map<String, String> LJIIIZ;

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIJJI() {
        this.LJFF = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0a62  */
    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 2870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.community.LivesdkLivePlayEvent.LJFF(boolean, boolean, boolean):void");
    }

    public final void LJIILJJIL(Map<String, String> map) {
        String str;
        String string = LIZIZ().getString("click_order", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!TextUtils.isEmpty(string)) {
            LJIIJ = string;
        }
        HashMap map2 = (HashMap) map;
        map2.put("click_order", LJIIJ);
        DataCenter dataCenter = this.LIZIZ.LJI;
        String strCreateBtmId = null;
        if (dataCenter != null) {
            str = (String) dataCenter.get("draw_order", "");
        } else {
            str = null;
        }
        C921040Zxz.LIZ("draw_order", str, map);
        C921040Zxz.LIZ("draw_order", LIZIZ().getString("draw_order", ""), map);
        C921040Zxz.LIZ("outflow_order", LIZIZ().getString("outflow_order", ""), map);
        C921040Zxz.LIZ("tab_id", LIZIZ().getString("tab_id", ""), map);
        C921040Zxz.LIZ("resource_id", LIZIZ().getString("resource_id", ""), map);
        C921040Zxz.LIZ("entrance_type", LIZIZ().getString("entrance_type", ""), map);
        C921040Zxz.LIZ("preview_extra_info_amt", LIZIZ().getString("preview_extra_info_amt", ""), map);
        map2.putAll(this.LJIIIZ);
        if (!TextUtils.isEmpty(LIZIZ().getString("livesdk_live_play_btm_id", "")) && C1124404Lf.LIZ.getValue().booleanValue()) {
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iMiddlewareHostBusiness != null) {
                strCreateBtmId = iMiddlewareHostBusiness.createBtmId(LIZIZ().getString("livesdk_live_play_btm_id", ""), this.LIZ.LIZJ.get());
            }
            C921040Zxz.LIZ("btm_id", strCreateBtmId, map);
        }
    }

    public final void LJIILLIIL(Map<String, String> map) {
        C921040Zxz.LIZ("vs_session_id", LIZIZ().getString("vs_session_id", ""), map);
        if (LIZ().getBoolean("vs_highlight_play", false)) {
            ((HashMap) map).put("is_bubble", ProfileManager.VERSION);
        }
        C921040Zxz.LIZ("bubble_title", LIZ().getString("vs_highlight_play_from_tips_title", ""), map);
        C921040Zxz.LIZ("highlight_id", LIZ().getString("vs_highlight_play_from_id", ""), map);
        if (C1884107Jk.LIZIZ(this.LIZ.LJ)) {
            HashMap map2 = new HashMap();
            map2.put("is_vr_machine", VrUtils.LJIIJJI(this.LIZIZ.LJI));
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI != null) {
                interfaceC1876707GoLJIIJJI.LJJ(this.LIZIZ.LJI, map2);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_machine_play", map2, Room.class, new C274780Aj3(), LiveShareLog.class);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_content_play", null, Room.class, new C274780Aj3(), LiveShareLog.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(java.util.Map<java.lang.String, java.lang.String> r15) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.community.LivesdkLivePlayEvent.LJIILL(java.util.Map):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivesdkLivePlayEvent(C920930Zxo liveRoomLoggerV2, RoomSession session) {
        super(liveRoomLoggerV2, session);
        Intrinsics.checkNotNullParameter(liveRoomLoggerV2, "liveRoomLoggerV2");
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 362));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 361));
        this.LJIIIIZZ = "";
        this.LJIIIZ = new HashMap();
    }

    public static String LJIILIIL(Room room, String str) {
        StreamUrl streamUrl;
        List<LiveCoreSDKData.Quality> arrayList;
        if (room == null || (streamUrl = room.getStreamUrl()) == null || streamUrl.getQualityList() == null) {
            return "";
        }
        if (TextUtils.isEmpty(str)) {
            InterfaceC281700AuD interfaceC281700AuD = C277790Anu.LIZIZ().LIZ;
            if (interfaceC281700AuD == null) {
                str = "";
            } else {
                str = interfaceC281700AuD.getDefinition();
            }
            Intrinsics.checkNotNullExpressionValue(str, "getDefinition(...)");
        }
        StreamUrl streamUrl2 = room.getStreamUrl();
        if (streamUrl2 == null || (arrayList = streamUrl2.getQualityList()) == null) {
            arrayList = new ArrayList<>();
        }
        for (LiveCoreSDKData.Quality quality : arrayList) {
            if (quality != null && quality.name != null && Intrinsics.areEqual(quality.name, str)) {
                String resolution = quality.resolution;
                Intrinsics.checkNotNullExpressionValue(resolution, "resolution");
                return resolution;
            }
        }
        return "";
    }

    public static void LJIIZILJ(int i, Room room, Map map) {
        List<Long> list;
        List<Long> list2;
        List<Long> list3;
        LinkMicBattleSetting linkMicBattleSetting;
        if (room == null) {
            return;
        }
        if (i == 1) {
            HashMap map2 = (HashMap) map;
            map2.put("room_link_status", "individual_pvp");
            RoomLinkInfo linkMicInfo = room.getLinkMicInfo();
            if (linkMicInfo != null && (linkMicBattleSetting = linkMicInfo.battleSetting) != null && linkMicBattleSetting.finished == 1) {
                map2.put("room_link_status", "connection");
            }
            LinkerDetail linkerDetail = room.linkerDetail;
            if (linkerDetail != null && (list3 = linkerDetail.playModes) != null && list3.contains(30L)) {
                map2.put("room_link_status", "pve");
                return;
            }
            return;
        }
        if (i != 7) {
            return;
        }
        HashMap map3 = (HashMap) map;
        map3.put("room_link_status", "connection");
        LinkerDetail linkerDetail2 = room.linkerDetail;
        if (linkerDetail2 != null && (list2 = linkerDetail2.playModes) != null && list2.contains(15L)) {
            map3.put("room_link_status", "team_pvp");
            return;
        }
        LinkerDetail linkerDetail3 = room.linkerDetail;
        if (linkerDetail3 == null || (list = linkerDetail3.playModes) == null || !list.contains(3L)) {
            return;
        }
        map3.put("room_link_status", "individual_pvp");
    }
}
