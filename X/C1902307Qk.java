package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.BroadcastCommonDotMessage;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BubbleDotListData;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BubbleDotPanelInfo;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1902307Qk implements OnMessageListener {
    public static final C1902307Qk a = new C1902307Qk();

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        List<Reference> listEmptyList;
        InterfaceC1702506eq interfaceC1702506eq;
        List list;
        InterfaceC1702506eq interfaceC1702506eq2;
        List list2;
        WeakReference<View> weakReference;
        View view;
        InterfaceC1702506eq interfaceC1702506eq3;
        InterfaceC1702406ep<C0C5F> interfaceC1702406epBm1;
        C0C5F value;
        Map<String, BubbleDotPanelInfo> listData;
        Map<String, BubbleDotPanelInfo> listData2;
        BubbleDotPanelInfo bubbleDotPanelInfo;
        Map<String, ItemBubbleInfo> itemBubbles;
        if (iMessage instanceof BroadcastCommonDotMessage) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702406epBm1 = roomContextLIZLLL.Bm1()) != null && (value = interfaceC1702406epBm1.getValue()) != null) {
                Map<String, C09YK> panelDotInfoMap = ((BroadcastCommonDotMessage) iMessage).b;
                Intrinsics.checkNotNullParameter(panelDotInfoMap, "panelDotInfoMap");
                if (value.LJI == null) {
                    value.LJI = new BubbleDotListData();
                }
                for (Map.Entry<String, C09YK> entry : panelDotInfoMap.entrySet()) {
                    String key = entry.getKey();
                    C09YK value2 = entry.getValue();
                    BubbleDotPanelInfo bubbleDotPanelInfo2 = new BubbleDotPanelInfo();
                    bubbleDotPanelInfo2.getItemDots().putAll(value2.c);
                    BubbleDotListData bubbleDotListData = value.LJI;
                    if (bubbleDotListData != null && (listData2 = bubbleDotListData.getListData()) != null && (bubbleDotPanelInfo = listData2.get(key)) != null && (itemBubbles = bubbleDotPanelInfo.getItemBubbles()) != null) {
                        bubbleDotPanelInfo2.getItemBubbles().putAll(itemBubbles);
                    }
                    BubbleDotListData bubbleDotListData2 = value.LJI;
                    if (bubbleDotListData2 != null && (listData = bubbleDotListData2.getListData()) != null) {
                        listData.put(key, bubbleDotPanelInfo2);
                    }
                }
                value.LJIIIIZZ = true;
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL2 == null || (interfaceC1702506eq3 = (InterfaceC1702506eq) roomContextLIZLLL2.s5.LIZ(roomContextLIZLLL2, MiddlewareRoomContext.z8[142])) == null || (listEmptyList = (List) interfaceC1702506eq3.getValue()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (true ^ listEmptyList.isEmpty()) {
                ALogger.i("AnchorToolbarDotMessageWidget", "behaviorList is not empty");
                for (Reference reference : listEmptyList) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("behavior: ");
                    sb.append(reference.get());
                    ALogger.i("AnchorToolbarDotMessageWidget", StringBuilderCache.release(sb));
                    AbstractC1799506uU abstractC1799506uU = (AbstractC1799506uU) reference.get();
                    if (abstractC1799506uU != null && (weakReference = abstractC1799506uU.a) != null && (view = weakReference.get()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, abstractC1799506uU.LJ()) != null) {
                        abstractC1799506uU.showRedDot();
                    }
                }
                C04YG c04yg = RoomContext.R9;
                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL3 != null && (interfaceC1702506eq2 = (InterfaceC1702506eq) roomContextLIZLLL3.t5.LIZ(roomContextLIZLLL3, MiddlewareRoomContext.z8[143])) != null && (list2 = (List) interfaceC1702506eq2.getValue()) != null) {
                    list2.clear();
                }
                RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL4 != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL4.s5.LIZ(roomContextLIZLLL4, MiddlewareRoomContext.z8[142])) != null && (list = (List) interfaceC1702506eq.getValue()) != null) {
                    list.clear();
                    return;
                }
                return;
            }
            ALogger.i("AnchorToolbarDotMessageWidget", "behaviorList is empty");
        }
    }
}
