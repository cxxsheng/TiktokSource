package X;

import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.TraceInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xHP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817200xHP {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.android.xr.group.room.XrRoomInfo r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1817200xHP.LIZLLL(com.bytedance.android.xr.group.room.XrRoomInfo, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.android.xr.group.room.XrRoomInfo r20, java.lang.String r21, java.lang.String r22) {
        /*
            java.lang.String r0 = "connectReason"
            r15 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r1 = "from"
            r0 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r4 = r20
            if (r4 != 0) goto L13
            return
        L13:
            com.bytedance.android.xr.business.model.XrEvnModel r5 = r4.LJI
            boolean r1 = r5.getHasRelease()
            if (r1 == 0) goto L1c
            return
        L1c:
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper r1 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
            com.bytedance.android.xr.group.room.RoomRole r1 = r4.LIZ
            int r8 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZLLL(r1, r5)
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r1 = r4.LIZJ
            if (r1 == 0) goto L83
            java.lang.Long r1 = r1.getFromImUid()
            long r6 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r1 == 0) goto L83
            long r2 = r1.longValue()
            int r1 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r1 != 0) goto L83
            java.lang.String r10 = "caller"
        L3c:
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r1 = r4.LIZJ
            r2 = 0
            if (r1 == 0) goto L81
            java.lang.String r7 = r1.getCallId()
        L45:
            java.lang.String r13 = r5.getSource()
            boolean r1 = r4.LJJIJ(r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r12 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIJ(r1)
            java.lang.String r14 = r5.getAcceptClickFrom()
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r1 = r4.LIZJ
            if (r1 == 0) goto L61
            java.lang.Integer r2 = r1.getCallType()
        L61:
            java.lang.String r9 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJI(r2)
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r1 = r4.LIZJ
            java.lang.String r11 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJII(r1)
            com.bytedance.android.xr.business.model.XrEvnModel r1 = r4.LJI
            java.lang.String r20 = r1.getAcceptShowType()
            r16 = 0
            java.lang.String r17 = "1"
            java.lang.String r18 = "1"
            java.lang.String r19 = "0"
            r22 = 15872(0x3e00, float:2.2241E-41)
            r21 = r0
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJJIIJZLJL(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        L81:
            r7 = r2
            goto L45
        L83:
            java.lang.String r10 = "callee"
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1817200xHP.LIZJ(com.bytedance.android.xr.group.room.XrRoomInfo, java.lang.String, java.lang.String):void");
    }

    public static void LIZIZ(Call call, Individual individual, BizInfo bizInfo, TraceInfo traceInfo, RoomUpdateReason reason) {
        String str;
        String str2;
        boolean z;
        ItemSharingParam item_sharing;
        Integer version;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (call == null || individual == null) {
            return;
        }
        int status = individual.getStatus();
        VoipStatus voipStatus = VoipStatus.CALLING;
        if (status != voipStatus.getValue()) {
            return;
        }
        int i = C1817270xHW.LIZ[reason.ordinal()];
        int i2 = 1;
        String str3 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i != 5) {
                        str = null;
                    } else {
                        str = "pull_reconnect";
                    }
                } else {
                    str = "pull_cold_start";
                }
            } else {
                str = "im_cmd";
            }
        } else {
            str = "ws";
        }
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(call.getRoom_id());
        if ((xrRoomInfoLIZJ == null || xrRoomInfoLIZJ.LIZJ == null) && individual.getStatus() == voipStatus.getValue()) {
            long call_id = call.getCall_id();
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            String strLJI = XrRtcMonitorHelper.LJI(Integer.valueOf(call.getCall_type()));
            int voip_type = call.getVoip_type();
            if (voip_type == VoipType.VOIP_TYPE_VIDEO.getValue()) {
                if (call.getCamera_off_new() == 0) {
                    str3 = UGCMonitor.TYPE_VIDEO;
                } else {
                    str3 = "new_audio";
                }
            } else if (voip_type == VoipType.VOIP_TYPE_AUDIO.getValue()) {
                str3 = "audio";
            }
            String str4 = "0";
            if (XQContextImpl.LJIIIIZZ().isAppForeground()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            if (individual.getFrom_im_user_id() == XrUserManager.LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            String strLJIIIIZZ = XrRtcMonitorHelper.LJIIIIZZ(z);
            Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
            C1812620xA1.LIZ().getClass();
            if (SystemInteractManager.LJ()) {
                str4 = ProfileManager.VERSION;
            }
            if (bizInfo == null || (item_sharing = bizInfo.getItem_sharing()) == null || (version = item_sharing.getVersion()) == null || version.intValue() == 0) {
                i2 = 0;
            }
            XrRtcMonitorHelper.LJJIIZI(String.valueOf(call_id), str, str2, str4, strLJI, strLJIIIIZZ, str3, Integer.valueOf(i2), traceInfo, 1792);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.xr.group.room.XrRoomInfo r19, java.lang.Boolean r20, java.lang.String r21, java.lang.String r22, java.lang.Boolean r23, int r24) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1817200xHP.LIZ(com.bytedance.android.xr.group.room.XrRoomInfo, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.Boolean, int):void");
    }
}
