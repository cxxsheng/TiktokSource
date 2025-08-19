package X;

import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464420o6P implements C07VH, InterfaceC1464430o6Q {
    public final C1464610o6i a;
    public final Map<String, String> b;
    public String c;
    public long d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, String> LIZ() {
        boolean z;
        boolean z2;
        Object currentSwitchSceneSource;
        Object obj;
        Object obj2;
        String str;
        String str2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtRl1;
        String value;
        InterfaceC1162704Zy<String> interfaceC1162704ZyKl1;
        String value2;
        Object obj3;
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ.f3372O.LIZ(c1462970o44LIZ, C1462970o44.Q[26])) == null || (currentSwitchSceneSource = interfaceC1162304Zu.getValue()) == null) {
            currentSwitchSceneSource = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource();
        }
        C1464610o6i c1464610o6i = this.a;
        C1464380o6L c1464380o6L = c1464610o6i.LJIIJ;
        if (c1464380o6L != null && (obj3 = c1464380o6L.LIZ) != null) {
            currentSwitchSceneSource = obj3;
        }
        Pair[] pairArr = new Pair[14];
        pairArr[0] = TuplesKt.to("game_name", c1464610o6i.LJII.LIZJ);
        pairArr[1] = TuplesKt.to("game_id", String.valueOf(this.a.LJII.LIZLLL));
        pairArr[2] = TuplesKt.to("game_app_id", this.a.LJII.LIZIZ);
        pairArr[3] = TuplesKt.to("game_type", String.valueOf(this.a.LJII.LIZ));
        pairArr[4] = TuplesKt.to("status", "first_start");
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("is_pk", obj);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[6] = TuplesKt.to("is_linked", obj2);
        pairArr[7] = TuplesKt.to("source_type", LiveAudienceAvatarConfig.DEFAULT);
        if (this.a.LIZLLL) {
            str = "anchor";
        } else {
            str = "user";
        }
        pairArr[8] = TuplesKt.to("user_type", str);
        pairArr[9] = TuplesKt.to("if_started_by_anchor", ProfileManager.VERSION);
        pairArr[10] = TuplesKt.to("if_in_collection", "0");
        pairArr[11] = TuplesKt.to("click_position", "all_used");
        pairArr[12] = TuplesKt.to("ad_status", "off");
        pairArr[13] = TuplesKt.to("game_category", C1462550o3O.LIZIZ(this.a.LJII.LJI));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
        if (c1462970o44LIZ2 != null && (interfaceC1162704ZyKl1 = c1462970o44LIZ2.kl1()) != null && (value2 = interfaceC1162704ZyKl1.getValue()) != null) {
            mapMutableMapOf.put("activity_name", value2);
        }
        C1462970o44 c1462970o44LIZ3 = C1929407aL.LIZ();
        if (c1462970o44LIZ3 != null && (interfaceC1162204ZtRl1 = c1462970o44LIZ3.rl1()) != null && (value = interfaceC1162204ZtRl1.getValue()) != null) {
            mapMutableMapOf.put("search_word", value);
        }
        if (currentSwitchSceneSource != null) {
            mapMutableMapOf.put("source", currentSwitchSceneSource);
        }
        C1464380o6L c1464380o6L2 = this.a.LJIIJ;
        if (c1464380o6L2 != null && (str2 = c1464380o6L2.LIZIZ) != null) {
            mapMutableMapOf.put("oe_source", str2);
        }
        return mapMutableMapOf;
    }

    public C1464420o6P(C1464610o6i newEnv) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        this.a = newEnv;
        this.b = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_app_id", newEnv.LJII.LIZIZ), TuplesKt.to("game_name", newEnv.LJII.LIZJ));
        this.c = "";
    }

    public final void LIZIZ(String changeType, String fromStatus, String toStatus) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        Intrinsics.checkNotNullParameter(fromStatus, "fromStatus");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Map<String, String> map = this.b;
        map.put("change_type", changeType);
        map.put("from_status", fromStatus);
        map.put("to_status", toStatus);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_game_head_change", this.b, Room.class);
    }
}
