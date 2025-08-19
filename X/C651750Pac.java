package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.VideoChatDynamic1V7Info;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Pac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651750Pac {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i) {
        return i == 16 ? 8 : 0;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (!C309430Bxq.LJIIL()) {
            Integer numLJI = C309430Bxq.LJI();
            if ((numLJI == null || numLJI.intValue() != 16) && !LIZJ() && !LIZLLL()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
        IRoomLinkMicSyncData iRoomLinkMicSyncDataLIZJ;
        ILinkerBaseInfo linkerBaseInfo;
        List<Long> playModes;
        C0PZH c0pzhLIZIZ = LinkWRDSHelper.LIZIZ();
        if (c0pzhLIZIZ == null || (wRDSSettingItemAl1 = c0pzhLIZIZ.al1()) == null || (iRoomLinkMicSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) == null || (linkerBaseInfo = iRoomLinkMicSyncDataLIZJ.getLinkerBaseInfo()) == null || (playModes = linkerBaseInfo.getPlayModes()) == null || !playModes.contains(38L)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        C0PZH c0pzhLIZIZ;
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
        IRoomLinkMicSyncData iRoomLinkMicSyncDataLIZJ;
        ClientUIInfo clientUIInfo;
        VideoChatDynamic1V7Info videoChatDynamic1V7Info;
        Integer numLJI = C309430Bxq.LJI();
        if ((numLJI != null && numLJI.intValue() == 16) || ((c0pzhLIZIZ = LinkWRDSHelper.LIZIZ()) != null && (wRDSSettingItemAl1 = c0pzhLIZIZ.al1()) != null && (iRoomLinkMicSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) != null && (clientUIInfo = iRoomLinkMicSyncDataLIZJ.getClientUIInfo()) != null && (videoChatDynamic1V7Info = clientUIInfo.getVideoChatDynamic1V7Info()) != null && videoChatDynamic1V7Info.getMixType() == 2)) {
            return true;
        }
        return false;
    }
}
