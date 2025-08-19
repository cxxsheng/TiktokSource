package com.bytedance.android.live;

import X.C06W1;
import X.C1486650ogG;
import X.C1605080rlH;
import X.C1627510sLS;
import X.C1635900sYz;
import X.C1GQ6;
import X.C274780Aj3;
import X.InterfaceC1162704Zy;
import X.InterfaceC1413680mmZ;
import X.InterfaceC1604950rl4;
import X.InterfaceC1702406ep;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.live.room.api.ILiveExperienceProxyService;
import com.bytedance.android.live.room.util.AudienceInflateUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class LiveExperienceProxyService implements ILiveExperienceProxyService {
    @Override // com.bytedance.android.live.room.api.ILiveExperienceProxyService
    public void collectReportTask(Map<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.DRESS_SHOW, data, null);
    }

    @Override // com.bytedance.android.live.room.api.ILiveExperienceProxyService
    public void repotTopSpaceHeight(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusHeight=");
        sb.append(i);
        ALogger.d("LiveTopSpaceHeightCheck", StringBuilderCache.release(sb));
        if ((i == 0 && new SSettingKey<C1605080rlH>() { // from class: X.0rlG
            {
                new C1605080rlH();
                new C1605080rlH();
            }
        }.getValue().LIZ()) || new SSettingKey<C1605080rlH>() { // from class: X.0rlG
            {
                new C1605080rlH();
                new C1605080rlH();
            }
        }.getValue().LIZIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("status_height", String.valueOf(i));
            MiddlewareLiveLogger.inst().sendLogAsync("livesdk_top_space_height", linkedHashMap, IRoom.class, C274780Aj3.class);
        }
    }

    @Override // com.bytedance.android.live.room.api.ILiveExperienceProxyService
    public void scheduleP0WidgetLoadTask(C1627510sLS dataContext, C1GQ6 widgetLoadTask, View contentView) {
        MiddlewareRoomContext middlewareRoomContext;
        InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> interfaceC1702406epQn1;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(widgetLoadTask, "widgetLoadTask");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        if ((dataContext instanceof RoomContext) && (middlewareRoomContext = (MiddlewareRoomContext) dataContext) != null && (interfaceC1702406epQn1 = middlewareRoomContext.qn1()) != null) {
            interfaceC1702406epQn1.LIZ(new ALambdaS505S0200000_32(widgetLoadTask, contentView, 1));
        }
    }

    @Override // com.bytedance.android.live.room.api.ILiveExperienceProxyService
    public void requestRankBackend(C1627510sLS c1627510sLS, long j, LifecycleOwner lifecycleOwner, InterfaceC1604950rl4 listener) {
        RoomContext roomContext;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyPl1;
        IRoomModuleService iRoomModuleService;
        ILiveRoomBackendUtils liveRoomBackendUtils;
        boolean z;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((c1627510sLS instanceof RoomContext) && (roomContext = (RoomContext) c1627510sLS) != null) {
            InterfaceC1162704Zy<Boolean> interfaceC1162704ZyOl1 = roomContext.Ol1();
            if ((interfaceC1162704ZyOl1 == null || !Intrinsics.areEqual(interfaceC1162704ZyOl1.getValue(), Boolean.TRUE)) && (((interfaceC1162704ZyPl1 = roomContext.Pl1()) == null || !Intrinsics.areEqual(interfaceC1162704ZyPl1.getValue(), Boolean.TRUE)) && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null)) {
                BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
                if (value != null && value.getRank()) {
                    z = true;
                } else {
                    z = false;
                }
                ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, j, roomContext, RoomRankMessage.class, AFLambdaS330S0000000_32.get$arr$(1), null, new ALambdaS642S0200000_32(roomContext, listener, 0), null, lifecycleOwner, null, z, false, false, 3152, null);
            }
            InterfaceC1162704Zy<Boolean> interfaceC1162704ZyOl12 = roomContext.Ol1();
            if (interfaceC1162704ZyOl12 != null) {
                interfaceC1162704ZyOl12.setValue(Boolean.TRUE);
            }
        }
    }

    @Override // com.bytedance.android.live.room.api.ILiveExperienceProxyService
    public void showUserDialog(int i, Context context, DataCenter dataCenter, IRoom room) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(room, "room");
        long jCurrentTimeMillis = System.currentTimeMillis();
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            boolValueOf = Boolean.valueOf(iKtvService.isInKtvState(8));
        } else {
            boolValueOf = null;
        }
        HashMap map = new HashMap();
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            map.put("live_type", "voice_live");
            map.put("function_type", "ktv");
        }
        int iIntValue = 0;
        MiddlewareLiveLogger.inst().sendLog("livesdk_rd_live_user_rank_click_enter", map, new C274780Aj3(), IRoom.class);
        Integer num = (Integer) dataCenter.get("data_member_count", (String) 0);
        if (num != null) {
            iIntValue = num.intValue();
        }
        C06W1 c06w1LJIIIZ = C1635900sYz.LJIIIZ();
        if (c06w1LJIIIZ != null) {
            c06w1LJIIIZ.sY(context, i, room, String.valueOf(iIntValue), jCurrentTimeMillis, null, AFLambdaS363S0000000_10.get$arr$(2));
        }
    }

    @Override // com.bytedance.android.live.room.api.ILiveExperienceProxyService
    public View tryNitaInflate(String logTag, int i, String nitaTag, Activity activity, ViewGroup viewGroup, boolean z, LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        if (activity == null) {
            return null;
        }
        return AudienceInflateUtil.LIZIZ(logTag, i, nitaTag, activity, viewGroup, z, layoutInflater);
    }
}
