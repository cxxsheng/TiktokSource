package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19650511ng {
    @JvmStatic
    public static RoomContext LIZIZ(String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        String strLIZ = LIZ(roomId, uniqueKey, source);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(strLIZ);
        C1627510sLS c1627510sLS = null;
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        RoomContext roomContext = (RoomContext) c1627510sLSLJFF;
        if (roomContext == null) {
            C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(RoomContext.class);
            if (c1627510sLSLJFF2 instanceof RoomContext) {
                c1627510sLS = c1627510sLSLJFF2;
            }
            RoomContext roomContext2 = (RoomContext) c1627510sLS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("previewKey=");
            sb.append(strLIZ);
            sb.append(" and result=");
            sb.append(roomContext2);
            C1EWE.LIZIZ(6, "GameCP_RoomContext", StringBuilderCache.release(sb));
            return roomContext2;
        }
        return roomContext;
    }

    @JvmStatic
    public static String LIZ(String roomId, String uniqueKey, String source) {
        Room roomLIZJ;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        if (roomId.length() == 0 && ((roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ()) == null || (roomId = Long.valueOf(roomLIZJ.getId()).toString()) == null)) {
            roomId = "";
        }
        if (Intrinsics.areEqual(source, "PREVIEW") && uniqueKey.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(roomId);
            sb.append('_');
            sb.append(source);
            return StringBuilderCache.release(sb);
        }
        if (Intrinsics.areEqual(source, "PREVIEW") && uniqueKey.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(uniqueKey);
            sb2.append('_');
            sb2.append(source);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(roomId);
        sb3.append('_');
        sb3.append(source);
        return StringBuilderCache.release(sb3);
    }
}
