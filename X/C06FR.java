package X;

import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG_V2;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06FR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06FR {
    @JvmStatic
    public static final boolean LIZIZ() {
        return LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE.getValue().LJII();
    }

    @JvmStatic
    public static final boolean LIZ(Room room) {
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
