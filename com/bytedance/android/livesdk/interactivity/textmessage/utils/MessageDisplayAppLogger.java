package com.bytedance.android.livesdk.interactivity.textmessage.utils;

import X.C274780Aj3;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1000200_5;
import kotlin.jvm.internal.ALambdaS0S2110100_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MessageDisplayAppLogger {
    @JvmStatic
    public static final void LIZ(IRoomMessage iRoomMessage) {
        if (iRoomMessage == null) {
            return;
        }
        LIZIZ("livesdk_anchor_aggregated_message_show", new ALambdaS889S0100000_5(iRoomMessage, 123));
    }

    @JvmStatic
    public static final void LIZLLL(long j, long j2) {
        LIZIZ("livesdk_screen_system_msg_show_duration", new ALambdaS0S1000200_5(j, "hit_paid_relationship_gointo_overtime", j2, 3));
    }

    public static void LIZIZ(String str, Function1 function1) {
        try {
            HashMap map = new HashMap();
            function1.invoke(map);
            MiddlewareLiveLogger.inst().sendLog(str, map, new C274780Aj3(), IRoom.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.tex6.ut.mes30", "sene", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LIZJ(long j, String msgShowType, String anchorId, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(msgShowType, "msgShowType");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        LIZIZ("livesdk_screen_system_msg_click", new ALambdaS0S2110100_5(j, msgShowType, anchorId, map, z, 0));
    }

    @JvmStatic
    public static final void LJ(long j, String msgShowType, String anchorId, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(msgShowType, "msgShowType");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        if (Intrinsics.areEqual(msgShowType, "ticket_purchase")) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_paidlive_anchor_tips_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_paidlive", ProfileManager.VERSION)), IRoom.class, C274780Aj3.class);
        }
        LIZIZ("livesdk_screen_system_msg_show", new ALambdaS0S2110100_5(j, msgShowType, anchorId, map, z, 1));
    }
}
