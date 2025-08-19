package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment;

import X.C1678306aw;
import X.C1704406f9;
import X.C1721806hx;
import X.InterfaceC1702406ep;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS13S1101000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayCommentStatisticLog {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ(DataCenter dataCenter) {
        String str;
        HashMap map = new HashMap();
        if (DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        map.put("vs_screen_type", str);
        return map;
    }

    @JvmStatic
    public static final void LIZJ(DataCenter dataCenter) {
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        if (dataCenter == null) {
            return;
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
            interfaceC1702406epBl1.LIZ(new ALambdaS129S1100000_3("input_thumnail_bar_show", dataCenter, 5));
        }
    }

    @JvmStatic
    public static final void LJ(DataCenter dataCenter) {
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        if (dataCenter == null) {
            return;
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
            interfaceC1702406epBl1.LIZ(new ALambdaS129S1100000_3("shield_comments_icon_show", dataCenter, 6));
        }
    }

    @JvmStatic
    public static final void LIZIZ(DataCenter dataCenter, String sourceFrom) {
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        if (dataCenter == null) {
            return;
        }
        HashMap mapLIZ = LIZ(dataCenter);
        mapLIZ.put("vs_scene_source", sourceFrom);
        C1721806hx.LIZ(dataCenter).LIZLLL("input_thumnail_bar_click", mapLIZ, new Object[0]);
    }

    @JvmStatic
    public static final void LJFF(int i, DataCenter dataCenter) {
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        if (dataCenter == null) {
            return;
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
            interfaceC1702406epBl1.LIZ(new ALambdaS13S1101000_3("shield_comments_set_icon_show", dataCenter, i, 0));
        }
    }

    @JvmStatic
    public static final void LJI(long j, DataCenter dataCenter) {
        if (dataCenter == null) {
            return;
        }
        HashMap mapLIZ = LIZ(dataCenter);
        mapLIZ.put("duration", String.valueOf(j));
        C1721806hx.LIZ(dataCenter).LIZLLL("shield_comments_set_panel_duration", mapLIZ, new Object[0]);
    }

    @JvmStatic
    public static final void LIZLLL(DataCenter dataCenter, Map map, boolean z) {
        String str;
        if (dataCenter == null) {
            return;
        }
        HashMap mapLIZ = LIZ(dataCenter);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        mapLIZ.put("vs_emoji_pannel_type", str);
        if (map != null) {
            mapLIZ.putAll(map);
        }
        C1721806hx.LIZ(dataCenter).LIZLLL("comment_emoji_icon_click", mapLIZ, new Object[0]);
    }
}
