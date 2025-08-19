package X;

import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19650611nh {
    @JvmStatic
    public static C0QEQ LIZ(String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        RoomContext.g1.getClass();
        sb.append(C19650511ng.LIZ(roomId, uniqueKey, source));
        sb.append("_toolbar_context");
        String strRelease = StringBuilderCache.release(sb);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(strRelease);
        C1627510sLS c1627510sLS = null;
        if (!(c1627510sLSLJFF instanceof C0QEQ)) {
            c1627510sLSLJFF = null;
        }
        C0QEQ c0qeq = (C0QEQ) c1627510sLSLJFF;
        if (c0qeq == null) {
            C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(C0QEQ.class);
            if (c1627510sLSLJFF2 instanceof C0QEQ) {
                c1627510sLS = c1627510sLSLJFF2;
            }
            C0QEQ c0qeq2 = (C0QEQ) c1627510sLS;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("previewKey=");
            sb2.append(strRelease);
            sb2.append(" and result=");
            sb2.append(c0qeq2);
            C1EWE.LIZIZ(6, "GameCP_RoomContext", StringBuilderCache.release(sb2));
            return c0qeq2;
        }
        return c0qeq;
    }
}
