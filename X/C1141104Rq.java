package X;

import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1141104Rq {
    public static final MiddlewareRoomContext LIZ(AbstractC904960ZVj abstractC904960ZVj) {
        Intrinsics.checkNotNullParameter(abstractC904960ZVj, "<this>");
        return ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).getMiddlewareRoomContextFromRoomSession(abstractC904960ZVj);
    }
}
