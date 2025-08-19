package X;

import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedSharePayload;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.DispatchType;
import com.bytedance.android.xr.xrsdk_api.model.XrFeedShareSyncInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xED, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815220xED implements C149E {
    public final String LIZJ() {
        XrFeedShareSceneManager.a.getClass();
        return XrFeedShareSceneManager.q;
    }

    @Override // X.C149E
    public final void LIZ(String seiStr) {
        Boolean boolValueOf;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(seiStr, "seiStr");
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null) {
            xrFeedShareLocalInfo.LJIIIIZZ = seiStr;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSEI ");
        sb.append(seiStr);
        sb.append(" isFloatWindow = ");
        XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
        Long lValueOf = null;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            boolValueOf = Boolean.valueOf(xrEvnModel.isFloatWindow());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
        if (xrRoomInfo2 != null) {
            xrRoomInfo2.getClass();
        }
        XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
        XrFeedShareSceneManager.LJJIJL(xrFeedShareSceneManager, seiStr);
        XrFeedSharePayload xrFeedSharePayload = (XrFeedSharePayload) GsonProtectorUtils.fromJson(new Gson(), seiStr, XrFeedSharePayload.class);
        long jLIZJ = XrUserManager.LIZJ();
        if (xrFeedSharePayload.getV() != null) {
            lValueOf = Long.valueOf(r0.intValue());
        }
        xrFeedShareSceneManager.LJJJJLI(C1815550xEk.LIZIZ(new XrFeedShareSyncInfo(seiStr, Long.valueOf(jLIZJ), lValueOf, xrFeedSharePayload.getV(), 1, 3, null, null, null, null, null, xrFeedSharePayload.getCmd())), SyncSampleEntry.TYPE);
    }

    @Override // X.C149E
    public final void LIZIZ(String imStr) {
        Long lValueOf;
        ServerRoom serverRoom;
        ServerRoom serverRoom2;
        Intrinsics.checkNotNullParameter(imStr, "imStr");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendIM ");
        sb.append(imStr);
        String roomId = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        try {
            XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
            if (xrRoomInfo != null) {
                xrRoomInfo.getClass();
            }
            XrFeedSharePayload xrFeedSharePayload = (XrFeedSharePayload) new Gson().fromJson(imStr, XrFeedSharePayload.class);
            long jLIZJ = XrUserManager.LIZJ();
            if (xrFeedSharePayload.getV() != null) {
                lValueOf = Long.valueOf(r0.intValue());
            } else {
                lValueOf = null;
            }
            Integer serverRoomType = null;
            XrFeedShareSyncInfo xrFeedShareSyncInfo = new XrFeedShareSyncInfo(imStr, Long.valueOf(jLIZJ), lValueOf, xrFeedSharePayload.getV(), 1, 3, null, null, null, null, null, xrFeedSharePayload.getCmd());
            XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
            XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
            if (xrRoomInfo2 != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null) {
                roomId = serverRoom2.getRoomId();
            }
            XrRoomInfo xrRoomInfo3 = XrFeedShareSceneManager.b;
            if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null) {
                serverRoomType = serverRoom.getServerRoomType();
            }
            DispatchType dispatchType = DispatchType.ItemSharing;
            xrFeedShareSceneManager.getClass();
            XrFeedShareSceneManager.LJIIJJI(roomId, serverRoomType, dispatchType, xrFeedShareSyncInfo);
            xrFeedShareSceneManager.LJJJJLI(C1815550xEk.LIZIZ(xrFeedShareSyncInfo), SyncSampleEntry.TYPE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.XrFeedShareSceneManager$injectSendMessageService$1", "sendIM", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
