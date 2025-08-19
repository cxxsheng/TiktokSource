package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06yJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1823206yJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(Room room, String str) {
        String idStr;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ2;
        String secUserId;
        Intrinsics.checkNotNullParameter(room, "room");
        if (!room.hasCommerceGoods) {
            return;
        }
        HashMap map = new HashMap();
        map.put("enter_from", "live");
        User owner = room.getOwner();
        if (owner != null) {
            idStr = owner.getIdStr();
        } else {
            idStr = null;
        }
        map.put("author_id", String.valueOf(idStr));
        map.put("live_id", String.valueOf(room.getId()));
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        C04QB hostService = TTLiveSDKContext.getHostService();
        if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && (currentUserIdStr = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).getCurrentUserIdStr()) != null) {
            map.put("user_id", currentUserIdStr);
            C04QB hostService2 = TTLiveSDKContext.getHostService();
            if (hostService2 != null && (interfaceC1485280oe3LJIIIIZZ2 = ((C1486070ofK) hostService2).LJIIIIZZ()) != null && (secUserId = ((UserCenter) interfaceC1485280oe3LJIIIIZZ2).getSecUserId(currentUserIdStr)) != null) {
                map.put("secuid", secUserId);
            }
        }
        map.put("share_content", "live");
        map.put("share_action_type", str);
        C2359291HGy.LIZLLL().sendLogNoPrefix("ecom_share_button_click", map, new C274780Aj3(), Room.class);
    }

    public static void LIZ(C20675715oe c20675715oe, String str, Room room) {
        if (room != null) {
            String str2 = null;
            if (1 != 0 && room != null) {
                if (room.hasCommerceGoods) {
                    if (c20675715oe != null) {
                        str2 = c20675715oe.LLFF;
                    }
                    if (true ^ Intrinsics.areEqual(str2, "ext_more")) {
                        LIZLLL(room, str);
                        LIZIZ(c20675715oe, str, room);
                        return;
                    }
                }
                LIZIZ(c20675715oe, str, room);
            }
        }
    }

    public static void LIZJ(Room room, String str, Map toUserOrGroupId) {
        String idStr;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ2;
        String secUserId;
        Intrinsics.checkNotNullParameter(toUserOrGroupId, "toUserOrGroupId");
        if (room != null && room.hasCommerceGoods) {
            HashMap map = new HashMap();
            map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            C04QB hostService = TTLiveSDKContext.getHostService();
            if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && (currentUserIdStr = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).getCurrentUserIdStr()) != null) {
                map.put("user_id", currentUserIdStr);
                C04QB hostService2 = TTLiveSDKContext.getHostService();
                if (hostService2 != null && (interfaceC1485280oe3LJIIIIZZ2 = ((C1486070ofK) hostService2).LJIIIIZZ()) != null && (secUserId = ((UserCenter) interfaceC1485280oe3LJIIIIZZ2).getSecUserId(currentUserIdStr)) != null) {
                    map.put("secuid", secUserId);
                }
            }
            map.put("enter_from", "live");
            map.put("share_content", "live");
            map.put("share_action_type", str);
            map.put("share_object", "chat_merge");
            if (toUserOrGroupId.containsKey("conversation_id")) {
                map.put("to_group_id", toUserOrGroupId.get("conversation_id"));
                map.put("share_type", "im_share_group");
            } else if (toUserOrGroupId.containsKey("to_user_id")) {
                map.put("to_user_id", toUserOrGroupId.get("to_user_id"));
                map.put("share_type", "chat_merge");
            }
            User owner = room.getOwner();
            if (owner != null && (idStr = owner.getIdStr()) != null) {
                map.put("author_id", idStr);
            }
            map.put("live_id", String.valueOf(room.getId()));
            C2359291HGy.LIZLLL().sendLogNoPrefix("ecom_share_detail_success", map, new C274780Aj3(), Room.class);
        }
    }

    public static void LIZIZ(C20675715oe c20675715oe, String str, Room room) {
        String idStr;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ2;
        String secUserId;
        if (c20675715oe != null && room != null) {
            if (room.hasCommerceGoods) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_ec_shopping", ProfileManager.VERSION);
                    C04QB hostService = TTLiveSDKContext.getHostService();
                    if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && (currentUserIdStr = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).getCurrentUserIdStr()) != null) {
                        jSONObject.put("from_user_id", currentUserIdStr);
                        C04QB hostService2 = TTLiveSDKContext.getHostService();
                        if (hostService2 != null && (interfaceC1485280oe3LJIIIIZZ2 = ((C1486070ofK) hostService2).LJIIIIZZ()) != null && (secUserId = ((UserCenter) interfaceC1485280oe3LJIIIIZZ2).getSecUserId(currentUserIdStr)) != null) {
                            jSONObject.put("secuid", secUserId);
                            if (new SSettingKey<Boolean>() { // from class: X.06yK
                                {
                                    Boolean bool = Boolean.FALSE;
                                }
                            }.getValue().booleanValue()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(secUserId);
                                sb.append('_');
                                sb.append(room.getId());
                                sb.append('_');
                                sb.append(System.currentTimeMillis());
                                jSONObject.put("share_id", StringBuilderCache.release(sb));
                            }
                        }
                    }
                    User owner = room.getOwner();
                    if (owner != null && (idStr = owner.getIdStr()) != null) {
                        jSONObject.put("author_id", idStr);
                    }
                    jSONObject.put("live_id", String.valueOf(room.getId()));
                    jSONObject.put("share_action_type", str);
                    jSONObject.put("enter_from", "live");
                    jSONObject.put("share_previous_page", LiveRoomEventParamUtils.getLiveRoomEnterFromMerge());
                    if (!C14H2.LIZIZ(c20675715oe.LIZIZ().getString("shop_guide_id"))) {
                        jSONObject.put("shop_guide_id", c20675715oe.LIZIZ().get("shop_guide_id"));
                        if (c20675715oe.LLF != 1) {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "ECShareEventUtils_showToast");
                            transmitHandler.postDelayed(new Runnable() { // from class: X.06yL
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ToastUtil.centerToast(R.string.__res_0x7f11af43, 3000);
                                }
                            }, 700L);
                        }
                    }
                    String string = c20675715oe.LIZIZ().getString("ecom_share_track_params");
                    if (string != null) {
                        JSONObject jSONObject2 = new JSONObject(string);
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!jSONObject.has(next)) {
                                jSONObject.put(next, jSONObject2.optString(next));
                            }
                        }
                    }
                    c20675715oe.LIZIZ().putBoolean("has_commerce_goods", room.hasCommerceGoods);
                    c20675715oe.LIZIZ().putString("ecom_share_track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ut.ecs38", "lecsho9suexe", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            if (C1789706su.LIZ() && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin() && LiveFlavorUtils.isDouyinOrHuoshan && !C14H2.LIZIZ(c20675715oe.LIZIZ().getString("shop_guide_id"))) {
                JSONObject jSONObject3 = new JSONObject();
                if (c20675715oe.LLF != 1) {
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "ECShareEventUtils_showToast");
                    transmitHandler2.postDelayed(new Runnable() { // from class: X.06yL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ToastUtil.centerToast(R.string.__res_0x7f11af43, 3000);
                        }
                    }, 700L);
                }
                jSONObject3.put("shop_guide_id", c20675715oe.LIZIZ().getString("shop_guide_id"));
                c20675715oe.LIZIZ().putString("ecom_share_track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            }
        }
    }
}
