package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.PlayModeLynxPanelConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BoA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303430BoA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String requestPage) {
        int i;
        boolean z;
        String secUid;
        String str;
        int iLIZJ;
        String string;
        String strValueOf;
        IRoom value;
        String str2;
        String string2;
        String ownerUserIdString;
        int battleStatus;
        InterfaceC1162704Zy<IGuestBattleInfo> interfaceC1162704ZyZk1;
        IGuestBattleInfo value2;
        IRoom value3;
        IBaseUser owner;
        C0CCE value4;
        C0C5M c0c5mLJJIII;
        C0CCE value5;
        C0C5M c0c5mLJJIII2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        if (C0BVB.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f1199f8);
            return;
        }
        C07Y1 c07y1 = new C07Y1("sslocal://webcast_lynxview?gravity=bottom&type=popup&width_percent=100&height_percent=60&url=");
        Long lValueOf = null;
        String str3 = ((PlayModeLynxPanelConfig) C0Q6W.y1.getValue(null, C0Q6W.LIZ[360])).guestBattleOpenPanelUrl;
        if (str3 == null) {
            str3 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_play_mode_douyin/pages/guest_battle_open_panel/template.js";
        }
        c07y1.LIZIZ("url", str3);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        c07y1LIZLLL.LIZIZ("business_type", "guest_battle_panel");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value5 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value5.LJJIII()) != null && c0c5mLJJIII2.LIZ == 8) {
            i = 7;
        } else {
            i = 9;
        }
        c07y1LIZLLL.LIZIZ("seat_count", String.valueOf(i));
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value4 = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value4.LJJIII()) != null && c0c5mLJJIII.LIZ == 8) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        String str4 = "";
        if (room == null || (value3 = room.getValue()) == null || (owner = value3.getOwner()) == null || (secUid = owner.getSecUid()) == null) {
            secUid = "";
        }
        c07y1LIZLLL.LIZIZ("sec_owner_id", secUid);
        String str5 = "0";
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c07y1LIZLLL.LIZIZ("is_1v6layout", str);
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null) {
            iLIZJ = linkUserInfoCenter.LIZJ();
        } else {
            iLIZJ = 0;
        }
        c07y1LIZLLL.LIZIZ("linked_users", String.valueOf(iLIZJ + 1));
        c07y1LIZLLL.LIZIZ("last_loser_num", LiveInfraPluginProperties.GUEST_BATTLE_LOSER_NUM.LIZ().toString());
        c07y1LIZLLL.LIZIZ("last_anchor_involved", LiveInfraPluginProperties.LINK_MIC_GUEST_BATTLE_ANCHOR_ENABLE.LIZ().toString());
        c07y1LIZLLL.LIZIZ("last_battle_duration", LiveInfraPluginProperties.GUEST_BATTLE_SELECT_DURATION.LIZ().toString());
        C306580BtF.k.getClass();
        if (C306570BtE.LIZIZ() == null || (string = Integer.valueOf(C306580BtF.bl1()).toString()) == null) {
            string = "0";
        }
        c07y1LIZLLL.LIZIZ("last_score_type", string);
        c07y1LIZLLL.LIZIZ("enable_debug", "false");
        if (!C306570BtE.LIZLLL()) {
            strValueOf = "0";
        } else {
            C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
            if (c306580BtFLIZIZ != null && (interfaceC1162704ZyZk1 = c306580BtFLIZIZ.Zk1()) != null && (value2 = interfaceC1162704ZyZk1.getValue()) != null) {
                battleStatus = value2.getBattleStatus();
            } else {
                battleStatus = 0;
            }
            strValueOf = String.valueOf(battleStatus);
        }
        c07y1LIZLLL.LIZIZ("battle_state", strValueOf);
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null) {
            value = room2.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        if (value != null && (ownerUserIdString = value.getOwnerUserIdString()) != null) {
            str4 = ownerUserIdString;
        }
        linkedHashMap.put("anchor_id", str4);
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter2 != null && (string2 = Integer.valueOf(linkUserInfoCenter2.LIZJ()).toString()) != null) {
            str5 = string2;
        }
        linkedHashMap.put("user_cnt", str5);
        linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
        if (value != null && value.isLiveTypeAudio()) {
            str2 = "voice_live";
        } else {
            str2 = "video_live";
        }
        linkedHashMap.put("live_type", str2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
        }
        if (!TextUtils.isEmpty(requestPage)) {
            c07y1LIZLLL.LIZIZ("request_page", requestPage);
        }
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
    }
}
