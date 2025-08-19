package X;

import android.graphics.Bitmap;
import android.os.Build;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZNW, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZNW {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Room room) {
        boolean z;
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        C0ZNX colorWeakModelEffectInfo;
        List<Bitmap> list;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        LiveCoreSDKData.PullData pullData;
        Intrinsics.checkNotNullParameter(room, "room");
        if (room.getStreamUrl() != null) {
            boolean zLJIJJ = VrUtils.LJIJJ(room);
            if (room.isCompoundScene() || ((streamUrl = room.getStreamUrl()) != null && (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) != null && (pullData = liveCoreSDKData.getPullData()) != null && pullData.getKind() > 0)) {
                z = true;
            } else {
                z = false;
            }
            if (!zLJIJJ && !z && Build.VERSION.SDK_INT >= 24 && ((iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService()) == null || (colorWeakModelEffectInfo = iLivePlayerHostServiceHostService.getColorWeakModelEffectInfo()) == null || !colorWeakModelEffectInfo.LIZJ || (list = colorWeakModelEffectInfo.LIZIZ) == null || list.isEmpty())) {
                return false;
            }
        }
        return true;
    }
}
