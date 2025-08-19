package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06yH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1823006yH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String requestPage, String source, String status, String toUser) {
        String ownerUserIdString;
        IRoom value;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        HashMap map = new HashMap();
        if (TextUtils.equals(status, "限时")) {
            map.put("status", "limited");
        } else if (TextUtils.equals(status, "奖励")) {
            map.put("status", "reward");
        }
        map.put("activity", source);
        map.put("request_page", requestPage);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            map.put("user_type", "anchor");
        } else {
            map.put("user_type", "guest");
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(toUser)) {
            map.put("to_user_id", toUser);
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            if (Intrinsics.areEqual(ownerUserIdString, toUser)) {
                map.put("to_user_type", "anchor");
            } else {
                map.put("to_user_type", "guest");
            }
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_seat_panel_activity_entrance_show", map, IRoom.class);
    }
}
