package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06HH, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06HH {
    @JvmStatic
    public static C1641006Nx LIZ() {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        C1627510sLS c1627510sLS = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            iHashCode = roomContextLIZLLL.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("CastScreenViewModel");
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(StringBuilderCache.release(sb));
        if (c1627510sLSLJFF instanceof C1641006Nx) {
            c1627510sLS = c1627510sLSLJFF;
        }
        return (C1641006Nx) c1627510sLS;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1641006Nx LIZIZ(com.bytedance.ies.sdk.widgets.DataCenter r7) {
        /*
            r6 = 0
            java.lang.String r5 = "CastScreenViewModel"
            if (r7 == 0) goto L2a
            X.05y3 r0 = com.bytedance.android.livesdk.chatroom.VSDataContext.f6253m
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.VSDataContext r0 = X.C1566805y3.LIZIZ(r7)
            r1 = 1
            if (r0 == 0) goto L23
            boolean r0 = r0.LLFZ()
            if (r0 != r1) goto L23
        L17:
            X.0sLS r1 = X.C183P.LJFF(r5)
            boolean r0 = r1 instanceof X.C1641006Nx
            if (r0 != 0) goto L20
            r1 = 0
        L20:
            X.06Nx r1 = (X.C1641006Nx) r1
            return r1
        L23:
            X.06iX r0 = X.C1756906nc.LIZLLL(r7)
            if (r0 == 0) goto L2a
            goto L17
        L2a:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r7, r1, r0)
            if (r0 == 0) goto L3d
            int r6 = r0.hashCode()
        L3d:
            r4.append(r6)
            r4.append(r5)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06HH.LIZIZ(com.bytedance.ies.sdk.widgets.DataCenter):X.06Nx");
    }
}
