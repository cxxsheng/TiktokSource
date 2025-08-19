package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.CPositionToEnlargePosition;
import com.bytedance.android.live.liveinteract.enlarge.dialog.MultiLinkEnlargeCancelOperateDialog;
import com.bytedance.android.live.liveinteract.enlarge.dialog.MultiLinkEnlargeOperateDialog;
import com.bytedance.android.live.liveinteract.enlarge.dialog.MultiLinkEnlargeSelectEnlargePositionDialog;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.model.MultiLinkEnlargeTipsConfig;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Byp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310040Byp {
    public static final long LIZ() {
        ArrayList arrayList;
        Collection onlineUserList;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            arrayList = new ArrayList();
            for (Object obj : onlineUserList) {
                if (((ILinkPlayerInfoBridge) obj).isEnlarged()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        if (((ILinkPlayerInfoBridge) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) != null) {
            return r0.getUserPosition();
        }
        return CPositionToEnlargePosition.Right.getValue();
    }

    public static final void LIZIZ(Context context, long j, boolean z, String targetUserId) {
        String str;
        String str2;
        String ownerUserIdString;
        String str3;
        boolean zLIZ;
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ;
        InterfaceC309820ByT interfaceC309820ByTLIZ;
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ2;
        InterfaceC309820ByT interfaceC309820ByTLIZ2;
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        ArrayList arrayList;
        Integer numLJI;
        long value2;
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ3;
        InterfaceC309820ByT interfaceC309820ByTLIZ3;
        IRoom value3;
        Collection onlineUserList;
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ4;
        InterfaceC309820ByT interfaceC309820ByTLIZ4;
        IRoom value4;
        int iIntValue;
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk12;
        EnlargeGuestInfo value5;
        String str4;
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ5;
        InterfaceC309820ByT interfaceC309820ByTLIZ5;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        C0CCE value6;
        C0C5M c0c5mLJJIII;
        Integer numValueOf;
        IRoom value7;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection<ILinkPlayerInfoBridge> onlineUserList2;
        String idString;
        String ownerUserIdString2;
        IRoom value8;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(context, "context");
        LinkMicPlayMode.hasCPositionPlayModeWithInt(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentPlayModes());
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        Integer numValueOf2 = null;
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList2 = linkUserInfoCenter.getOnlineUserList()) != null && (!(onlineUserList2 instanceof Collection) || !onlineUserList2.isEmpty())) {
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : onlineUserList2) {
                if (iLinkPlayerInfoBridge.isEnlarged()) {
                    IBaseUser user = iLinkPlayerInfoBridge.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                    if (room != null && (value8 = room.getValue()) != null) {
                        ownerUserIdString2 = value8.getOwnerUserIdString();
                    } else {
                        ownerUserIdString2 = null;
                    }
                    if (Intrinsics.areEqual(idString, ownerUserIdString2)) {
                        break;
                    }
                }
            }
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        targetUserId.toString();
        TalkRoomLogUtils.LJIILJJIL = targetUserId;
        boolean zLJJI = C309430Bxq.LJJI();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        if (z) {
            str = "enlarge";
        } else {
            str = "cancel_enlarge";
        }
        linkedHashMap.put("action_type", str);
        C310350BzK c310350BzK = TalkRoomLogUtils.LIZJ;
        linkedHashMap.put("current_enlarge_user_type", TalkRoomLogUtils.LJIILIIL(Integer.valueOf(c310350BzK.LIZ)));
        String str5 = "anchor";
        if (zLJJI) {
            str2 = "anchor";
        } else {
            str2 = "admin";
        }
        linkedHashMap.put("user_type", str2);
        linkedHashMap.put("enlarge_user_id", targetUserId);
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null && (value7 = room2.getValue()) != null) {
            ownerUserIdString = value7.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (!Intrinsics.areEqual(ownerUserIdString, targetUserId)) {
            str5 = "guest";
        }
        linkedHashMap.put("enlarge_user_type", str5);
        linkedHashMap.put("enlarge_open_from", String.valueOf(TalkRoomLogUtils.LJ()));
        if (c310350BzK.LIZ == 26) {
            linkedHashMap.put("is_empty_enlarge_seat", TalkRoomLogUtils.LJIJ());
        }
        C308540BwP.LIZIZ(linkedHashMap, false);
        Integer numLJI2 = C309430Bxq.LJI();
        if (numLJI2 != null && numLJI2.intValue() == 28) {
            str3 = "avatar";
        } else {
            str3 = "classic";
        }
        linkedHashMap.put("play_layout", str3);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_anchor_enlarge_guest_setting_click", linkedHashMap, IRoom.class, C274780Aj3.class);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJIIJ().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value6 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value6.LJJIII()) != null && (numValueOf = Integer.valueOf(c0c5mLJJIII.LIZ)) != null && numValueOf.intValue() == 8) {
            zLIZ = C300510BjS.d.LIZJ();
        } else {
            C300510BjS.d.getClass();
            zLIZ = C309300Bxd.LIZ("");
        }
        if (!zLIZ) {
            C300510BjS.d.getClass();
            C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
            if (c300510BjSLIZLLL != null && (interfaceC1162204ZtAl1 = c300510BjSLIZLLL.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) {
                str4 = "change";
            } else {
                str4 = "add";
            }
            if (C309430Bxq.LJJI()) {
                InterfaceC309910Byc.n2.getClass();
                if (C313420CAf.LIZ() != null) {
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        interfaceC309910BycLIZ.X1(j, targetUserId, z, str4, null);
                        return;
                    }
                    return;
                }
                InterfaceC309820ByT.LJJJJL.getClass();
                if (C313830CBu.LIZ() == null || (interfaceC309820ByTLIZ5 = C313830CBu.LIZ()) == null) {
                    return;
                }
                interfaceC309820ByTLIZ5.setCPosition(j, targetUserId, z, str4);
                return;
            }
            if (!C309430Bxq.LJJJJLI()) {
                return;
            }
            InterfaceC297550Beg.U3.getClass();
            if (C297630Beo.LIZ() != null) {
                InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                if (interfaceC297550BegLIZ == null) {
                    return;
                }
                interfaceC297550BegLIZ.setCPosition(j, targetUserId, z, str4);
                return;
            }
            IVoiceChatAdminService.Companion.getClass();
            if (C313810CBs.LIZ() == null || (iVoiceChatAdminServiceLIZ5 = C313810CBs.LIZ()) == null) {
                return;
            }
            iVoiceChatAdminServiceLIZ5.setCPosition(j, targetUserId, z, str4);
            return;
        }
        if (z) {
            C300510BjS.d.getClass();
            C300510BjS c300510BjSLIZLLL2 = C309300Bxd.LIZLLL();
            if (c300510BjSLIZLLL2 != null && (interfaceC1162204ZtZk12 = c300510BjSLIZLLL2.Zk1()) != null && (value5 = interfaceC1162204ZtZk12.getValue()) != null) {
                numValueOf2 = Integer.valueOf(value5.getEnlargeGuestType());
            }
            InterfaceC1162204Zt<IRoom> room3 = C309360Bxj.LJIIJ().getRoom();
            if (room3 != null && (value4 = room3.getValue()) != null && value4.isLiveTypeAudio()) {
                Integer numLJI3 = C309430Bxq.LJI();
                if (numLJI3 != null) {
                    iIntValue = numLJI3.intValue();
                } else {
                    iIntValue = 0;
                }
                if (LinkMicUILayout.isVoiceChat1v8(iIntValue)) {
                    int iOrdinal = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal();
                    if (numValueOf2 != null && numValueOf2.intValue() == iOrdinal) {
                        MultiLinkEnlargeOperateDialog.Companion.getClass();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C310070Bys.LIZ(j, context, targetUserId));
                        return;
                    }
                }
            }
            int iOrdinal2 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal();
            if (numValueOf2 != null && numValueOf2.intValue() == iOrdinal2) {
                if (C309430Bxq.LJJI()) {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
                        if (interfaceC309910BycLIZ2 == null) {
                            return;
                        }
                        interfaceC309910BycLIZ2.X1(j, targetUserId, true, "add", null);
                        return;
                    }
                    InterfaceC309820ByT.LJJJJL.getClass();
                    if (C313830CBu.LIZ() == null || (interfaceC309820ByTLIZ4 = C313830CBu.LIZ()) == null) {
                        return;
                    }
                    interfaceC309820ByTLIZ4.setCPosition(j, targetUserId, true, "add");
                    return;
                }
                InterfaceC297550Beg.U3.getClass();
                if (C297630Beo.LIZ() != null) {
                    InterfaceC297550Beg interfaceC297550BegLIZ2 = C297630Beo.LIZ();
                    if (interfaceC297550BegLIZ2 == null) {
                        return;
                    }
                    interfaceC297550BegLIZ2.setCPosition(j, targetUserId, true, "add");
                    return;
                }
                IVoiceChatAdminService.Companion.getClass();
                if (C313810CBs.LIZ() == null || (iVoiceChatAdminServiceLIZ4 = C313810CBs.LIZ()) == null) {
                    return;
                }
                iVoiceChatAdminServiceLIZ4.setCPosition(j, targetUserId, true, "add");
                return;
            }
            int iOrdinal3 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Single.ordinal();
            if (numValueOf2 != null && numValueOf2.intValue() == iOrdinal3) {
                MultiLinkEnlargeOperateDialog.Companion.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C310070Bys.LIZ(j, context, targetUserId));
                return;
            }
            int iOrdinal4 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double.ordinal();
            if (numValueOf2 == null || numValueOf2.intValue() != iOrdinal4) {
                return;
            }
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
            if (linkUserInfoCenter2 != null && (onlineUserList = linkUserInfoCenter2.getOnlineUserList()) != null) {
                arrayList = new ArrayList();
                for (Object obj : onlineUserList) {
                    if (((ILinkPlayerInfoBridge) obj).isEnlarged()) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = new ArrayList();
            }
            if (arrayList.size() >= 2) {
                MultiLinkEnlargeSelectEnlargePositionDialog.Companion.getClass();
                MultiLinkEnlargeSelectEnlargePositionDialog multiLinkEnlargeSelectEnlargePositionDialog = new MultiLinkEnlargeSelectEnlargePositionDialog(context);
                multiLinkEnlargeSelectEnlargePositionDialog.currRoomId = j;
                multiLinkEnlargeSelectEnlargePositionDialog.targetUserId = targetUserId;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(multiLinkEnlargeSelectEnlargePositionDialog);
            } else if (arrayList.size() == 1) {
                Integer numLJI4 = C309430Bxq.LJI();
                if ((numLJI4 != null && numLJI4.intValue() == 26) || ((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 28)) {
                    MultiLinkEnlargeOperateDialog.Companion.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C310070Bys.LIZ(j, context, targetUserId));
                    return;
                }
                int userPosition = ((ILinkPlayerInfoBridge) arrayList.get(0)).getUserPosition();
                CPositionToEnlargePosition cPositionToEnlargePosition = CPositionToEnlargePosition.Left;
                if (userPosition == ((int) cPositionToEnlargePosition.getValue())) {
                    value2 = CPositionToEnlargePosition.Right.getValue();
                } else {
                    value2 = cPositionToEnlargePosition.getValue();
                }
                if (C309430Bxq.LJJI()) {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        InterfaceC309910Byc interfaceC309910BycLIZ3 = C313420CAf.LIZ();
                        if (interfaceC309910BycLIZ3 != null) {
                            interfaceC309910BycLIZ3.De(j, targetUserId, value2, "add", null);
                        }
                    } else {
                        InterfaceC309820ByT.LJJJJL.getClass();
                        if (C313830CBu.LIZ() != null && (interfaceC309820ByTLIZ3 = C313830CBu.LIZ()) != null) {
                            interfaceC309820ByTLIZ3.updateMultiEnlargePosition(j, targetUserId, value2, "add");
                        }
                    }
                } else {
                    InterfaceC297550Beg.U3.getClass();
                    if (C297630Beo.LIZ() != null) {
                        InterfaceC297550Beg interfaceC297550BegLIZ3 = C297630Beo.LIZ();
                        if (interfaceC297550BegLIZ3 != null) {
                            interfaceC297550BegLIZ3.updateMultiEnlargePosition(j, targetUserId, value2, "add");
                        }
                    } else {
                        IVoiceChatAdminService.Companion.getClass();
                        if (C313810CBs.LIZ() != null && (iVoiceChatAdminServiceLIZ3 = C313810CBs.LIZ()) != null) {
                            iVoiceChatAdminServiceLIZ3.updateMultiEnlargePosition(j, targetUserId, value2, "add");
                        }
                    }
                }
            }
            C300510BjS.d.getClass();
            if (!C309300Bxd.LIZ("")) {
                return;
            }
            InterfaceC1162204Zt<IRoom> room4 = C309360Bxj.LJIIJ().getRoom();
            if (room4 != null && (value3 = room4.getValue()) != null && value3.isLiveTypeAudio()) {
                PluginProperty<MultiLinkEnlargeTipsConfig> pluginProperty = C0C07.LJ;
                MultiLinkEnlargeTipsConfig multiLinkEnlargeTipsConfigLIZ = pluginProperty.LIZ();
                multiLinkEnlargeTipsConfigLIZ.setHasClicked(true);
                C289910BHu.LJ(pluginProperty, multiLinkEnlargeTipsConfigLIZ);
                return;
            }
            PluginProperty<MultiLinkEnlargeTipsConfig> pluginProperty2 = C0C07.LIZLLL;
            MultiLinkEnlargeTipsConfig multiLinkEnlargeTipsConfigLIZ2 = pluginProperty2.LIZ();
            multiLinkEnlargeTipsConfigLIZ2.setHasClicked(true);
            C289910BHu.LJ(pluginProperty2, multiLinkEnlargeTipsConfigLIZ2);
            return;
        }
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL3 = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL3 != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL3.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
            numValueOf2 = Integer.valueOf(value.getEnlargeGuestType());
        }
        int iOrdinal5 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal();
        if (numValueOf2 != null && numValueOf2.intValue() == iOrdinal5) {
            return;
        }
        int iOrdinal6 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Single.ordinal();
        if (numValueOf2 != null && numValueOf2.intValue() == iOrdinal6) {
            if (C309430Bxq.LJJI()) {
                InterfaceC309910Byc.n2.getClass();
                if (C313420CAf.LIZ() != null) {
                    InterfaceC309910Byc interfaceC309910BycLIZ4 = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ4 == null) {
                        return;
                    }
                    interfaceC309910BycLIZ4.X1(j, targetUserId, false, "cancel", null);
                    return;
                }
                InterfaceC309820ByT.LJJJJL.getClass();
                if (C313830CBu.LIZ() == null || (interfaceC309820ByTLIZ2 = C313830CBu.LIZ()) == null) {
                    return;
                }
                interfaceC309820ByTLIZ2.setCPosition(j, targetUserId, false, "cancel");
                return;
            }
            InterfaceC297550Beg.U3.getClass();
            if (C297630Beo.LIZ() != null) {
                InterfaceC297550Beg interfaceC297550BegLIZ4 = C297630Beo.LIZ();
                if (interfaceC297550BegLIZ4 == null) {
                    return;
                }
                interfaceC297550BegLIZ4.setCPosition(j, targetUserId, false, "cancel");
                return;
            }
            IVoiceChatAdminService.Companion.getClass();
            if (C313810CBs.LIZ() == null || (iVoiceChatAdminServiceLIZ2 = C313810CBs.LIZ()) == null) {
                return;
            }
            iVoiceChatAdminServiceLIZ2.setCPosition(j, targetUserId, false, "cancel");
            return;
        }
        int iOrdinal7 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double.ordinal();
        if (numValueOf2 == null || numValueOf2.intValue() != iOrdinal7) {
            return;
        }
        int size = C309300Bxd.LJFF().size();
        if (size != 1) {
            if (size != 2) {
                return;
            }
            MultiLinkEnlargeCancelOperateDialog.Companion.getClass();
            MultiLinkEnlargeCancelOperateDialog multiLinkEnlargeCancelOperateDialog = new MultiLinkEnlargeCancelOperateDialog(context);
            multiLinkEnlargeCancelOperateDialog.currRoomId = j;
            multiLinkEnlargeCancelOperateDialog.targetUserId = targetUserId;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(multiLinkEnlargeCancelOperateDialog);
            return;
        }
        if (C309430Bxq.LJJI()) {
            InterfaceC309910Byc.n2.getClass();
            if (C313420CAf.LIZ() != null) {
                InterfaceC309910Byc interfaceC309910BycLIZ5 = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ5 == null) {
                    return;
                }
                interfaceC309910BycLIZ5.X1(j, targetUserId, false, "cancel", null);
                return;
            }
            InterfaceC309820ByT.LJJJJL.getClass();
            if (C313830CBu.LIZ() == null || (interfaceC309820ByTLIZ = C313830CBu.LIZ()) == null) {
                return;
            }
            interfaceC309820ByTLIZ.setCPosition(j, targetUserId, false, "cancel");
            return;
        }
        InterfaceC297550Beg.U3.getClass();
        if (C297630Beo.LIZ() != null) {
            InterfaceC297550Beg interfaceC297550BegLIZ5 = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ5 == null) {
                return;
            }
            interfaceC297550BegLIZ5.setCPosition(j, targetUserId, false, "cancel");
            return;
        }
        IVoiceChatAdminService.Companion.getClass();
        if (C313810CBs.LIZ() == null || (iVoiceChatAdminServiceLIZ = C313810CBs.LIZ()) == null) {
            return;
        }
        iVoiceChatAdminServiceLIZ.setCPosition(j, targetUserId, false, "cancel");
    }
}
