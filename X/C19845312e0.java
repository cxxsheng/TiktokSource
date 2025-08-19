package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.ENABLE_LIVE_INTERACT;
import com.bytedance.android.livesdk.config.LIVE_PLAYMODE_ENTRANCE_OPTIMIZE_ENABLE;
import com.bytedance.android.livesdk.config.SOUND_EFFECT_FEATURE_ENABLE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.SelectedMsgABHelper;
import com.bytedance.android.livesdk.live.provider.GsonProvider;
import com.bytedance.android.livesdk.official.taskpacket.PickProfileDialog;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.schema.LiveActionHandlerImpl;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.share.ShareTicketFragment;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.uiconfig.ShareGuideService;
import com.bytedance.android.livesdk.utils.AnchorFansGroupUtil;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12e0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19845312e0 {
    public static volatile C19845312e0 LIZIZ;
    public final Map<Class<?>, C19845612e3<?>> LIZ = new ConcurrentHashMap();

    public C19845312e0() {
        LIZJ(Gson.class, new GsonProvider());
        LIZJ(InterfaceC1795706ts.class, new InterfaceC19845812e5<InterfaceC1795706ts>() { // from class: X.12dx
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.077E] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC1795706ts> LIZ(C19843912dm<InterfaceC1795706ts> c19843912dm) {
                c19843912dm.LIZ = new C077E();
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        LIZJ(C07AX.class, new InterfaceC19845812e5<C07AX>() { // from class: X.12dt
            /* JADX WARN: Type inference failed for: r0v1, types: [R, X.077N] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<C07AX> LIZ(C19843912dm<C07AX> config) {
                Intrinsics.checkNotNullParameter(config, "config");
                config.LIZ = new C07AX() { // from class: X.077N
                    public static boolean LJ() {
                        Boolean value = C078B.LIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        return value.booleanValue();
                    }

                    public static boolean LJFF() {
                        Boolean boolLIZ = LivePluginProperties.LIVE_FANS_GROUP.LIZ();
                        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                        return boolLIZ.booleanValue();
                    }

                    public static boolean LJI() {
                        C0B3E c0b3e = C0B3E.LIZ;
                        if (c0b3e.getValue() != null && c0b3e.getValue().LIZ) {
                            return true;
                        }
                        return false;
                    }

                    public static void LJIIL(DataCenter dataCenter) {
                        DataCenterExtensionsKt.common(dataCenter).isAnchor();
                        dataCenter.get("data_room", (String) null);
                    }

                    public static boolean LJII(Room room) {
                        RoomAuthStatus roomAuthStatus;
                        if ((room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || roomAuthStatus.showQualification != 2) && C1624460sGX.LIZLLL()) {
                            return true;
                        }
                        return false;
                    }

                    public static boolean LJIIIZ(DataCenter dataCenter) {
                        WelfarePermissionInfo welfarePermissionInfo;
                        if (!C06TQ.LIZ().booleanValue() || (welfarePermissionInfo = (WelfarePermissionInfo) dataCenter.get("data_welfare_permission_info")) == null || !welfarePermissionInfo.available) {
                            return false;
                        }
                        return true;
                    }

                    public static boolean LJIIJ(Room room) {
                        User owner;
                        if (room != null && (owner = room.getOwner()) != null && owner.getSecret() == 1) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.C07AX
                    public final List<ToolbarButton> LIZ(DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        ArrayList arrayList = new ArrayList();
                        if (DataCenterExtensionsKt.isBroadcastMedia(dataCenter)) {
                            arrayList.add(ToolbarButton.PK);
                            return arrayList;
                        }
                        if (DataCenterExtensionsKt.isBroadcastVideo(dataCenter)) {
                            arrayList.add(ToolbarButton.PK);
                            if (LIVE_PLAYMODE_ENTRANCE_OPTIMIZE_ENABLE.INSTANCE.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.MULTI_SCENE_GAME_PLAY);
                            }
                            if (C309360Bxj.LIZLLL()) {
                                arrayList.add(ToolbarButton.INTERACTION_ROOM_BATTLE);
                            }
                            if (ENABLE_LIVE_INTERACT.INSTANCE.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.TEAM_FIGHT);
                                arrayList.add(ToolbarButton.INTERACTION);
                            }
                            arrayList.add(ToolbarButton.AUDIO_TOGGLE);
                        } else {
                            if (DataCenterExtensionsKt.isBroadcastAudio(dataCenter)) {
                                arrayList.add(ToolbarButton.PK);
                                if (C309360Bxj.LIZLLL()) {
                                    arrayList.add(ToolbarButton.INTERACTION_ROOM_BATTLE);
                                }
                                if (C1646580sqD.LIZ.getValue().booleanValue()) {
                                    arrayList.add(ToolbarButton.INTERACTION_SCENE);
                                    arrayList.add(ToolbarButton.TEAM_FIGHT);
                                    arrayList.add(ToolbarButton.INTERACTION);
                                    arrayList.add(ToolbarButton.INTERACTION_ROOM);
                                }
                                arrayList.add(ToolbarButton.AUDIO_TOGGLE);
                                return arrayList;
                            }
                            if (DataCenterExtensionsKt.isBroadcastMobileGame(dataCenter)) {
                                arrayList.add(ToolbarButton.PK);
                                return arrayList;
                            }
                        }
                        return arrayList;
                    }

                    @Override // X.C07AX
                    public final List<ToolbarButton> LIZLLL(DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        ArrayList arrayList = new ArrayList();
                        if (DataCenterExtensionsKt.isBroadcastVideo(dataCenter)) {
                            arrayList.add(ToolbarButton.BEAUTY);
                            arrayList.add(ToolbarButton.STICKER_NEW);
                            RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = DataCenterExtensionsKt.room(dataCenter).sceneTypeInfo;
                            if (roomSpecificSceneTypeInfo == null || !roomSpecificSceneTypeInfo.isLandscapeVertical()) {
                                arrayList.add(ToolbarButton.DECORATION);
                            }
                            arrayList.add(ToolbarButton.GESTURE_MAGIC);
                            if (SOUND_EFFECT_FEATURE_ENABLE.INSTANCE.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.SOUND_EFFECT);
                            }
                            arrayList.add(ToolbarButton.VOICE_LIVE_THEME);
                            arrayList.add(ToolbarButton.AV_ADJUST);
                            if (C06GQ.LIZ.getValue().LIZ()) {
                                arrayList.add(ToolbarButton.LIVE_MULTI_CAMERA);
                            }
                            if (LiveEffectSettings.LIVE_EFFECT_ENABLE_INDEPENDENT_CAMERA_MOVEMENT_PANEL.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.CAMERA_MOVEMENT);
                            }
                        } else {
                            if (DataCenterExtensionsKt.isBroadcastAudio(dataCenter)) {
                                arrayList.add(ToolbarButton.DECORATION);
                                if (SOUND_EFFECT_FEATURE_ENABLE.INSTANCE.getValue().booleanValue()) {
                                    arrayList.add(ToolbarButton.SOUND_EFFECT);
                                }
                                arrayList.add(ToolbarButton.VOICE_LIVE_THEME);
                                return arrayList;
                            }
                            if (DataCenterExtensionsKt.isBroadcastScreenRecord(dataCenter)) {
                                arrayList.add(ToolbarButton.DECORATION);
                                if (C18521077c.LIZ.getValue().booleanValue()) {
                                    arrayList.add(ToolbarButton.AUDIO);
                                    return arrayList;
                                }
                            } else {
                                if (DataCenterExtensionsKt.isBroadcastThirdParty(dataCenter)) {
                                    arrayList.add(ToolbarButton.DECORATION);
                                    return arrayList;
                                }
                                if (DataCenterExtensionsKt.isBroadcastMedia(dataCenter)) {
                                    arrayList.add(ToolbarButton.BEAUTY);
                                    return arrayList;
                                }
                            }
                        }
                        return arrayList;
                    }

                    @Override // X.C07AX
                    public final List<ToolbarButton> LIZIZ(DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        ArrayList arrayList = new ArrayList();
                        LiveMode liveMode = (LiveMode) dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
                        dataCenter.get("data_room");
                        arrayList.add(ToolbarButton.LIVE_IM_ENTRANCE);
                        arrayList.add(ToolbarButton.CHANNEL_COMMENT);
                        if (DataCenterExtensionsKt.isBroadcastMedia(dataCenter)) {
                            arrayList.add(ToolbarButton.BROADCAST_EFFECT);
                            if (LJIIIZ(dataCenter)) {
                                arrayList.add(ToolbarButton.WELFARE);
                            }
                            arrayList.add(ToolbarButton.CLOSE_ROOM);
                            arrayList.add(ToolbarButton.MORE);
                            return arrayList;
                        }
                        if (!DataCenterExtensionsKt.isBroadcastVideo(dataCenter) && !DataCenterExtensionsKt.isBroadcastAudio(dataCenter)) {
                            if (DataCenterExtensionsKt.isBroadcastScreenRecord(dataCenter)) {
                                arrayList.add(ToolbarButton.INTERACT_GAME);
                                arrayList.add(ToolbarButton.BROADCAST_EFFECT);
                                arrayList.add(ToolbarButton.TICKET_SALE_ANCHOR);
                                arrayList.add(ToolbarButton.GAME_PROMOTE);
                                arrayList.add(ToolbarButton.COMMERCE);
                                arrayList.add(ToolbarButton.LITTLE_GAME);
                                if (C277080Aml.LJIIIIZZ(liveMode)) {
                                    arrayList.add(ToolbarButton.TRANSFORM_WIDGET);
                                }
                                if (AnonymousClass0786.LIZ(liveMode)) {
                                    arrayList.add(ToolbarButton.GROUP_PURCHASE);
                                }
                                if (LJIIIZ(dataCenter)) {
                                    arrayList.add(ToolbarButton.WELFARE);
                                }
                                arrayList.add(ToolbarButton.CLOSE_ROOM);
                                arrayList.add(ToolbarButton.MORE);
                            } else if (DataCenterExtensionsKt.isBroadcastThirdParty(dataCenter)) {
                                arrayList.add(ToolbarButton.INTERACT_GAME);
                                arrayList.add(ToolbarButton.BROADCAST_EFFECT);
                                arrayList.add(ToolbarButton.GAME_PROMOTE);
                                arrayList.add(ToolbarButton.COMMERCE);
                                if (C277080Aml.LJIIIIZZ(liveMode)) {
                                    arrayList.add(ToolbarButton.TRANSFORM_WIDGET);
                                }
                                if (AnonymousClass0786.LIZ(liveMode)) {
                                    arrayList.add(ToolbarButton.GROUP_PURCHASE);
                                }
                                arrayList.add(ToolbarButton.CLOSE_ROOM);
                                arrayList.add(ToolbarButton.MORE);
                                return arrayList;
                            }
                            return arrayList;
                        }
                        if (C637580Osr.LIZ()) {
                            arrayList.add(ToolbarButton.INTERACT_PLAY);
                            arrayList.add(ToolbarButton.LITTLE_GAME);
                        }
                        arrayList.add(ToolbarButton.INTERACT_GAME);
                        arrayList.add(ToolbarButton.BROADCAST_EFFECT);
                        ToolbarButton toolbarButton = ToolbarButton.INTERACT_PLAY;
                        if (!arrayList.contains(toolbarButton)) {
                            arrayList.add(toolbarButton);
                        }
                        arrayList.add(ToolbarButton.OPEN_PLATFORM_MINI_APP);
                        arrayList.add(ToolbarButton.TICKET_SALE_ANCHOR);
                        arrayList.add(ToolbarButton.GAME_PROMOTE);
                        arrayList.add(ToolbarButton.COMMERCE);
                        ToolbarButton toolbarButton2 = ToolbarButton.LITTLE_GAME;
                        if (!arrayList.contains(toolbarButton2)) {
                            arrayList.add(toolbarButton2);
                        }
                        if (C277080Aml.LJIIIIZZ(liveMode)) {
                            arrayList.add(ToolbarButton.TRANSFORM_WIDGET);
                        }
                        if (AnonymousClass0786.LIZ(liveMode)) {
                            arrayList.add(ToolbarButton.GROUP_PURCHASE);
                        }
                        if (LJIIIZ(dataCenter)) {
                            arrayList.add(ToolbarButton.WELFARE);
                        }
                        arrayList.add(ToolbarButton.CLOSE_ROOM);
                        arrayList.add(ToolbarButton.MORE);
                        arrayList.add(ToolbarButton.GAME_EXIT);
                        arrayList.add(ToolbarButton.GAME_GUESS);
                        arrayList.add(ToolbarButton.OPEN_PLATFORM_LYNX_GAME);
                        return arrayList;
                    }

                    @Override // X.C07AX
                    public final List<ToolbarButton> LIZJ(DataCenter dataCenter) {
                        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
                        IMIndustryServiceInfo iMIndustryServiceInfo;
                        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCm1;
                        Integer value;
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        ArrayList arrayList = new ArrayList();
                        Room room = (Room) dataCenter.get("data_room", (String) null);
                        if (DataCenterExtensionsKt.isBroadcastMedia(dataCenter)) {
                            arrayList.add(ToolbarButton.REVERSE_CAMERA);
                            if (!C1770106pk.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.REVERSE_MIRROR);
                            }
                            if (LJIIIZ(dataCenter)) {
                                arrayList.add(ToolbarButton.WELFARE_FOLD);
                            }
                            arrayList.add(ToolbarButton.COMMENT);
                            arrayList.add(ToolbarButton.MANAGE);
                            arrayList.add(ToolbarButton.BROADCAST_ADMIN);
                            if (!LJIIJ(room)) {
                                arrayList.add(ToolbarButton.SHARE);
                            }
                            if (LJ()) {
                                arrayList.add(ToolbarButton.BROADCAST_PAUSE);
                            }
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
                            if (roomContextLIZLLL == null || (interfaceC1162204ZtCm1 = roomContextLIZLLL.cm1()) == null || (value = interfaceC1162204ZtCm1.getValue()) == null || (value.intValue() != 1 && value.intValue() != 2 && value.intValue() != 3)) {
                                arrayList.add(ToolbarButton.PUBLIC_SCREEN_CONFIG);
                            }
                            if (C1433340nIH.LIZ(DataCenterExtensionsKt.getLiveMode(dataCenter)) || C1433340nIH.LIZIZ(DataCenterExtensionsKt.getLiveMode(dataCenter))) {
                                arrayList.add(ToolbarButton.BROADCAST_RESTART);
                            }
                            return arrayList;
                        }
                        if (DataCenterExtensionsKt.isBroadcastVideo(dataCenter)) {
                            if (room != null && (iMIndustryServiceInfo = room.imIndustryServiceInfo) != null && iMIndustryServiceInfo.isEntranceOpen) {
                                arrayList.add(ToolbarButton.LIVE_IM_ENTRANCE_MORE);
                            }
                            arrayList.add(ToolbarButton.REVERSE_CAMERA);
                            arrayList.add(ToolbarButton.REVERSE_MIRROR);
                            arrayList.add(ToolbarButton.RECORD);
                            arrayList.add(ToolbarButton.RECORD_COMBINE);
                            arrayList.add(ToolbarButton.INTERACT_GIFT);
                            if (!C1654106Sy.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.COMMENT);
                            }
                            arrayList.add(ToolbarButton.AUDIO_COMMENT);
                            if (C1773706qK.LIZJ()) {
                                arrayList.add(ToolbarButton.ANCHOR_BACKTRACK);
                            }
                            arrayList.add(ToolbarButton.MANAGE);
                            if (!LJIIJ(room)) {
                                arrayList.add(ToolbarButton.SHARE);
                            }
                            arrayList.add(ToolbarButton.BROADCAST_GIFT);
                            if (C1801206ul.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.BROADCAST_TASK);
                            }
                            if (LJIIJJI(room, dataCenter)) {
                                arrayList.add(ToolbarButton.DOU_PLUS_PROMOTE);
                            }
                            LJIIL(dataCenter);
                            if (LJIIIIZZ(room, dataCenter)) {
                                arrayList.add(ToolbarButton.POI);
                            }
                            if (LJI()) {
                                arrayList.add(ToolbarButton.HASH_TAG);
                            }
                            if (LJ()) {
                                arrayList.add(ToolbarButton.BROADCAST_PAUSE);
                            }
                            if ((C1433340nIH.LIZ(DataCenterExtensionsKt.getLiveMode(dataCenter)) || C1433340nIH.LIZIZ(DataCenterExtensionsKt.getLiveMode(dataCenter))) && ((roomSpecificSceneTypeInfo = DataCenterExtensionsKt.room(dataCenter).sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isLandscapeVertical())) {
                                arrayList.add(ToolbarButton.BROADCAST_RESTART);
                            }
                            if (SelectedMsgABHelper.LIZ(true, DataCenterExtensionsKt.room(dataCenter), DataCenterExtensionsKt.getLiveMode(dataCenter)) && !SelectedMsgABHelper.LIZJ(DataCenterExtensionsKt.room(dataCenter))) {
                                arrayList.add(ToolbarButton.PUBLIC_SCREEN_SELECTED_MESSAGE);
                            }
                            arrayList.add(ToolbarButton.BGM);
                            if (C0PM4.LIZ.getValue().getLive_anchor_clarity_open()) {
                                arrayList.add(ToolbarButton.IN_ROOM_RESOLUTION);
                            }
                            arrayList.add(ToolbarButton.ROOM_INTRO);
                            arrayList.add(ToolbarButton.ADVANCE_ANNOUNCEMENT);
                            if (LJFF()) {
                                if (AnchorFansGroupUtil.LIZ()) {
                                    arrayList.add(ToolbarButton.FAN_GROUP_MANAGE);
                                } else {
                                    arrayList.add(ToolbarButton.FNA_GROUP);
                                }
                            }
                            if (DataCenterExtensionsKt.isBroadcastVideo(dataCenter) && C06BT.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.VIDEO_PLAY);
                            }
                            if (LJIIIZ(dataCenter)) {
                                arrayList.add(ToolbarButton.WELFARE_FOLD);
                            }
                            arrayList.add(ToolbarButton.TICKET_SALE_ANCHOR_MORE);
                            arrayList.add(ToolbarButton.GAME_PROMOTE_MORE);
                            if (C077Q.LIZ(dataCenter)) {
                                arrayList.add(ToolbarButton.REN_QI_BAO);
                            }
                            if (C1800906ui.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.ANCHOR_SHOW);
                            }
                            if (LJII(room)) {
                                arrayList.add(ToolbarButton.LICENSE_INFO);
                            }
                            arrayList.add(ToolbarButton.PUBLIC_SCREEN_CONFIG);
                            if (C1646506Qa.LIZ() && !room.isMediaRoom()) {
                                arrayList.add(ToolbarButton.GUARD_BOX);
                            }
                            arrayList.add(ToolbarButton.PERMANENT_CHAT_ROOM);
                            arrayList.add(ToolbarButton.PERMANENT_CHAT_GUEST);
                        } else if (DataCenterExtensionsKt.isBroadcastAudio(dataCenter)) {
                            arrayList.add(ToolbarButton.RECORD);
                            arrayList.add(ToolbarButton.RECORD_COMBINE);
                            if (!C1654106Sy.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.COMMENT);
                            }
                            arrayList.add(ToolbarButton.AUDIO_COMMENT);
                            if (C1773706qK.LIZJ()) {
                                arrayList.add(ToolbarButton.ANCHOR_BACKTRACK);
                            }
                            arrayList.add(ToolbarButton.MANAGE);
                            if (!LJIIJ(room)) {
                                arrayList.add(ToolbarButton.SHARE);
                            }
                            arrayList.add(ToolbarButton.BROADCAST_GIFT);
                            if (C1801206ul.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.BROADCAST_TASK);
                            }
                            if (LJIIJJI(room, dataCenter)) {
                                arrayList.add(ToolbarButton.DOU_PLUS_PROMOTE);
                            }
                            LJIIL(dataCenter);
                            if (LJI()) {
                                arrayList.add(ToolbarButton.HASH_TAG);
                            }
                            if (LJ()) {
                                arrayList.add(ToolbarButton.BROADCAST_PAUSE);
                            }
                            if (C1433340nIH.LIZ(DataCenterExtensionsKt.getLiveMode(dataCenter)) || C1433340nIH.LIZIZ(DataCenterExtensionsKt.getLiveMode(dataCenter))) {
                                arrayList.add(ToolbarButton.BROADCAST_RESTART);
                            }
                            arrayList.add(ToolbarButton.BGM);
                            arrayList.add(ToolbarButton.KTV_GROUP);
                            arrayList.add(ToolbarButton.ADVANCE_ANNOUNCEMENT);
                            arrayList.add(ToolbarButton.ROOM_INTRO);
                            if (LJFF()) {
                                if (AnchorFansGroupUtil.LIZ()) {
                                    arrayList.add(ToolbarButton.FAN_GROUP_MANAGE);
                                } else {
                                    arrayList.add(ToolbarButton.FNA_GROUP);
                                }
                            }
                            if (LJIIIZ(dataCenter)) {
                                arrayList.add(ToolbarButton.WELFARE_FOLD);
                            }
                            arrayList.add(ToolbarButton.TICKET_SALE_ANCHOR_MORE);
                            arrayList.add(ToolbarButton.GAME_PROMOTE_MORE);
                            if (C077Q.LIZ(dataCenter)) {
                                arrayList.add(ToolbarButton.REN_QI_BAO);
                            }
                            if (C1800906ui.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.ANCHOR_SHOW);
                            }
                            if (LJII(room)) {
                                arrayList.add(ToolbarButton.LICENSE_INFO);
                            }
                            arrayList.add(ToolbarButton.PUBLIC_SCREEN_CONFIG);
                            if (C1646506Qa.LIZ() && !room.isMediaRoom()) {
                                arrayList.add(ToolbarButton.GUARD_BOX);
                            }
                            arrayList.add(ToolbarButton.PERMANENT_CHAT_ROOM);
                            arrayList.add(ToolbarButton.PERMANENT_CHAT_GUEST);
                        } else if (DataCenterExtensionsKt.isBroadcastScreenRecord(dataCenter)) {
                            if (!C1654106Sy.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.COMMENT);
                            }
                            arrayList.add(ToolbarButton.AUDIO_COMMENT);
                            arrayList.add(ToolbarButton.MANAGE);
                            if (C1773706qK.LIZJ() && !C1769206pb.LIZLLL(room)) {
                                arrayList.add(ToolbarButton.ANCHOR_BACKTRACK);
                            }
                            if (!LJIIJ(room)) {
                                arrayList.add(ToolbarButton.SHARE);
                            }
                            arrayList.add(ToolbarButton.BROADCAST_GIFT);
                            if (C1801206ul.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.BROADCAST_TASK);
                            }
                            if (LJIIJJI(room, dataCenter)) {
                                arrayList.add(ToolbarButton.DOU_PLUS_PROMOTE);
                            }
                            LJIIL(dataCenter);
                            if (LJIIIIZZ(room, dataCenter)) {
                                arrayList.add(ToolbarButton.POI);
                            }
                            arrayList.add(ToolbarButton.MESSAGE_PUSH);
                            if (LJI()) {
                                arrayList.add(ToolbarButton.HASH_TAG);
                            }
                            if (C18524077f.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.LIVE_CONTENT);
                            }
                            if (LJ()) {
                                arrayList.add(ToolbarButton.BROADCAST_PAUSE);
                            }
                            if (C1433340nIH.LIZ(DataCenterExtensionsKt.getLiveMode(dataCenter)) || C1433340nIH.LIZIZ(DataCenterExtensionsKt.getLiveMode(dataCenter))) {
                                arrayList.add(ToolbarButton.BROADCAST_RESTART);
                            }
                            arrayList.add(ToolbarButton.ROOM_INTRO);
                            arrayList.add(ToolbarButton.QUESTION_AND_ANSWER);
                            if (LJFF()) {
                                if (AnchorFansGroupUtil.LIZ()) {
                                    arrayList.add(ToolbarButton.FAN_GROUP_MANAGE);
                                } else {
                                    arrayList.add(ToolbarButton.FNA_GROUP);
                                }
                            }
                            if (LJIIIZ(dataCenter)) {
                                arrayList.add(ToolbarButton.WELFARE_FOLD);
                            }
                            arrayList.add(ToolbarButton.TICKET_SALE_ANCHOR_MORE);
                            arrayList.add(ToolbarButton.GAME_PROMOTE_MORE);
                            if (C077Q.LIZ(dataCenter)) {
                                arrayList.add(ToolbarButton.REN_QI_BAO);
                            }
                            if (C1800906ui.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.ANCHOR_SHOW);
                            }
                            if (new SSettingKey<Boolean>() { // from class: X.077d
                                {
                                    Boolean bool = Boolean.FALSE;
                                }
                            }.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.BGM);
                            }
                            if (LJII(room)) {
                                arrayList.add(ToolbarButton.LICENSE_INFO);
                            }
                            arrayList.add(ToolbarButton.PUBLIC_SCREEN_CONFIG);
                            if (C1646506Qa.LIZ() && !room.isMediaRoom()) {
                                arrayList.add(ToolbarButton.GUARD_BOX);
                            }
                            arrayList.add(ToolbarButton.PERMANENT_CHAT_ROOM);
                            arrayList.add(ToolbarButton.PERMANENT_CHAT_GUEST);
                        } else if (DataCenterExtensionsKt.isBroadcastThirdParty(dataCenter)) {
                            arrayList.add(ToolbarButton.PUSH_URL);
                            arrayList.add(ToolbarButton.RECORD);
                            arrayList.add(ToolbarButton.RECORD_COMBINE);
                            if (!C1654106Sy.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.COMMENT);
                            }
                            arrayList.add(ToolbarButton.AUDIO_COMMENT);
                            if (C1773706qK.LIZJ()) {
                                arrayList.add(ToolbarButton.ANCHOR_BACKTRACK);
                            }
                            arrayList.add(ToolbarButton.MANAGE);
                            if (!LJIIJ(room)) {
                                arrayList.add(ToolbarButton.SHARE);
                            }
                            arrayList.add(ToolbarButton.BROADCAST_GIFT);
                            if (C1801206ul.LIZ.getValue().booleanValue()) {
                                arrayList.add(ToolbarButton.BROADCAST_TASK);
                            }
                            if (LJIIJJI(room, dataCenter)) {
                                arrayList.add(ToolbarButton.DOU_PLUS_PROMOTE);
                            }
                            LJIIL(dataCenter);
                            if (LJI()) {
                                arrayList.add(ToolbarButton.HASH_TAG);
                            }
                            arrayList.add(ToolbarButton.ROOM_INTRO);
                            if (LJFF()) {
                                if (AnchorFansGroupUtil.LIZ()) {
                                    arrayList.add(ToolbarButton.FAN_GROUP_MANAGE);
                                } else {
                                    arrayList.add(ToolbarButton.FNA_GROUP);
                                }
                            }
                            arrayList.add(ToolbarButton.GAME_PROMOTE_MORE);
                            if (C077Q.LIZ(dataCenter)) {
                                arrayList.add(ToolbarButton.REN_QI_BAO);
                            }
                            if (LJII(room)) {
                                arrayList.add(ToolbarButton.LICENSE_INFO);
                            }
                            arrayList.add(ToolbarButton.PUBLIC_SCREEN_CONFIG);
                            if (C1646506Qa.LIZ() && !room.isMediaRoom()) {
                                arrayList.add(ToolbarButton.GUARD_BOX);
                            }
                        }
                        if (LiveFlavorUtils.isDouyin && C1770106pk.LIZ.getValue().booleanValue()) {
                            arrayList.add(ToolbarButton.BROADCAST_ADMIN);
                            arrayList.remove(ToolbarButton.REVERSE_MIRROR);
                            arrayList.remove(ToolbarButton.IN_ROOM_RESOLUTION);
                            arrayList.remove(ToolbarButton.AUDIO_COMMENT);
                        }
                        return arrayList;
                    }

                    public static boolean LJIIJJI(Room room, DataCenter dataCenter) {
                        if ((room != null && room.isDouPlusPromotion) || DouPlusUtil.LIZIZ(dataCenter).hasDouPlusEntry) {
                            return true;
                        }
                        return false;
                    }

                    public static boolean LJIIIIZZ(Room room, DataCenter dataCenter) {
                        RoomAuthStatus roomAuthStatus;
                        InterfaceC1485280oe3 interfaceC1485280oe3 = (InterfaceC1485280oe3) dataCenter.get("data_user_center", (String) null);
                        if (interfaceC1485280oe3 == null) {
                            return false;
                        }
                        IUser currentUser = interfaceC1485280oe3.getCurrentUser();
                        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
                        if (!(currentUser instanceof User) || room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || !roomAuthStatus.isEnablePoi()) {
                            return false;
                        }
                        User user = (User) currentUser;
                        if (user.getPoiInfo() == null || !user.getPoiInfo().isPoiPermission() || user.getSecret() == 1) {
                            return false;
                        }
                        return true;
                    }
                };
                config.LIZIZ = true;
                return config;
            }
        });
        LIZJ(InterfaceC1673406a9.class, new InterfaceC19845812e5<InterfaceC1673406a9>() { // from class: X.12du
            /* JADX WARN: Type inference failed for: r0v1, types: [R, X.06aF] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC1673406a9> LIZ(C19843912dm<InterfaceC1673406a9> config) {
                Intrinsics.checkNotNullParameter(config, "config");
                config.LIZ = new InterfaceC1673406a9() { // from class: X.06aF
                    @Override // X.InterfaceC1673406a9
                    public final void LIZ(List<ToolbarButton> configList) {
                        Intrinsics.checkNotNullParameter(configList, "configList");
                        configList.add(ToolbarButton.GAME_GUESS);
                    }

                    @Override // X.InterfaceC1673406a9
                    public final void LIZJ(List<ToolbarButton> configList) {
                        Intrinsics.checkNotNullParameter(configList, "configList");
                        configList.add(ToolbarButton.INTERACT_GAME_EXIT);
                        configList.add(ToolbarButton.MORE);
                    }

                    @Override // X.InterfaceC1673406a9
                    public final void LIZIZ(Context context, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C1673506aA.LJ == null) {
                            synchronized (C1673506aA.class) {
                                if (C1673506aA.LJ == null) {
                                    C1673506aA.LJ = new C078V(true);
                                }
                            }
                        }
                        C078V c078v = C1673506aA.LJ;
                        c078v.LIZIZ(ToolbarButton.MORE.extended(), new C1862007Ax(context, dataCenter));
                        c078v.LIZIZ(ToolbarButton.INTERACT_GAME_EXIT.extended(), new C06QH());
                    }
                };
                config.LIZIZ = true;
                return config;
            }
        });
        LIZJ(ILiveActionHandler.class, new InterfaceC19845812e5<ILiveActionHandler>() { // from class: X.12e7
            /* JADX WARN: Type inference failed for: r0v0, types: [R, com.bytedance.android.livesdk.schema.LiveActionHandlerImpl] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<ILiveActionHandler> LIZ(C19843912dm<ILiveActionHandler> c19843912dm) {
                c19843912dm.LIZ = new LiveActionHandlerImpl();
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        LIZJ(InterfaceC1478710oTS.class, new InterfaceC19845812e5<InterfaceC1478710oTS>() { // from class: X.12dz
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.0ofI] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC1478710oTS> LIZ(C19843912dm<InterfaceC1478710oTS> c19843912dm) {
                c19843912dm.LIZ = new InterfaceC1478710oTS() { // from class: X.0ofI
                    @Override // X.InterfaceC1478710oTS
                    public final InterfaceC1322470kPS LIZ() {
                        return (InterfaceC1322470kPS) C19845312e0.LIZIZ(InterfaceC1322470kPS.class);
                    }
                };
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        LIZJ(ILiveRecordService.class, new InterfaceC19845812e5<ILiveRecordService>() { // from class: X.12ds
            /* JADX WARN: Type inference failed for: r0v1, types: [R, X.07fU] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<ILiveRecordService> LIZ(C19843912dm<ILiveRecordService> config) {
                Intrinsics.checkNotNullParameter(config, "config");
                config.LIZ = new ILiveRecordService() { // from class: X.07fU
                    public final List<String> LIZ = new CopyOnWriteArrayList();
                    public ILiveRecordService.RecordStatus LIZIZ = ILiveRecordService.RecordStatus.UNKONW;
                    public final List<AnonymousClass0681> LIZJ = new ArrayList();
                    public final List<InterfaceC1766906pE> LIZLLL = new ArrayList();
                    public boolean LJ;
                    public boolean LJFF;
                    public Intent LJI;
                    public String LJII;

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final Intent LIZ() {
                        return this.LJI;
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final boolean LJ() {
                        return this.LJFF;
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final String getSource() {
                        return this.LJII;
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final boolean isPreview() {
                        if (this.LIZIZ == ILiveRecordService.RecordStatus.PREVIEW) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final boolean isRecording() {
                        if (this.LIZIZ == ILiveRecordService.RecordStatus.RECORDING) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void LJFF() {
                        Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) this.LIZ);
                        if (objLastOrNull == null) {
                            return;
                        }
                        ((CopyOnWriteArrayList) this.LIZ).remove(objLastOrNull);
                        AsyncTaskHook.execute(new C0HR2(), new String[]{objLastOrNull});
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void release() {
                        AsyncTaskHook.execute(new C0HR2(), ((CopyOnWriteArrayList) this.LIZ).toArray(new String[0]));
                        ((CopyOnWriteArrayList) this.LIZ).clear();
                        changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_FAILED, 0);
                        ((ArrayList) this.LIZLLL).clear();
                        ILiveRecordService.RecordStatus recordStatus = ILiveRecordService.RecordStatus.UNKONW;
                        LIZIZ(recordStatus);
                        ((ArrayList) this.LIZJ).clear();
                        this.LIZIZ = recordStatus;
                        this.LJ = false;
                        this.LJFF = false;
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void LIZJ(boolean z) {
                        this.LJFF = z;
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void LIZLLL(Intent intent) {
                        this.LJI = intent;
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void setSource(String str) {
                        this.LJII = str;
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void LJI(String path) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        ((CopyOnWriteArrayList) this.LIZ).add(path);
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void LIZIZ(ILiveRecordService.RecordStatus recording) {
                        Intrinsics.checkNotNullParameter(recording, "recording");
                        this.LIZIZ = recording;
                        Iterator<AnonymousClass0681> it = this.LIZJ.iterator();
                        while (it.hasNext()) {
                            it.next().onChange(recording);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void LJII(InterfaceC1766906pE listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        if (((ArrayList) this.LIZLLL).contains(listener)) {
                            ((ArrayList) this.LIZLLL).remove(listener);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void LJIIIIZZ(String path) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        if (((CopyOnWriteArrayList) this.LIZ).contains(path)) {
                            ((CopyOnWriteArrayList) this.LIZ).remove(path);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void LJIIIZ(InterfaceC1766906pE listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        if (!((ArrayList) this.LIZLLL).contains(listener)) {
                            ((ArrayList) this.LIZLLL).add(listener);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void addRecordStatsChangeListener(AnonymousClass0681 listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        if (!((ArrayList) this.LIZJ).contains(listener)) {
                            ((ArrayList) this.LIZJ).add(listener);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void removeRecordStatsChangeListener(AnonymousClass0681 listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        if (((ArrayList) this.LIZJ).contains(listener)) {
                            ((ArrayList) this.LIZJ).remove(listener);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRecordService
                    public final void changePublishStatus(ILiveRecordService.PublishStatus status, int i) {
                        Intrinsics.checkNotNullParameter(status, "status");
                        if (status == ILiveRecordService.PublishStatus.PUBLISH_START) {
                            this.LJ = true;
                        }
                        if (!this.LJ) {
                            return;
                        }
                        Iterator<InterfaceC1766906pE> it = this.LIZLLL.iterator();
                        while (it.hasNext()) {
                            it.next().TO(status, i);
                        }
                        if (status == ILiveRecordService.PublishStatus.PUBLISH_FAILED || status == ILiveRecordService.PublishStatus.PUBLISH_FINISH) {
                            this.LJ = false;
                        }
                    }
                };
                config.LIZIZ = true;
                return config;
            }
        });
        LIZ(InterfaceC1478710oTS.class, true).getClass();
        LIZJ(InterfaceC1322470kPS.class, new InterfaceC19845812e5<InterfaceC1322470kPS>() { // from class: X.12eC
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.1FbJ] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC1322470kPS> LIZ(C19843912dm<InterfaceC1322470kPS> c19843912dm) {
                c19843912dm.LIZ = new C2314101FbJ();
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        LIZJ(C04T1.class, new InterfaceC19845812e5<C04T1>() { // from class: X.12e4
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.12e1] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<C04T1> LIZ(C19843912dm<C04T1> c19843912dm) {
                c19843912dm.LIZ = new C19845412e1();
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        C19845412e1 c19845412e1 = (C19845412e1) LIZ(C04T1.class, true);
        c19845412e1.LIZ = new C19846812eF(this);
        c19845412e1.LIZIZ(InterfaceC1439630nSQ.class, new InterfaceC19845812e5<InterfaceC1439630nSQ>() { // from class: X.12e6
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.12eD] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC1439630nSQ> LIZ(C19843912dm<InterfaceC1439630nSQ> c19843912dm) {
                c19843912dm.LIZ = new InterfaceC1439630nSQ() { // from class: X.12eD
                    @Override // X.InterfaceC1439630nSQ
                    public final void hideStickerView() {
                        ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).hideStickerView();
                    }

                    @Override // X.InterfaceC1439630nSQ
                    public final boolean isShowStickerView() {
                        return ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isShowStickerView();
                    }

                    @Override // X.InterfaceC1439630nSQ
                    public final void releaseStickerView() {
                        ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).releaseStickerView();
                    }

                    @Override // X.InterfaceC1439630nSQ
                    public final void removeStickerFilter(C15B6 c15b6) {
                        ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).removeStickerFilter(c15b6);
                    }
                };
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        c19845412e1.LIZIZ(InterfaceC19846912eG.class, new InterfaceC19845812e5<InterfaceC19846912eG>() { // from class: X.12eB
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.12eE] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC19846912eG> LIZ(C19843912dm<InterfaceC19846912eG> c19843912dm) {
                c19843912dm.LIZ = new InterfaceC19846912eG() { // from class: X.12eE
                };
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        c19845412e1.LIZIZ(InterfaceC273290Age.class, new InterfaceC19845812e5<InterfaceC273290Age>() { // from class: X.12e8
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.0BKw] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC273290Age> LIZ(C19843912dm<InterfaceC273290Age> c19843912dm) {
                c19843912dm.LIZ = new C290710BKw();
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        c19845412e1.LIZIZ(InterfaceC1123804Kz.class, new InterfaceC19845812e5<InterfaceC1123804Kz>() { // from class: X.12e9
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.06cD] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC1123804Kz> LIZ(C19843912dm<InterfaceC1123804Kz> c19843912dm) {
                c19843912dm.LIZ = new InterfaceC1123804Kz() { // from class: X.06cD
                    @Override // X.InterfaceC1123804Kz
                    public final PickProfileDialog LIZ(Activity activity, Room room, boolean z) {
                        return new PickProfileDialog(activity, room, z);
                    }
                };
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        c19845412e1.LIZIZ(InterfaceC15807060s.class, new InterfaceC19845812e5<InterfaceC15807060s>() { // from class: X.12eA
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.067W] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC15807060s> LIZ(C19843912dm<InterfaceC15807060s> c19843912dm) {
                c19843912dm.LIZ = new InterfaceC15807060s() { // from class: X.067W
                    @Override // X.InterfaceC15807060s
                    public final Class<? extends LiveRecyclableWidget> LIZ() {
                        return C1776006qh.class;
                    }

                    @Override // X.InterfaceC15807060s
                    public final Class<? extends LiveRecyclableWidget> LIZIZ() {
                        return C06SJ.class;
                    }
                };
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
        c19845412e1.LIZIZ(IShareGuideService.class, new InterfaceC19845812e5<IShareGuideService>() { // from class: X.12dv
            /* JADX WARN: Type inference failed for: r0v1, types: [R, com.bytedance.android.livesdk.uiconfig.ShareGuideService] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<IShareGuideService> LIZ(C19843912dm<IShareGuideService> config) {
                Intrinsics.checkNotNullParameter(config, "config");
                config.LIZ = new ShareGuideService();
                config.LIZIZ = true;
                return config;
            }
        });
        c19845412e1.LIZIZ(C0BUA.class, new InterfaceC19845812e5<C0BUA>() { // from class: X.12dw
            /* JADX WARN: Type inference failed for: r0v1, types: [R, X.0BU9] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<C0BUA> LIZ(C19843912dm<C0BUA> config) {
                Intrinsics.checkNotNullParameter(config, "config");
                config.LIZ = new C0BUA() { // from class: X.0BU9
                    @Override // X.C0BUA
                    public final ShareTicketFragment LIZ(Intent intent) {
                        if (intent == null) {
                            return new ShareTicketFragment();
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("source", intent.getStringExtra("source"));
                        bundle.putString("secUid", intent.getStringExtra("secUid"));
                        bundle.putString("ticketId", intent.getStringExtra("ticketId"));
                        bundle.putString("ticketStatus", intent.getStringExtra("ticketStatus"));
                        bundle.putString("roomStatus", intent.getStringExtra("roomStatus"));
                        bundle.putString("roomId", intent.getStringExtra("roomId"));
                        ShareTicketFragment shareTicketFragment = new ShareTicketFragment();
                        shareTicketFragment.setArguments(bundle);
                        return shareTicketFragment;
                    }
                };
                config.LIZIZ = true;
                return config;
            }
        });
        c19845412e1.LIZIZ(InterfaceC1540510q58.class, new InterfaceC19845812e5<InterfaceC1540510q58>() { // from class: X.12dy
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.0q5B] */
            @Override // X.InterfaceC19845812e5
            public final C19843912dm<InterfaceC1540510q58> LIZ(C19843912dm<InterfaceC1540510q58> c19843912dm) {
                c19843912dm.LIZ = new InterfaceC1540510q58() { // from class: X.0q5B
                    @Override // X.InterfaceC1540510q58
                    public final void LIZ(GeckoClient geckoClient, String str, Map map, Map map2, C1540490q56 c1540490q56, C1540440q51 c1540440q51) {
                        if (geckoClient != null) {
                            OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                            optionCheckUpdateParams.setCustomParam(map);
                            optionCheckUpdateParams.setEnableThrottle(false);
                            optionCheckUpdateParams.setListener(new AbstractC1540680q5P(c1540490q56, c1540440q51) { // from class: X.0q5A
                                public final InterfaceC1540520q59 LIZIZ;

                                {
                                    this.LIZIZ = c1540440q51;
                                }

                                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                                public final void onDownloadProgress(UpdatePackage updatePackage, long j, long j2) {
                                    super.onDownloadProgress(updatePackage, j, j2);
                                    InterfaceC1540520q59 interfaceC1540520q59 = this.LIZIZ;
                                    if (interfaceC1540520q59 != null) {
                                        interfaceC1540520q59.LIZ(updatePackage, j, j2);
                                    }
                                }
                            });
                            geckoClient.checkUpdateMulti(str, (Map<String, List<CheckRequestBodyModel.TargetChannel>>) map2, optionCheckUpdateParams);
                        }
                    }
                };
                c19843912dm.LIZIZ = true;
                return c19843912dm;
            }
        });
    }

    public static <T> T LIZIZ(Class<T> cls) {
        if (LIZIZ == null) {
            synchronized (C19845312e0.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C19845312e0();
                }
            }
        }
        return (T) LIZIZ.LIZ(cls, true);
    }

    public final <T> C19845612e3<T> LIZJ(Class<T> cls, InterfaceC19845812e5<T> interfaceC19845812e5) {
        C19845612e3<T> c19845612e3 = new C19845612e3<>(interfaceC19845812e5);
        ((ConcurrentHashMap) this.LIZ).put(cls, c19845612e3);
        return c19845612e3;
    }

    public final <T> T LIZ(final Class<T> cls, boolean z) {
        C19845612e3 c19845612e3 = (C19845612e3) ((ConcurrentHashMap) this.LIZ).get(cls);
        if (c19845612e3 == null) {
            if (!z) {
                return null;
            }
            InterfaceC19845812e5 interfaceC19845812e5 = new InterfaceC19845812e5() { // from class: X.12e2
                /* JADX WARN: Type inference failed for: r0v6, types: [R, java.lang.Object] */
                @Override // X.InterfaceC19845812e5
                public final C19843912dm LIZ(C19843912dm c19843912dm) {
                    Class cls2 = cls;
                    try {
                        c19843912dm.LIZ = cls2.newInstance();
                        return c19843912dm;
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.se.liv318", "lam31pro23", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        throw new RuntimeException(O.C("Requested class isn't registered in LiveImplProvider and its nullary constructor isn't accessible: ", cls2.getName(), ".\n Forgot to register in LiveImplProvider or FlavorImplProvider?"));
                    } catch (InstantiationException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.se.liv318", "lam31pro23", "java/lang/InstantiationException", ProfileManager.VERSION);
                        throw new RuntimeException(O.C("Requested class isn't registered in LiveImplProvider and doesn't have public non-param constructor: ", cls2.getName(), ".\n Forgot to register in LiveImplProvider or FlavorImplProvider?"));
                    }
                }
            };
            c19845612e3 = new C19845612e3(interfaceC19845812e5);
            C19843912dm<T> c19843912dm = new C19843912dm<>();
            interfaceC19845812e5.LIZ(c19843912dm);
            c19845612e3.LIZIZ = c19843912dm;
            interfaceC19845812e5.LIZ(c19843912dm);
            c19845612e3.LIZJ = c19843912dm.LIZ;
            ((ConcurrentHashMap) this.LIZ).put(cls, c19845612e3);
        }
        C19843912dm<T> c19843912dm2 = c19845612e3.LIZIZ;
        if (c19843912dm2 == null || !c19843912dm2.LIZIZ) {
            InterfaceC19845812e5<T> interfaceC19845812e52 = c19845612e3.LIZ;
            C19843912dm<T> c19843912dm3 = new C19843912dm<>();
            interfaceC19845812e52.LIZ(c19843912dm3);
            c19845612e3.LIZIZ = c19843912dm3;
        }
        if (c19845612e3.LIZIZ.LIZIZ) {
            if (c19845612e3.LIZJ == null) {
                synchronized (C19845312e0.class) {
                    if (c19845612e3.LIZJ == null) {
                        c19845612e3.LIZJ = c19845612e3.LIZIZ.LIZ;
                    }
                }
            }
            return (T) c19845612e3.LIZJ;
        }
        T t2 = c19845612e3.LIZIZ.LIZ;
        c19845612e3.LIZIZ = null;
        return t2;
    }
}
