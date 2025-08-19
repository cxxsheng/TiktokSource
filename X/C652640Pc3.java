package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.VideoChatDynamic1V7Info;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0Pc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652640Pc3 implements InterfaceC658630Pli {
    public boolean LIZIZ;

    @Override // X.InterfaceC658630Pli
    public final void LJJ(boolean z) {
    }

    @Override // X.InterfaceC658630Pli
    public final void onDestroy() {
        ALogger.i("MicSeatStatusController#Audience", "onDestroy");
    }

    @Override // X.InterfaceC658630Pli
    public final void onCreate() {
        Long lValueOf;
        ILinkerDetail linkerDetail;
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
        IRoomLinkMicSyncData iRoomLinkMicSyncDataLIZJ;
        ClientUIInfo clientUIInfo;
        VideoChatDynamic1V7Info videoChatDynamic1V7Info;
        C0PZH c0pzhLIZIZ = LinkWRDSHelper.LIZIZ();
        String clientUiInfo = null;
        if (c0pzhLIZIZ != null && (wRDSSettingItemAl1 = c0pzhLIZIZ.al1()) != null && (iRoomLinkMicSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) != null && (clientUIInfo = iRoomLinkMicSyncDataLIZJ.getClientUIInfo()) != null && (videoChatDynamic1V7Info = clientUIInfo.getVideoChatDynamic1V7Info()) != null) {
            lValueOf = Long.valueOf(videoChatDynamic1V7Info.getStatus());
        } else {
            lValueOf = null;
        }
        boolean z = true;
        if (lValueOf != null) {
            InterfaceC658630Pli.LIZ.getClass();
            if (lValueOf.longValue() != 2) {
                z = false;
            }
            this.LIZIZ = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate, wrdsStatus: ");
            sb.append(lValueOf);
            sb.append(", isCurrentMicSeatStash: ");
            sb.append(this.LIZIZ);
            ALogger.i("MicSeatStatusController#Audience", StringBuilderCache.release(sb));
        } else {
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null && (linkerDetail = currentRoom.getLinkerDetail()) != null) {
                clientUiInfo = linkerDetail.getClientUiInfo();
            }
            try {
                long j = JSONObjectProtectorUtils.getLong(JSONObjectProtectorUtils.getJSONObject(new JSONObject(clientUiInfo), "video_chat_dynamic_1v7"), "Status");
                InterfaceC658630Pli.LIZ.getClass();
                if (j != 2) {
                    z = false;
                }
                this.LIZIZ = z;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gam.mic25.mic26", "oc", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("MicSeatStatusController#Audience", "onCreate parse clientUiInfo failed", e);
            }
            ALogger.i("MicSeatStatusController#Audience", "onCreate, clientUiInfo: " + clientUiInfo + ", isCurrentMicSeatStash: " + this.LIZIZ);
        }
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJZ(Boolean.valueOf(this.LIZIZ), "is_mic_seat_fold");
        }
    }

    @Override // X.InterfaceC658630Pli
    public final void onSeiUpdated(SeiAppData seiAppData) {
        boolean z;
        if (seiAppData != null) {
            long positionStashStatus = seiAppData.getPositionStashStatus();
            InterfaceC658630Pli.LIZ.getClass();
            if (positionStashStatus == 2) {
                z = true;
            } else {
                z = false;
            }
            if (this.LIZIZ == z) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSeiUpdated, status: ");
            sb.append(positionStashStatus);
            sb.append(", isCurrentMicSeatStash: ");
            sb.append(this.LIZIZ);
            ALogger.i("MicSeatStatusController#Audience", StringBuilderCache.release(sb));
            this.LIZIZ = z;
            C307980BvV c307980BvV = C311230C1u.LIZ;
            if (c307980BvV != null) {
                c307980BvV.LJZ(Boolean.valueOf(z), "is_mic_seat_fold");
            }
        }
    }
}
