package com.bytedance.android.livesdk.interactivity.enteranim.utils;

import X.C0C7G;
import X.C1486650ogG;
import X.C1577000r1z;
import X.C1593130rS0;
import X.C1593160rS3;
import X.C1599860rcr;
import X.C1603950rjS;
import X.C1604630rkY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1636390sZm;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.base.model.message.ISceneConfig;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS42S0100100_14;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EnterAnimAppLogger extends C1577000r1z {
    public static final EnterAnimAppLogger LIZ = new EnterAnimAppLogger();

    @JvmStatic
    public static final void LJIIIZ(BaseEnterUserMessage message) {
        INotifyEffectMessage iNotifyEffectMessage;
        Map<String, String> buriedPoint;
        Intrinsics.checkNotNullParameter(message, "message");
        HashMap<String, String> mapLIZJ = LIZJ(message);
        mapLIZJ.put("click_time", String.valueOf(TimeUtil.LIZJ()));
        if ((message instanceof C1599860rcr) && (iNotifyEffectMessage = ((C1599860rcr) message).LJIJ) != null && (buriedPoint = iNotifyEffectMessage.getBuriedPoint()) != null) {
            mapLIZJ.putAll(buriedPoint);
        }
        LJIIIIZZ("livesdk_high_level_common_message_click", mapLIZJ, null);
    }

    @JvmStatic
    public static final HashMap<String, String> LIZJ(BaseEnterUserMessage baseEnterUserMessage) {
        boolean zBooleanValue;
        String str;
        String subScene;
        String str2;
        Map<String, String> buriedPoint;
        Map<String, String> buriedPoint2;
        ISceneConfig sceneConfig;
        String scene;
        ISceneConfig sceneConfig2;
        InterfaceC1591810rPs roomDataContext;
        Boolean boolIsAnchor;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (boolIsAnchor = roomDataContext.isAnchor()) != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        HashMap<String, String> map = new HashMap<>();
        if (zBooleanValue) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_anchor", str);
        if (baseEnterUserMessage instanceof C1599860rcr) {
            C1599860rcr c1599860rcr = (C1599860rcr) baseEnterUserMessage;
            INotifyEffectMessage iNotifyEffectMessage = c1599860rcr.LJIJ;
            String str3 = "unknown_notifyMessage";
            if (iNotifyEffectMessage == null || (sceneConfig2 = iNotifyEffectMessage.getSceneConfig()) == null || (subScene = sceneConfig2.getSubScene()) == null) {
                subScene = "unknown_notifyMessage";
            }
            map.put(PushMessageHelper.MESSAGE_TYPE, subScene);
            INotifyEffectMessage iNotifyEffectMessage2 = c1599860rcr.LJIJ;
            if (iNotifyEffectMessage2 != null && (sceneConfig = iNotifyEffectMessage2.getSceneConfig()) != null && (scene = sceneConfig.getScene()) != null) {
                str3 = scene;
            }
            map.put(Scene.SCENE_SERVICE, str3);
            INotifyEffectMessage iNotifyEffectMessage3 = c1599860rcr.LJIJ;
            if (iNotifyEffectMessage3 == null || (buriedPoint2 = iNotifyEffectMessage3.getBuriedPoint()) == null || (str2 = buriedPoint2.get("duration")) == null) {
                str2 = "unknown";
            }
            map.put("duration", str2);
            INotifyEffectMessage iNotifyEffectMessage4 = c1599860rcr.LJIJ;
            if (iNotifyEffectMessage4 != null && (buriedPoint = iNotifyEffectMessage4.getBuriedPoint()) != null) {
                map.putAll(buriedPoint);
            }
        } else {
            if (baseEnterUserMessage instanceof C1593160rS3) {
                map.put(Scene.SCENE_SERVICE, "ecom_barrage_buy");
                return map;
            }
            if (baseEnterUserMessage instanceof C1593130rS0) {
                map.put(Scene.SCENE_SERVICE, "game_download");
                return map;
            }
            if (baseEnterUserMessage instanceof C1604630rkY) {
                map.put(Scene.SCENE_SERVICE, "effect");
                return map;
            }
            IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
            if (iEffectConfigBean == null) {
                return map;
            }
            map.put(Scene.SCENE_SERVICE, "member");
            if (LIZLLL(iEffectConfigBean, baseEnterUserMessage)) {
                map.put(Scene.SCENE_SERVICE, "prize_notice");
            }
            Map<String, String> map2 = baseEnterUserMessage.LJIIZILJ;
            if (map2 != null) {
                map.putAll(map2);
                return map;
            }
        }
        return map;
    }

    @Deprecated(message = "后续用通用埋点上报了, 参考本类中的通用埋点方法 sendhightlevelShowLog")
    @JvmStatic
    public static final void LJFF(INotifyEffectMessage iNotifyEffectMessage) {
        String scene;
        String subScene;
        String scene2;
        String str;
        String scene3;
        String scene4;
        String scene5;
        String scene6;
        InterfaceC1591810rPs roomDataContext;
        IRoom value;
        String currentUserIdStr;
        String string;
        String anchorId;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        InterfaceC1162204Zt<IRoom> room;
        if (iNotifyEffectMessage == null) {
            return;
        }
        ISceneConfig sceneConfig = iNotifyEffectMessage.getSceneConfig();
        LiveMode streamType = null;
        if (sceneConfig != null) {
            scene = sceneConfig.getScene();
        } else {
            scene = null;
        }
        if (!TextUtils.equals(scene, "traffic_strategy")) {
            ISceneConfig sceneConfig2 = iNotifyEffectMessage.getSceneConfig();
            if (sceneConfig2 != null) {
                scene3 = sceneConfig2.getScene();
            } else {
                scene3 = null;
            }
            if (!TextUtils.equals(scene3, "valuable_newuser_strategy")) {
                ISceneConfig sceneConfig3 = iNotifyEffectMessage.getSceneConfig();
                if (sceneConfig3 != null) {
                    scene4 = sceneConfig3.getScene();
                } else {
                    scene4 = null;
                }
                if (TextUtils.equals(scene4, "sell_well")) {
                    HashMap map = new HashMap();
                    map.put("ecom_group_type", "live");
                    map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    LJIIIIZZ("livesdk_hot_sale_comment_show", map, iNotifyEffectMessage.getBuriedPoint());
                    return;
                }
                ISceneConfig.Companion companion = ISceneConfig.Companion;
                List<String> scene_livehead_enter_prompt_goods = companion.getSCENE_LIVEHEAD_ENTER_PROMPT_GOODS();
                ISceneConfig sceneConfig4 = iNotifyEffectMessage.getSceneConfig();
                if (sceneConfig4 != null) {
                    scene5 = sceneConfig4.getScene();
                } else {
                    scene5 = null;
                }
                if (CollectionsKt___CollectionsKt.contains(scene_livehead_enter_prompt_goods, scene5)) {
                    HashMap map2 = new HashMap();
                    map2.put("ecom_group_type", "live");
                    map2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    LJIIIIZZ("livesdk_video_product_comment_show", map2, iNotifyEffectMessage.getBuriedPoint());
                    Map<String, String> buriedPoint = iNotifyEffectMessage.getBuriedPoint();
                    if (buriedPoint == null || !buriedPoint.containsKey("ab_group")) {
                        return;
                    }
                    if (!TextUtils.equals(buriedPoint.get("ab_group"), "ab2") && !TextUtils.equals(buriedPoint.get("ab_group"), "ab4")) {
                        return;
                    }
                    map2.put("ecom_entrance_form", "video_product_comment");
                    LJIIIIZZ("livesdk_show_product", map2, iNotifyEffectMessage.getBuriedPoint());
                    return;
                }
                List<String> scene_game_cp_user_download = companion.getSCENE_GAME_CP_USER_DOWNLOAD();
                ISceneConfig sceneConfig5 = iNotifyEffectMessage.getSceneConfig();
                if (sceneConfig5 != null) {
                    scene6 = sceneConfig5.getScene();
                } else {
                    scene6 = null;
                }
                if (!CollectionsKt___CollectionsKt.contains(scene_game_cp_user_download, scene6)) {
                    return;
                }
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService != null) {
                    roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
                } else {
                    roomDataContext = null;
                }
                Map<String, String> buriedPoint2 = iNotifyEffectMessage.getBuriedPoint();
                if (buriedPoint2 != null && !buriedPoint2.isEmpty()) {
                    if (roomDataContext != null && (room = roomDataContext.getRoom()) != null) {
                        value = room.getValue();
                    } else {
                        value = null;
                    }
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    String str2 = "";
                    if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                        currentUserIdStr = "";
                    }
                    Pair[] pairArr = new Pair[4];
                    if (value == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
                        string = "";
                    }
                    pairArr[0] = TuplesKt.to("room_id", string);
                    if (value != null && (anchorId = value.getAnchorId()) != null) {
                        str2 = anchorId;
                    }
                    pairArr[1] = TuplesKt.to("anchor_id", str2);
                    pairArr[2] = TuplesKt.to("user_id", currentUserIdStr);
                    if (value != null) {
                        streamType = value.getStreamType();
                    }
                    pairArr[3] = TuplesKt.to("live_type", C0C7G.LIZ(streamType));
                    LJIIIIZZ("livesdk_game_promote_user_book_message_show", MapsKt__MapsKt.mapOf(pairArr), iNotifyEffectMessage.getBuriedPoint());
                    return;
                }
                return;
            }
        }
        HashMap map3 = new HashMap();
        ISceneConfig sceneConfig6 = iNotifyEffectMessage.getSceneConfig();
        String str3 = "unknown";
        if (sceneConfig6 == null || (subScene = sceneConfig6.getSubScene()) == null) {
            subScene = "unknown";
        }
        map3.put(PushMessageHelper.MESSAGE_TYPE, subScene);
        map3.put("show_time", String.valueOf(TimeUtil.LIZJ()));
        ISceneConfig sceneConfig7 = iNotifyEffectMessage.getSceneConfig();
        if (sceneConfig7 == null || (scene2 = sceneConfig7.getScene()) == null) {
            scene2 = "unknown";
        }
        map3.put(Scene.SCENE_SERVICE, scene2);
        Map<String, String> buriedPoint3 = iNotifyEffectMessage.getBuriedPoint();
        if (buriedPoint3 != null && (str = buriedPoint3.get("duration")) != null) {
            str3 = str;
        }
        map3.put("duration", str3);
        LJIIIIZZ("livesdk_anchor_room_content_opt_msg_show", map3, iNotifyEffectMessage.getBuriedPoint());
        Map<String, String> buriedPoint4 = iNotifyEffectMessage.getBuriedPoint();
        if (buriedPoint4 == null || !buriedPoint4.containsKey(PushMessageHelper.MESSAGE_TYPE) || !buriedPoint4.containsKey("flow_cnt")) {
            return;
        }
        LJIIIIZZ("livesdk_anchor_special_message_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("event_page", "live_take_detail")), iNotifyEffectMessage.getBuriedPoint());
    }

    @JvmStatic
    public static final void LJ(INotifyEffectMessage iNotifyEffectMessage, long j) {
        String scene;
        if (iNotifyEffectMessage == null) {
            return;
        }
        ISceneConfig sceneConfig = iNotifyEffectMessage.getSceneConfig();
        if (sceneConfig != null) {
            scene = sceneConfig.getScene();
        } else {
            scene = null;
        }
        if (TextUtils.equals(scene, "sell_well")) {
            Map<String, String> buriedPoint = iNotifyEffectMessage.getBuriedPoint();
            EnterAnimAppLogger enterAnimAppLogger = LIZ;
            ALambdaS42S0100100_14 aLambdaS42S0100100_14 = new ALambdaS42S0100100_14(j, (long) buriedPoint, (Map<String, String>) 0);
            enterAnimAppLogger.getClass();
            C1577000r1z.LIZ("livesdk_hot_sale_comment_duration", aLambdaS42S0100100_14);
        }
    }

    @JvmStatic
    public static final boolean LIZLLL(IMemberMessage.IEffectConfigBean effectConfig, BaseEnterUserMessage message) {
        IAssetsModel iAssetsModelWa;
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            C1603950rjS c1603950rjS = message.LJIIJJI;
            if (c1603950rjS != null && c1603950rjS.LIZ != null) {
                return false;
            }
            long centerMP4AnimAssetId = effectConfig.getCenterMP4AnimAssetId();
            IAssetsManager iAssetsManagerMo306getAssetsManager = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).mo306getAssetsManager();
            if (iAssetsManagerMo306getAssetsManager != null && (iAssetsModelWa = iAssetsManagerMo306getAssetsManager.Wa(centerMP4AnimAssetId)) != null) {
                if (iAssetsModelWa.getResourceType() == 4) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.ut.ent38", "ispri11not", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, (String) null);
            return false;
        }
    }

    @JvmStatic
    public static final void LJII(String str, Map<String, String> map, Map<String, String> map2) {
        EnterAnimAppLogger enterAnimAppLogger = LIZ;
        ALambdaS478S0200000_5 aLambdaS478S0200000_5 = new ALambdaS478S0200000_5(map, map2, (Map<String, String>) 10);
        enterAnimAppLogger.getClass();
        C1577000r1z.LIZ(str, aLambdaS478S0200000_5);
    }

    @JvmStatic
    public static final void LJIIIIZZ(String str, Map<String, String> map, Map<String, String> map2) {
        EnterAnimAppLogger enterAnimAppLogger = LIZ;
        ALambdaS478S0200000_5 aLambdaS478S0200000_5 = new ALambdaS478S0200000_5(map, map2, (Map<String, String>) 11);
        enterAnimAppLogger.getClass();
        C1577000r1z.LIZ(str, aLambdaS478S0200000_5);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d1  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJI(int r8, com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage r9, int r10) {
        /*
            if (r9 != 0) goto L3
            return
        L3:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            com.bytedance.android.livesdk.message.model.IMemberMessage$IEffectConfigBean r0 = r9.LJIIJ
            if (r0 != 0) goto Ld6
            int r0 = r9.LJIIIIZZ
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "effect_id"
            r5.put(r0, r1)
            java.lang.String r1 = "effect_source"
            java.lang.String r0 = "honor_level"
            r5.put(r1, r0)
        L1e:
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r3 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r3
            r2 = 0
            r7 = 0
            r6 = 1
            if (r3 == 0) goto L6c
            r0 = 0
            X.0rPs r0 = r3.getRoomDataContext(r2, r0)
            if (r0 == 0) goto L6c
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L6c
            java.lang.Object r3 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r3 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r3
            if (r3 == 0) goto L6c
            long r0 = r3.getRoomId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            r5.put(r0, r1)
            java.lang.String r1 = "anchor_id"
            java.lang.String r0 = r3.getAnchorId()
            r5.put(r1, r0)
            java.lang.String r0 = r3.getRequestId()
            if (r0 == 0) goto Ld3
            int r0 = r0.length()
            if (r0 == 0) goto Ld3
            java.lang.String r1 = r3.getRequestId()
        L67:
            java.lang.String r0 = "request_id"
            r5.put(r0, r1)
        L6c:
            java.lang.String r0 = r9.LIZ
            if (r0 == 0) goto Ld1
            int r0 = r0.length()
            if (r0 <= 0) goto Ld1
            java.lang.String r1 = r9.LIZ
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            if (r0 == 0) goto L8c
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L8c
            java.lang.String r2 = r0.getCurrentUserIdStr()
        L8c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto Ld1
            r4 = 1
        L93:
            java.lang.String r3 = "order"
            if (r8 != r6) goto Lb8
            if (r4 == 0) goto Lae
            java.lang.String r3 = "livesdk_enter_effect_show"
        L9b:
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r1[r7] = r0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r1[r6] = r0
            r2.sendLog(r3, r5, r1)
            return
        Lae:
            java.lang.String r0 = java.lang.String.valueOf(r10)
            r5.put(r3, r0)
            java.lang.String r3 = "livesdk_enter_effect_show_others"
            goto L9b
        Lb8:
            java.lang.String r2 = "0"
            if (r4 == 0) goto Lcf
            java.lang.String r1 = "1"
        Lbe:
            java.lang.String r0 = "is_self"
            r5.put(r0, r1)
            if (r4 != 0) goto Lc9
            java.lang.String r2 = java.lang.String.valueOf(r10)
        Lc9:
            r5.put(r3, r2)
            java.lang.String r3 = "livesdk_enter_effect_click"
            goto L9b
        Lcf:
            r1 = r2
            goto Lbe
        Ld1:
            r4 = 0
            goto L93
        Ld3:
            java.lang.String r1 = ""
            goto L67
        Ld6:
            java.util.Map r0 = r0.getExtra()
            if (r0 == 0) goto L1e
            r5.putAll(r0)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.enteranim.utils.EnterAnimAppLogger.LJI(int, com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage, int):void");
    }
}
