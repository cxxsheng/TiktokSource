package X;

import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814390xCs {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(XrRoomInfo xrRoomInfo) {
        if (LJ(xrRoomInfo)) {
            return "audio";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static boolean LJ(InterfaceC1814400xCt interfaceC1814400xCt) {
        ServerRoom serverRoomLIZ;
        if (interfaceC1814400xCt != null && (serverRoomLIZ = interfaceC1814400xCt.LIZ()) != null && serverRoomLIZ.isRoomInitCameraOff()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(XrRoomInfo roomInfo) {
        List<ServerRoomParticipant> participantList;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        ServerRoom serverRoom = roomInfo.LIZJ;
        if (serverRoom != null && (participantList = serverRoom.getParticipantList()) != null) {
            if ((participantList instanceof Collection) && participantList.isEmpty()) {
                return false;
            }
            Iterator<T> it = participantList.iterator();
            while (it.hasNext()) {
                if (((ServerRoomParticipant) it.next()).isCameraOff()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(com.bytedance.android.xr.group.room.XrRoomInfo r5) {
        /*
            r1 = 0
            if (r5 == 0) goto Lf
            long r0 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.util.List r1 = r5.LJIILLIIL(r0)
        Lf:
            r5 = 0
            if (r1 == 0) goto L61
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L61
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r1.iterator()
        L21:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant r1 = (com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant) r1
            boolean r0 = r1.isAccepted()
            if (r0 != 0) goto L40
            boolean r0 = r1.isOnTheCall()
            if (r0 != 0) goto L40
            boolean r0 = r1.isHost()
            if (r0 == 0) goto L21
        L40:
            r4.add(r2)
            goto L21
        L44:
            java.util.Iterator r2 = r4.iterator()
        L48:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant r0 = (com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant) r0
            boolean r0 = r0.isCameraOff()
            r0 = r0 ^ 1
            if (r0 == 0) goto L48
            if (r1 != 0) goto L60
        L5f:
            r5 = 1
        L60:
            return r5
        L61:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1814390xCs.LIZJ(com.bytedance.android.xr.group.room.XrRoomInfo):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(com.bytedance.android.xr.group.room.XrRoomInfo r5) {
        /*
            r1 = 0
            if (r5 == 0) goto Lf
            long r0 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.util.List r1 = r5.LJIILLIIL(r0)
        Lf:
            r5 = 0
            if (r1 == 0) goto L61
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L61
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r1.iterator()
        L21:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant r1 = (com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant) r1
            boolean r0 = r1.isAccepted()
            if (r0 != 0) goto L40
            boolean r0 = r1.isOnTheCall()
            if (r0 != 0) goto L40
            boolean r0 = r1.isHost()
            if (r0 == 0) goto L21
        L40:
            r4.add(r2)
            goto L21
        L44:
            java.util.Iterator r2 = r4.iterator()
        L48:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant r0 = (com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant) r0
            boolean r0 = r0.isMicOff()
            r0 = r0 ^ 1
            if (r0 == 0) goto L48
            if (r1 != 0) goto L60
        L5f:
            r5 = 1
        L60:
            return r5
        L61:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1814390xCs.LIZLLL(com.bytedance.android.xr.group.room.XrRoomInfo):boolean");
    }

    public static boolean LJFF(XrRoomInfo xrRoomInfo, long j) {
        if (!(xrRoomInfo instanceof XrRoomInfo)) {
            return false;
        }
        if (j == XrUserManager.LIZJ()) {
            return !xrRoomInfo.LJIIIZ().LIZLLL();
        }
        ServerRoomParticipant serverRoomParticipantLJI = xrRoomInfo.LJI(Long.valueOf(j));
        if (serverRoomParticipantLJI == null || !serverRoomParticipantLJI.isCameraOff()) {
            return false;
        }
        return true;
    }
}
