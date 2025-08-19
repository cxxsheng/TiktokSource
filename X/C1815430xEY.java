package X;

import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IXrServerMsgAbility;
import com.bytedance.android.xr.xrsdk_api.model.DispatchInfoRequest;
import com.bytedance.android.xr.xrsdk_api.model.DispatchType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815430xEY implements IXrServerMsgAbility {
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0xEm] */
    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrServerMsgAbility
    public final void dispatchFeedShareInfo(long j, List<Long> uidList, DispatchType dispatchType, int i, String str) {
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(dispatchType, "dispatchType");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchFeedShareInfo dispatchType: ");
        sb.append(dispatchType);
        sb.append(", roomId = ");
        sb.append(j);
        sb.append(", syncInfo: ");
        sb.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_msg] XrInteractMsgSender", StringBuilderCache.release(sb), 1);
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(String.valueOf(j));
        if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && serverRoom.getRoomId() != null && xrRoomInfoLIZJ.LJJI() && str != null) {
            try {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C1816600xGR.LJFF(new DispatchInfoRequest(Long.valueOf(j), uidList, Integer.valueOf(i), Integer.valueOf(dispatchType.getValue()), str), new AbstractC1816440xGB<ResultData<Object>>() { // from class: X.0xEm
                    @Override // X.AbstractC1816440xGB
                    public final C1816450xGC LIZ() {
                        return new C1816450xGC("/maya/item_sharing/info/dispatch/v2/", jCurrentTimeMillis, "unknown");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(false);
                    }

                    @Override // X.AbstractC1816440xGB, com.bytedance.android.xferrari.network.INetworkCallBack
                    public final void onSuccess(Object obj, List list) {
                        super.onSuccess(obj, list);
                    }

                    @Override // X.AbstractC1816440xGB, com.bytedance.android.xferrari.network.INetworkCallBack
                    public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                        Intrinsics.checkNotNullParameter(errorData, "errorData");
                        super.onError(errorData, list);
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.XrInteractMsgSender$serverMsgAbility$1", "dispatchFeedShareInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
