package X;

import com.bytedance.android.livesdk.message.model.ag.ActivityMagicAsianGamesMessage;
import com.bytedance.android.livesdk.message.model.ag.ActivityMagicAsianGamesMessage__ProtoDecoder;
import com.bytedance.android.livesdk.message.model.ag.CollectModule;
import com.bytedance.android.livesdk.message.model.ag.LatestNewsModule;
import com.bytedance.android.livesdk.message.model.ag.MedalRankListModule;
import com.bytedance.android.livesdk.message.model.ag.ScheduleModule;
import com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2425709Vs {
    public static InterfaceC21248117ym LIZIZ() {
        return ActivityMagicAsianGamesMessage__ProtoDecoder.META;
    }

    public static ActivityMagicAsianGamesMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ActivityMagicAsianGamesMessage activityMagicAsianGamesMessage = new ActivityMagicAsianGamesMessage();
        ActivityMagicAsianGamesMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ActivityMagicAsianGamesMessage__ProtoDecoder.meta_push_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            activityMagicAsianGamesMessage.push_id = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ActivityMagicAsianGamesMessage__ProtoDecoder.meta_push_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            activityMagicAsianGamesMessage.push_content = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ActivityMagicAsianGamesMessage__ProtoDecoder.meta_platform;
        if (dataNode.contains(interfaceC21252217zR3)) {
            activityMagicAsianGamesMessage.platform = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ActivityMagicAsianGamesMessage__ProtoDecoder.meta_video_card;
        if (dataNode.contains(interfaceC21252217zR4)) {
            activityMagicAsianGamesMessage.video_card = (VideoCardPushModule) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ActivityMagicAsianGamesMessage__ProtoDecoder.meta_medal_list;
        if (dataNode.contains(interfaceC21252217zR5)) {
            activityMagicAsianGamesMessage.medal_list = (MedalRankListModule) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ActivityMagicAsianGamesMessage__ProtoDecoder.meta_collect;
        if (dataNode.contains(interfaceC21252217zR6)) {
            activityMagicAsianGamesMessage.collect = (CollectModule) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ActivityMagicAsianGamesMessage__ProtoDecoder.meta_popular_star;
        if (dataNode.contains(interfaceC21252217zR7)) {
            activityMagicAsianGamesMessage.popular_star = (ScheduleModule) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ActivityMagicAsianGamesMessage__ProtoDecoder.meta_hot_live;
        if (dataNode.contains(interfaceC21252217zR8)) {
            activityMagicAsianGamesMessage.hot_live = (LatestNewsModule) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ActivityMagicAsianGamesMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR9)) {
            activityMagicAsianGamesMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR9);
        }
        return activityMagicAsianGamesMessage;
    }
}
