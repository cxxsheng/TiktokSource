package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.LIVE_GROUP_COMPONENT_DRAG_EXPAND_ENABLE;
import com.bytedance.android.livesdkapi.thirdrow.ThirdRowContentCount;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.07Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1922007Xz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, DataCenter dataCenter) {
        InterfaceC1702306eo<ThirdRowContentCount> interfaceC1702306eoAn1;
        ThirdRowContentCount value;
        InterfaceC1162204Zt<Integer> activityBannerCount;
        if (LIVE_GROUP_COMPONENT_DRAG_EXPAND_ENABLE.INSTANCE.getValue().booleanValue()) {
            MiddlewareRoomContext.y8.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
            if (middlewareRoomContextLIZ != null && (interfaceC1702306eoAn1 = middlewareRoomContextLIZ.an1()) != null && (value = interfaceC1702306eoAn1.getValue()) != null && (activityBannerCount = value.getActivityBannerCount()) != null) {
                activityBannerCount.setValue(Integer.valueOf(i));
            }
        }
    }

    public static void LIZIZ(int i, DataCenter dataCenter) {
        InterfaceC1702306eo<ThirdRowContentCount> interfaceC1702306eoAn1;
        ThirdRowContentCount value;
        InterfaceC1162204Zt<Integer> normalBannerCount;
        if (LIVE_GROUP_COMPONENT_DRAG_EXPAND_ENABLE.INSTANCE.getValue().booleanValue()) {
            MiddlewareRoomContext.y8.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
            if (middlewareRoomContextLIZ != null && (interfaceC1702306eoAn1 = middlewareRoomContextLIZ.an1()) != null && (value = interfaceC1702306eoAn1.getValue()) != null && (normalBannerCount = value.getNormalBannerCount()) != null) {
                normalBannerCount.setValue(Integer.valueOf(i));
            }
        }
    }
}
