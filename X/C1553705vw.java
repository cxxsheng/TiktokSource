package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1553705vw {
    public static final boolean LIZ(Room room, MiddlewareRoomContext middlewareRoomContext) {
        if (room == null || middlewareRoomContext == null) {
            return false;
        }
        LiveMode streamType = room.getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        if (streamType != LiveMode.SCREEN_RECORD && streamType != LiveMode.THIRD_PARTY) {
            return false;
        }
        return true;
    }
}
