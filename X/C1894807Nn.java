package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1894807Nn extends AbstractC1894907No {
    public final IPaidSceneScope a;
    public final String b;
    public final HashMap<String, String> c;
    public Function0<Unit> d;

    public String LIZJ() {
        return this.b;
    }

    @Override // X.InterfaceC1910507To
    public final Map<String, String> getMobExtra() {
        return this.c;
    }

    public final DataCenter getDataCenter() {
        return this.a.getPaidScopeDataProvider().getDataCenter();
    }

    public final String LIZIZ() {
        IMainEpisode iMainEpisodeLIZLLL = LIZLLL();
        if (iMainEpisodeLIZLLL != null && iMainEpisodeLIZLLL.isPaidCameraReplay()) {
            return "live_machine_tryend_card";
        }
        IMainEpisode iMainEpisodeLIZLLL2 = LIZLLL();
        if (iMainEpisodeLIZLLL2 != null && iMainEpisodeLIZLLL2.isPrivilegeCameraReplay()) {
            return "live_machine_tryend_card";
        }
        return "paidlive_live_tryend_card";
    }

    public final IMainEpisode LIZLLL() {
        Episode episodeInvoke = this.a.getPaidScopeDataProvider().getEpisode().invoke();
        if (episodeInvoke != null) {
            return (IMainEpisode) episodeInvoke.castToOrNull(IMainEpisode.class);
        }
        return null;
    }

    public final ReplayPaidInfo LJFF() {
        ReplayPaidInfo replayPaidInfo;
        IMainEpisode iMainEpisodeLIZLLL = LIZLLL();
        if (iMainEpisodeLIZLLL == null || (replayPaidInfo = iMainEpisodeLIZLLL.getReplayPaidInfo()) == null) {
            return this.a.getPaidScopeDataProvider().getReplayPaidInfo();
        }
        return replayPaidInfo;
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public final void M81() {
        InterfaceC1894107Ng interfaceC1894107NgLJFF;
        if ((this.a.getSceneEnum() == PaidSceneEnum.PAID_REPLAY_CAMERA || this.a.getSceneEnum() == PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA) && (interfaceC1894107NgLJFF = C1756906nc.LJFF()) != null) {
            DataCenter dataCenter = getDataCenter();
            Map<String, String> mapAI = aI();
            mapAI.put("buyticket_module_form", "live_machine_go_buy_card");
            mapAI.put("ticket_entrance", "live_machine_go_buy_card");
            interfaceC1894107NgLJFF.LIZIZ(dataCenter, "livesdk_paid_machine_buyticket_module_close", mapAI, new Object[0]);
        }
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public final String Ei0() {
        boolean z;
        PaidSceneState paidSceneStateLIZIZ = this.a.getSceneContext().il1().getValue().LIZIZ();
        ReplayPaidInfo replayPaidInfoLJFF = LJFF();
        if (replayPaidInfoLJFF != null && replayPaidInfoLJFF.getViewRight() == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        ReplayPaidInfo replayPaidInfoLJFF2 = LJFF();
        if (replayPaidInfoLJFF2 != null && replayPaidInfoLJFF2.getViewRight() == 9) {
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

    @Override // X.InterfaceC1910507To
    public void Pk1() {
        InterfaceC1894107Ng interfaceC1894107NgLJFF;
        IMainEpisode iMainEpisodeLIZLLL;
        String str = "livesdk_paidlive_buyticket_module_show";
        if (this.a.getPaidSceneViewEntry().isPreview()) {
            Map<String, String> mapLIZ = LIZ(this.c);
            InterfaceC1894107Ng interfaceC1894107NgLJFF2 = C1756906nc.LJFF();
            if (interfaceC1894107NgLJFF2 != null) {
                interfaceC1894107NgLJFF2.LIZIZ(getDataCenter(), "livesdk_paidlive_buyticket_module_show", mapLIZ, new Object[0]);
                return;
            }
            return;
        }
        if (this.a.getSceneContext().il1().getValue().LIZIZ().isTempWatchEnd()) {
            IMainEpisode iMainEpisodeLIZLLL2 = LIZLLL();
            if ((iMainEpisodeLIZLLL2 != null && iMainEpisodeLIZLLL2.isPaidCameraReplay()) || ((iMainEpisodeLIZLLL = LIZLLL()) != null && iMainEpisodeLIZLLL.isPrivilegeCameraReplay())) {
                str = "livesdk_paid_machine_buyticket_module_show";
            }
            InterfaceC1894107Ng interfaceC1894107NgLJFF3 = C1756906nc.LJFF();
            if (interfaceC1894107NgLJFF3 != null) {
                DataCenter dataCenter = getDataCenter();
                Map<String, String> mapAI = aI();
                mapAI.put("buyticket_module_form", LIZIZ());
                mapAI.put("ticket_entrance", LIZIZ());
                interfaceC1894107NgLJFF3.LIZIZ(dataCenter, str, mapAI, new Object[0]);
                return;
            }
            return;
        }
        if (!this.a.getSceneContext().il1().getValue().LIZIZ().isDeliveryTipShow() || (interfaceC1894107NgLJFF = C1756906nc.LJFF()) == null) {
            return;
        }
        DataCenter dataCenter2 = getDataCenter();
        Map<String, String> mapAI2 = aI();
        mapAI2.put("buyticket_module_form", LIZIZ());
        mapAI2.put("ticket_entrance", LIZIZ());
        interfaceC1894107NgLJFF.sendLog(dataCenter2, "delivery_view_show", mapAI2, new Object[0]);
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public final void wH0() {
        String str;
        Map<Integer, C2556109tE> privilegeInfo;
        String strEi0 = Ei0();
        IMainEpisode iMainEpisodeLIZLLL = LIZLLL();
        if (iMainEpisodeLIZLLL != null && (privilegeInfo = iMainEpisodeLIZLLL.getPrivilegeInfo()) != null) {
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
        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
        if (interfaceC1894107NgLJFF != null) {
            DataCenter dataCenter = getDataCenter();
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("watch_paidlive_status", strEi0));
            if (!this.a.getPaidSceneViewEntry().isPreview()) {
                mapMutableMapOf.put("privilege_status", str);
            }
            interfaceC1894107NgLJFF.LIZ(dataCenter, ReplayEpisodeLog.class, MapsKt__MapsKt.toMap(mapMutableMapOf));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDataToFilter to Filter: watch_status=");
        sb.append(strEi0);
        sb.append(", privilege_status=");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i(LIZJ(), msg);
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public Map<String, String> aI() {
        String strLIZ;
        Long lValueOf;
        String str;
        String string;
        String strLIZ2;
        String string2;
        String string3;
        String ticketCategoryLogStr;
        String string4;
        Map<Integer, C2556109tE> privilegeInfo;
        TicketData ticketData;
        String str2;
        TicketData ticketData2;
        TicketData ticketData3;
        TicketData ticketData4;
        Pair[] pairArr = new Pair[14];
        int i = 0;
        pairArr[0] = TuplesKt.to("is_paidlive", ProfileManager.VERSION);
        Episode episodeInvoke = this.a.getPaidScopeDataProvider().getEpisode().invoke();
        String strLIZ3 = "";
        if (episodeInvoke == null) {
            strLIZ = "";
        } else {
            strLIZ = C1708206fl.LIZ(episodeInvoke);
        }
        pairArr[1] = TuplesKt.to("anchor_id", strLIZ);
        Episode episodeInvoke2 = this.a.getPaidScopeDataProvider().getEpisode().invoke();
        Long lValueOf2 = null;
        if (episodeInvoke2 != null) {
            lValueOf = Long.valueOf(episodeInvoke2.roomId);
        } else {
            lValueOf = null;
        }
        pairArr[2] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        if (this.a.getPaidSceneViewEntry().isPreview()) {
            str = "paidlive_window_tryend_card";
        } else {
            str = "paidlive_live_tryend_card";
        }
        pairArr[3] = TuplesKt.to("buyticket_module_form", str);
        pairArr[4] = TuplesKt.to("from_content_type", "live_replay");
        IMainEpisode iMainEpisodeLIZLLL = LIZLLL();
        if (iMainEpisodeLIZLLL == null || (string = Long.valueOf(iMainEpisodeLIZLLL.getId()).toString()) == null) {
            string = "";
        }
        pairArr[5] = TuplesKt.to("from_content_id", string);
        Episode episodeInvoke3 = this.a.getPaidScopeDataProvider().getEpisode().invoke();
        if (episodeInvoke3 == null) {
            strLIZ2 = "";
        } else {
            strLIZ2 = C1708206fl.LIZ(episodeInvoke3);
        }
        pairArr[6] = TuplesKt.to("from_author_id", strLIZ2);
        ReplayPaidInfo replayPaidInfoLJFF = LJFF();
        if (replayPaidInfoLJFF == null || (ticketData4 = replayPaidInfoLJFF.getTicketData()) == null || (string2 = Long.valueOf(ticketData4.ticketId).toString()) == null) {
            string2 = "";
        }
        pairArr[7] = TuplesKt.to("ticket_id", string2);
        ReplayPaidInfo replayPaidInfoLJFF2 = LJFF();
        if (replayPaidInfoLJFF2 == null || (string3 = Long.valueOf(replayPaidInfoLJFF2.getFreeDuration()).toString()) == null) {
            string3 = "";
        }
        pairArr[8] = TuplesKt.to("try_duration", string3);
        ReplayPaidInfo replayPaidInfoLJFF3 = LJFF();
        if (replayPaidInfoLJFF3 == null || (ticketData3 = replayPaidInfoLJFF3.getTicketData()) == null || (ticketCategoryLogStr = ticketData3.getTicketCategoryLogStr()) == null) {
            ticketCategoryLogStr = "";
        }
        pairArr[9] = TuplesKt.to("ticket_type", ticketCategoryLogStr);
        ReplayPaidInfo replayPaidInfoLJFF4 = LJFF();
        if (replayPaidInfoLJFF4 == null || (ticketData2 = replayPaidInfoLJFF4.getTicketData()) == null || (string4 = Long.valueOf(ticketData2.ticketId).toString()) == null) {
            string4 = "";
        }
        pairArr[10] = TuplesKt.to("select_ticket_id", string4);
        pairArr[11] = TuplesKt.to("ticket_ids", this.a.getSceneContext().Zk1().getValue());
        ReplayPaidInfo replayPaidInfoLJFF5 = LJFF();
        if (replayPaidInfoLJFF5 != null && (ticketData = replayPaidInfoLJFF5.getTicketData()) != null && (str2 = ticketData.price) != null) {
            lValueOf2 = Long.valueOf((long) (Float.parseFloat(str2) * 100));
        }
        pairArr[12] = TuplesKt.to("pay_num", String.valueOf(lValueOf2));
        IMainEpisode iMainEpisodeLIZLLL2 = LIZLLL();
        if (iMainEpisodeLIZLLL2 != null && (privilegeInfo = iMainEpisodeLIZLLL2.getPrivilegeInfo()) != null) {
            IMainEpisode iMainEpisodeLIZLLL3 = LIZLLL();
            if (iMainEpisodeLIZLLL3 != null && iMainEpisodeLIZLLL3.isPrivilegeCameraReplay()) {
                i = 6;
            }
            C2556109tE c2556109tE = privilegeInfo.get(Integer.valueOf(i));
            if (c2556109tE != null) {
                strLIZ3 = c2556109tE.LIZ();
            }
        }
        pairArr[13] = TuplesKt.to("vs_privilege_id", strLIZ3);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
    public final void LLIFFJFJJ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.d = action;
    }

    @Override // X.InterfaceC1910507To
    public final void NU(Map<String, String> mob) {
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.c.clear();
        this.c.putAll(mob);
    }

    public static Map LIZ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("from_content_type", "live_replay");
        linkedHashMap.put("buyticket_module_form", "paidlive_window_tryend_card");
        linkedHashMap.put("is_vs", ProfileManager.VERSION);
        CharSequence charSequence = (CharSequence) linkedHashMap.get("vs_machine_type");
        if (charSequence == null || charSequence.length() == 0) {
            linkedHashMap.put("vs_machine_type", "major");
        }
        return linkedHashMap;
    }

    public C1894807Nn(IPaidSceneScope scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayRoomTeaLogAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scene.getSceneEnum());
        sb.append("][");
        sb.append(scene.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = new HashMap<>();
    }

    @Override // X.InterfaceC1910507To
    public void ke1(String ticketEntrance, Map<String, String> extraMap) {
        IMainEpisode iMainEpisodeLIZLLL;
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        String str = "livesdk_paidlive_buyticket_module_click";
        if (this.a.getPaidSceneViewEntry().isPreview()) {
            Function0<Unit> function0 = this.d;
            if (function0 != null) {
                function0.invoke();
            }
            Map<String, String> mapLIZ = LIZ(this.c);
            InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
            if (interfaceC1894107NgLJFF != null) {
                interfaceC1894107NgLJFF.LIZIZ(getDataCenter(), "livesdk_paidlive_buyticket_module_click", mapLIZ, new Object[0]);
                return;
            }
            return;
        }
        IMainEpisode iMainEpisodeLIZLLL2 = LIZLLL();
        if ((iMainEpisodeLIZLLL2 != null && iMainEpisodeLIZLLL2.isPaidCameraReplay()) || ((iMainEpisodeLIZLLL = LIZLLL()) != null && iMainEpisodeLIZLLL.isPrivilegeCameraReplay())) {
            str = "livesdk_paid_machine_buyticket_module_click";
        }
        InterfaceC1894107Ng interfaceC1894107NgLJFF2 = C1756906nc.LJFF();
        if (interfaceC1894107NgLJFF2 != null) {
            DataCenter dataCenter = getDataCenter();
            Map<String, String> mapAI = aI();
            mapAI.put("buyticket_module_form", ticketEntrance);
            mapAI.put("ticket_entrance", ticketEntrance);
            interfaceC1894107NgLJFF2.LIZIZ(dataCenter, str, mapAI, new Object[0]);
        }
    }
}
