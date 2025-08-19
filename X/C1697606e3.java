package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06e3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1697606e3 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(ImageModel imageModel) {
        List<String> list;
        if (imageModel == null || (list = imageModel.mUrls) == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    @JvmStatic
    public static final void LIZIZ(long j) {
        C1666506Xs.i.getClass();
        C1666506Xs c1666506XsLIZ = C1556005wJ.LIZ();
        if (c1666506XsLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyOnBackground,roomId：");
            sb.append(j);
            ALogger.d("RoomFeedbackContext", StringBuilderCache.release(sb));
            ((InterfaceC1616790s4A) c1666506XsLIZ.g.LIZ(c1666506XsLIZ, C1666506Xs.j[3])).LIZ(Long.valueOf(j));
        }
    }

    @JvmStatic
    public static final void LIZJ(long j) {
        C1666506Xs.i.getClass();
        C1666506Xs c1666506XsLIZ = C1556005wJ.LIZ();
        if (c1666506XsLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyOnForeground,roomId：");
            sb.append(j);
            ALogger.d("RoomFeedbackContext", StringBuilderCache.release(sb));
            ((InterfaceC1616790s4A) c1666506XsLIZ.e.LIZ(c1666506XsLIZ, C1666506Xs.j[2])).LIZ(Long.valueOf(j));
        }
    }

    @JvmStatic
    public static final boolean LIZLLL(int i, DataCenter dataCenter) {
        RoomContext roomContextLIZLLL;
        InterfaceC1162304Zu interfaceC1162304Zu;
        List list;
        String idStr;
        String idStr2;
        Boolean boolLIZ = C1697806e5.LIZ.getValue().LIZ();
        if (boolLIZ == null || !boolLIZ.booleanValue() || dataCenter == null || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2)) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.x9.LIZ(roomContextLIZLLL, RoomContext.S9[46])) == null || (list = (List) interfaceC1162304Zu.getValue()) == null) {
            return false;
        }
        Iterator it = list.iterator();
        boolean zLIZ = false;
        while (it.hasNext()) {
            InterfaceC1698106e8 interfaceC1698106e8 = (InterfaceC1698106e8) ((Reference) it.next()).get();
            if (interfaceC1698106e8 != null) {
                if (!zLIZ && (zLIZ = interfaceC1698106e8.LIZ())) {
                    FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
                    monitor.LIZ = "LightFeedbackUtil";
                    monitor.LIZJ("shouldInterceptLeaveRoom");
                    Pair[] pairArr = new Pair[3];
                    Room room = DataCenterExtensionsKt.room(dataCenter);
                    if (room != null) {
                        idStr = room.getIdStr();
                    } else {
                        idStr = null;
                    }
                    pairArr[0] = TuplesKt.to("roomId", idStr);
                    pairArr[1] = TuplesKt.to("room action", Integer.valueOf(i));
                    pairArr[2] = TuplesKt.to("interceptor", interfaceC1698106e8);
                    monitor.LIZIZ(pairArr);
                    monitor.LIZLLL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("shouldInterceptLeaveRoom.roomId:");
                    Room room2 = DataCenterExtensionsKt.room(dataCenter);
                    if (room2 != null) {
                        idStr2 = room2.getIdStr();
                    } else {
                        idStr2 = null;
                    }
                    sb.append(idStr2);
                    sb.append("\tthe interceptor:");
                    sb.append(interfaceC1698106e8);
                    ALogger.i("LightFeedbackUtil", StringBuilderCache.release(sb));
                }
            } else {
                it.remove();
            }
        }
        return zLIZ;
    }
}
