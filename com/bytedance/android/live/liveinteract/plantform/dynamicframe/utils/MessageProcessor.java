package com.bytedance.android.live.liveinteract.plantform.dynamicframe.utils;

import X.C274780Aj3;
import X.C297330BeK;
import X.C300370BjE;
import X.C307660Buz;
import X.InterfaceC267380ATd;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureFinishContent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.adventure.AdventureState;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IAdventureSettingContent;
import com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MessageProcessor implements OnMessageListener, Observer<KVData> {
    public final DataCenter a;
    public boolean b;
    public boolean c;
    public final IMessageManager d;

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy.removeMessageListener:");
        sb.append(this);
        ALogger.e("MessageProcessor", StringBuilderCache.release(sb));
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    public final void LIZIZ() {
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_ADVENTURE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.d;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        IMessageManager iMessageManager3 = this.d;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.CONTROL.getKey(), this);
        }
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            dataCenter.observe("cmd_anchor_broadcast_end", this);
        }
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_finish_video_talk_room_result", this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate.addMessageListener:");
        sb.append(this);
        ALogger.e("MessageProcessor", StringBuilderCache.release(sb));
    }

    public MessageProcessor(DataCenter dataCenter) {
        IMessageManager iMessageManager;
        this.a = dataCenter;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        } else {
            iMessageManager = null;
        }
        this.d = iMessageManager;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC267380ATd adventureService;
        AdventureState adventureStateLIZ;
        InterfaceC267380ATd adventureService2;
        AdventureState adventureStateLIZ2;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1677062600) {
                if (iHashCode == 819116313 && key.equals("cmd_finish_video_talk_room_result") && (adventureService2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAdventureService()) != null && (adventureStateLIZ2 = ((C300370BjE) adventureService2).LIZ()) != null) {
                    this.b = true;
                    LIZ(adventureStateLIZ2, "chatroom_end");
                    return;
                }
                return;
            }
            if (!key.equals("cmd_anchor_broadcast_end") || (adventureService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAdventureService()) == null || (adventureStateLIZ = ((C300370BjE) adventureService).LIZ()) == null) {
                return;
            }
            this.c = true;
            LIZ(adventureStateLIZ, "live_end");
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        AdventureState adventureStateLIZ;
        Long lValueOf;
        InterfaceC267380ATd adventureService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAdventureService();
        if (adventureService != null && (adventureStateLIZ = ((C300370BjE) adventureService).LIZ()) != null && (iMessage instanceof ILinkMicAdventureMessage)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage.ILinkMicAdventureMessage:");
            ILinkMicAdventureMessage iLinkMicAdventureMessage = (ILinkMicAdventureMessage) iMessage;
            sb.append(iLinkMicAdventureMessage.getMsgType());
            ALogger.i("MessageProcessor", StringBuilderCache.release(sb));
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            if (iLinkMicAdventureMessage.getMsgType() == 2) {
                ILinkMicAdventureFinishContent finishContent = iLinkMicAdventureMessage.getFinishContent();
                if (finishContent != null) {
                    lValueOf = Long.valueOf(finishContent.getOperatorId());
                } else {
                    lValueOf = null;
                }
                if (Intrinsics.areEqual(String.valueOf(lValueOf), currentUserIdStr)) {
                    LIZ(adventureStateLIZ, "act");
                }
            }
        }
    }

    public final void LIZ(AdventureState adventureState, String str) {
        IAdventureSettingContent settingContent;
        String str2;
        String str3;
        String str4;
        int size;
        String strJoinToString$default;
        String string;
        String string2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List<T> onlineUserList;
        IAdventurePlayModeInfo iAdventurePlayModeInfo = adventureState.adventureInfo;
        if (iAdventurePlayModeInfo != null && (settingContent = iAdventurePlayModeInfo.getSettingContent()) != null) {
            IAdventureStageInfo callStageInfo = settingContent.getCallStageInfo();
            List<IAdventureStageInfo> normalStageInfoList = settingContent.getNormalStageInfoList();
            if (normalStageInfoList != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) normalStageInfoList, (Function1) AFLambdaS357S0000000_5.get$arr$(15));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str5 = TalkRoomLogUtils.LJIIIZ;
            if (str5.length() == 0) {
                str2 = TalkRoomLogUtils.LJIIIIZZ;
            } else {
                str2 = str5;
            }
            linkedHashMap.put("function_type", str2);
            if (str5.length() == 0) {
                str5 = TalkRoomLogUtils.LJIIIIZZ;
            }
            linkedHashMap.put("function_type2", str5);
            if (!this.b && !this.c) {
                str3 = C297330BeK.LIZ;
            } else {
                str3 = "";
            }
            linkedHashMap.put("request_page", str3);
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            linkedHashMap.put("user_id", currentUserIdStr);
            if (C307660Buz.LIZLLL()) {
                str4 = "anchor";
            } else {
                str4 = "admin";
            }
            linkedHashMap.put("user_type", str4);
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != 0) {
                size = onlineUserList.size();
            } else {
                size = 1;
            }
            linkedHashMap.put("user_cnt", String.valueOf(size));
            if (normalStageInfoList == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(normalStageInfoList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, AFLambdaS357S0000000_5.get$arr$(16), 24, null)) == null) {
                strJoinToString$default = "[]";
            }
            linkedHashMap.put("firework_score", strJoinToString$default);
            String str6 = "0";
            if (callStageInfo == null || (string = Long.valueOf(callStageInfo.getStageLowerLimitScore()).toString()) == null) {
                string = "0";
            }
            linkedHashMap.put("call_score", string);
            if (callStageInfo != null && (string2 = Long.valueOf(callStageInfo.getStageCallDuration()).toString()) != null) {
                str6 = string2;
            }
            linkedHashMap.put("call_setting_time", str6);
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_over", linkedHashMap, IRoom.class, C274780Aj3.class);
        }
    }
}
