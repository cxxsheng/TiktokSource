package X;

import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814490xD2 {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;

    public C1814490xD2(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
    }

    public final boolean LIZ(XrRoomInfo roomInfo, boolean z) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        if (!this.LIZ && !this.LIZIZ) {
            if (z) {
                C1819650xLM.LIZIZ("no_accept_on_the_call", roomInfo);
            }
            C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
            String strLJIIZILJ = roomInfo.LJIIZILJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("auto accept! role->");
            sb.append(roomInfo.LIZ);
            sb.append(" , hasClickAccept->");
            sb.append(roomInfo.LJI.getHasClickAccept());
            sb.append(",startJoinTime->");
            sb.append(roomInfo.LJI.getStartJoinRoomTime());
            sb.append("startClickTime->");
            sb.append(roomInfo.LJI.getClickAcceptTime());
            sb.append(",acceptClickFrom->");
            sb.append(roomInfo.LJI.getAcceptClickFrom());
            String strRelease = StringBuilderCache.release(sb);
            c1814500xD3.getClass();
            c1814500xD3.LIZ.LJ(strLJIIZILJ, "RoomSecurityModel", strRelease);
            return true;
        }
        return false;
    }
}
