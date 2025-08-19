package X;

import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.log.PaidRoomTeaLogAbility$commonLogDataInject$1;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07O5, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07O5 extends AbstractC1894907No {
    public final IPaidSceneScope a;
    public final String b;
    public final HashMap<String, String> c;

    public String LIZIZ() {
        return this.b;
    }

    @Override // X.InterfaceC1910507To
    public final Map<String, String> getMobExtra() {
        return this.c;
    }

    public final PaidLiveData LIZJ() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
            return value.paidLiveData;
        }
        return null;
    }

    public final Room LIZLLL() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
            return interfaceC1162204ZtLIZIZ.getValue();
        }
        return null;
    }

    public final String LIZ() {
        InterfaceC1162204Zt<Integer> cleanMode;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (cleanMode = roomContext.getCleanMode()) != null && cleanMode.getValue().intValue() == 3) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public String Ei0() {
        boolean z;
        PaidSceneState paidSceneStateLIZIZ = this.a.getSceneContext().il1().getValue().LIZIZ();
        PaidLiveData paidLiveDataLIZJ = LIZJ();
        if (paidLiveDataLIZJ != null && paidLiveDataLIZJ.viewRight == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        PaidLiveData paidLiveDataLIZJ2 = LIZJ();
        if (paidLiveDataLIZJ2 != null && paidLiveDataLIZJ2.viewRight == 9) {
            return "vmember";
        }
        if (z2) {
            return "regular";
        }
        if (!paidSceneStateLIZIZ.isTempWatching()) {
            if (paidSceneStateLIZIZ.isTempWatchEnd()) {
                return "try_end";
            }
            if (paidSceneStateLIZIZ.hasBuyTicket()) {
                return "regular";
            }
        }
        return "try";
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public void wH0() {
        AbstractC1816306xC abstractC1816306xC;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter instanceof C921690Zz2) {
            abstractC1816306xC = (AbstractC1816306xC) filter;
        } else {
            abstractC1816306xC = null;
        }
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
            if (abstractC1816306xC != null) {
                if (value.getId() == 0) {
                    return;
                }
                if (value.isPaidRoom()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                String strEi0 = Ei0();
                Map<String, String> map = abstractC1816306xC.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                map.put("is_paidlive", str);
                Map<String, String> map2 = abstractC1816306xC.LIZ;
                Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
                map2.put("watch_paidlive_status", strEi0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateDataToFilter to Filter: is_paid_live:");
                sb.append(str);
                sb.append(", watch_status=");
                sb.append(strEi0);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALogger.i(LIZIZ(), msg);
            }
            wq0(null);
        }
    }

    @Override // X.InterfaceC1910507To
    public void Pk1() {
        String str;
        String str2;
        String str3;
        String str4;
        Long lValueOf;
        String ownerUserIdString;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLJI;
        if (this.a.getPaidSceneViewEntry().isInRoom()) {
            str = "livesdk_live_paidlive_tryend_show";
        } else if (this.a.getPaidSceneViewEntry().isPreview()) {
            str = "livesdk_live_window_paidlive_tryend_show";
        } else {
            str = "";
        }
        if (!this.a.getPaidSceneViewEntry().isInRoom() && this.a.getPaidSceneViewEntry().isPreview()) {
            str2 = "paidlive_window_tryend_card";
        } else {
            str2 = "paidlive_live_tryend_card";
        }
        HashMap map = new HashMap();
        LJFF(map);
        map.put("ticket_sku_id", ProfileManager.VERSION);
        map.put("buyticket_module_form", str2);
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLJI = roomContext.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("if_clear_mode", str3);
        map.put("ticket_entrance", str2);
        map.put("entrance_form", str2);
        map.put("paid_scene_entry", this.a.getPaidSceneViewEntry().name());
        if (!this.a.getPaidSceneViewEntry().isPreview()) {
            str4 = "live";
        } else {
            str4 = "live_cell";
        }
        map.put("request_page", str4);
        Room roomLIZLLL = LIZLLL();
        if (roomLIZLLL != null) {
            map.put("from_content_id", String.valueOf(roomLIZLLL.getRoomId()));
            map.put("from_author_id", roomLIZLLL.getOwnerUserIdString());
            map.put("from_content_type", "live");
        }
        Room roomLIZLLL2 = LIZLLL();
        map.put("is_paidlive", ProfileManager.VERSION);
        String ownerUserIdString2 = null;
        if (roomLIZLLL2 != null) {
            lValueOf = Long.valueOf(roomLIZLLL2.getId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", String.valueOf(lValueOf));
        if (roomLIZLLL2 != null) {
            ownerUserIdString = roomLIZLLL2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map.put("anchor_id", String.valueOf(ownerUserIdString));
        if (roomLIZLLL2 != null && roomLIZLLL2.isMergeVSRoom()) {
            LiveVSLog.p.getClass();
            map.putAll(C930870aDq.LIZIZ(roomLIZLLL2).LIZ());
        }
        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), map);
        for (Map.Entry<String, String> entry : this.c.entrySet()) {
            if (entry.getValue().length() > 0) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        CharSequence charSequence = (CharSequence) map.get("action_type");
        if (charSequence == null || charSequence.length() == 0) {
            map.put("action_type", "click");
        }
        CharSequence charSequence2 = (CharSequence) map.get("anchor_id");
        if (charSequence2 == null || charSequence2.length() == 0) {
            if (roomLIZLLL2 != null) {
                ownerUserIdString2 = roomLIZLLL2.getOwnerUserIdString();
            }
            map.put("anchor_id", String.valueOf(ownerUserIdString2));
        }
        map.putAll(this.a.getSceneContext().f1259t);
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TEMP_WATCH_END, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
        C2359291HGy.LIZLLL().sendLog(str, map, Room.class, C274780Aj3.class, LiveAdLog.class);
        C2359291HGy.LIZLLL().sendLog("livesdk_paidlive_buyticket_module_show", map, Room.class, C274780Aj3.class, LiveAdLog.class);
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public final void nn(Map<String, String> map) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new PaidRoomTeaLogAbility$commonLogDataInject$1("ce_data_inj_pre_request", this, map));
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public final void pP0(Map<String, String> map) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new PaidRoomTeaLogAbility$commonLogDataInject$1("ce_data_inj_request_result", this, map));
    }

    @Override // X.InterfaceC1910507To
    public final void NU(Map<String, String> mob) throws JSONException {
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.c.clear();
        this.c.putAll(mob);
        if (this.a.getPaidSceneViewEntry().isPreview()) {
            JSONObject jSONObject = this.a.getSceneContext().u;
            String str = this.c.get("request_id");
            if (str != null) {
                jSONObject.put("request_id", str);
            }
        }
    }

    public C07O5(IPaidSceneScope scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidRoomTeaLogAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scene.getSceneEnum());
        sb.append("][");
        sb.append(scene.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = new HashMap<>();
    }

    public final void LJFF(Map<String, String> map) {
        Long lValueOf;
        Long lMo328getMaxViewDuration;
        String ticketCategoryLogStr;
        Long lValueOf2;
        String ownerUserIdString;
        Long lValueOf3;
        PaidLiveData paidLiveData;
        ITicketData ticketSession;
        PaidLiveData paidLiveData2;
        ITicketData ticketSession2;
        PaidLiveData paidLiveData3;
        ITicketData ticketSession3;
        TicketData ticketInfo;
        PaidLiveData paidLiveData4;
        PaidLiveData paidLiveData5;
        ITicketData ticketSession4;
        Room roomLIZLLL = LIZLLL();
        String title = null;
        if (roomLIZLLL != null && (paidLiveData5 = roomLIZLLL.paidLiveData) != null && (ticketSession4 = paidLiveData5.getTicketSession()) != null) {
            lValueOf = Long.valueOf(ticketSession4.getTicketId());
        } else {
            lValueOf = null;
        }
        HashMap map2 = (HashMap) map;
        map2.put("ticket_id", String.valueOf(lValueOf));
        Room roomLIZLLL2 = LIZLLL();
        if (roomLIZLLL2 != null && (paidLiveData4 = roomLIZLLL2.paidLiveData) != null) {
            lMo328getMaxViewDuration = paidLiveData4.mo328getMaxViewDuration();
        } else {
            lMo328getMaxViewDuration = null;
        }
        map2.put("try_duration", String.valueOf(lMo328getMaxViewDuration));
        Room roomLIZLLL3 = LIZLLL();
        if (roomLIZLLL3 == null || (ticketInfo = roomLIZLLL3.getTicketInfo()) == null || (ticketCategoryLogStr = ticketInfo.getTicketCategoryLogStr()) == null) {
            ticketCategoryLogStr = "";
        }
        map2.put("ticket_type", ticketCategoryLogStr);
        map2.put("paidcontent_type", "liveshow_ticket");
        Room roomLIZLLL4 = LIZLLL();
        if (roomLIZLLL4 != null && (paidLiveData3 = roomLIZLLL4.paidLiveData) != null && (ticketSession3 = paidLiveData3.getTicketSession()) != null) {
            lValueOf2 = Long.valueOf(ticketSession3.getTicketId());
        } else {
            lValueOf2 = null;
        }
        map2.put("paidcontent_id", String.valueOf(lValueOf2));
        Room roomLIZLLL5 = LIZLLL();
        if (roomLIZLLL5 != null) {
            ownerUserIdString = roomLIZLLL5.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map2.put("paidcontent_author_id", String.valueOf(ownerUserIdString));
        Room roomLIZLLL6 = LIZLLL();
        if (roomLIZLLL6 != null && (paidLiveData2 = roomLIZLLL6.paidLiveData) != null && (ticketSession2 = paidLiveData2.getTicketSession()) != null) {
            lValueOf3 = Long.valueOf(ticketSession2.getTicketId());
        } else {
            lValueOf3 = null;
        }
        map2.put("spu_id", String.valueOf(lValueOf3));
        Room roomLIZLLL7 = LIZLLL();
        if (roomLIZLLL7 != null && (paidLiveData = roomLIZLLL7.paidLiveData) != null && (ticketSession = paidLiveData.getTicketSession()) != null) {
            title = ticketSession.getTitle();
        }
        map2.put("spu_name", String.valueOf(title));
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public final void wq0(Map<String, String> map) {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        String str;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
            String strEi0 = Ei0();
            Map<String, C2556109tE> privilegeInfo = value.getPrivilegeInfo();
            if (privilegeInfo != null && (!privilegeInfo.isEmpty())) {
                Iterator<C2556109tE> it = privilegeInfo.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        C2513809mP c2513809mP = it.next().d;
                        if (c2513809mP != null && c2513809mP.b == 0) {
                            str = "not_paid";
                            break;
                        }
                    } else {
                        str = "paid";
                        break;
                    }
                }
            } else {
                str = "none";
            }
            Map<String, String> map2 = this.a.getSceneContext().f1259t;
            map2.put("watch_paidlive_status", strEi0);
            map2.put("privilege_status", str);
            if (map != null) {
                map2.putAll(map);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCommonExtra: watch_status=");
            sb.append(strEi0);
            sb.append(", privilege_status=");
            sb.append(str);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALogger.i(LIZIZ(), msg);
        }
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public void CH0(long j, Map map) {
        String str;
        String str2;
        Map map2;
        if (j <= 0) {
            return;
        }
        Room room = DataCenterExtensionsKt.room(this.a.getPaidScopeDataProvider().getDataCenter());
        if (this.a.getPaidSceneViewEntry().isPreview()) {
            str = "livesdk_live_window_paidlive_tryend_duration";
        } else {
            str = "livesdk_live_paidlive_tryend_duration";
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map3 = new HashMap();
        map3.put("duration", String.valueOf(j));
        map3.put("is_paidlive", ProfileManager.VERSION);
        map3.put("action_type", "click");
        LJFF(map3);
        map3.put("anchor_id", room.getOwnerUserIdString());
        map3.put("room_id", String.valueOf(room.getId()));
        if (this.a.getSceneContext().al1().getValue().hasFullRight()) {
            PaidLiveData paidLiveData = room.paidLiveData;
            if (paidLiveData != null && paidLiveData.viewRight == 9) {
                str2 = "vmember";
            } else {
                str2 = "regular";
            }
        } else {
            str2 = "try";
        }
        map3.put("watch_paidlive_status", str2);
        if (room.isMergeVSRoom()) {
            LiveVSLog.p.getClass();
            map3.putAll(C930870aDq.LIZIZ(room).LIZ());
        }
        for (Map.Entry<String, String> entry : this.c.entrySet()) {
            if (entry.getValue().length() > 0) {
                map3.put(entry.getKey(), entry.getValue());
            }
        }
        if (map != null && (map2 = MapsKt__MapsKt.toMap(map)) != null) {
            map3.putAll(map2);
        }
        map3.putAll(this.a.getSceneContext().f1259t);
        iLiveLoggerLIZLLL.sendLog(str, map3, Room.class, C274780Aj3.class, LiveAdLog.class);
        if (this.a.getPaidSceneViewEntry().isPreview()) {
            this.a.getSceneContext().cl1().setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1910507To
    public void ke1(String ticketEntrance, Map<String, String> extraMap) throws JSONException {
        Long lValueOf;
        Room roomLIZLLL;
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        String ownerUserIdString = null;
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TICKET_BUTTON_CLICK, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_entrance", ticketEntrance)), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        LJFF(map);
        map.put("buyticket_module_form", ticketEntrance);
        map.put("if_clear_mode", LIZ());
        map.put("is_paidlive", ProfileManager.VERSION);
        Room roomLIZLLL2 = LIZLLL();
        String idString = null;
        if (roomLIZLLL2 != null) {
            lValueOf = Long.valueOf(roomLIZLLL2.getId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", String.valueOf(lValueOf));
        Room roomLIZLLL3 = LIZLLL();
        if (roomLIZLLL3 != null) {
            ownerUserIdString = roomLIZLLL3.getOwnerUserIdString();
        }
        map.put("anchor_id", String.valueOf(ownerUserIdString));
        map.put("ticket_entrance", ticketEntrance);
        Room roomLIZLLL4 = LIZLLL();
        if (roomLIZLLL4 != null) {
            map.put("from_content_id", String.valueOf(roomLIZLLL4.getRoomId()));
            map.put("from_author_id", roomLIZLLL4.getOwnerUserIdString());
            map.put("from_content_type", "live");
        }
        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), map);
        for (Map.Entry<String, String> entry : this.c.entrySet()) {
            if (entry.getValue().length() > 0) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        map.putAll(extraMap);
        CharSequence charSequence = (CharSequence) map.get("action_type");
        if (charSequence == null || charSequence.length() == 0) {
            map.put("action_type", "click");
        }
        map.putAll(this.a.getSceneContext().f1259t);
        iLiveLoggerLIZLLL.sendLog("livesdk_paidlive_buyticket_module_click", map, Room.class, C274780Aj3.class, LiveAdLog.class);
        String creativeId = LiveAdLog.inst().getCreativeId();
        if (creativeId != null && creativeId.length() != 0 && (roomLIZLLL = LIZLLL()) != null) {
            HashMap map2 = new HashMap();
            map2.put("value", LiveAdLog.inst().getCreativeId());
            map2.put("log_extra", LiveAdLog.inst().getLogExtra());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_id", roomLIZLLL.getIdStr());
            IUser iUserAuthor = roomLIZLLL.author();
            if (iUserAuthor != null) {
                idString = iUserAuthor.getIdString();
            }
            jSONObject.put("anchor_id", idString);
            jSONObject.put("ticket_session_id", String.valueOf(NewPaidLiveUtils.LIZ.LJIJJLI(0L, this.a.getPaidScopeDataProvider().getDataCenter())));
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.put("refer", "tryend_card");
            extraObtain.putAdExtra(jSONObject);
            extraObtain.putAll(map2);
            iLiveDouPlusService.logEvent(true, "live_ad", "tryend_card_click", extraObtain.map());
        }
    }
}
