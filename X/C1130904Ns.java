package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.04Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1130904Ns {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        StreamUrl streamUrl;
        List<LiveCoreSDKData.Quality> qualityList;
        String str;
        Object obj = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (streamUrl = value.getStreamUrl()) != null && (qualityList = streamUrl.getQualityList()) != null) {
            Iterator<T> it = qualityList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) next;
                if (quality != null && quality.level == i) {
                    obj = next;
                    break;
                }
            }
            LiveCoreSDKData.Quality quality2 = (LiveCoreSDKData.Quality) obj;
            if (quality2 != null && (str = quality2.sdkKey) != null) {
                return str;
            }
            return "";
        }
        return "";
    }
}
