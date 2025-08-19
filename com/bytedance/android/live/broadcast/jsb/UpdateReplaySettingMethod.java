package com.bytedance.android.live.broadcast.jsb;

import X.AbstractC1443450nYa;
import X.C07OV;
import X.C0PF0;
import X.C1463590o54;
import X.C2359291HGy;
import X.C289910BHu;
import X.InterfaceC1485280oe3;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.bytedance.android.live.browser.jsbridge.base.LiveUpdateReplaySettingResultModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class UpdateReplaySettingMethod extends AbstractC1443450nYa<C0PF0, LiveUpdateReplaySettingResultModel> {
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r13.isPaidLive() == true) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b4, code lost:
    
        if (r0.getValue().intValue() == 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r17, com.bytedance.ies.web.jsbridge2.CallContext r18) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.jsb.UpdateReplaySettingMethod.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }

    public final void LJIIIZ(FragmentActivity fragmentActivity, final Room room, final boolean z, final boolean z2) {
        long id;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        PermissionSwitchUpdateUtil.LIZLLL(fragmentActivity, 0, z, id, new Function1<C1463590o54, Unit>() { // from class: com.bytedance.android.live.broadcast.jsb.UpdateReplaySettingMethod$doCheckStateChangedNew$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1463590o54 c1463590o54) {
                String currentUserIdStr;
                String str;
                String str2;
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                C1463590o54 it = c1463590o54;
                Intrinsics.checkNotNullParameter(it, "it");
                if (z && z2) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a388);
                }
                if (C07OV.LIZ.getValue().booleanValue()) {
                    IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                    String idStr = null;
                    if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                        currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
                    } else {
                        currentUserIdStr = null;
                    }
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    HashMap map = new HashMap();
                    boolean z3 = z;
                    Room room2 = room;
                    if (z3) {
                        str = "open";
                    } else {
                        str = "close";
                    }
                    map.put("is_open", str);
                    map.put("request_page", "live_room");
                    map.put("live_status_type", "live_on");
                    if (z3) {
                        str2 = "on";
                    } else {
                        str2 = "off";
                    }
                    map.put("to_status", str2);
                    map.put("anchor_id", String.valueOf(currentUserIdStr));
                    if (room2 != null) {
                        idStr = room2.getIdStr();
                    }
                    map.put("room_id", String.valueOf(idStr));
                    iLiveLoggerLIZLLL.sendLog("livesdk_live_record_status", map, Room.class);
                }
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
                Boolean boolValueOf = Boolean.valueOf(it.a);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                UpdateReplaySettingMethod updateReplaySettingMethod = this;
                LiveUpdateReplaySettingResultModel liveUpdateReplaySettingResultModel = new LiveUpdateReplaySettingResultModel();
                liveUpdateReplaySettingResultModel.LIZ(LiveUpdateReplaySettingResultModel.Code.Success);
                updateReplaySettingMethod.finishWithResult(liveUpdateReplaySettingResultModel);
                PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_PLAY_AUTO_PUBLISH;
                Boolean boolValueOf2 = Boolean.valueOf(it.b);
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, boolValueOf2);
                PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_COMMERCE_REPLAY_SWITCH_ENABLE;
                Boolean boolValueOf3 = Boolean.valueOf(it.d);
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, boolValueOf3);
                PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
                Boolean boolValueOf4 = Boolean.valueOf(it.f);
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, boolValueOf4);
                if (!it.a) {
                    Boolean boolValueOf5 = Boolean.valueOf(it.b);
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, boolValueOf5);
                    PluginProperty<Boolean> pluginProperty5 = LivePluginProperties.LIVE_PLAY_AUTO_SYNC_TO_XT;
                    Boolean boolValueOf6 = Boolean.valueOf(it.c);
                    pluginProperty5.getClass();
                    C289910BHu.LJ(pluginProperty5, boolValueOf6);
                    ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
                    HashMap map2 = new HashMap();
                    map2.put("action_type", "0");
                    map2.put("event_page", "live_take_page");
                    map2.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                    iLiveLoggerLIZLLL2.sendLog("livesdk_live_replay_is_auto_publish", map2, new Object[0]);
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS914S0100000_30(this, 150));
    }

    public final void LJIIIIZZ(FragmentActivity fragmentActivity, Room room, boolean z, boolean z2) {
        long id;
        String currentUserIdStr;
        String str;
        String str2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        PermissionSwitchUpdateUtil.LIZLLL(fragmentActivity, 0, z, id, new ALambdaS914S0100000_30(this, 148), new ALambdaS914S0100000_30(this, 149));
        if (z && z2) {
            ToastUtil.centerToast(R.string.__res_0x7f11a388);
        }
        if (C07OV.LIZ.getValue().booleanValue()) {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            String idStr = null;
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            if (z) {
                str = "open";
            } else {
                str = "close";
            }
            map.put("is_open", str);
            map.put("request_page", "live_room");
            map.put("live_status_type", "live_on");
            if (z) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            map.put("to_status", str2);
            map.put("anchor_id", String.valueOf(currentUserIdStr));
            if (room != null) {
                idStr = room.getIdStr();
            }
            map.put("room_id", String.valueOf(idStr));
            iLiveLoggerLIZLLL.sendLog("livesdk_live_record_status", map, Room.class);
        }
    }
}
