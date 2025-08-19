package X;

import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;

/* renamed from: X.04Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1119904Jm {
    public static boolean LIZ(Room room) {
        StreamUrl streamUrl;
        int i;
        if (room != null && (streamUrl = room.getStreamUrl()) != null && (i = streamUrl.streamOrientation) > 0) {
            if (i != 2) {
                return false;
            }
            return true;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null) {
            return false;
        }
        return currentClient.isVideoHorizontal();
    }
}
