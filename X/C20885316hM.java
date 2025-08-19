package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20885316hM {
    public static String LIZIZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevLinkLayoutPreloadContext_");
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    public static C20885116hK LIZ(Long l) {
        IRoom room;
        C1627510sLS c1627510sLS = null;
        if (l != null || ((room = ((C17O1) C658270Pl8.LIZ(C17O1.class)).getRoom()) != null && (l = Long.valueOf(room.getRoomId())) != null)) {
            long jLongValue = l.longValue();
            if (jLongValue != 0) {
                C1627510sLS c1627510sLSLJFF = C183P.LJFF(LIZIZ(jLongValue));
                if (c1627510sLSLJFF instanceof C20885116hK) {
                    c1627510sLS = c1627510sLSLJFF;
                }
                return (C20885116hK) c1627510sLS;
            }
        }
        return null;
    }
}
