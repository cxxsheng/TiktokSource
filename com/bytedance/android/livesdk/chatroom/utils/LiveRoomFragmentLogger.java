package com.bytedance.android.livesdk.chatroom.utils;

import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC275220Ajl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveRoomFragmentLogger {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(233));

    @JvmStatic
    public static final void LIZ(int i, boolean z, int i2, InterfaceC275220Ajl interfaceC275220Ajl, DrawToNextReason reason, String str, int i3) {
        InterfaceC275220Ajl realAction;
        IRoom curRoom;
        String str2;
        Object obj;
        String str3;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (i != -1 && interfaceC275220Ajl != null && (realAction = interfaceC275220Ajl.getRealAction()) != null && (curRoom = realAction.getCurRoom()) != null) {
            if (i2 < i) {
                str2 = "down";
            } else {
                str2 = "up";
            }
            HashMap map = new HashMap();
            map.put("direction", str2);
            map.put("room_id", curRoom.getIdStr());
            map.put("anchor_id", curRoom.getOwnerUserIdString());
            map.put("request_id", curRoom.getRequestId());
            map.put(MiPushCommandMessage.KEY_REASON, reason.getReason());
            if (str != null && str.length() > 0) {
                map.put("feedback_id", str);
            }
            String str4 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_first_live", obj);
            if (!((Boolean) LIZ.getValue()).booleanValue()) {
                map.put("action_type", "draw");
            }
            if (i3 != 21) {
                if (i3 != 22) {
                    if (i3 != 100001) {
                        str3 = "live";
                    } else {
                        str3 = "guide_card";
                    }
                } else {
                    str3 = "anti_addiction";
                }
            } else {
                str3 = "satisfaction_feedback";
            }
            map.put("before_feed_item_type", str3);
            if (Intrinsics.areEqual(str3, "live")) {
                InterfaceC275220Ajl realAction2 = interfaceC275220Ajl.getRealAction();
                if (realAction2 != null && realAction2.isRoomEnd()) {
                    str4 = "0";
                }
                map.put("before_live_status", str4);
            }
            C2359291HGy.LIZLLL().sendLog("draw_to_next", map, C274780Aj3.class);
        }
    }
}
