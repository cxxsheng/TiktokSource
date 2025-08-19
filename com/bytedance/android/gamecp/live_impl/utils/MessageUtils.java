package com.bytedance.android.gamecp.live_impl.utils;

import X.C2420709Tu;
import X.C2439409aP;
import X.C2475009g9;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.live_impl.message.GameIntroduceMessage;
import com.bytedance.android.gamecp.live_impl.message.GameOnLivePromoteMessage;
import com.bytedance.android.gamecp.live_impl.message.GamePromoteUserMetaMessage;
import com.bytedance.android.gamecp.live_impl.message.InteractionPlayBanMessage;
import com.bytedance.android.gamecp.live_impl.message.InteractionPlayOpenCloudGameMessage;
import com.bytedance.android.gamecp.live_impl.message.InteractionPlayRealNameAuthMessage;
import com.bytedance.android.gamecp.live_impl.message.InteractionPlayToastMessage;
import com.bytedance.android.gamecp.live_impl.message.PlayDebugEntranceMessage;
import com.bytedance.android.gamecp.live_impl.message.TeamPlayApplyListChangeMessage;
import com.bytedance.android.gamecp.live_impl.message.TeamPlayApplyPermitMessage;
import com.bytedance.android.gamecp.live_impl.message.TeamPlayInteractiveBarMessage;
import com.bytedance.android.gamecp.live_impl.message.TeamPlayTeamInfoMessage;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* loaded from: classes51.dex */
public class MessageUtils {
    public static void injectMessage() {
        String str;
        if (GameCpTargetUtils.isSaaS()) {
            str = "WebcastOpen";
        } else {
            str = "Webcast";
        }
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("GameCPBaseMessage");
        map.put(StringBuilderCache.release(sb), C2475009g9.class);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("GameCPUserRoomMetaMessage");
        map.put(StringBuilderCache.release(sb2), GamePromoteUserMetaMessage.class);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("GameIntroduceMessage");
        map.put(StringBuilderCache.release(sb3), GameIntroduceMessage.class);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("GameOnLivePromoteMessage");
        map.put(StringBuilderCache.release(sb4), GameOnLivePromoteMessage.class);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append("PlayDebugEntranceMessage");
        map.put(StringBuilderCache.release(sb5), PlayDebugEntranceMessage.class);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append("InteractionPlayOpenCloudGameMessage");
        map.put(StringBuilderCache.release(sb6), InteractionPlayOpenCloudGameMessage.class);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(str);
        sb7.append("InteractionPlayRealNameAuthMessage");
        map.put(StringBuilderCache.release(sb7), InteractionPlayRealNameAuthMessage.class);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(str);
        sb8.append("InteractionPlayToastMessage");
        map.put(StringBuilderCache.release(sb8), InteractionPlayToastMessage.class);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(str);
        sb9.append("InteractionPlayBanMessage");
        map.put(StringBuilderCache.release(sb9), InteractionPlayBanMessage.class);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(str);
        sb10.append("TeamPlayApplyPermitMessage");
        map.put(StringBuilderCache.release(sb10), TeamPlayApplyPermitMessage.class);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(str);
        sb11.append("TeamPlayInteractiveBarMessage");
        map.put(StringBuilderCache.release(sb11), TeamPlayInteractiveBarMessage.class);
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(str);
        sb12.append("TeamPlayApplyListChangeMessage");
        map.put(StringBuilderCache.release(sb12), TeamPlayApplyListChangeMessage.class);
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append(str);
        sb13.append("TeamPlayTeamInfoMessage");
        map.put(StringBuilderCache.release(sb13), TeamPlayTeamInfoMessage.class);
        ExternalMessageInject.LIZIZ().injectAllMessageClz(map);
        C2439409aP.LJ.LIZIZ();
        C2420709Tu.LIZ();
    }
}
